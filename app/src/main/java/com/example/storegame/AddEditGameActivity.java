package com.example.storegame;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddEditGameActivity extends AppCompatActivity {
    private EditText etTitle, etGenre, etPrice, etQuantity, etDescription;
    private Button btnSave;
    private DatabaseHelper databaseHelper;
    private int gameId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_game);

        databaseHelper = new DatabaseHelper(this);
        initializeViews();

        // Check if we're editing an existing game
        if (getIntent().hasExtra("GAME_ID")) {
            gameId = getIntent().getIntExtra("GAME_ID", -1);
            loadGameData();
        }

        btnSave.setOnClickListener(v -> saveGame());
    }

    private void initializeViews() {
        etTitle = findViewById(R.id.etTitle);
        etGenre = findViewById(R.id.etGenre);
        etPrice = findViewById(R.id.etPrice);
        etQuantity = findViewById(R.id.etQuantity);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);
    }

    private void loadGameData() {
        if (gameId != -1) {
            Game game = databaseHelper.getGameById(gameId);
            if (game != null) {
                etTitle.setText(game.getTitle());
                etGenre.setText(game.getGenre());
                etPrice.setText(String.valueOf(game.getPrice()));
                etQuantity.setText(String.valueOf(game.getQuantity()));
                etDescription.setText(game.getDescription());
            }
        }
    }

    private void saveGame() {
        String title = etTitle.getText().toString().trim();
        String genre = etGenre.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (title.isEmpty() || genre.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            int quantity = Integer.parseInt(quantityStr);

            Game game = new Game(title, genre, price, quantity, description);

            if (gameId == -1) {
                // Add new game
                long result = databaseHelper.addGame(game);
                if (result != -1) {
                    Toast.makeText(this, "Game added successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to add game", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Update existing game
                game.setId(gameId);
                int result = databaseHelper.updateGame(game);
                if (result > 0) {
                    Toast.makeText(this, "Game updated successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to update game", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid price or quantity format", Toast.LENGTH_SHORT).show();
        }
    }
}