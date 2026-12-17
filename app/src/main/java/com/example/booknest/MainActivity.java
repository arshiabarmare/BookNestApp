package com.example.booknest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView navExplore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        navExplore = findViewById(R.id.navExplore);

        navExplore.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ExploreActivity.class
            );
            startActivity(intent);
        });
    }
}