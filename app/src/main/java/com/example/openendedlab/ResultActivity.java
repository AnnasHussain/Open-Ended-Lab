package com.example.openendedlab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Attempt;
import com.example.openendedlab.utils.SessionManager;
import java.util.HashMap;

public class ResultActivity extends AppCompatActivity {

    private TextView tvCongratulation, tvScorePercentage, tvScoreText, tvCorrect, tvIncorrect, tvUnanswered;
    private Button btnDone;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);

        tvCongratulation = findViewById(R.id.tvCongratulation);
        tvScorePercentage = findViewById(R.id.tvScorePercentage);
        tvScoreText = findViewById(R.id.tvScoreText);
        tvCorrect = findViewById(R.id.tvCorrect);
        tvIncorrect = findViewById(R.id.tvIncorrect);
        tvUnanswered = findViewById(R.id.tvUnanswered);
        btnDone = findViewById(R.id.btnDone);

        displayResult();

        btnDone.setOnClickListener(v -> finish());
    }

    private void displayResult() {
        int quizId = getIntent().getIntExtra("QUIZ_ID", -1);
        int correct = getIntent().getIntExtra("CORRECT", 0);
        int incorrect = getIntent().getIntExtra("INCORRECT", 0);
        int unanswered = getIntent().getIntExtra("UNANSWERED", 0);
        int obtained = getIntent().getIntExtra("OBTAINED", 0);
        int total = getIntent().getIntExtra("TOTAL", 0);

        double percentage = (total > 0) ? ((double) obtained / total) * 100 : 0;

        tvScorePercentage.setText(String.format("%.1f%%", percentage));
        tvScoreText.setText("Your Score: " + obtained + "/" + total);
        tvCorrect.setText(String.valueOf(correct));
        tvIncorrect.setText(String.valueOf(incorrect));
        tvUnanswered.setText(String.valueOf(unanswered));

        if (percentage >= 50) {
            tvCongratulation.setText("Congratulations!");
            tvCongratulation.setTextColor(getResources().getColor(R.color.green_success));
        } else {
            tvCongratulation.setText("Better Luck Next Time!");
            tvCongratulation.setTextColor(getResources().getColor(R.color.red_error));
        }

        // Save Attempt to Database
        HashMap<String, String> user = session.getUserDetails();
        int studentId = Integer.parseInt(user.get(SessionManager.KEY_ID));

        Attempt attempt = new Attempt();
        attempt.setStudentId(studentId);
        attempt.setQuizId(quizId);
        attempt.setObtainedMarks(obtained);
        attempt.setTotalMarks(total);
        attempt.setPercentage(percentage);
        attempt.setCorrectAnswers(correct);
        attempt.setIncorrectAnswers(incorrect);
        attempt.setUnanswered(unanswered);

        dbHelper.addAttempt(attempt);
    }
}
