package com.example.openendedlab;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.openendedlab.adapters.HistoryAdapter;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Attempt;
import com.example.openendedlab.utils.SessionManager;
import java.util.HashMap;
import java.util.List;

public class QuizHistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;
    private HistoryAdapter adapter;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_history);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);
        rvHistory = findViewById(R.id.rvHistory);
        rvHistory.setLayoutManager(new LinearLayoutManager(this));

        loadHistory();
    }

    private void loadHistory() {
        HashMap<String, String> user = session.getUserDetails();
        int studentId = Integer.parseInt(user.get(SessionManager.KEY_ID));
        List<Attempt> history = dbHelper.getStudentAttempts(studentId);
        adapter = new HistoryAdapter(history);
        rvHistory.setAdapter(adapter);
    }
}
