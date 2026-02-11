package com.arnaud.onyx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.google.firebase.firestore.FirebaseFirestore;

public class ManagementFragment extends Fragment {

    private Spinner spinnerPhase;
    private EditText editPointsManual;
    private Button btnApplyPoints, btnManageTasks, btnManageShop, btnManagePunishments, btnResetSystem;
    private FirebaseFirestore db;
    private String subjectId = "amelie@onyx.com";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_management, container, false);

        spinnerPhase = view.findViewById(R.id.spinnerPhase);
        editPointsManual = view.findViewById(R.id.editPointsManual);
        btnApplyPoints = view.findViewById(R.id.btnApplyPoints);
        btnManageTasks = view.findViewById(R.id.btnManageTasks);
        btnManageShop = view.findViewById(R.id.btnManageShop);
        btnManagePunishments = view.findViewById(R.id.btnManagePunishments);
        btnResetSystem = view.findViewById(R.id.btnResetSystem);

        db = FirebaseFirestore.getInstance();

        setupSpinner();

        btnApplyPoints.setOnClickListener(v -> applyManualPoints());
        btnManageTasks.setOnClickListener(v -> {
            // Ouvrir l'activité ou le fragment de liste de tâches
            Toast.makeText(getContext(), "Ouverture éditeur tâches...", Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    private void setupSpinner() {
        String[] phases = {"Phase 1", "Phase 2", "Phase 3", "Phase 4"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, phases);
        spinnerPhase.setAdapter(adapter);

        // Charger la phase actuelle
        db.collection("users").document(subjectId).get().addOnSuccessListener(doc -> {
            if (doc.exists() && doc.contains("phase")) {
                int currentPhase = doc.getLong("phase").intValue();
                spinnerPhase.setSelection(currentPhase - 1);
            }
        });

        // Listener pour changement de phase
        spinnerPhase.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                db.collection("users").document(subjectId).update("phase", position + 1);
            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void applyManualPoints() {
        String valStr = editPointsManual.getText().toString();
        if (valStr.isEmpty()) return;

        int amount = Integer.parseInt(valStr);
        db.collection("users").document(subjectId).get().addOnSuccessListener(doc -> {
            long current = doc.getLong("points");
            db.collection("users").document(subjectId).update("points", current + amount);
            editPointsManual.setText("");
            Toast.makeText(getContext(), "Points mis à jour : " + (current + amount), Toast.LENGTH_SHORT).show();
        });
    }
}