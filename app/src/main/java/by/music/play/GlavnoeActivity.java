package by.music.play;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import by.music.play.musicimage.ImageView2;

public class GlavnoeActivity extends AppCompatActivity {
    public ImageView btn_glavnoe1, btn_profil1, btn_favorit1;//добавить 4 кнопку новости
    public ImageView imageView2, imageView3, imageView4, imageView5, imageView6, imageView7;
    public ImageView imageView8, imageView9, imageView10, imageView11, imageView12;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_glavnoe);

        btn_glavnoe1 = findViewById(R.id.btn_glavnoe1);
        btn_profil1 = findViewById(R.id.btn_profil1);
        btn_favorit1 = findViewById(R.id.btn_profil1);

        imageView2 = findViewById(R.id.imageView2);
        imageView3 = findViewById(R.id.imageView3);
        imageView4 = findViewById(R.id.imageView4);
        imageView5 = findViewById(R.id.imageView5);
        imageView6 = findViewById(R.id.imageView6);
        imageView8 = findViewById(R.id.imageView7);
        imageView9 = findViewById(R.id.imageView9);
        imageView10 = findViewById(R.id.imageView10);
        imageView11 = findViewById(R.id.imageView11);
        imageView12 = findViewById(R.id.imageView12);

        btn_glavnoe1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GlavnoeActivity.this, GlavnoeActivity.class);
                startActivity(intent);
            }
        });

        btn_profil1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GlavnoeActivity.this, ProfilActivity.class);
                startActivity(intent);
            }
        });

        btn_favorit1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GlavnoeActivity.this, FavoritActivity.class);
                startActivity(intent);
            }
        });
        //музыка 12штук
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               // imageView2.setBackground(R.drawable.white_bg_main);
                Intent intent = new Intent(GlavnoeActivity.this, ImageView2.class);
                startActivity(intent);
            }
        });



    }
}