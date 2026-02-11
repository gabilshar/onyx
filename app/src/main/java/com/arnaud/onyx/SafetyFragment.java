package com.arnaud.onyx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class SafetyFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_safety, container, false);

        Button btnCodeBleu = view.findViewById(R.id.btnCodeBleu);

        btnCodeBleu.setOnLongClickListener(v -> {
            String userId = FirebaseAuth.getInstance().getCurrentUser().getEmail();
            FirebaseFirestore.getInstance().collection("users").document(userId)
                    .update("status", "NORMAL")
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(getContext(), "REPRISE PROGRESSIVE", Toast.LENGTH_SHORT).show();
                    });
            return true;
        });

        return view;
    }
}