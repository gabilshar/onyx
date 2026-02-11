package com.arnaud.onyx;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import java.util.HashSet;
import java.util.Set;

public class RewardAdapter extends FirestoreRecyclerAdapter<Reward, RewardAdapter.RewardHolder> {

    private boolean isInventory;
    private long currentUserPoints;
    private String userStatus;
    private Set<String> activeRewardIds = new HashSet<>();
    private OnRewardClickListener listener;

    public interface OnRewardClickListener {
        void onActionClick(String docId, Reward reward);
    }

    public RewardAdapter(@NonNull FirestoreRecyclerOptions<Reward> options, boolean isInventory, long currentPoints, String userStatus, OnRewardClickListener listener) {
        super(options);
        this.isInventory = isInventory;
        this.currentUserPoints = currentPoints;
        this.userStatus = userStatus;
        this.listener = listener;
    }

    public void setActiveRewardIds(Set<String> activeRewardIds) {
        this.activeRewardIds = activeRewardIds;
        notifyDataSetChanged();
    }

    @Override
    protected void onBindViewHolder(@NonNull RewardHolder holder, int position, @NonNull Reward model) {
        String docId = getSnapshots().getSnapshot(position).getId();
        holder.textTitle.setText(model.getTitle());
        holder.textDesc.setText(model.getDescription());
        holder.textCost.setText("💎 " + model.getCost() + " PTS");

        if (model.getImageUrl() != null && !model.getImageUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext()).load(model.getImageUrl()).into(holder.imgReward);
        }

        boolean isPuni = "PUNI".equals(userStatus);

        if (isInventory) {
            holder.textCost.setVisibility(View.GONE);
            holder.progressReward.setVisibility(View.GONE);
            
            // Logic for Inventory States
            String status = model.getStatus(); // We'll need to map purchase doc to Reward object or use a different model
            if (status == null) status = "WAITING_APPROVAL";

            switch (status) {
                case "WAITING_APPROVAL":
                    holder.btnAction.setText("EN ATTENTE");
                    holder.btnAction.setEnabled(false);
                    holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFA500"))); // Orange
                    break;
                case "VALID":
                    holder.btnAction.setText("CONSOMMER MAINTENANT");
                    holder.btnAction.setEnabled(!isPuni);
                    holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(holder.itemView.getContext(), R.color.safety_green)));
                    if (isPuni) {
                        holder.btnAction.setText("BLOQUÉ (PUNI)");
                        holder.btnAction.setAlpha(0.5f);
                    } else {
                        holder.btnAction.setAlpha(1.0f);
                    }
                    break;
                case "REFUSED":
                    holder.btnAction.setText("REFUSÉ");
                    holder.btnAction.setEnabled(false);
                    holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    break;
            }
        } else {
            // CATALOGUE MODE
            holder.textCost.setVisibility(View.VISIBLE);
            holder.btnAction.setAlpha(1.0f);

            if (isPuni) {
                holder.btnAction.setEnabled(false);
                holder.btnAction.setText("🔒 VERROUILLÉ");
                holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#B00020")));
                holder.progressReward.setVisibility(View.GONE);
            } else if (activeRewardIds.contains(model.getId())) {
                holder.btnAction.setEnabled(false);
                holder.btnAction.setText("DÉJÀ EN INVENTAIRE");
                holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
                holder.progressReward.setVisibility(View.GONE);
            } else if (currentUserPoints >= model.getCost()) {
                holder.btnAction.setEnabled(true);
                holder.btnAction.setText("ACHETER");
                holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(holder.itemView.getContext(), R.color.onyx_gold)));
                holder.progressReward.setVisibility(View.GONE);
            } else {
                holder.btnAction.setEnabled(false);
                holder.btnAction.setText("MANQUE " + (model.getCost() - currentUserPoints) + " PTS");
                holder.btnAction.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
                holder.progressReward.setVisibility(View.VISIBLE);
                holder.progressReward.setMax(model.getCost());
                holder.progressReward.setProgress((int) currentUserPoints);
            }
        }

        holder.btnAction.setOnClickListener(v -> {
            if (listener != null) listener.onActionClick(docId, model);
        });
    }

    @NonNull
    @Override
    public RewardHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reward, parent, false);
        return new RewardHolder(v);
    }

    class RewardHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textDesc, textCost;
        ImageView imgReward;
        Button btnAction;
        ProgressBar progressReward;

        public RewardHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.textRewardTitle);
            textDesc = itemView.findViewById(R.id.textRewardDesc);
            textCost = itemView.findViewById(R.id.textRewardCost);
            imgReward = itemView.findViewById(R.id.imgReward);
            btnAction = itemView.findViewById(R.id.btnRewardAction);
            progressReward = itemView.findViewById(R.id.progressReward);
        }
    }
}
