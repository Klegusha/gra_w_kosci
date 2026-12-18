package com.example.gra_w_kosci;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button rzut;
    TextView wynik;
    ImageView kosc1, kosc2, kosc3, kosc4, kosc5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        kosc1 = findViewById(R.id.kosc1);
        kosc2 = findViewById(R.id.kosc2);
        kosc3 = findViewById(R.id.kosc3);
        kosc4 = findViewById(R.id.kosc4);
        kosc5 = findViewById(R.id.kosc5);
        wynik = findViewById(R.id.wynik);
        rzut = findViewById(R.id.rzutBtn);
        Random random = new Random();


        ImageView[] kosci ={
           kosc1, kosc2, kosc3, kosc4, kosc5
        };
        int source[] = {
            R.drawable.kosci_1,
                R.drawable.kosci_2,
                R.drawable.kosci_3,
                R.drawable.kosci_4,
                R.drawable.kosci_5,
                R.drawable.kosci_6
        };
        kosc1.setOnClickListener(v->{
            klikniecieKosci(kosc1);
        });
        kosc2.setOnClickListener(v->{
            klikniecieKosci(kosc2);
        });
        kosc3.setOnClickListener(v->{
            klikniecieKosci(kosc3);
        });
        kosc4.setOnClickListener(v->{
            klikniecieKosci(kosc4);
        });
        kosc5.setOnClickListener(v->{
            klikniecieKosci(kosc5);
        });

        rzut.setOnClickListener(v->{
            int wynikRzut = 0;
            for (int i = 0; i<5;i++){
                if(kosci[i].getAlpha() == 1.0f){
                    int rzut = random.nextInt(6)+1;
                    kosci[i].setImageResource(source[rzut - 1]);
                    wynikRzut += rzut;
                }
                else{
                    wynikRzut += 0;
                }
            }
            wynik.setText(String.valueOf(wynikRzut));
        });
    }

    public void klikniecieKosci(View view){
        if(view.getAlpha()== 1.0f){
            view.setAlpha(0.5f);
        }
        else{
            view.setAlpha(1.0f);
        }
    }
}