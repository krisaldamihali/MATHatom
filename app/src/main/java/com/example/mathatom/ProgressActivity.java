package com.example.mathatom;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class ProgressActivity extends AppCompatActivity {
    private TextView tvQuizScores, tvLessonProgress;
    private LinearProgressIndicator progressAvg;
    private LinearLayout chartContainer;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        tvQuizScores = findViewById(R.id.tv_quiz_scores);
        tvLessonProgress = findViewById(R.id.tv_lesson_progress);
        progressAvg = findViewById(R.id.progress_avg);
        chartContainer = findViewById(R.id.chart_container);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        loadProgress();
        animateEntrance();
    }

    private void animateEntrance() {
        View header = findViewById(R.id.progress_header);
        Animation slideDown = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);
        header.startAnimation(slideDown);
    }

    private void loadProgress() {
        int userId = sessionManager.getUserId();
        int totalScore = 0;
        int totalPossible = 0;
        int quizCount = 0;

        // Load Quiz Scores
        Cursor scoreCursor = dbHelper.getUserScores(userId);
        StringBuilder scoresText = new StringBuilder();
        if (scoreCursor != null && scoreCursor.moveToFirst()) {
            chartContainer.setVisibility(View.VISIBLE);
            do {
                int score = scoreCursor.getInt(2);
                int total = scoreCursor.getInt(3);
                String date = scoreCursor.getString(4);
                
                totalScore += score;
                totalPossible += total;
                quizCount++;

                scoresText.append("• ").append(score).append("/").append(total)
                        .append(" achieved on ").append(date).append("\n");
            } while (scoreCursor.moveToNext());
            scoreCursor.close();
        } else {
            scoresText.append("No quiz scores recorded yet. Time to start a challenge!");
        }
        tvQuizScores.setText(scoresText.toString());

        if (quizCount > 0) {
            int avgPercentage = (int) (((double) totalScore / totalPossible) * 100);
            progressAvg.setProgress(avgPercentage, true);
        }

        // Load Lesson Progress
        Cursor progressCursor = dbHelper.getUserProgress(userId);
        StringBuilder progressText = new StringBuilder();
        if (progressCursor != null && progressCursor.moveToFirst()) {
            do {
                String title = progressCursor.getString(2);
                String status = progressCursor.getString(3);
                String date = progressCursor.getString(4);
                progressText.append("✅ ").append(title).append("\n")
                        .append("   Status: ").append(status).append(" (").append(date).append(")\n\n");
            } while (progressCursor.moveToNext());
            progressCursor.close();
        } else {
            progressText.append("Your learning journey is just beginning. Open a lesson to see it here!");
        }
        tvLessonProgress.setText(progressText.toString());
    }
}