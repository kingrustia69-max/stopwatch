package com.example.stopwatch;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView timerText;
    Button startBtn, stopBtn, resetBtn;

    Handler handler = new Handler();

    long startTime = 0L;
    long timeInMilliseconds = 0L;
    long updatedTime = 0L;

    int seconds = 0;
    int minutes = 0;
    int milliseconds = 0;

    boolean running = false;

    Runnable updateTimer = new Runnable() {
        @Override
        public void run() {

            timeInMilliseconds = SystemClock.uptimeMillis() - startTime;
            updatedTime = timeInMilliseconds;

            seconds = (int) (updatedTime / 1000);
            minutes = seconds / 60;
            seconds = seconds % 60;

            milliseconds = (int) (updatedTime % 1000);

            String time = String.format(
                    "%02d:%02d:%02d.%03d",
                    minutes,
                    seconds,
                    (milliseconds / 10),
                    milliseconds % 1000
            );

            timerText.setText(time);

            handler.postDelayed(this, 10);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timerText = findViewById(R.id.timerText);
        startBtn = findViewById(R.id.startBtn);
        stopBtn = findViewById(R.id.stopBtn);
        resetBtn = findViewById(R.id.resetBtn);

        // START
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!running) {
                    startTime = SystemClock.uptimeMillis();
                    handler.post(updateTimer);
                    running = true;
                }
            }
        });

        // STOP
        stopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handler.removeCallbacks(updateTimer);
                running = false;
            }
        });

        // RESET
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handler.removeCallbacks(updateTimer);
                running = false;

                startTime = 0L;
                timeInMilliseconds = 0L;
                updatedTime = 0L;

                timerText.setText("00:00:00.000");
            }
        });
    }
}