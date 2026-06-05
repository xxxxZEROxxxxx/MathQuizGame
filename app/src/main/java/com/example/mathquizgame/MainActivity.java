package com.example.mathquizgame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // UI elements
    TextView txtTitle, txtLevel, txtScore, txtQuestion, txtResult;
    EditText editAnswer;
    Button btnCheck, btnNext, btnSettings;

    // game variables
    int correctAnswer = 0;
    int score = 0;
    String language = "en";
    String level = "easy";
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // connect UI elements to the layout
        txtTitle = findViewById(R.id.txtTitle);
        txtLevel = findViewById(R.id.txtLevel);
        txtScore = findViewById(R.id.txtScore);
        txtQuestion = findViewById(R.id.txtQuestion);
        txtResult = findViewById(R.id.txtResult);
        editAnswer = findViewById(R.id.editAnswer);
        btnCheck = findViewById(R.id.btnCheck);
        btnNext = findViewById(R.id.btnNext);
        btnSettings = findViewById(R.id.btnSettings);

        // load saved settings
        loadSettings();

        // update text based on language
        updateLanguage();

        // generate the first question
        generateQuestion();

        // check answer button click
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });

        // next question button click
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateQuestion();
                editAnswer.setText("");
                txtResult.setText("");
            }
        });

        // open settings button click
        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // reload settings when coming back from SettingsActivity
        loadSettings();
        updateLanguage();
        generateQuestion();
        editAnswer.setText("");
        txtResult.setText("");
    }

    // load language and level from SharedPreferences
    private void loadSettings() {
        SharedPreferences prefs = getSharedPreferences("GameSettings", MODE_PRIVATE);
        language = prefs.getString("language", "en");
        level = prefs.getString("level", "easy");
    }

    // generate a math question based on the selected level
    private void generateQuestion() {
        int num1, num2;
        String question;

        if (level.equals("easy")) {
            // Easy: simple addition with small numbers (1-10)
            num1 = random.nextInt(10) + 1;
            num2 = random.nextInt(10) + 1;
            correctAnswer = num1 + num2;
            question = num1 + " + " + num2 + " = ?";

        } else if (level.equals("medium")) {
            // Medium: addition or subtraction with bigger numbers (10-50)
            num1 = random.nextInt(41) + 10;
            num2 = random.nextInt(41) + 10;
            boolean isAddition = random.nextBoolean();
            if (isAddition) {
                correctAnswer = num1 + num2;
                question = num1 + " + " + num2 + " = ?";
            } else {
                // make sure num1 is bigger so answer is not negative
                if (num1 < num2) {
                    int temp = num1;
                    num1 = num2;
                    num2 = temp;
                }
                correctAnswer = num1 - num2;
                question = num1 + " - " + num2 + " = ?";
            }

        } else {
            // Hard: multiplication (2-12)
            num1 = random.nextInt(11) + 2;
            num2 = random.nextInt(11) + 2;
            correctAnswer = num1 * num2;
            question = num1 + " × " + num2 + " = ?";
        }

        txtQuestion.setText(question);
    }

    // check if user answer is correct
    private void checkAnswer() {
        String userInput = editAnswer.getText().toString().trim();

        if (userInput.isEmpty()) {
            if (language.equals("ar")) {
                Toast.makeText(this, "أدخل الإجابة", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Enter your answer!", Toast.LENGTH_SHORT).show();
            }
            return;
        }

        int userAnswer = Integer.parseInt(userInput);

        if (userAnswer == correctAnswer) {
            score++;
            if (language.equals("ar")) {
                txtResult.setText("✅ إجابة صحيحة!");
            } else {
                txtResult.setText("✅ Correct!");
            }
            txtResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            if (language.equals("ar")) {
                txtResult.setText("❌ خطأ! الجواب: " + correctAnswer);
            } else {
                txtResult.setText("❌ Wrong! Answer: " + correctAnswer);
            }
            txtResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }

        // update score display
        if (language.equals("ar")) {
            txtScore.setText("النتيجة: " + score);
        } else {
            txtScore.setText("Score: " + score);
        }
    }

    // update all text labels based on selected language
    private void updateLanguage() {
        if (language.equals("ar")) {
            txtTitle.setText("لعبة الرياضيات");
            btnCheck.setText("تحقق");
            btnNext.setText("السؤال التالي");
            btnSettings.setText("الإعدادات");
            editAnswer.setHint("إجابتك");
            txtScore.setText("النتيجة: " + score);

            if (level.equals("easy")) {
                txtLevel.setText("المستوى: سهل");
            } else if (level.equals("medium")) {
                txtLevel.setText("المستوى: متوسط");
            } else {
                txtLevel.setText("المستوى: صعب");
            }
        } else {
            txtTitle.setText("Math Quiz Game");
            btnCheck.setText("Check Answer");
            btnNext.setText("Next Question");
            btnSettings.setText("Settings");
            editAnswer.setHint("Your answer");
            txtScore.setText("Score: " + score);

            if (level.equals("easy")) {
                txtLevel.setText("Level: Easy");
            } else if (level.equals("medium")) {
                txtLevel.setText("Level: Medium");
            } else {
                txtLevel.setText("Level: Hard");
            }
        }
    }
}