package com.example.openendedlab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Question;
import com.example.openendedlab.models.Quiz;
import java.util.List;

public class QuizInstructionsActivity extends AppCompatActivity {

    private TextView tvTitle, tvSubject, tvQCount, tvMarks, tvDuration;
    private Button btnStart;
    private DatabaseHelper dbHelper;
    private int quizId;
    private Quiz quiz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_instructions);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new DatabaseHelper(this);
        quizId = getIntent().getIntExtra("QUIZ_ID", -1);

        tvTitle = findViewById(R.id.tvInstrTitle);
        tvSubject = findViewById(R.id.tvInstrSubject);
        tvQCount = findViewById(R.id.tvInstrQCount);
        tvMarks = findViewById(R.id.tvInstrMarks);
        tvDuration = findViewById(R.id.tvInstrDuration);
        btnStart = findViewById(R.id.btnStartQuiz);

        loadQuizDetails();

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(QuizInstructionsActivity.this, AttemptQuizActivity.class);
            intent.putExtra("QUIZ_ID", quizId);
            startActivity(intent);
            finish();
        });
    }

    private void loadQuizDetails() {
        quiz = dbHelper.getQuizById(quizId);

        if (quiz != null) {
            tvTitle.setText(quiz.getTitle());
            tvSubject.setText("Subject: " + quiz.getSubject());
            tvMarks.setText(String.valueOf(quiz.getTotalMarks()));
            tvDuration.setText(quiz.getDuration() + " minutes");

            List<Question> questions = dbHelper.getQuizQuestions(quizId);
            tvQCount.setText(String.valueOf(questions.size()));
        }
    }
}
