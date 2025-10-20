package by.music.play;

import static android.app.ProgressDialog.show;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    public ImageView btn_glavnoe, btn_profil, btn_favorit;
    public Button news1, news2, news3, news4;
    public TextView text_nick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn_glavnoe = findViewById(R.id.btn_glavnoe);
        btn_profil = findViewById(R.id.btn_profil);
        btn_favorit = findViewById(R.id.btn_favorit);

        news1 = findViewById(R.id.news1);
        news2 = findViewById(R.id.news2);
        news3 = findViewById(R.id.news3);
        news4 = findViewById(R.id.news4);

        text_nick = findViewById(R.id.text_nick);

        news1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                news1.setBackgroundResource(R.drawable.white_bg_main);
                Toast.makeText(MainActivity.this, "Новости отсуствуют!", Toast.LENGTH_SHORT).show();
            }
        });

        news2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                news2.setBackgroundResource(R.drawable.white_bg_main);
                Toast.makeText(MainActivity.this, "Новости отсуствуют!", Toast.LENGTH_SHORT).show();
            }
        });

        news3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                news3.setBackgroundResource(R.drawable.white_bg_main);
                Toast.makeText(MainActivity.this, "Новости отсуствуют!", Toast.LENGTH_SHORT).show();
            }
        });

        news4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                news4.setBackgroundResource(R.drawable.white_bg_main);
                Toast.makeText(MainActivity.this, "Новости отсуствуют!", Toast.LENGTH_SHORT).show();
            }
        });

        btn_glavnoe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GlavnoeActivity.class);
                startActivity(intent);
            }
        });

        btn_profil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ProfilActivity.class);
                startActivity(intent);
            }
        });

        btn_favorit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FavoritActivity.class);
                startActivity(intent);
            }
        });
    }
}