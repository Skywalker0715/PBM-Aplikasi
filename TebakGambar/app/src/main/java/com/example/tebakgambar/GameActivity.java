package com.example.tebakgambar;

import android.content.Intent;
import android.media.MediaPlayer; // Import MediaPlayer
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {
    private int[] images = {
            R.drawable.gambar1, R.drawable.gambar2, R.drawable.gambar3,
            R.drawable.gambar4, R.drawable.gambar5, R.drawable.gambar6,
            R.drawable.gambar7, R.drawable.gambar8, R.drawable.gambar9,
            R.drawable.gambar10
    };

    private String[] answers = {
            "orang utan", "komodo", "harimau", "burung cendrawasih",
            "badak", "buaya", "gajah", "elang", "macan tutul", "trenggiling"
    };

    private int currentQuestion = 0, score = 0;
    private CountDownTimer timer;

    private TextView timerTextView, scoreTextView;
    private ImageView questionImageView;
    private EditText answerEditText;
    private Button nextButton;

    private MediaPlayer correctSound; // Tambahkan MediaPlayer untuk suara benar
    private MediaPlayer wrongSound;   // Tambahkan MediaPlayer untuk suara salah

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        timerTextView = findViewById(R.id.timerTextView);
        scoreTextView = findViewById(R.id.scoreTextView);
        questionImageView = findViewById(R.id.questionImageView);
        answerEditText = findViewById(R.id.answerEditText);
        nextButton = findViewById(R.id.nextButton);

        // Tambahkan inisialisasi tombol Submit
        Button submitButton = findViewById(R.id.submitButton);

        // Inisialisasi suara benar dan salah
        correctSound = MediaPlayer.create(this, R.raw.correct_sound);
        wrongSound = MediaPlayer.create(this, R.raw.wrong_sound);

        loadQuestion();
        startTimer();

        // Tambahkan logika klik tombol Submit
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userAnswer = answerEditText.getText().toString().trim();
                if (!userAnswer.isEmpty()) {
                    checkAnswer(userAnswer); // Panggil metode checkAnswer dengan parameter
                    answerEditText.setText(""); // Kosongkan EditText setelah jawaban dikirim
                    nextButton.setEnabled(true); // Aktifkan tombol Next setelah Submit
                } else {
                    Toast.makeText(GameActivity.this, "Jawaban tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentQuestion++;
                if (currentQuestion < images.length) {
                    loadQuestion();
                    resetTimer();
                    nextButton.setEnabled(false); // Matikan tombol Next sampai jawaban berikutnya dikirim
                } else {
                    endGame();
                }
            }
        });
    }

    private void loadQuestion() {
        questionImageView.setImageResource(images[currentQuestion]);
        answerEditText.setText("");
        nextButton.setEnabled(false);
    }

    private void startTimer() {
        timer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timerTextView.setText("Waktu: " + millisUntilFinished / 1000 + " detik");
            }

            @Override
            public void onFinish() {
                Toast.makeText(GameActivity.this, "Waktu Habis!", Toast.LENGTH_SHORT).show();
                currentQuestion++;
                if (currentQuestion < images.length) {
                    loadQuestion();
                    resetTimer();
                } else {
                    endGame();
                }
            }
        }.start();
    }

    private void resetTimer() {
        if (timer != null) {
            timer.cancel();
        }
        startTimer();
    }

    private void checkAnswer(String userAnswer) {
        if (userAnswer.equalsIgnoreCase(answers[currentQuestion])) {
            score += 10;
            scoreTextView.setText("Skor: " + score);
            Toast.makeText(this, "Jawaban Benar!", Toast.LENGTH_SHORT).show();
            correctSound.start(); // Putar suara benar
        } else {
            Toast.makeText(this, "Jawaban Salah!", Toast.LENGTH_SHORT).show();
            wrongSound.start(); // Putar suara salah
        }
    }

    private void endGame() {
        if (timer != null) {
            timer.cancel();
        }
        Intent intent = new Intent(GameActivity.this, EndActivity.class);
        intent.putExtra("finalScore", score);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Jangan lupa untuk melepaskan resource media player saat activity dihancurkan
        if (correctSound != null) {
            correctSound.release();
        }
        if (wrongSound != null) {
            wrongSound.release();
        }
    }
}
