package com.example.storegame;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class GameAdapter extends RecyclerView.Adapter<GameAdapter.GameViewHolder> {
    private List<Game> gameList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
        void onDeleteClick(int position);
    }

    public GameAdapter(List<Game> gameList, OnItemClickListener listener) {
        this.gameList = gameList;
        this.listener = listener;
    }

    public static class GameViewHolder extends RecyclerView.ViewHolder {
        public ImageView ivGameIcon;
        public TextView tvTitle, tvGenre, tvPrice, tvQuantity;
        public Button btnEdit, btnDelete;

        public GameViewHolder(@NonNull View itemView, final OnItemClickListener listener) {
            super(itemView);
            ivGameIcon = itemView.findViewById(R.id.ivGameIcon);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvGenre = itemView.findViewById(R.id.tvGenre);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);

            // Klik pada item (seluruh card)
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onItemClick(position);
                    }
                }
            });

            // Klik tombol delete
            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onDeleteClick(position);
                    }
                }
            });

            // Opsional: tombol edit juga bisa dipakai (tapi saat ini klik card sudah edit)
            btnEdit.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onItemClick(position);
                    }
                }
            });
        }
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_game, parent, false);
        return new GameViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {
        Game game = gameList.get(position);
        holder.tvTitle.setText(game.getTitle());
        holder.tvGenre.setText(game.getGenre());
        holder.tvPrice.setText(String.format("$%.2f", game.getPrice()));
        holder.tvQuantity.setText("Stock: " + game.getQuantity());

        // --- Pemetaan drawable berdasarkan judul game ---
        String title = game.getTitle();
        int drawableRes;

        if (title.contains("Zelda")) {
            drawableRes = R.drawable.game_zelda;
        } else if (title.contains("Minecraft")) {
            drawableRes = R.drawable.game_minecraft;
        } else if (title.contains("Cyberpunk")) {
            drawableRes = R.drawable.game_cyberpunk;
        } else if (title.contains("FIFA")) {
            drawableRes = R.drawable.game_fifa;
        } else if (title.contains("Call of Duty")) {
            drawableRes = R.drawable.game_cod;
        } else if (title.contains("Red Dead")) {
            drawableRes = R.drawable.game_rdr2;
        } else if (title.contains("Genshin")) {
            drawableRes = R.drawable.game_genshin;
        } else if (title.contains("Among Us")) {
            drawableRes = R.drawable.game_amongus;
        } else if (title.contains("Stardew")) {
            drawableRes = R.drawable.game_stardew;
        } else if (title.contains("Elden Ring")) {
            drawableRes = R.drawable.game_eldenring;
        } else if (title.contains("Hollow Knight")) {
            drawableRes = R.drawable.game_hollowknight;
        } else if (title.contains("Portal")) {
            drawableRes = R.drawable.game_portal2;
        } else if (title.contains("Baldur")) {
            drawableRes = R.drawable.game_bg3;
        } else if (title.contains("Fallout")) {
            drawableRes = R.drawable.game_fallout4;
        } else if (title.contains("Witcher")) {
            drawableRes = R.drawable.game_witcher3;
        } else {
            drawableRes = R.drawable.ic_launcher_foreground; // fallback
        }

        holder.ivGameIcon.setImageResource(drawableRes);
    }

    @Override
    public int getItemCount() {
        return gameList.size();
    }
}