package com.arnaud.onyx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

public class ChatFragment extends Fragment {

    private RecyclerView recyclerView;
    private ChatAdapter adapter;
    private EditText editMessage;
    private ImageButton btnSend;
    private View lockOverlay;
    private FirebaseFirestore db;
    private String userId, partnerId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);

        recyclerView = view.findViewById(R.id.recyclerChat);
        editMessage = view.findViewById(R.id.editChatMessage);
        btnSend = view.findViewById(R.id.btnSendChat);
        lockOverlay = view.findViewById(R.id.chatLockOverlay);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getEmail();
        partnerId = userId.equals("amelie@onyx.com") ? "arnaud@onyx.com" : "amelie@onyx.com";

        setupRecyclerView();
        listenToUserStatus();

        btnSend.setOnClickListener(v -> sendMessage());

        return view;
    }

    private void setupRecyclerView() {
        Query query = db.collection("chats").document(getChatId())
                .collection("messages")
                .orderBy("timestamp", Query.Direction.ASCENDING);

        FirestoreRecyclerOptions<ChatMessage> options = new FirestoreRecyclerOptions.Builder<ChatMessage>()
                .setQuery(query, ChatMessage.class).build();

        adapter = new ChatAdapter(options, userId);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setStackFromEnd(true);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

        // Mark as READ when opening
        markMessagesAsRead();
    }

    private void sendMessage() {
        String text = editMessage.getText().toString().trim();
        if (text.isEmpty()) return;

        ChatMessage message = new ChatMessage(userId, text, "TEXT");
        db.collection("chats").document(getChatId()).collection("messages").add(message);
        editMessage.setText("");
        
        // Auto-scroll
        recyclerView.smoothScrollToPosition(adapter.getItemCount());
    }

    private void listenToUserStatus() {
        db.collection("users").document(userId).addSnapshotListener((snapshot, e) -> {
            if (snapshot != null && snapshot.exists()) {
                String status = snapshot.getString("status");
                if ("CODE_BLANC".equals(status)) {
                    lockOverlay.setVisibility(View.VISIBLE);
                } else {
                    lockOverlay.setVisibility(View.GONE);
                }
            }
        });
    }

    private void markMessagesAsRead() {
        db.collection("chats").document(getChatId()).collection("messages")
                .whereNotEqualTo("senderId", userId)
                .whereNotEqualTo("status", "READ")
                .get().addOnSuccessListener(queryDocumentSnapshots -> {
                    for (com.google.firebase.firestore.DocumentSnapshot doc : queryDocumentSnapshots) {
                        doc.getReference().update("status", "READ");
                    }
                });
    }

    private String getChatId() {
        // Simple chat ID logic
        return "amelie_arnaud_chat";
    }

    @Override public void onStart() { super.onStart(); if(adapter!=null) adapter.startListening(); }
    @Override public void onStop() { super.onStop(); if(adapter!=null) adapter.stopListening(); }
}
