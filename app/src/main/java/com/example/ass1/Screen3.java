package com.example.ass1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.button.MaterialButton;

public class Screen3 extends AppCompatActivity {
    private MaterialButton play1;
    private MaterialButton play2;
    private MaterialButton play3;
    private MaterialButton book_seat1;
    private MaterialButton book_seat2;
    private MaterialButton book_seat3;
    private Button today;
    private Button soon;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_screen3);
        init();
        play_button();
        book_seats();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void init(){
        play1=findViewById(R.id.trailer_button);
        play2=findViewById(R.id.trailer_button2);
        play3=findViewById(R.id.trailer_button3);
        book_seat1=findViewById(R.id.book_seats_button);
        book_seat2=findViewById(R.id.book_seats_button2);
        book_seat3=findViewById(R.id.book_seats_button3);
        today=findViewById(R.id.today_button);
        soon=findViewById(R.id.soon_button);

    }
    //implicit intent : going to an activity my app doesnt no about
    private void openTrailer(String url){
        Intent intent=new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
    private void play_button(){
        play1.setOnClickListener(v->openTrailer("https://share.google/lpYKV1RX70cGHFxaR"));
        play2.setOnClickListener(v->{openTrailer("https://share.google/M2cUnAtWbEMR2HiYP");});
        play3.setOnClickListener(v->openTrailer("https://share.google/GCtM9Q7aCxecRXcSs"));

    }
    private void book_seats(){
        book_seat1.setOnClickListener(v->{
            Intent intent=new Intent(Screen3.this,Screen4.class);
            intent.putExtra("MOVIE_NAME","Jumanji 3");
            startActivity(intent);
        });
        book_seat2.setOnClickListener(v->{
            Intent intent=new Intent(Screen3.this,Screen4.class);
            intent.putExtra("MOVIE_NAME","Inside Out");
            startActivity(intent);
        });
        book_seat3.setOnClickListener(v->{
            Intent intent=new Intent(Screen3.this,Screen4.class);
            intent.putExtra("MOVIE_NAME","Ice Age");
            startActivity(intent);
        });
    }
  
}
