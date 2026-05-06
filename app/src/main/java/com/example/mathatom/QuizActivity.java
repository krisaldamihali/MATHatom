package com.example.mathatom;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    private TextView tvQuestion, tvQuestionCount;
    private RadioGroup radioGroup;
    private RadioButton rb1, rb2, rb3, rb4;
    private Button btnNext;
    private LinearProgressIndicator progressIndicator;
    private MaterialCardView cardQuestion;

    private List<Question> questionList;
    private int questionCounter;
    private int questionTotal;
    private Question currentQuestion;
    private int score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tv_question);
        tvQuestionCount = findViewById(R.id.tv_question_count);
        radioGroup = findViewById(R.id.radio_group);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        rb4 = findViewById(R.id.rb4);
        btnNext = findViewById(R.id.btn_next_question);
        progressIndicator = findViewById(R.id.progress_indicator);
        cardQuestion = findViewById(R.id.card_question);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        loadQuestions();
        questionTotal = questionList.size();
        Collections.shuffle(questionList);

        progressIndicator.setMax(questionTotal);
        showNextQuestion();

        btnNext.setOnClickListener(v -> {
            if (rb1.isChecked() || rb2.isChecked() || rb3.isChecked() || rb4.isChecked()) {
                checkAnswer();
            } else {
                Toast.makeText(QuizActivity.this, "Please select an answer", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadQuestions() {
        questionList = new ArrayList<>();
        questionList.add(new Question("What is 5 + 7?", "10", "11", "12", "13", 3));
        questionList.add(new Question("What is 15 - 8?", "5", "6", "7", "8", 3));
        questionList.add(new Question("What is 4 * 6?", "20", "24", "26", "28", 2));
        questionList.add(new Question("What is 81 / 9?", "7", "8", "9", "10", 3));
        questionList.add(new Question("What is the square root of 16?", "2", "4", "8", "16", 2));
        questionList.add(new Question("What is 1/2 + 1/4?", "1/4", "1/2", "3/4", "1", 3));
        questionList.add(new Question("A triangle has how many sides?", "2", "3", "4", "5", 2));
        questionList.add(new Question("What is 10 * 10?", "10", "100", "1000", "0", 2));
        questionList.add(new Question("What is 100 - 45?", "45", "50", "55", "65", 3));
        questionList.add(new Question("What is 3 + 3 * 3?", "18", "12", "9", "15", 2));
    }

    private void showNextQuestion() {
        radioGroup.clearCheck();

        if (questionCounter < questionTotal) {
            currentQuestion = questionList.get(questionCounter);

            tvQuestion.setText(currentQuestion.getQuestion());
            rb1.setText(currentQuestion.getOption1());
            rb2.setText(currentQuestion.getOption2());
            rb3.setText(currentQuestion.getOption3());
            rb4.setText(currentQuestion.getOption4());

            questionCounter++;
            tvQuestionCount.setText("Question: " + questionCounter + "/" + questionTotal);
            progressIndicator.setProgress(questionCounter, true);
            btnNext.setText(questionCounter == questionTotal ? "Finish Quiz" : "Next Question");

            animateQuestion();
        } else {
            finishQuiz();
        }
    }

    private void animateQuestion() {
        Animation slideIn = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);
        cardQuestion.startAnimation(slideIn);
        radioGroup.startAnimation(slideIn);
    }

    private void checkAnswer() {
        int answerNr = 0;
        if (rb1.isChecked()) answerNr = 1;
        else if (rb2.isChecked()) answerNr = 2;
        else if (rb3.isChecked()) answerNr = 3;
        else if (rb4.isChecked()) answerNr = 4;

        if (answerNr == currentQuestion.getAnswerNr()) {
            score++;
        }

        showNextQuestion();
    }

    private void finishQuiz() {
        Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL", questionTotal);
        startActivity(intent);
        finish();
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
    }
}