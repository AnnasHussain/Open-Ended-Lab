package com.example.openendedlab;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.openendedlab.adapters.ResultsAdapter;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Attempt;
import com.example.openendedlab.utils.SessionManager;
import java.util.HashMap;
import java.util.List;

public class TeacherResultsActivity extends AppCompatActivity {

    private RecyclerView rvResults;
    private ResultsAdapter adapter;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_results);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);
        rvResults = findViewById(R.id.rvTeacherResults);
        rvResults.setLayoutManager(new LinearLayoutManager(this));

        loadResults();
    }

    private void loadResults() {
        HashMap<String, String> user = session.getUserDetails();
        int teacherId = Integer.parseInt(user.get(SessionManager.KEY_ID));
        List<Attempt> results = dbHelper.getTeacherQuizResults(teacherId);
        adapter = new ResultsAdapter(results);
        rvResults.setAdapter(adapter);
    }
}
