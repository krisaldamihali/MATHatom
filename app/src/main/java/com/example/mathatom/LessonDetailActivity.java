package com.example.mathatom;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LessonDetailActivity extends AppCompatActivity {
    private TextView tvTitle, tvContent;
    private Button btnTts;
    private ImageButton btnBack;
    private ImageView ivLessonImage;
    private TextToSpeech tts;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private String lessonTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_detail);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);
        lessonTitle = getIntent().getStringExtra("LESSON_TITLE");

        tvTitle = findViewById(R.id.tv_lesson_detail_title);
        tvContent = findViewById(R.id.tv_lesson_content);
        btnTts = findViewById(R.id.btn_tts);
        btnBack = findViewById(R.id.btn_back);
        ivLessonImage = findViewById(R.id.iv_lesson_image);

        btnBack.setOnClickListener(v -> finish());

        tvTitle.setText(lessonTitle);
        String content = getLessonContent(lessonTitle);
        tvContent.setText(content);

        loadLessonImage(lessonTitle);

        // Save progress
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        dbHelper.updateLessonProgress(sessionManager.getUserId(), lessonTitle, "Completed", currentDate);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.US);
            }
        });

        btnTts.setOnClickListener(v -> {
            tts.speak(content, TextToSpeech.QUEUE_FLUSH, null, null);
        });
    }

    private String getLessonContent(String title) {
        switch (title) {
            case "Basic Arithmetic":
                return "Arithmetic is the foundation of mathematics.\n\n" +
                        "1. Addition (+): Combining two or more numbers.\nExample: 5 + 3 = 8\n\n" +
                        "2. Subtraction (-): Taking one number away from another.\nExample: 10 - 4 = 6\n\n" +
                        "3. Multiplication (×): Repeated addition.\nExample: 4 × 2 = 8 (4 + 4)\n\n" +
                        "4. Division (÷): Splitting a number into equal parts.\nExample: 12 ÷ 3 = 4";
            case "Learning Shapes":
                return "Shapes are everywhere around us!\n\n" +
                        "• Square: 4 equal sides and 4 right angles.\n" +
                        "• Circle: A perfectly round shape with no corners.\n" +
                        "• Triangle: A shape with 3 sides and 3 corners.\n" +
                        "• Rectangle: 4 sides, opposite sides are equal.\n\n" +
                        "Challenge: How many circles can you see in your room?";
            case "Mastering Fractions":
                return "Fractions represent parts of a whole.\n\n" +
                        "Numerator: The top number (how many parts we have).\n" +
                        "Denominator: The bottom number (total parts in the whole).\n\n" +
                        "Example: If you cut a pizza into 4 slices and eat 1, you ate 1/4 of the pizza!\n\n" +
                        "Key Rule: To add fractions with the same denominator, just add the numerators.";
            case "Introduction to Geometry":
                return "Geometry studies sizes, shapes, and dimensions.\n\n" +
                        "• Perimeter: The total distance around a shape.\n" +
                        "• Area: The space inside a shape.\n\n" +
                        "Square Area = side × side\n" +
                        "Rectangle Area = length × width\n\n" +
                        "Did you know? The word 'Geometry' comes from Greek words meaning 'Earth measurement'.";
            case "Algebraic Expressions":
                return "Algebra uses letters (variables) to represent unknown numbers.\n\n" +
                        "Example: x + 2 = 5\n" +
                        "To find 'x', we ask: What plus 2 equals 5?\n" +
                        "Answer: x = 3\n\n" +
                        "Variable: A letter like x, y, or z.\n" +
                        "Constant: A fixed number like 2, 5, or 100.";
            case "Basic Statistics":
                return "Statistics is about collecting and analyzing data.\n\n" +
                        "• Mean: The average of all numbers.\n" +
                        "• Median: The middle number in a list.\n" +
                        "• Mode: The number that appears most often.\n\n" +
                        "Example: For {1, 2, 2, 3, 7}\n" +
                        "Mean = (1+2+2+3+7)/5 = 3\n" +
                        "Median = 2\n" +
                        "Mode = 2";
            default:
                return "Content coming soon!";
        }
    }

    private void loadLessonImage(String title) {
        int resId;
        switch (title) {
            case "Basic Arithmetic":
                resId = getResources().getIdentifier("basic1", "drawable", getPackageName());
                break;
            case "Learning Shapes":
                resId = getResources().getIdentifier("basic2", "drawable", getPackageName());
                break;
            case "Mastering Fractions":
                resId = getResources().getIdentifier("intermediate1", "drawable", getPackageName());
                break;
            case "Introduction to Geometry":
                resId = getResources().getIdentifier("intermediate2", "drawable", getPackageName());
                break;
            case "Algebraic Expressions":
                resId = getResources().getIdentifier("advanced1", "drawable", getPackageName());
                break;
            case "Basic Statistics":
                resId = getResources().getIdentifier("advanced2", "drawable", getPackageName());
                break;
            default:
                resId = R.drawable.glass_card;
        }

        // If the resource was not found (resId == 0), use a fallback
        if (resId == 0) {
            resId = R.drawable.glass_card;
        }

        Glide.with(this)
                .load(resId)
                .transition(DrawableTransitionOptions.withCrossFade())
                .centerCrop()
                .into(ivLessonImage);
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}