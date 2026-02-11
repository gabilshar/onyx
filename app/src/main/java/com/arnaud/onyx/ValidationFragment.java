package com.arnaud.onyx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class ValidationFragment extends Fragment {
    private RecyclerView recyclerView;
    private FirebaseFirestore db;
    private ValidationAdapter adapter;
    private ListenerRegistration tasksListener, purchasesListener;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_validation, container, false);
        db = FirebaseFirestore.getInstance();
        recyclerView = view.findViewById(R.id.recyclerValidation);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        adapter = new ValidationAdapter();
        recyclerView.setAdapter(adapter);
        
        startListening();
        return view;
    }

    private void startListening() {
        // Écouter les tâches en attente ou impossibles
        tasksListener = db.collection("tasks")
                .whereIn("status", java.util.Arrays.asList("waiting_approval", "impossible"))
                .addSnapshotListener((snapshots, e) -> updateList());

        // Écouter les achats en attente
        purchasesListener = db.collection("purchases")
                .whereEqualTo("status", "WAITING_APPROVAL")
                .addSnapshotListener((snapshots, e) -> updateList());
    }

    private void updateList() {
        // Fusion manuelle des deux sources pour une vue unifiée "Inbox"
        List<ValidationItem> items = new ArrayList<>();

        db.collection("tasks")
                .whereIn("status", java.util.Arrays.asList("waiting_approval", "impossible"))
                .get().addOnSuccessListener(taskDocs -> {
                    for (DocumentSnapshot doc : taskDocs) {
                        items.add(new ValidationItem(doc, "TASK"));
                    }
                    db.collection("purchases")
                            .whereEqualTo("status", "WAITING_APPROVAL")
                            .get().addOnSuccessListener(purchaseDocs -> {
                                for (DocumentSnapshot doc : purchaseDocs) {
                                    items.add(new ValidationItem(doc, "PURCHASE"));
                                }
                                adapter.setItems(items);
                            });
                });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (tasksListener != null) tasksListener.remove();
        if (purchasesListener != null) purchasesListener.remove();
    }

    // Classe interne pour gérer les deux types de documents
    private class ValidationItem {
        DocumentSnapshot doc;
        String type; // "TASK" or "PURCHASE"
        ValidationItem(DocumentSnapshot doc, String type) { this.doc = doc; this.type = type; }
    }

    private class ValidationAdapter extends RecyclerView.Adapter<ValidationHolder> {
        private List<ValidationItem> items = new ArrayList<>();

        void setItems(List<ValidationItem> newItems) {
            this.items = newItems;
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public ValidationHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_validation_task, parent, false);
            return new ValidationHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ValidationHolder holder, int position) {
            ValidationItem item = items.get(position);
            DocumentSnapshot doc = item.doc;
            String docId = doc.getId();

            if ("TASK".equals(item.type)) {
                holder.textType.setText("PREUVE DE TÂCHE");
                holder.textTitle.setText(doc.getString("title"));
                String status = doc.getString("status");

                if ("waiting_approval".equals(status)) {
                    holder.imgProof.setVisibility(View.VISIBLE);
                    holder.layoutImpossible.setVisibility(View.GONE);
                    String url = doc.getString("proofUrl");
                    if (url != null) Glide.with(holder.itemView).load(url).into(holder.imgProof);
                } else {
                    holder.imgProof.setVisibility(View.GONE);
                    holder.layoutImpossible.setVisibility(View.VISIBLE);
                    holder.textReason.setText(doc.getString("impossibleReason"));
                }
                
                holder.layoutPurchaseInfo.setVisibility(View.GONE);
                holder.layoutPenalty.setVisibility(View.VISIBLE);

                holder.btnAcceptFree.setOnClickListener(v -> {
                    // Logique malus 50% incluse
                    db.collection("users").document("amelie@onyx.com").get().addOnSuccessListener(u -> {
                        long points = doc.getLong("points");
                        if ("PUNI".equals(u.getString("status"))) points = (long) Math.ceil(points / 2.0);
                        db.collection("users").document("amelie@onyx.com").update("points", FieldValue.increment(points));
                        db.collection("tasks").document(docId).update("status", "done");
                    });
                });

                holder.btnRefuse.setOnClickListener(v -> db.collection("tasks").document(docId).update("status", "pending"));

            } else {
                // PURCHASE
                holder.textType.setText("DEMANDE D'ACHAT");
                holder.textTitle.setText(doc.getString("title"));
                holder.imgProof.setVisibility(View.VISIBLE);
                Glide.with(holder.itemView).load(doc.getString("imageUrl")).into(holder.imgProof);
                
                holder.layoutImpossible.setVisibility(View.GONE);
                holder.layoutPenalty.setVisibility(View.GONE);
                holder.layoutPurchaseInfo.setVisibility(View.VISIBLE);
                
                long cost = doc.getLong("cost");
                holder.textPurchaseDetails.setText("Coût : " + cost + " PTS");

                holder.btnAcceptFree.setOnClickListener(v -> {
                    db.collection("purchases").document(docId).update("status", "VALID");
                });

                holder.btnRefuse.setOnClickListener(v -> {
                    // Remboursement des points selon la roadmap par défaut
                    db.collection("users").document("amelie@onyx.com").update("points", FieldValue.increment(cost));
                    db.collection("purchases").document(docId).update("status", "REFUSED");
                });
            }
        }

        @Override
        public int getItemCount() { return items.size(); }
    }

    public static class ValidationHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textReason, textType, textPurchaseDetails;
        ImageView imgProof;
        EditText editPenalty;
        LinearLayout layoutImpossible, layoutPenalty, layoutPurchaseInfo;
        Button btnRefuse, btnAcceptFree, btnAcceptSanction;

        public ValidationHolder(@NonNull View itemView) {
            super(itemView);
            textType = itemView.findViewById(R.id.textValidationType);
            textTitle = itemView.findViewById(R.id.textTitle);
            textReason = itemView.findViewById(R.id.textImpossibleReason);
            textPurchaseDetails = itemView.findViewById(R.id.textPurchaseDetails);
            imgProof = itemView.findViewById(R.id.imgProof);
            editPenalty = itemView.findViewById(R.id.editPenaltyPoints);
            layoutImpossible = itemView.findViewById(R.id.layoutImpossible);
            layoutPenalty = itemView.findViewById(R.id.layoutPenalty);
            layoutPurchaseInfo = itemView.findViewById(R.id.layoutPurchaseInfo);
            btnRefuse = itemView.findViewById(R.id.btnRefuse);
            btnAcceptFree = itemView.findViewById(R.id.btnAcceptFree);
            btnAcceptSanction = itemView.findViewById(R.id.btnAcceptSanction);
        }
    }
}
