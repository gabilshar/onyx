package com.arnaud.onyx;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class HomeFragment extends Fragment {

    private TextView tvPoints, tvTaskTitle, tvCountdown;
    private ImageView ivShield;
    private FirebaseFirestore db;
    private String userId;
    private Handler handler = new Handler();
    private Runnable countdownRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);
        
        tvPoints = v.findViewById(R.id.tvPoints);
        tvTaskTitle = v.findViewById(R.id.tvTaskTitle);
        tvCountdown = v.findViewById(R.id.tvCountdown);
        ivShield = v.findViewById(R.id.ivShield);
        db = FirebaseFirestore.getInstance();
        
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            userId = FirebaseAuth.getInstance().getCurrentUser().getEmail();
            loadPoints();
            loadNextDeadline();
        }

        ivShield.setOnLongClickListener(view -> {
            triggerCodeBlanc();
            return true;
        });

        return v;
    }

    private void loadPoints() {
        db.collection("users").document(userId)
                .addSnapshotListener((snapshot, e) -> {
                    if (snapshot != null && snapshot.exists()) {
                        Long points = snapshot.getLong("points");
                        tvPoints.setText(String.valueOf(points != null ? points : 0));
                    }
                });
    }

    private void loadNextDeadline() {
        db.collection("tasks")
                .whereEqualTo("assignedTo", userId)
                .whereEqualTo("status", "TODO")
                .orderBy("deadline", Query.Direction.ASCENDING)
                .limit(1)
                .addSnapshotListener((snapshot, e) -> {
                    if (snapshot != null && !snapshot.isEmpty()) {
                        DocumentSnapshot doc = snapshot.getDocuments().get(0);
                        Task task = doc.toObject(Task.class);
                        if (task != null) {
                            tvTaskTitle.setText(task.getTitle());
                            startCountdown(task.getDeadline());
                        }
                    } else {
                        tvTaskTitle.setText("Aucune tâche en cours");
                        tvCountdown.setText("--:--");
                        if (countdownRunnable != null) handler.removeCallbacks(countdownRunnable);
                    }
                });
    }

    private void startCountdown(Date deadline) {
        if (countdownRunnable != null) handler.removeCallbacks(countdownRunnable);
        
        countdownRunnable = new Runnable() {
            @Override
            public void run() {
                long diff = deadline.getTime() - System.currentTimeMillis();
                if (diff > 0) {
                    long hours = TimeUnit.MILLISECONDS.toHours(diff);
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(diff) % 60;
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(diff) % 60;
                    
                    String time;
                    if (hours > 0) {
                        time = String.format(Locale.getDefault(), "Expire dans %dh %02dm", hours, minutes);
                    } else {
                        time = String.format(Locale.getDefault(), "Expire dans %02dm %02ds", minutes, seconds);
                    }
                    tvCountdown.setText(time);
                    handler.postDelayed(this, 1000);
                } else {
                    tvCountdown.setText("DÉPASSÉE");
                    tvCountdown.setTextColor(getResources().getColor(R.color.punish_red));
                }
            }
        };
        handler.post(countdownRunnable);
    }

    private void triggerCodeBlanc() {
        db.collection("users").document(userId).update("status", "CODE_BLANC")
                .addOnSuccessListener(aVoid -> Toast.makeText(getContext(), "CODE BLANC DÉCLENCHÉ", Toast.LENGTH_LONG).show());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (countdownRunnable != null) handler.removeCallbacks(countdownRunnable);
    }
}
