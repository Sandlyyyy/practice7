package com.example.practice7;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout myConstraintLayout;
    private TextView myTextView;
    private TextView textViewTimer;

    private Button redButton;
    private Button yellowButton;
    private Button greenButton;
    private Button autoButton;

    private CountDownTimer countDownTimer;
    private boolean isAutoRunning = false;
    private int currentLightIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myConstraintLayout = findViewById(R.id.root_layout);
        myTextView = findViewById(R.id.textView);
        textViewTimer = findViewById(R.id.textViewTimer);

        redButton = findViewById(R.id.button_red);
        yellowButton = findViewById(R.id.button_yellow);
        greenButton = findViewById(R.id.button_green);
        autoButton = findViewById(R.id.button_auto);

        yellowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myTextView.setText(R.string.yellow);
                myConstraintLayout.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.yellowColor));
            }
        });

        autoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isAutoRunning) {
                    stopAutoMode();
                } else {
                    startAutoMode();
                }
            }
        });
    }

    public void onRedButtonClick(View view) {
        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
    }

    public void onGreenButtonClick(View view) {
        myTextView.setText(R.string.green);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor));
    }

    private void startAutoMode() {
        isAutoRunning = true;
        setManualButtonsEnabled(false);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.grayColor)); // Серый фон

        currentLightIndex = 0;
        highlightCurrentButton();
        startTimer();
    }

    private void stopAutoMode() {
        isAutoRunning = false;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        setManualButtonsEnabled(true);
        resetButtonsColor();
        textViewTimer.setText(R.string.timer_default);

        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
        myTextView.setText(R.string.red);
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(10000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondsLeft = millisUntilFinished / 1000;
                textViewTimer.setText(getString(R.string.timer_format, secondsLeft));
            }

            @Override
            public void onFinish() {
                currentLightIndex = (currentLightIndex + 1) % 3;
                highlightCurrentButton();
                startTimer();
            }
        }.start();
    }

    private void highlightCurrentButton() {
        resetButtonsColor();
        int activeColor;

        if (currentLightIndex == 0) {
            activeColor = ContextCompat.getColor(this, R.color.redColor);
            redButton.setBackgroundTintList(ColorStateList.valueOf(activeColor));
            myTextView.setText(R.string.red);
        } else if (currentLightIndex == 1) {
            activeColor = ContextCompat.getColor(this, R.color.yellowColor);
            yellowButton.setBackgroundTintList(ColorStateList.valueOf(activeColor));
            myTextView.setText(R.string.yellow);
        } else {
            activeColor = ContextCompat.getColor(this, R.color.greenColor);
            greenButton.setBackgroundTintList(ColorStateList.valueOf(activeColor));
            myTextView.setText(R.string.green);
        }
    }

    // Сброс цвета всех кнопок к стандартному
    private void resetButtonsColor() {
        int defaultColor = ContextCompat.getColor(this, R.color.defaultButtonColor);
        ColorStateList defaultTint = ColorStateList.valueOf(defaultColor);
        redButton.setBackgroundTintList(defaultTint);
        yellowButton.setBackgroundTintList(defaultTint);
        greenButton.setBackgroundTintList(defaultTint);
    }

    // Блокировка / разблокировка ручных кнопок
    private void setManualButtonsEnabled(boolean enabled) {
        redButton.setEnabled(enabled);
        yellowButton.setEnabled(enabled);
        greenButton.setEnabled(enabled);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}