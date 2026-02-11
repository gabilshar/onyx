package com.arnaud.onyx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.HashMap;
import java.util.Map;

public class TasksFragment extends Fragment {

    private RecyclerView recyclerDefis, recyclerRoutine;
    private TaskAdapter adapterDefis, adapterRoutine;
    private FirebaseFirestore db;
    private String userId;
    private long currentPhase = 1;
    private String userStatus = "NORMAL";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tasks, container, false);

        recyclerDefis = view.findViewById(R.id.recyclerDefis);
        recyclerRoutine = view.findViewById(R.id.recyclerRoutine);
        
        recyclerDefis.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerRoutine.setLayoutManager(new LinearLayoutManager(getContext()));

        db = FirebaseFirestore.getInstance();
        userId = (FirebaseAuth.getInstance().getCurrentUser() != null) ? FirebaseAuth.getInstance().getCurrentUser().getEmail() : "test@user.com";

        listenToUserData();

        return view;
    }

    private void listenToUserData() {
        db.collection("users").document(userId).addSnapshotListener((snapshot, e) -> {
            if (snapshot != null && snapshot.exists()) {
                currentPhase = snapshot.getLong("phase") != null ? snapshot.getLong("phase") : 1;
                userStatus = snapshot.getString("status");
                if (userStatus == null) userStatus = "NORMAL";
                loadTasks();
            }
        });
    }

    private void loadTasks() {
        boolean isPuni = "PUNI".equals(userStatus);

        // Query for DEFIS
        Query queryDefis = db.collection("tasks")
                .whereEqualTo("assignedTo", userId)
                .whereEqualTo("type", "DEFI")
                .whereLessThanOrEqualTo("phase", (int)currentPhase)
                .orderBy("phase", Query.Direction.DESCENDING);

        // Query for ROUTINE
        Query queryRoutine = db.collection("tasks")
                .whereEqualTo("assignedTo", userId)
                .whereEqualTo("type", "ROUTINE")
                .whereLessThanOrEqualTo("phase", (int)currentPhase)
                .orderBy("deadline", Query.Direction.ASCENDING);

        setupAdapters(queryDefis, queryRoutine, isPuni);
    }

    private void setupAdapters(Query qDefis, Query qRoutine, boolean isPuni) {
        FirestoreRecyclerOptions<Task> optionsDefis = new FirestoreRecyclerOptions.Builder<Task>()
                .setQuery(qDefis, Task.class).build();
        FirestoreRecyclerOptions<Task> optionsRoutine = new FirestoreRecyclerOptions.Builder<Task>()
                .setQuery(qRoutine, Task.class).build();

        if (adapterDefis != null) adapterDefis.stopListening();
        if (adapterRoutine != null) adapterRoutine.stopListening();

        adapterDefis = new TaskAdapter(optionsDefis, isPuni, this::showTaskDetail);
        adapterRoutine = new TaskAdapter(optionsRoutine, isPuni, this::showTaskDetail);

        recyclerDefis.setAdapter(adapterDefis);
        recyclerRoutine.setAdapter(adapterRoutine);

        adapterDefis.startListening();
        adapterRoutine.startListening();
    }

    private void showTaskDetail(String docId, Task task) {
        BottomSheetDialog dialog = new BottomSheetDialog(getContext());
        View view = getLayoutInflater().inflate(R.layout.layout_task_detail_sheet, null);
        dialog.setContentView(view);

        TextView title = view.findViewById(R.id.sheetTaskTitle);
        TextView desc = view.findViewById(R.id.sheetTaskDesc);
        EditText editProof = view.findViewById(R.id.editProofText);
        Button btnAction = view.findViewById(R.id.btnActionProof);
        Button btnSubmit = view.findViewById(R.id.btnSubmitTask);
        TextView btnIncapacity = view.findViewById(R.id.btnIncapacity);

        title.setText(task.getTitle());
        desc.setText(task.getDescription());

        // Dynamic Proof UI
        if ("TEXT".equals(task.getProofType())) {
            editProof.setVisibility(View.VISIBLE);
            btnAction.setVisibility(View.GONE);
        } else if ("NONE".equals(task.getProofType())) {
            editProof.setVisibility(View.GONE);
            btnAction.setText("VALIDER LA TÂCHE");
        } else {
            editProof.setVisibility(View.GONE);
            btnAction.setText("OUVRIR " + task.getProofType());
        }

        btnSubmit.setOnClickListener(v -> {
            Map<String, Object> updates = new HashMap<>();
            if (task.isAutoValidate() || "NONE".equals(task.getProofType())) {
                updates.put("status", "DONE");
                // Credit points immediately
                db.collection("users").document(userId).update("points", FieldValue.increment(
                        "PUNI".equals(userStatus) ? (int)Math.ceil(task.getPoints()/2.0) : task.getPoints()
                ));
            } else {
                updates.put("status", "WAITING");
                updates.put("proofText", editProof.getText().toString());
            }
            db.collection("tasks").document(docId).update(updates);
            dialog.dismiss();
        });

        btnIncapacity.setOnClickListener(v -> {
            // Show secondary dialog for justification as per roadmap
            showIncapacityDialog(docId);
            dialog.dismiss();
        });

        dialog.show();
    }

    private void showIncapacityDialog(String docId) {
        // Implementation of required justification for Joker
        Toast.makeText(getContext(), "Justification obligatoire requise", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onStart() { super.onStart(); if (adapterDefis != null) adapterDefis.startListening(); if (adapterRoutine != null) adapterRoutine.startListening(); }
    @Override
    public void onStop() { super.onStop(); if (adapterDefis != null) adapterDefis.stopListening(); if (adapterRoutine != null) adapterRoutine.stopListening(); }
}


