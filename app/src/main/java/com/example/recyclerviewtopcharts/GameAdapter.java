package com.example.recyclerviewtopcharts;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class GameAdapter extends RecyclerView.Adapter<GameAdapter.GameViewHolder> {

    ArrayList<Game> gameList;

    public GameAdapter(ArrayList<Game> gameList) {
        this.gameList = gameList;
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_game, parent, false);

        return new GameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {

        Game game = gameList.get(position);

        holder.txtRank.setText(String.valueOf(position + 1));
        holder.txtName.setText(game.name);
        holder.txtCategory.setText(game.category);
        holder.txtRating.setText(game.rating);
        holder.imgGame.setImageResource(game.image);
        holder.txtInfo.setText(game.size);
    }

    @Override
    public int getItemCount() {
        return gameList.size();
    }

    public static class GameViewHolder extends RecyclerView.ViewHolder {

        TextView txtRank, txtName, txtCategory, txtInfo, txtRating;
        ImageView imgGame;

        public GameViewHolder(@NonNull View itemView) {
            super(itemView);

            txtRank = itemView.findViewById(R.id.txtRank);
            txtName = itemView.findViewById(R.id.txtName);
            txtCategory = itemView.findViewById(R.id.txtCategory);
            txtInfo = itemView.findViewById(R.id.txtInfo);
            txtRating = itemView.findViewById(R.id.txtRating);
            imgGame = itemView.findViewById(R.id.imgGame);
        }
    }
}