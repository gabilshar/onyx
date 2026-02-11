package com.arnaud.onyx;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class PunishmentsAdminFragment extends Fragment {

    private RecyclerView recyclerView;
    private TextView textStatus, textLastSanction, textActiveName, textTimer;
    private View header, layoutActive;
    private Button btnLift;
    private FirebaseFirestore db;
    private String subjectId = "amelie@onyx.com";
    private Handler timerHandler = new Handler();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_punishments_admin, container, false);

        recyclerView = view.findViewById(R.id.recyclerArsenal);
        textStatus = view.findViewById(R.id.textCurrentStatus);
        textLastSanction = view.findViewById(R.id.textLastSanction);
        textActiveName = view.findViewById(R.id.textActivePunishmentName);
        textTimer = view.findViewById(R.id.textPunishmentTimer);
        header = view.findViewById(R.id.punishmentStatusHeader);
        layoutActive = view.findViewById(R.id.layoutActivePunishment);
        btnLift = view.findViewById(R.id.btnLiftSanction);

        db = FirebaseFirestore.getInstance();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        setupArsenal();
        listenToSubject();

        btnLift.setOnClickListener(v -> liftSanction());

        return view;
    }

    private void setupArsenal() {
        Query query = db.collection("punishments_arsenal")
                .orderBy("intensity", Query.Direction.ASCENDING);

        FirestoreRecyclerOptions<Punishment> options = new FirestoreRecyclerOptions.Builder<Punishment>()
                .setQuery(query, Punishment.class).build();

        FirestoreRecyclerAdapter<Punishment, ArsenalHolder> adapter = new FirestoreRecyclerAdapter<Punishment, ArsenalHolder>(options) {
            @Override
            protected void onBindViewHolder(@NonNull ArsenalHolder holder, int position, @NonNull Punishment model) {
                holder.title.setText(model.getTitle());
                holder.details.setText("-" + model.getPointMalus() + " pts / " + 
                        (model.getDurationMinutes() == -1 ? "Indéfini" : model.getDurationMinutes() + " min"));
                
                holder.btnTrigger.setOnClickListener(v -> confirmPunishment(model));
            }

            @NonNull
            @Override
            public ArsenalHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_punishment_admin, parent, false);
                return new ArsenalHolder(v);
            }
        };

        recyclerView.setAdapter(adapter);
        adapter.startListening();
    }

    private void listenToSubject() {
        db.collection("users").document(subjectId).addSnapshotListener((snapshot, e) -> {
            if (snapshot != null && snapshot.exists()) {
                String status = snapshot.getString("status");
                if ("PUNI".equals(status)) {
                    header.setBackgroundColor(getResources().getColor(R.color.punish_red_dark));
                    textStatus.setText("STATUT : PUNI");
                    textStatus.setTextColor(Color.WHITE);
                    layoutActive.setVisibility(View.VISIBLE);
                    textActiveName.setText("SANCTION : " + snapshot.getString("activePunishmentName"));
                    
                    Date expiry = snapshot.getDate("punishmentExpiry");
                    updateTimer(expiry);
                } else {
                    header.setBackgroundColor(getResources().getColor(R.color.onyx_grey_light));
                    textStatus.setText("STATUT : NORMAL");
                    textStatus.setTextColor(getResources().getColor(R.color.safety_green));
                    layoutActive.setVisibility(View.GONE);
                }
            }
        });
    }

    private void updateTimer(Date expiry) {
        if (expiry == null) {
            textTimer.setText("Durée : Indéfinie");
            return;
        }
        long diff = expiry.getTime() - System.currentTimeMillis();
        if (diff <= 0) {
            textTimer.setText("Terminé (en attente de levée)");
            return;
        }
        long min = diff / (1000 * 60);
        long sec = (diff / 1000) % 60;
        textTimer.setText("Reste " + min + "m " + sec + "s");
        timerHandler.postDelayed(() -> updateTimer(expiry), 1000);
    }

    private void confirmPunishment(Punishment p) {
        new AlertDialog.Builder(getContext())
                .setTitle("APPLIQUER SANCTION")
                .setMessage("Déclencher '" + p.getTitle() + "' ?")
                .setPositiveButton("EXÉCUTER", (d, w) -> applyPunishment(p))
                .setNegativeButton("ANNULER", null)
                .show();
    }

    private void applyPunishment(Punishment p) {
        Map<String, Object> updates = new HashMap<>();
        updates.put("status", "PUNI");
        updates.put("activePunishmentName", p.getTitle());
        updates.put("punishmentReason", p.getDescription());
        updates.put("points", FieldValue.increment(-p.getPointMalus()));
        
        if (p.getDurationMinutes() != -1) {
            long expiry = System.currentTimeMillis() + (p.getDurationMinutes() * 60 * 1000);
            updates.put("punishmentExpiry", new Date(expiry));
        } else {
            updates.put("punishmentExpiry", null);
        }

        db.collection("users").document(subjectId).update(updates).addOnSuccessListener(aVoid -> {
            Toast.makeText(getContext(), "SANCTION APPLIQUÉE", Toast.LENGTH_SHORT).show();
        });
    }

    private void liftSanction() {
        Map<String, Object> updates = new HashMap<>();
        updates.put("status", "NORMAL");
        updates.put("activePunishmentName", null);
        updates.put("punishmentExpiry", null);
        db.collection("users").document(subjectId).update(updates);
    }

    public static class ArsenalHolder extends RecyclerView.ViewHolder {
        TextView title, details;
        ImageView icon;
        ImageButton btnTrigger;
        public ArsenalHolder(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.textPunishTitle);
            details = v.findViewById(R.id.textPunishDetails);
            icon = v.findViewById(R.id.imgPunishIcon);
            btnTrigger = v.findViewById(R.id.btnTriggerPunish);
        }
    }
}
