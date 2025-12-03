package com.example.storegame;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private GameAdapter gameAdapter;
    private List<Game> gameList;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private Button btnAddGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        // Check if user is logged in
        if (!sessionManager.isLoggedIn()) {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        }

        initializeViews();
        loadGames();
    }

    private void initializeViews() {
        recyclerView = findViewById(R.id.recyclerView);
        btnAddGame = findViewById(R.id.btnAddGame);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        gameList = new ArrayList<>();
        gameAdapter = new GameAdapter(gameList, new GameAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                Game game = gameList.get(position);
                Intent intent = new Intent(MainActivity.this, AddEditGameActivity.class);
                intent.putExtra("GAME_ID", game.getId());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(int position) {
                Game game = gameList.get(position);
                databaseHelper.deleteGame(game.getId());
                loadGames(); // Refresh list after deletion
                gameAdapter.notifyItemRemoved(position);
            }
        });
        recyclerView.setAdapter(gameAdapter);

        btnAddGame.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddEditGameActivity.class));
        });
    }

    private void loadGames() {
        gameList.clear();
        gameList.addAll(databaseHelper.getAllGames());
        gameAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadGames();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_logout) {
            sessionManager.logout();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}