package com.example.storegame;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "GameStore.db";
    private static final int DATABASE_VERSION = 1;

    // Table Users
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_EMAIL = "email";

    // Table Games
    private static final String TABLE_GAMES = "games";
    private static final String COLUMN_GAME_ID = "game_id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_GENRE = "genre";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_QUANTITY = "quantity";
    private static final String COLUMN_DESCRIPTION = "description";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create users table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USERNAME + " TEXT UNIQUE,"
                + COLUMN_PASSWORD + " TEXT,"
                + COLUMN_EMAIL + " TEXT" + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Create games table
        String CREATE_GAMES_TABLE = "CREATE TABLE " + TABLE_GAMES + "("
                + COLUMN_GAME_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TITLE + " TEXT,"
                + COLUMN_GENRE + " TEXT,"
                + COLUMN_PRICE + " REAL,"
                + COLUMN_QUANTITY + " INTEGER,"
                + COLUMN_DESCRIPTION + " TEXT" + ")";
        db.execSQL(CREATE_GAMES_TABLE);

        // Insert sample data
        insertSampleGames(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GAMES);
        onCreate(db);
    }

    // User methods
    public boolean addUser(String username, String password, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_EMAIL, email);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {username, password};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USERNAME + " = ?";
        String[] selectionArgs = {username};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    // Game methods
    public long addGame(Game game) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, game.getTitle());
        values.put(COLUMN_GENRE, game.getGenre());
        values.put(COLUMN_PRICE, game.getPrice());
        values.put(COLUMN_QUANTITY, game.getQuantity());
        values.put(COLUMN_DESCRIPTION, game.getDescription());

        return db.insert(TABLE_GAMES, null, values);
    }

    public List<Game> getAllGames() {
        List<Game> gameList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_GAMES, null, null, null, null, null, COLUMN_TITLE + " ASC");

        if (cursor.moveToFirst()) {
            do {
                Game game = new Game();
                game.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GAME_ID)));
                game.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
                game.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENRE)));
                game.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE)));
                game.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY)));
                game.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
                gameList.add(game);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return gameList;
    }

    public int updateGame(Game game) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, game.getTitle());
        values.put(COLUMN_GENRE, game.getGenre());
        values.put(COLUMN_PRICE, game.getPrice());
        values.put(COLUMN_QUANTITY, game.getQuantity());
        values.put(COLUMN_DESCRIPTION, game.getDescription());

        return db.update(TABLE_GAMES, values, COLUMN_GAME_ID + " = ?",
                new String[]{String.valueOf(game.getId())});
    }

    public void deleteGame(int gameId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_GAMES, COLUMN_GAME_ID + " = ?", new String[]{String.valueOf(gameId)});
    }

    public Game getGameById(int gameId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_GAMES, null, COLUMN_GAME_ID + " = ?",
                new String[]{String.valueOf(gameId)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Game game = new Game();
            game.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GAME_ID)));
            game.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
            game.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENRE)));
            game.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE)));
            game.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY)));
            game.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
            cursor.close();
            return game;
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    private void insertSampleGames(SQLiteDatabase db) {
        // Insert some sample games (added more for you!)
        String[][] sampleGames = {
                {"The Legend of Zelda: Breath of the Wild", "Adventure", "59.99", "10", "Open-world adventure game"},
                {"Minecraft", "Sandbox", "26.95", "25", "Creative sandbox building game"},
                {"Cyberpunk 2077", "RPG", "49.99", "5", "Futuristic role-playing game"},
                {"FIFA 23", "Sports", "69.99", "15", "Football simulation game"},
                {"Call of Duty: Modern Warfare", "FPS", "59.99", "8", "First-person shooter game"},
                {"Red Dead Redemption 2", "Action-Adventure", "59.99", "7", "Open world western game"},
                {"Genshin Impact", "Action RPG", "0.00", "100", "Free-to-play gacha game"},
                {"Among Us", "Party", "4.99", "50", "Social deduction game"},
                {"Stardew Valley", "Simulation", "14.99", "20", "Farm life simulation game"},
                {"Elden Ring", "Souls-like", "59.99", "6", "Fantasy action RPG"},
                {"Hollow Knight", "Metroidvania", "14.99", "12", "2D action-adventure game"},
                {"Portal 2", "Puzzle", "9.99", "30", "Physics-based puzzle game"},
                {"Baldur's Gate 3", "CRPG", "59.99", "4", "D&D-inspired RPG"},
                {"Fallout 4", "Post-apocalyptic", "19.99", "9", "Open-world RPG"},
                {"The Witcher 3: Wild Hunt", "Action RPG", "39.99", "5", "Narrative-driven RPG"}
        };

        for (String[] game : sampleGames) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_TITLE, game[0]);
            values.put(COLUMN_GENRE, game[1]);
            values.put(COLUMN_PRICE, Double.parseDouble(game[2]));
            values.put(COLUMN_QUANTITY, Integer.parseInt(game[3]));
            values.put(COLUMN_DESCRIPTION, game[4]);
            db.insert(TABLE_GAMES, null, values);
        }
    }

    // Tambahan method untuk menutup database (opsional tapi recommended)
    @Override
    public synchronized void close() {
        super.close();
    }
}