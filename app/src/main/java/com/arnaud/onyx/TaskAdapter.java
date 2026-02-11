package com.arnaud.onyx;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class TaskAdapter extends FirestoreRecyclerAdapter<Task, TaskAdapter.TaskHolder> {

    private boolean isPuni;
    private OnTaskClickListener listener;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.FRANCE);

    public interface OnTaskClickListener {
        void onTaskClick(String docId, Task task);
    }

    public TaskAdapter(@NonNull FirestoreRecyclerOptions<Task> options, boolean isPuni, OnTaskClickListener listener) {
        super(options);
        this.isPuni = isPuni;
        this.listener = listener;
    }

    @Override
    protected void onBindViewHolder(@NonNull TaskHolder holder, int position, @NonNull Task model) {
        String docId = getSnapshots().getSnapshot(position).getId();
        holder.textTitle.setText(model.getTitle());
        holder.textDeadline.setText("Avant " + (model.getDeadline() != null ? timeFormat.format(model.getDeadline()) : "--:--"));
        
        // Points display with Penalty if Puni
        if (isPuni) {
            int reducedPoints = (int) Math.ceil(model.getPoints() / 2.0);
            holder.textPoints.setText("+" + reducedPoints + " (Malus -50%)");
            holder.textPoints.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.punish_red));
            holder.itemView.setAlpha(0.6f);
        } else {
            holder.textPoints.setText("+" + model.getPoints() + " PTS");
            holder.textPoints.setTextColor(Color.WHITE);
            holder.itemView.setAlpha(1.0f);
        }
        
        holder.textPenalty.setText("-" + model.getPenaltyPoints() + " PTS");

        // Status Indicators
        updateStatusIcon(holder, model.getStatus());

        // History (Ronds/Croix)
        renderHistory(holder, model);

        // Lockdown challenges in Puni mode
        if (isPuni && "DEFI".equals(model.getType())) {
            holder.itemView.setEnabled(false);
            holder.textTitle.setText("🔒 " + model.getTitle());
        } else {
            holder.itemView.setEnabled(true);
            holder.itemView.setOnClickListener(v -> listener.onTaskClick(docId, model));
        }
    }

    private void updateStatusIcon(TaskHolder holder, String status) {
        holder.textStatus.setVisibility(View.VISIBLE);
        switch (status) {
            case "TODO":
                holder.textStatus.setText("⚪ À FAIRE");
                holder.textStatus.setTextColor(Color.WHITE);
                break;
            case "WAITING":
                holder.textStatus.setText("🟠 EN ATTENTE");
                holder.textStatus.setTextColor(Color.parseColor("#FFA500"));
                break;
            case "DONE":
                holder.textStatus.setText("🟢 VALIDÉ");
                holder.textStatus.setTextColor(Color.GREEN);
                break;
            case "FAILED":
                holder.textStatus.setText("🔴 ÉCHEC");
                holder.textStatus.setTextColor(Color.RED);
                break;
            case "IMPOSSIBLE":
                holder.textStatus.setText("🟣 EXCUSÉE");
                holder.textStatus.setTextColor(Color.parseColor("#A020F0"));
                break;
        }
    }

    private void renderHistory(TaskHolder holder, Task model) {
        holder.layoutHistory.removeAllViews();
        if (model.getHistory() == null) return;

        for (Boolean success : model.getHistory()) {
            View dot = new View(holder.itemView.getContext());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(12, 12);
            params.setMargins(0, 0, 8, 0);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(R.drawable.circle_button_neutral);
            dot.setBackgroundTintList(ColorStateList.valueOf(success ? Color.GREEN : Color.RED));
            holder.layoutHistory.addView(dot);
        }
    }

    @NonNull
    @Override
    public TaskHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskHolder(v);
    }

    class TaskHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textDeadline, textPoints, textPenalty, textStatus;
        ImageView imgIcon;
        LinearLayout layoutHistory;

        public TaskHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.textTaskTitle);
            textDeadline = itemView.findViewById(R.id.textTaskDeadline);
            textPoints = itemView.findViewById(R.id.textTaskPoints);
            textPenalty = itemView.findViewById(R.id.textTaskPenalty);
            textStatus = itemView.findViewById(R.id.textTaskStatus);
            imgIcon = itemView.findViewById(R.id.imgTaskIcon);
            layoutHistory = itemView.findViewById(R.id.layoutTaskHistory);
        }
    }
}
