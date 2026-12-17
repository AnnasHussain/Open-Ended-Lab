package com.example.openendedlab;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Question;
import com.example.openendedlab.models.Quiz;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AttemptQuizActivity extends AppCompatActivity {

    private TextView tvQuestionNumber, tvTimer, tvQuestionText;
    private ProgressBar progressBar;
    private RadioGroup rgOptions;
    private RadioButton rbA, rbB, rbC, rbD;
    private Button btnPrevious, btnNext;

    private DatabaseHelper dbHelper;
    private List<Question> questionList;
    private Map<Integer, String> selectedAnswers = new HashMap<>();
    private int currentQuestionIndex = 0;
    private int quizId;
    private long timeLeftInMillis;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attempt_quiz);

        dbHelper = new DatabaseHelper(this);
        quizId = getIntent().getIntExtra("QUIZ_ID", -1);

        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        tvTimer = findViewById(R.id.tvTimer);
        tvQuestionText = findViewById(R.id.tvQuestionText);
        progressBar = findViewById(R.id.progressBar);
        rgOptions = findViewById(R.id.rgOptions);
        rbA = findViewById(R.id.rbOptionA);
        rbB = findViewById(R.id.rbOptionB);
        rbC = findViewById(R.id.rbOptionC);
        rbD = findViewById(R.id.rbOptionD);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);

        loadQuestions();
        setupNavigation();
        startTimer();
    }

    private void loadQuestions() {
        questionList = dbHelper.getQuizQuestions(quizId);
        if (questionList.isEmpty()) {
            Toast.makeText(this, "No questions found for this quiz", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        displayQuestion();
    }

    private void displayQuestion() {
        Question q = questionList.get(currentQuestionIndex);
        tvQuestionNumber.setText("Question " + (currentQuestionIndex + 1) + "/" + questionList.size());
        tvQuestionText.setText(q.getQuestionText());
        rbA.setText(q.getOptionA());
        rbB.setText(q.getOptionB());
        rbC.setText(q.getOptionC());
        rbD.setText(q.getOptionD());

        rgOptions.clearCheck();
        String savedAnswer = selectedAnswers.get(currentQuestionIndex);
        if (savedAnswer != null) {
            if (savedAnswer.equals("A")) rbA.setChecked(true);
            else if (savedAnswer.equals("B")) rbB.setChecked(true);
            else if (savedAnswer.equals("C")) rbC.setChecked(true);
            else if (savedAnswer.equals("D")) rbD.setChecked(true);
        }

        progressBar.setProgress((int) (((float) (currentQuestionIndex + 1) / questionList.size()) * 100));

        btnPrevious.setEnabled(currentQuestionIndex > 0);
        if (currentQuestionIndex == questionList.size() - 1) {
            btnNext.setText("Finish");
            btnNext.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.green_success)));
        } else {
            btnNext.setText("Next");
            btnNext.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.blue_primary)));
        }
    }

    private void setupNavigation() {
        rgOptions.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbOptionA) selectedAnswers.put(currentQuestionIndex, "A");
            else if (checkedId == R.id.rbOptionB) selectedAnswers.put(currentQuestionIndex, "B");
            else if (checkedId == R.id.rbOptionC) selectedAnswers.put(currentQuestionIndex, "C");
            else if (checkedId == R.id.rbOptionD) selectedAnswers.put(currentQuestionIndex, "D");
        });

        btnPrevious.setOnClickListener(v -> {
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--;
                displayQuestion();
            }
        });

        btnNext.setOnClickListener(v -> {
            if (currentQuestionIndex < questionList.size() - 1) {
                currentQuestionIndex++;
                displayQuestion();
            } else {
                showSubmitDialog();
            }
        });
    }

    private void startTimer() {
        // Get duration from quiz
        int durationMinutes = 10; // Default
        Quiz quiz = dbHelper.getQuizById(quizId);
        if (quiz != null) {
            durationMinutes = quiz.getDuration();
        }
        timeLeftInMillis = durationMinutes * 60000;

        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateCountDownText();
            }

            @Override
            public void onFinish() {
                timeLeftInMillis = 0;
                updateCountDownText();
                submitQuiz();
            }
        }.start();
    }

    private void updateCountDownText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        tvTimer.setText(timeFormatted);

        if (timeLeftInMillis < 60000) {
            tvTimer.setTextColor(getResources().getColor(R.color.red_error));
        }
    }

    private void showSubmitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Submit Quiz")
                .setMessage("Are you sure you want to submit your answers?")
                .setPositiveButton("Submit", (dialog, which) -> submitQuiz())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void submitQuiz() {
        if (countDownTimer != null) countDownTimer.cancel();

        int correct = 0;
        int incorrect = 0;
        int unanswered = 0;
        int obtainedMarks = 0;
        int totalMarks = 0;

        for (int i = 0; i < questionList.size(); i++) {
            Question q = questionList.get(i);
            totalMarks += q.getMarks();
            String selected = selectedAnswers.get(i);
            if (selected == null) {
                unanswered++;
            } else if (selected.equalsIgnoreCase(q.getCorrectAnswer())) {
                correct++;
                obtainedMarks += q.getMarks();
            } else {
                incorrect++;
            }
        }

        Intent intent = new Intent(AttemptQuizActivity.this, ResultActivity.class);
        intent.putExtra("QUIZ_ID", quizId);
        intent.putExtra("CORRECT", correct);
        intent.putExtra("INCORRECT", incorrect);
        intent.putExtra("UNANSWERED", unanswered);
        intent.putExtra("OBTAINED", obtainedMarks);
        intent.putExtra("TOTAL", totalMarks);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setTitle("Exit Quiz")
                .setMessage("Your progress will be lost. Are you sure you want to exit?")
                .setPositiveButton("Exit", (dialog, which) -> super.onBackPressed())
                .setNegativeButton("Resume", null)
                .show();
    }
}
