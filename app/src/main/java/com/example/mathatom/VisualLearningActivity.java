package com.example.mathatom;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;

public class VisualLearningActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visual_learning);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        loadThumbnails();

        findViewById(R.id.card_video_fractions).setOnClickListener(v -> 
            openVideo("https://www.youtube.com/watch?v=5hG8e9jGeaA"));
        
        findViewById(R.id.card_video_geometry).setOnClickListener(v -> 
            openVideo("https://www.youtube.com/watch?v=Wmwe1fmR1SM"));
            
        findViewById(R.id.card_video_functions).setOnClickListener(v -> 
            openVideo("https://www.youtube.com/watch?v=52tpYl2tTqk"));
            
        findViewById(R.id.card_video_visualization).setOnClickListener(v -> 
            openVideo("https://www.youtube.com/watch?v=VIbjHIGMjQM"));
    }

    private void loadThumbnails() {
        loadThumb(R.id.iv_thumb_1, "video1");
        loadThumb(R.id.iv_thumb_2, "video2");
        loadThumb(R.id.iv_thumb_3, "video3");
        loadThumb(R.id.iv_thumb_4, "video4");
    }

    private void loadThumb(int viewId, String imageName) {
        ImageView iv = findViewById(viewId);
        int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        
        // Fallback to a default background if image doesn't exist
        if (resId == 0) resId = R.drawable.glass_card;

        Glide.with(this)
                .load(resId)
                .transition(DrawableTransitionOptions.withCrossFade())
                .centerCrop()
                .into(iv);
    }

    private void openVideo(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}