package com.example.openendedlab;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.openendedlab.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SessionManager session = new SessionManager(SplashActivity.this);
                if (session.isLoggedIn()) {
                    String role = session.getUserDetails().get(SessionManager.KEY_ROLE);
                    if ("Teacher".equals(role)) {
                        startActivity(new Intent(SplashActivity.this, TeacherDashboardActivity.class));
                    } else {
                        startActivity(new Intent(SplashActivity.this, StudentDashboardActivity.class));
                    }
                } else {
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                }
                finish();
            }
        }, 3000);
    }
}
