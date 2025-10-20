package by.music.play.musicimage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.BreakIterator;

import by.music.play.FavoritActivity;
import by.music.play.GlavnoeActivity;
import by.music.play.MainActivity;
import by.music.play.ProfilActivity;
import by.music.play.R;

public class ImageView2 extends AppCompatActivity {
    public ImageView btn_glavnoe2, btn_profil2, btn_favorit2;

    private ImageView listenmusic;
    private MediaPlayer mediaPlayer;



    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_image_view2);

        btn_glavnoe2 = findViewById(R.id.btn_glavnoe2);
        btn_profil2 = findViewById(R.id.btn_profil2);
        btn_favorit2 = findViewById(R.id.btn_favorit2);

        listenmusic = findViewById(R.id.listenmusic);
        mediaPlayer = MediaPlayer.create(this, R.raw.nezabudka);

        listenmusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                }
            }
        });

        @Override
        protected void onDestroy;() {
            super.onDestroy();
            if (mediaPlayer != null) {
                mediaPlayer.release();
                mediaPlayer = null;
            }

        }

        btn_glavnoe2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ImageView2.this, GlavnoeActivity.class);
                startActivity(intent);
            }
        });

        btn_profil2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ImageView2.this, ProfilActivity.class);
                startActivity(intent);
            }
        });

        btn_favorit2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ImageView2.this, FavoritActivity.class);
                startActivity(intent);
            }
        });



    }
}