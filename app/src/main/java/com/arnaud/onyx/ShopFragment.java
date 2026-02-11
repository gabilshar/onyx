package com.arnaud.onyx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ShopFragment extends Fragment {

    private RecyclerView recyclerView;
    private TabLayout tabLayout;
    private RewardAdapter adapter;
    private FirebaseFirestore db;
    private String userId;
    private long userPoints = 0;
    private long currentPhase = 1;
    private String userStatus = "NORMAL";
    private Set<String> activeRewardIds = new HashSet<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_shop, container, false);

        recyclerView = view.findViewById(R.id.recyclerShop);
        tabLayout = view.findViewById(R.id.tabLayoutShop);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getEmail();

        listenToUserData();
        listenToActivePurchases();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                loadContent(tab.getPosition() == 1);
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}
            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        return view;
    }

    private void listenToUserData() {
        db.collection("users").document(userId).addSnapshotListener((snapshot, e) -> {
            if (snapshot != null && snapshot.exists()) {
                userPoints = snapshot.getLong("points") != null ? snapshot.getLong("points") : 0;
                currentPhase = snapshot.getLong("phase") != null ? snapshot.getLong("phase") : 1;
                userStatus = snapshot.getString("status");
                if (userStatus == null) userStatus = "NORMAL";
                loadContent(tabLayout.getSelectedTabPosition() == 1);
            }
        });
    }

    private void listenToActivePurchases() {
        db.collection("purchases")
                .whereEqualTo("userId", userId)
                .whereIn("status", java.util.Arrays.asList("WAITING_APPROVAL", "VALID"))
                .addSnapshotListener((snapshots, e) -> {
                    if (snapshots != null) {
                        activeRewardIds.clear();
                        for (DocumentSnapshot doc : snapshots.getDocuments()) {
                            activeRewardIds.add(doc.getString("rewardId"));
                        }
                        if (adapter != null) adapter.setActiveRewardIds(activeRewardIds);
                    }
                });
    }

    private void loadContent(boolean isInventory) {
        Query query;
        if (isInventory) {
            query = db.collection("purchases")
                    .whereEqualTo("userId", userId)
                    .whereIn("status", java.util.Arrays.asList("WAITING_APPROVAL", "VALID", "REFUSED"))
                    .orderBy("purchaseDate", Query.Direction.DESCENDING);
        } else {
            query = db.collection("rewards")
                    .whereLessThanOrEqualTo("phaseRequired", currentPhase)
                    .whereEqualTo("available", true);
        }

        FirestoreRecyclerOptions<Reward> options = new FirestoreRecyclerOptions.Builder<Reward>()
                .setQuery(query, Reward.class)
                .build();

        if (adapter != null) adapter.stopListening();

        adapter = new RewardAdapter(options, isInventory, userPoints, userStatus, (docId, reward) -> {
            if (isInventory) {
                if ("VALID".equals(reward.getStatus())) {
                    consumeReward(docId, reward);
                }
            } else {
                buyReward(docId, reward);
            }
        });
        adapter.setActiveRewardIds(activeRewardIds);

        recyclerView.setAdapter(adapter);
        adapter.startListening();
    }

    private void buyReward(String rewardId, Reward reward) {
        if (userPoints < reward.getCost() || "PUNI".equals(userStatus)) return;
        if (activeRewardIds.contains(rewardId)) return;

        db.collection("users").document(userId).update("points", FieldValue.increment(-reward.getCost()));

        Map<String, Object> purchase = new HashMap<>();
        purchase.put("userId", userId);
        purchase.put("rewardId", rewardId);
        purchase.put("title", reward.getTitle());
        purchase.put("description", reward.getDescription());
        purchase.put("imageUrl", reward.getImageUrl());
        purchase.put("cost", reward.getCost());
        purchase.put("status", "WAITING_APPROVAL");
        purchase.put("purchaseDate", FieldValue.serverTimestamp());

        db.collection("purchases").add(purchase).addOnSuccessListener(documentReference -> {
            Toast.makeText(getContext(), "Achat effectué. En attente de validation.", Toast.LENGTH_SHORT).show();
        });
    }

    private void consumeReward(String purchaseId, Reward reward) {
        db.collection("purchases").document(purchaseId).update("status", "CONSUMED")
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(getContext(), "Récompense consommée !", Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public void onStart() {
        super.onStart();
        if (adapter != null) adapter.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        if (adapter != null) adapter.stopListening();
    }
}
