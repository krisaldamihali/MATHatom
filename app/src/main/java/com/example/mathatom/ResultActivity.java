package com.example.mathatom;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {
    private TextView tvScoreCircle, tvFeedback;
    private CircularProgressIndicator resultProgress;
    private Button btnHome;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        tvScoreCircle = findViewById(R.id.tv_score_circle);
        tvFeedback = findViewById(R.id.tv_feedback);
        btnHome = findViewById(R.id.btn_home);
        resultProgress = findViewById(R.id.result_progress);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        int score = getIntent().getIntExtra("SCORE", 0);
        int total = getIntent().getIntExtra("TOTAL", 0);

        tvScoreCircle.setText(score + "/" + total);
        
        // Animate the circle
        int percentage = (int) (((double) score / total) * 100);
        resultProgress.setMax(100);
        resultProgress.setProgress(percentage, true);

        if (score >= total / 2) {
            tvFeedback.setText(R.string.congratulations);
        } else {
            tvFeedback.setText(R.string.try_again);
        }

        Animation bounce = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        tvScoreCircle.startAnimation(bounce);

        // Save score to database
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());
        dbHelper.addScore(sessionManager.getUserId(), score, total, date);

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }
}