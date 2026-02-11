package com.arnaud.onyx;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;

public class TaskEditorActivity extends AppCompatActivity {
    private EditText editTitle, editDescription, editPoints;
    private Spinner spinnerType, spinnerPhase, spinnerProofType;
    private CheckBox checkAutoValidate;
    private Button btnSend, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_editor);

        editTitle = findViewById(R.id.editTaskTitle);
        editDescription = findViewById(R.id.editTaskDescription);
        editPoints = findViewById(R.id.editTaskPoints);
        spinnerType = findViewById(R.id.spinnerType);
        spinnerPhase = findViewById(R.id.spinnerPhase);
        spinnerProofType = findViewById(R.id.spinnerProofType);
        checkAutoValidate = findViewById(R.id.checkAutoValidate);
        btnSend = findViewById(R.id.btnSendTask);
        btnCancel = findViewById(R.id.btnCancelTask);

        setupSpinners();

        btnCancel.setOnClickListener(v -> finish());
        btnSend.setOnClickListener(v -> saveTask());
    }

    private void setupSpinners() {
        String[] types = {"Unique", "Quotidien", "Hebdo", "Mensuel"};
        String[] phases = {"Phase 1", "Phase 2", "Phase 3", "Phase 4"};
        String[] proofs = {"Photo", "Vidéo", "Texte", "Simple"};

        // Utilisation de ton layout personnalisé spinner_item pour forcer le texte BLANC
        ArrayAdapter<String> adapterType = new ArrayAdapter<>(this, R.layout.spinner_item, types);
        adapterType.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapterType);

        ArrayAdapter<String> adapterPhase = new ArrayAdapter<>(this, R.layout.spinner_item, phases);
        adapterPhase.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPhase.setAdapter(adapterPhase);

        ArrayAdapter<String> adapterProof = new ArrayAdapter<>(this, R.layout.spinner_item, proofs);
        adapterProof.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProofType.setAdapter(adapterProof);
    }

    private void saveTask() {
        String title = editTitle.getText().toString().trim();
        if (title.isEmpty()) return;

        // Limite de temps à Minuit (23:59:59)
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        long midnightTs = calendar.getTimeInMillis();

        Map<String, Object> task = new HashMap<>();
        task.put("title", title);
        task.put("description", editDescription.getText().toString());
        task.put("points", Integer.parseInt(editPoints.getText().toString().isEmpty() ? "0" : editPoints.getText().toString()));
        task.put("deadline", midnightTs);
        task.put("type", spinnerType.getSelectedItem().toString());
        task.put("phase", spinnerPhase.getSelectedItemPosition() + 1);
        task.put("proofType", spinnerProofType.getSelectedItem().toString());
        task.put("autoValidate", checkAutoValidate.isChecked());
        task.put("status", "pending");
        task.put("assignedTo", "amelie@onyx.com");
        task.put("visibleFrom", new Date());

        FirebaseFirestore.getInstance().collection("tasks").add(task).addOnSuccessListener(ref -> {
            Toast.makeText(this, "Ordre Onyx transmis", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}