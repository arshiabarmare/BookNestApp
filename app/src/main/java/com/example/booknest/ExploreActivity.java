package com.example.booknest;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class ExploreActivity extends AppCompatActivity {

    EditText etSearchBooks;

    LinearLayout bookCard1, bookCard2, bookCard3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        etSearchBooks = findViewById(R.id.etSearchBooks);

        bookCard1 = findViewById(R.id.bookCard1);
        bookCard2 = findViewById(R.id.bookCard2);
        bookCard3 = findViewById(R.id.bookCard3);

        etSearchBooks.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                String search = s.toString().toLowerCase().trim();

                String book1 = "the secret garden frances hodgson burnett";
                String book2 = "pride and prejudice jane austen";
                String book3 = "little women louisa may alcott";

                bookCard1.setVisibility(
                        book1.contains(search) ? LinearLayout.VISIBLE : LinearLayout.GONE);

                bookCard2.setVisibility(
                        book2.contains(search) ? LinearLayout.VISIBLE : LinearLayout.GONE);

                bookCard3.setVisibility(
                        book3.contains(search) ? LinearLayout.VISIBLE : LinearLayout.GONE);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }
}