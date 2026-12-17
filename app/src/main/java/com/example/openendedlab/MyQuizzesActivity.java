package com.example.openendedlab;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.openendedlab.adapters.QuizAdapter;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Quiz;
import com.example.openendedlab.utils.SessionManager;
import java.util.HashMap;
import java.util.List;

public class MyQuizzesActivity extends AppCompatActivity {

    private RecyclerView rvMyQuizzes;
    private QuizAdapter adapter;
    private DatabaseHelper dbHelper;
    private SessionManager session;
    private int teacherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_quizzes);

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

        rvMyQuizzes = findViewById(R.id.rvMyQuizzes);
        rvMyQuizzes.setLayoutManager(new LinearLayoutManager(this));

        loadQuizzes();
    }

    private void loadQuizzes() {
        List<Quiz> quizList = dbHelper.getTeacherQuizzes(teacherId);
        adapter = new QuizAdapter(quizList, quiz -> {
            // Option to edit or delete could be added here
        });
        rvMyQuizzes.setAdapter(adapter);
    }
}
