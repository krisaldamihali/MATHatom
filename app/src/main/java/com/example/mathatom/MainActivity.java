package com.example.mathatom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private MaterialCardView cardLessons, cardQuiz, cardProgress, cardVisual, cardAbout, cardLogout;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sessionManager = new SessionManager(this);
        if (!sessionManager.isLoggedIn()) {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return;
        }

        tvWelcome = findViewById(R.id.tv_welcome);
        tvWelcome.setText(getString(R.string.hi_explorer, sessionManager.getUserName()));

        cardLessons = findViewById(R.id.card_lessons);
        cardQuiz = findViewById(R.id.card_quiz);
        cardProgress = findViewById(R.id.card_progress);
        cardVisual = findViewById(R.id.card_visual);
        cardAbout = findViewById(R.id.card_about);
        cardLogout = findViewById(R.id.card_logout);

        applyAnimation(cardLessons, 0);
        applyAnimation(cardQuiz, 100);
        applyAnimation(cardProgress, 200);
        applyAnimation(cardVisual, 300);
        applyAnimation(cardAbout, 400);
        applyAnimation(cardLogout, 500);

        cardLessons.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, LessonsActivity.class)));
        cardQuiz.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, QuizActivity.class)));
        cardProgress.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ProgressActivity.class)));
        cardVisual.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, VisualLearningActivity.class)));
        cardAbout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AboutActivity.class)));

        cardLogout.setOnClickListener(v -> {
            sessionManager.logoutUser();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void applyAnimation(View view, int delay) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.item_animation_fall_down);
        animation.setStartOffset(delay);
        view.startAnimation(animation);
    }
}