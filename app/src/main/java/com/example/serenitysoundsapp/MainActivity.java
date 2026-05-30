package com.example.serenitysoundsapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer songOnePlayer;
    private MediaPlayer songTwoPlayer;

    private Button btnSongOnePlayPause;
    private Button btnSongTwoPlayPause;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnSongOnePlayPause = findViewById(R.id.btnSongOnePlayPause);
        btnSongTwoPlayPause = findViewById(R.id.btnSongTwoPlayPause);

        songOnePlayer = MediaPlayer.create(this, R.raw.song_breathe);
        songTwoPlayer = MediaPlayer.create(this, R.raw.song_meditation);

        songOnePlayer.setOnCompletionListener(mp -> resetPlaybackUi());
        songTwoPlayer.setOnCompletionListener(mp -> resetPlaybackUi());

        btnSongOnePlayPause.setOnClickListener(v -> onSongOnePressed());
        btnSongTwoPlayPause.setOnClickListener(v -> onSongTwoPressed());

        resetPlaybackUi();
    }

    private void onSongOnePressed() {
        if (songOnePlayer.isPlaying()) {
            songOnePlayer.pause();
            btnSongOnePlayPause.setText(R.string.play);
            btnSongTwoPlayPause.setVisibility(View.VISIBLE);
            return;
        }

        if (songTwoPlayer.isPlaying()) {
            songTwoPlayer.pause();
            songTwoPlayer.seekTo(0);
        }

        songOnePlayer.start();
        btnSongOnePlayPause.setText(R.string.pause);
        btnSongTwoPlayPause.setText(R.string.play);
        btnSongTwoPlayPause.setVisibility(View.INVISIBLE);
    }

    private void onSongTwoPressed() {
        if (songTwoPlayer.isPlaying()) {
            songTwoPlayer.pause();
            btnSongTwoPlayPause.setText(R.string.play);
            btnSongOnePlayPause.setVisibility(View.VISIBLE);
            return;
        }

        if (songOnePlayer.isPlaying()) {
            songOnePlayer.pause();
            songOnePlayer.seekTo(0);
        }

        songTwoPlayer.start();
        btnSongTwoPlayPause.setText(R.string.pause);
        btnSongOnePlayPause.setText(R.string.play);
        btnSongOnePlayPause.setVisibility(View.INVISIBLE);
    }

    private void resetPlaybackUi() {
        btnSongOnePlayPause.setText(R.string.play);
        btnSongTwoPlayPause.setText(R.string.play);
        btnSongOnePlayPause.setVisibility(View.VISIBLE);
        btnSongTwoPlayPause.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (songOnePlayer != null && songOnePlayer.isPlaying()) {
            songOnePlayer.pause();
        }
        if (songTwoPlayer != null && songTwoPlayer.isPlaying()) {
            songTwoPlayer.pause();
        }

        resetPlaybackUi();
    }

    @Override
    protected void onStop() {
        super.onStop();

        if (songOnePlayer != null) {
            if (songOnePlayer.isPlaying()) {
                songOnePlayer.pause();
            }
            songOnePlayer.seekTo(0);
        }

        if (songTwoPlayer != null) {
            if (songTwoPlayer.isPlaying()) {
                songTwoPlayer.pause();
            }
            songTwoPlayer.seekTo(0);
        }

        resetPlaybackUi();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (songOnePlayer != null) {
            songOnePlayer.release();
            songOnePlayer = null;
        }

        if (songTwoPlayer != null) {
            songTwoPlayer.release();
            songTwoPlayer = null;
        }
    }
}