package com.example.openendedlab;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Quiz;
import com.example.openendedlab.utils.SessionManager;
import com.google.android.material.textfield.TextInputEditText;
import java.util.HashMap;

public class CreateQuizActivity extends AppCompatActivity {

    private TextInputEditText etQuizTitle, etSubject, etDescription, etDuration, etTotalMarks;
    private Button btnNext;
    private DatabaseHelper dbHelper;
    private SessionManager session;
    private int teacherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_quiz);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);

        HashMap<String, String> user = session.getUserDetails();
        teacherId = Integer.parseInt(user.get(SessionManager.KEY_ID));

        etQuizTitle = findViewById(R.id.etQuizTitle);
        etSubject = findViewById(R.id.etSubject);
        etDescription = findViewById(R.id.etDescription);
        etDuration = findViewById(R.id.etDuration);
        etTotalMarks = findViewById(R.id.etTotalMarks);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> createQuiz());
    }

    private void createQuiz() {
        String title = etQuizTitle.getText().toString().trim();
        String subject = etSubject.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String durationStr = etDuration.getText().toString().trim();
        String totalMarksStr = etTotalMarks.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(subject) || TextUtils.isEmpty(durationStr) || TextUtils.isEmpty(totalMarksStr)) {
            // Simple validation
            return;
        }

        int duration = Integer.parseInt(durationStr);
        int totalMarks = Integer.parseInt(totalMarksStr);

        Quiz quiz = new Quiz();
        quiz.setTeacherId(teacherId);
        quiz.setTitle(title);
        quiz.setSubject(subject);
        quiz.setDescription(description);
        quiz.setDuration(duration);
        quiz.setTotalMarks(totalMarks);

        long quizId = dbHelper.addQuiz(quiz);

        if (quizId > 0) {
            Intent intent = new Intent(CreateQuizActivity.this, AddQuestionActivity.class);
            intent.putExtra("QUIZ_ID", (int) quizId);
            intent.putExtra("TOTAL_MARKS", totalMarks);
            startActivity(intent);
            finish();
        }
    }
}
