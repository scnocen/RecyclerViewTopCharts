package com.example.recyclerviewtopcharts;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Game> gameList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        gameList = new ArrayList<>();

        gameList.add(new Game("Block Blast!", "Puzzle • Block • Casual • Offline", "4.5", "161 MB", R.drawable.block_blast));
        gameList.add(new Game("Vita Mahjong", "Board • Puzzle • Mahjong solitaire", "4.6", "142 MB", R.drawable.vita_mahjong));
        gameList.add(new Game("Jigsolitaire", "Puzzle", "4.3", "71 MB", R.drawable.jigsolitaire));
        gameList.add(new Game("Tile Explorer - Triple Match", "Puzzle • Match 3 • Casual • Offline", "4.5", "Event • Ends in 6 days", R.drawable.tile_explorer));
        gameList.add(new Game("Water Match™ - ASMR Water Sort", "Casual", "4.7", "174 MB", R.drawable.water_match));
        gameList.add(new Game("Roblox", "Adventure • Simulation • Sandbox", "4.4", "Event • Ends on 29/12/2025", R.drawable.roblox));

        gameList.add(new Game("Instagram", "Social • Photos • Videos", "4.6", "98 MB", R.drawable.instgram));
        gameList.add(new Game("OKX", "Finance • Crypto • Trading", "4.5", "120 MB", R.drawable.okx));
        gameList.add(new Game("LINE", "Communication • Chat", "4.3", "85 MB", R.drawable.lineapp));
        gameList.add(new Game("XO", "Entertainment • Social", "4.2", "60 MB", R.drawable.xo));
        gameList.add(new Game("Center", "Shopping • Services", "4.4", "75 MB", R.drawable.center));
        gameList.add(new Game("Holool", "Business • Digital Services", "4.7", "90 MB", R.drawable.holool_sa));

        GameAdapter adapter = new GameAdapter(gameList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}