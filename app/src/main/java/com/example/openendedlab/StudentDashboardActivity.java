package com.example.openendedlab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.openendedlab.adapters.QuizAdapter;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Quiz;
import com.example.openendedlab.utils.SessionManager;
import com.google.android.material.card.MaterialCardView;
import java.util.HashMap;
import java.util.List;

public class StudentDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private MaterialCardView cardHistory, cardLeaderboard;
    private Button cardLogout;
    private RecyclerView rvAvailableQuizzes;
    private QuizAdapter adapter;
    private SessionManager session;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        session = new SessionManager(this);
        dbHelper = new DatabaseHelper(this);

        HashMap<String, String> user = session.getUserDetails();
        String name = user.get(SessionManager.KEY_NAME);

        tvWelcome = findViewById(R.id.tvWelcome);
        cardHistory = findViewById(R.id.cardHistory);
        cardLeaderboard = findViewById(R.id.cardLeaderboard);
        cardLogout = findViewById(R.id.cardLogout);
        rvAvailableQuizzes = findViewById(R.id.rvAvailableQuizzes);

        tvWelcome.setText("Welcome, " + name + "!");

        rvAvailableQuizzes.setLayoutManager(new LinearLayoutManager(this));
        loadAvailableQuizzes();

        cardHistory.setOnClickListener(v -> startActivity(new Intent(StudentDashboardActivity.this, QuizHistoryActivity.class)));

        cardLeaderboard.setOnClickListener(v -> startActivity(new Intent(StudentDashboardActivity.this, LeaderboardActivity.class)));

        cardLogout.setOnClickListener(v -> {
            session.logoutUser();
            startActivity(new Intent(StudentDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void loadAvailableQuizzes() {
        List<Quiz> quizList = dbHelper.getAllQuizzes();
        adapter = new QuizAdapter(quizList, quiz -> {
            Intent intent = new Intent(StudentDashboardActivity.this, QuizInstructionsActivity.class);
            intent.putExtra("QUIZ_ID", quiz.getQuizId());
            startActivity(intent);
        });
        rvAvailableQuizzes.setAdapter(adapter);
    }
}
