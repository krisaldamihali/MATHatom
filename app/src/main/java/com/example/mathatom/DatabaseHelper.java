package com.example.mathatom;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "MATHatom.db";
    public static final int DATABASE_VERSION = 1;

    // Users table
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USER_NAME = "full_name";
    public static final String COL_USER_EMAIL = "email";
    public static final String COL_USER_PASS = "password";

    // Quiz scores table
    public static final String TABLE_SCORES = "quiz_scores";
    public static final String COL_SCORE_ID = "id";
    public static final String COL_SCORE_USER_ID = "user_id";
    public static final String COL_SCORE_VALUE = "score";
    public static final String COL_SCORE_TOTAL = "total_questions";
    public static final String COL_SCORE_DATE = "date";

    // Lesson progress table
    public static final String TABLE_PROGRESS = "lesson_progress";
    public static final String COL_PROG_ID = "id";
    public static final String COL_PROG_USER_ID = "user_id";
    public static final String COL_PROG_LESSON_TITLE = "lesson_title";
    public static final String COL_PROG_STATUS = "status";
    public static final String COL_PROG_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT, " +
                COL_USER_EMAIL + " TEXT UNIQUE, " +
                COL_USER_PASS + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_SCORES + " (" +
                COL_SCORE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_SCORE_USER_ID + " INTEGER, " +
                COL_SCORE_VALUE + " INTEGER, " +
                COL_SCORE_TOTAL + " INTEGER, " +
                COL_SCORE_DATE + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_PROGRESS + " (" +
                COL_PROG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PROG_USER_ID + " INTEGER, " +
                COL_PROG_LESSON_TITLE + " TEXT, " +
                COL_PROG_STATUS + " TEXT, " +
                COL_PROG_DATE + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCORES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROGRESS);
        onCreate(db);
    }

    // User operations
    public boolean registerUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_USER_NAME, name);
        cv.put(COL_USER_EMAIL, email);
        cv.put(COL_USER_PASS, password);
        long result = db.insert(TABLE_USERS, null, cv);
        return result != -1;
    }

    public Cursor loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COL_USER_EMAIL + "=? AND " + COL_USER_PASS + "=?", new String[]{email, password});
    }

    public boolean checkEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COL_USER_EMAIL + "=?", new String[]{email});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Score operations
    public void addScore(int userId, int score, int total, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_SCORE_USER_ID, userId);
        cv.put(COL_SCORE_VALUE, score);
        cv.put(COL_SCORE_TOTAL, total);
        cv.put(COL_SCORE_DATE, date);
        db.insert(TABLE_SCORES, null, cv);
    }

    public Cursor getUserScores(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_SCORES + " WHERE " + COL_SCORE_USER_ID + "=? ORDER BY id DESC", new String[]{String.valueOf(userId)});
    }

    // Progress operations
    public void updateLessonProgress(int userId, String lessonTitle, String status, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PROG_USER_ID, userId);
        cv.put(COL_PROG_LESSON_TITLE, lessonTitle);
        cv.put(COL_PROG_STATUS, status);
        cv.put(COL_PROG_DATE, date);
        
        // Check if progress already exists
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PROGRESS + " WHERE " + COL_PROG_USER_ID + "=? AND " + COL_PROG_LESSON_TITLE + "=?", new String[]{String.valueOf(userId), lessonTitle});
        if (cursor.getCount() > 0) {
            db.update(TABLE_PROGRESS, cv, COL_PROG_USER_ID + "=? AND " + COL_PROG_LESSON_TITLE + "=?", new String[]{String.valueOf(userId), lessonTitle});
        } else {
            db.insert(TABLE_PROGRESS, null, cv);
        }
        cursor.close();
    }

    public Cursor getUserProgress(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PROGRESS + " WHERE " + COL_PROG_USER_ID + "=?", new String[]{String.valueOf(userId)});
    }
}