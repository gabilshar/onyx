package com.arnaud.onyx;

import android.graphics.Color;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class ChatAdapter extends FirestoreRecyclerAdapter<ChatMessage, ChatAdapter.ChatHolder> {

    private String currentUserId;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.FRANCE);

    public ChatAdapter(@NonNull FirestoreRecyclerOptions<ChatMessage> options, String currentUserId) {
        super(options);
        this.currentUserId = currentUserId;
    }

    @Override
    protected void onBindViewHolder(@NonNull ChatHolder holder, int position, @NonNull ChatMessage model) {
        if ("SYSTEM".equals(model.getType())) {
            holder.textSystem.setVisibility(View.VISIBLE);
            holder.layoutBubble.setVisibility(View.GONE);
            holder.textSystem.setText(model.getText());
            return;
        }

        holder.textSystem.setVisibility(View.GONE);
        holder.layoutBubble.setVisibility(View.VISIBLE);
        holder.textBody.setText(model.getText());
        holder.textTime.setText(timeFormat.format(model.getTimestamp() != null ? model.getTimestamp() : new java.util.Date()));

        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) holder.layoutBubble.getLayoutParams();

        if (model.getSenderId().equals(currentUserId)) {
            // MOI (Amélie ou Arnaud) -> Droite
            params.gravity = Gravity.END;
            holder.layoutBubble.setBackgroundResource(R.drawable.circle_button_gold);
            holder.textBody.setTextColor(Color.BLACK);
            
            // Accusés de réception (✓ / ✓✓ / ✓✓ Bleu)
            updateStatus(holder, model.getStatus());
        } else {
            // L'AUTRE -> Gauche
            params.gravity = Gravity.START;
            holder.layoutBubble.setBackgroundResource(R.drawable.circle_button_neutral);
            holder.layoutBubble.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#333333")));
            holder.textBody.setTextColor(Color.WHITE);
            holder.textStatus.setVisibility(View.GONE);
        }
        holder.layoutBubble.setLayoutParams(params);
    }

    private void updateStatus(ChatHolder holder, String status) {
        holder.textStatus.setVisibility(View.VISIBLE);
        switch (status != null ? status : "SENT") {
            case "SENT":
                holder.textStatus.setText("✓");
                holder.textStatus.setTextColor(Color.GRAY);
                break;
            case "DELIVERED":
                holder.textStatus.setText("✓✓");
                holder.textStatus.setTextColor(Color.GRAY);
                break;
            case "READ":
                holder.textStatus.setText("✓✓");
                holder.textStatus.setTextColor(Color.parseColor("#3498db")); // Bleu
                break;
        }
    }

    @NonNull
    @Override
    public ChatHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message, parent, false);
        return new ChatHolder(v);
    }

    class ChatHolder extends RecyclerView.ViewHolder {
        TextView textBody, textTime, textStatus, textSystem;
        LinearLayout layoutBubble;

        public ChatHolder(@NonNull View itemView) {
            super(itemView);
            textBody = itemView.findViewById(R.id.textMessageBody);
            textTime = itemView.findViewById(R.id.textMessageTime);
            textStatus = itemView.findViewById(R.id.textMessageStatus);
            textSystem = itemView.findViewById(R.id.textSystemMessage);
            layoutBubble = itemView.findViewById(R.id.layoutMessageBubble);
        }
    }
}
