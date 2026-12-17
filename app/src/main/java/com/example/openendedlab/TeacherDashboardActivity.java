package com.example.openendedlab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.utils.SessionManager;
import com.google.android.material.card.MaterialCardView;
import java.util.HashMap;

public class TeacherDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvTotalQuizzes, tvTotalAttempts;
    private MaterialCardView cardCreateQuiz, cardMyQuizzes, cardViewResults, cardLogout;
    private SessionManager session;
    private DatabaseHelper dbHelper;
    private int teacherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        session = new SessionManager(this);
        dbHelper = new DatabaseHelper(this);

        HashMap<String, String> user = session.getUserDetails();
        String name = user.get(SessionManager.KEY_NAME);
        teacherId = Integer.parseInt(user.get(SessionManager.KEY_ID));

        tvWelcome = findViewById(R.id.tvWelcome);
        tvTotalQuizzes = findViewById(R.id.tvTotalQuizzes);
        tvTotalAttempts = findViewById(R.id.tvTotalAttempts);
        cardCreateQuiz = findViewById(R.id.cardCreateQuiz);
        cardMyQuizzes = findViewById(R.id.cardMyQuizzes);
        cardViewResults = findViewById(R.id.cardViewResults);
        cardLogout = findViewById(R.id.cardLogout);

        tvWelcome.setText("Welcome, " + name + "!");

        updateStats();

        cardCreateQuiz.setOnClickListener(v -> startActivity(new Intent(TeacherDashboardActivity.this, CreateQuizActivity.class)));

        cardMyQuizzes.setOnClickListener(v -> startActivity(new Intent(TeacherDashboardActivity.this, MyQuizzesActivity.class)));

        cardViewResults.setOnClickListener(v -> startActivity(new Intent(TeacherDashboardActivity.this, TeacherResultsActivity.class)));

        cardLogout.setOnClickListener(v -> {
            session.logoutUser();
            startActivity(new Intent(TeacherDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void updateStats() {
        int quizCount = dbHelper.getTeacherQuizzes(teacherId).size();
        int attemptCount = dbHelper.getTeacherQuizResults(teacherId).size();

        tvTotalQuizzes.setText("Total Quizzes: " + quizCount);
        tvTotalAttempts.setText("Total Student Attempts: " + attemptCount);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStats();
    }
}
