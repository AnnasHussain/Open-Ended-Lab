package com.example.openendedlab;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.openendedlab.database.DatabaseHelper;
import com.example.openendedlab.models.Question;
import com.google.android.material.textfield.TextInputEditText;

public class AddQuestionActivity extends AppCompatActivity {

    private TextView tvQuestionCount;
    private TextInputEditText etQuestionText, etOptionA, etOptionB, etOptionC, etOptionD, etQuestionMarks;
    private RadioGroup rgCorrectOption;
    private Button btnAddMore, btnFinish;
    private DatabaseHelper dbHelper;
    private int quizId;
    private int questionNumber = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_question);

        dbHelper = new DatabaseHelper(this);
        quizId = getIntent().getIntExtra("QUIZ_ID", -1);

        tvQuestionCount = findViewById(R.id.tvQuestionCount);
        etQuestionText = findViewById(R.id.etQuestionText);
        etOptionA = findViewById(R.id.etOptionA);
        etOptionB = findViewById(R.id.etOptionB);
        etOptionC = findViewById(R.id.etOptionC);
        etOptionD = findViewById(R.id.etOptionD);
        etQuestionMarks = findViewById(R.id.etQuestionMarks);
        rgCorrectOption = findViewById(R.id.rgCorrectOption);
        btnAddMore = findViewById(R.id.btnAddMore);
        btnFinish = findViewById(R.id.btnFinish);

        btnAddMore.setOnClickListener(v -> {
            if (saveQuestion()) {
                questionNumber++;
                tvQuestionCount.setText("Question " + questionNumber);
                clearFields();
            }
        });

        btnFinish.setOnClickListener(v -> {
            if (saveQuestion()) {
                Toast.makeText(this, "Quiz created successfully", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private boolean saveQuestion() {
        String text = etQuestionText.getText().toString().trim();
        String a = etOptionA.getText().toString().trim();
        String b = etOptionB.getText().toString().trim();
        String c = etOptionC.getText().toString().trim();
        String d = etOptionD.getText().toString().trim();
        String marksStr = etQuestionMarks.getText().toString().trim();

        if (TextUtils.isEmpty(text) || TextUtils.isEmpty(a) || TextUtils.isEmpty(b) || TextUtils.isEmpty(c) || TextUtils.isEmpty(d) || TextUtils.isEmpty(marksStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return false;
        }

        int selectedId = rgCorrectOption.getCheckedRadioButtonId();
        RadioButton rb = findViewById(selectedId);
        String correctOption = rb.getText().toString();

        Question question = new Question();
        question.setQuizId(quizId);
        question.setQuestionText(text);
        question.setOptionA(a);
        question.setOptionB(b);
        question.setOptionC(c);
        question.setOptionD(d);
        question.setCorrectAnswer(correctOption);
        question.setMarks(Integer.parseInt(marksStr));

        return dbHelper.addQuestion(question) > 0;
    }

    private void clearFields() {
        etQuestionText.setText("");
        etOptionA.setText("");
        etOptionB.setText("");
        etOptionC.setText("");
        etOptionD.setText("");
        rgCorrectOption.check(R.id.rbA);
    }
}
