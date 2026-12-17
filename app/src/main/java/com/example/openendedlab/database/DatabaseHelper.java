package com.example.openendedlab.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.openendedlab.models.Attempt;
import com.example.openendedlab.models.Question;
import com.example.openendedlab.models.Quiz;
import com.example.openendedlab.models.User;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "QuizMasterDB";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_QUIZZES = "quizzes";
    private static final String TABLE_QUESTIONS = "questions";
    private static final String TABLE_ATTEMPTS = "attempts";

    // Common columns
    private static final String KEY_ID = "id";

    // Users Table columns
    private static final String KEY_USER_NAME = "name";
    private static final String KEY_USER_EMAIL = "email";
    private static final String KEY_USER_PASSWORD = "password";
    private static final String KEY_USER_ROLE = "role";

    // Quizzes Table columns
    private static final String KEY_QUIZ_ID = "quiz_id";
    private static final String KEY_QUIZ_TEACHER_ID = "teacher_id";
    private static final String KEY_QUIZ_TITLE = "title";
    private static final String KEY_QUIZ_SUBJECT = "subject";
    private static final String KEY_QUIZ_DESCRIPTION = "description";
    private static final String KEY_QUIZ_DURATION = "duration";
    private static final String KEY_QUIZ_TOTAL_MARKS = "total_marks";
    private static final String KEY_QUIZ_CREATED_AT = "created_at";

    // Questions Table columns
    private static final String KEY_QUESTION_ID = "question_id";
    private static final String KEY_QUESTION_QUIZ_ID = "quiz_id";
    private static final String KEY_QUESTION_TEXT = "question_text";
    private static final String KEY_QUESTION_OPTION_A = "option_a";
    private static final String KEY_QUESTION_OPTION_B = "option_b";
    private static final String KEY_QUESTION_OPTION_C = "option_c";
    private static final String KEY_QUESTION_OPTION_D = "option_d";
    private static final String KEY_QUESTION_CORRECT_ANSWER = "correct_answer";
    private static final String KEY_QUESTION_MARKS = "marks";

    // Attempts Table columns
    private static final String KEY_ATTEMPT_ID = "attempt_id";
    private static final String KEY_ATTEMPT_STUDENT_ID = "student_id";
    private static final String KEY_ATTEMPT_QUIZ_ID = "quiz_id";
    private static final String KEY_ATTEMPT_OBTAINED_MARKS = "obtained_marks";
    private static final String KEY_ATTEMPT_TOTAL_MARKS = "total_marks";
    private static final String KEY_ATTEMPT_PERCENTAGE = "percentage";
    private static final String KEY_ATTEMPT_CORRECT = "correct_answers";
    private static final String KEY_ATTEMPT_INCORRECT = "incorrect_answers";
    private static final String KEY_ATTEMPT_UNANSWERED = "unanswered";
    private static final String KEY_ATTEMPT_DATE = "attempt_date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USER_NAME + " TEXT,"
                + KEY_USER_EMAIL + " TEXT UNIQUE,"
                + KEY_USER_PASSWORD + " TEXT,"
                + KEY_USER_ROLE + " TEXT" + ")";

        String CREATE_QUIZZES_TABLE = "CREATE TABLE " + TABLE_QUIZZES + "("
                + KEY_QUIZ_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_QUIZ_TEACHER_ID + " INTEGER,"
                + KEY_QUIZ_TITLE + " TEXT,"
                + KEY_QUIZ_SUBJECT + " TEXT,"
                + KEY_QUIZ_DESCRIPTION + " TEXT,"
                + KEY_QUIZ_DURATION + " INTEGER,"
                + KEY_QUIZ_TOTAL_MARKS + " INTEGER,"
                + KEY_QUIZ_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";

        String CREATE_QUESTIONS_TABLE = "CREATE TABLE " + TABLE_QUESTIONS + "("
                + KEY_QUESTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_QUESTION_QUIZ_ID + " INTEGER,"
                + KEY_QUESTION_TEXT + " TEXT,"
                + KEY_QUESTION_OPTION_A + " TEXT,"
                + KEY_QUESTION_OPTION_B + " TEXT,"
                + KEY_QUESTION_OPTION_C + " TEXT,"
                + KEY_QUESTION_OPTION_D + " TEXT,"
                + KEY_QUESTION_CORRECT_ANSWER + " TEXT,"
                + KEY_QUESTION_MARKS + " INTEGER" + ")";

        String CREATE_ATTEMPTS_TABLE = "CREATE TABLE " + TABLE_ATTEMPTS + "("
                + KEY_ATTEMPT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_ATTEMPT_STUDENT_ID + " INTEGER,"
                + KEY_ATTEMPT_QUIZ_ID + " INTEGER,"
                + KEY_ATTEMPT_OBTAINED_MARKS + " INTEGER,"
                + KEY_ATTEMPT_TOTAL_MARKS + " INTEGER,"
                + KEY_ATTEMPT_PERCENTAGE + " REAL,"
                + KEY_ATTEMPT_CORRECT + " INTEGER,"
                + KEY_ATTEMPT_INCORRECT + " INTEGER,"
                + KEY_ATTEMPT_UNANSWERED + " INTEGER,"
                + KEY_ATTEMPT_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_QUIZZES_TABLE);
        db.execSQL(CREATE_QUESTIONS_TABLE);
        db.execSQL(CREATE_ATTEMPTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUIZZES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ATTEMPTS);
        onCreate(db);
    }

    // --- User CRUD ---
    public long addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_USER_NAME, user.getName());
        values.put(KEY_USER_EMAIL, user.getEmail());
        values.put(KEY_USER_PASSWORD, user.getPassword());
        values.put(KEY_USER_ROLE, user.getRole());
        return db.insert(TABLE_USERS, null, values);
    }

    public User checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, KEY_USER_EMAIL + "=? AND " + KEY_USER_PASSWORD + "=?",
                new String[]{email, password}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            User user = new User(
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_EMAIL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_PASSWORD)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_ROLE))
            );
            cursor.close();
            return user;
        }
        return null;
    }

    public boolean isEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{KEY_ID}, KEY_USER_EMAIL + "=?",
                new String[]{email}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // --- Quiz CRUD ---
    public long addQuiz(Quiz quiz) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_QUIZ_TEACHER_ID, quiz.getTeacherId());
        values.put(KEY_QUIZ_TITLE, quiz.getTitle());
        values.put(KEY_QUIZ_SUBJECT, quiz.getSubject());
        values.put(KEY_QUIZ_DESCRIPTION, quiz.getDescription());
        values.put(KEY_QUIZ_DURATION, quiz.getDuration());
        values.put(KEY_QUIZ_TOTAL_MARKS, quiz.getTotalMarks());
        return db.insert(TABLE_QUIZZES, null, values);
    }

    public List<Quiz> getAllQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_QUIZZES + " ORDER BY " + KEY_QUIZ_CREATED_AT + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                Quiz quiz = new Quiz(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_SUBJECT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_DESCRIPTION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_DURATION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_TOTAL_MARKS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_CREATED_AT))
                );
                quizzes.add(quiz);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return quizzes;
    }

    public Quiz getQuizById(int quizId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_QUIZZES, null, KEY_QUIZ_ID + "=?",
                new String[]{String.valueOf(quizId)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Quiz quiz = new Quiz(
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_TEACHER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_TITLE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_SUBJECT)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_DESCRIPTION)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_DURATION)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_TOTAL_MARKS)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_CREATED_AT))
            );
            cursor.close();
            return quiz;
        }
        if (cursor != null) cursor.close();
        return null;
    }

    public List<Quiz> getTeacherQuizzes(int teacherId) {
        List<Quiz> quizzes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_QUIZZES, null, KEY_QUIZ_TEACHER_ID + "=?",
                new String[]{String.valueOf(teacherId)}, null, null, KEY_QUIZ_CREATED_AT + " DESC");
        if (cursor.moveToFirst()) {
            do {
                Quiz quiz = new Quiz(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_SUBJECT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_DESCRIPTION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_DURATION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUIZ_TOTAL_MARKS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUIZ_CREATED_AT))
                );
                quizzes.add(quiz);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return quizzes;
    }

    // --- Question CRUD ---
    public long addQuestion(Question question) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_QUESTION_QUIZ_ID, question.getQuizId());
        values.put(KEY_QUESTION_TEXT, question.getQuestionText());
        values.put(KEY_QUESTION_OPTION_A, question.getOptionA());
        values.put(KEY_QUESTION_OPTION_B, question.getOptionB());
        values.put(KEY_QUESTION_OPTION_C, question.getOptionC());
        values.put(KEY_QUESTION_OPTION_D, question.getOptionD());
        values.put(KEY_QUESTION_CORRECT_ANSWER, question.getCorrectAnswer());
        values.put(KEY_QUESTION_MARKS, question.getMarks());
        return db.insert(TABLE_QUESTIONS, null, values);
    }

    public List<Question> getQuizQuestions(int quizId) {
        List<Question> questions = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_QUESTIONS, null, KEY_QUESTION_QUIZ_ID + "=?",
                new String[]{String.valueOf(quizId)}, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Question question = new Question(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUESTION_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUESTION_QUIZ_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUESTION_TEXT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUESTION_OPTION_A)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUESTION_OPTION_B)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUESTION_OPTION_C)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUESTION_OPTION_D)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUESTION_CORRECT_ANSWER)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_QUESTION_MARKS))
                );
                questions.add(question);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return questions;
    }

    // --- Attempt CRUD ---
    public long addAttempt(Attempt attempt) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_ATTEMPT_STUDENT_ID, attempt.getStudentId());
        values.put(KEY_ATTEMPT_QUIZ_ID, attempt.getQuizId());
        values.put(KEY_ATTEMPT_OBTAINED_MARKS, attempt.getObtainedMarks());
        values.put(KEY_ATTEMPT_TOTAL_MARKS, attempt.getTotalMarks());
        values.put(KEY_ATTEMPT_PERCENTAGE, attempt.getPercentage());
        values.put(KEY_ATTEMPT_CORRECT, attempt.getCorrectAnswers());
        values.put(KEY_ATTEMPT_INCORRECT, attempt.getIncorrectAnswers());
        values.put(KEY_ATTEMPT_UNANSWERED, attempt.getUnanswered());
        return db.insert(TABLE_ATTEMPTS, null, values);
    }

    public List<Attempt> getStudentAttempts(int studentId) {
        List<Attempt> attempts = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT a.*, q.title FROM " + TABLE_ATTEMPTS + " a JOIN " + TABLE_QUIZZES + " q ON a.quiz_id = q.quiz_id WHERE a.student_id = ? ORDER BY a.attempt_date DESC";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(studentId)});
        if (cursor.moveToFirst()) {
            do {
                Attempt attempt = new Attempt(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_STUDENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_QUIZ_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_OBTAINED_MARKS)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_TOTAL_MARKS)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_PERCENTAGE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_CORRECT)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_INCORRECT)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_UNANSWERED)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_DATE))
                );
                attempt.setQuizTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
                attempts.add(attempt);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return attempts;
    }

    public List<Attempt> getTeacherQuizResults(int teacherId) {
        List<Attempt> attempts = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT a.*, u.name, q.title FROM " + TABLE_ATTEMPTS + " a " +
                "JOIN " + TABLE_USERS + " u ON a.student_id = u.id " +
                "JOIN " + TABLE_QUIZZES + " q ON a.quiz_id = q.quiz_id " +
                "WHERE q.teacher_id = ? ORDER BY a.attempt_date DESC";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(teacherId)});
        if (cursor.moveToFirst()) {
            do {
                Attempt attempt = new Attempt();
                attempt.setAttemptId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_ID)));
                attempt.setObtainedMarks(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_OBTAINED_MARKS)));
                attempt.setTotalMarks(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_TOTAL_MARKS)));
                attempt.setPercentage(cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_PERCENTAGE)));
                attempt.setAttemptDate(cursor.getString(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_DATE)));
                attempt.setQuizTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
                attempt.setStudentName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                attempts.add(attempt);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return attempts;
    }

    public List<Attempt> getLeaderboard() {
        List<Attempt> leaderboard = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // Simple leaderboard: highest percentage first
        String query = "SELECT a.*, u.name, q.title FROM " + TABLE_ATTEMPTS + " a " +
                "JOIN " + TABLE_USERS + " u ON a.student_id = u.id " +
                "JOIN " + TABLE_QUIZZES + " q ON a.quiz_id = q.quiz_id " +
                "ORDER BY a.percentage DESC LIMIT 10";
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                Attempt attempt = new Attempt();
                attempt.setPercentage(cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_PERCENTAGE)));
                attempt.setObtainedMarks(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_OBTAINED_MARKS)));
                attempt.setTotalMarks(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ATTEMPT_TOTAL_MARKS)));
                attempt.setQuizTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
                attempt.setStudentName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                leaderboard.add(attempt);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return leaderboard;
    }
}
