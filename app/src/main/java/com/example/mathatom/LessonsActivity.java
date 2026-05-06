package com.example.mathatom;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class LessonsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lessons);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        findViewById(R.id.btn_arithmetic).setOnClickListener(v -> openLesson("Basic Arithmetic"));
        findViewById(R.id.btn_shapes).setOnClickListener(v -> openLesson("Learning Shapes"));
        findViewById(R.id.btn_fractions).setOnClickListener(v -> openLesson("Mastering Fractions"));
        findViewById(R.id.btn_geometry).setOnClickListener(v -> openLesson("Introduction to Geometry"));
        findViewById(R.id.btn_algebra).setOnClickListener(v -> openLesson("Algebraic Expressions"));
        findViewById(R.id.btn_statistics).setOnClickListener(v -> openLesson("Basic Statistics"));

        loadThumbnails();
    }

    private void loadThumbnails() {
        setLessonThumb(R.id.iv_arithmetic, "basic1");
        setLessonThumb(R.id.iv_shapes, "basic2");
        setLessonThumb(R.id.iv_fractions, "intermediate1");
        setLessonThumb(R.id.iv_geometry, "intermediate2");
        setLessonThumb(R.id.iv_algebra, "advanced1");
        setLessonThumb(R.id.iv_statistics, "advanced2");
    }

    private void setLessonThumb(int viewId, String imageName) {
        ImageView iv = findViewById(viewId);
        int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        if (resId == 0) resId = R.drawable.glass_card;

        com.bumptech.glide.Glide.with(this)
                .load(resId)
                .centerCrop()
                .into(iv);
    }

    private void openLesson(String title) {
        Intent intent = new Intent(LessonsActivity.this, LessonDetailActivity.class);
        intent.putExtra("LESSON_TITLE", title);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}