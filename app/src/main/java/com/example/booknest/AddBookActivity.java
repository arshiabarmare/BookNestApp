package com.example.booknest;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddBookActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor, etTotalPages, etPagesRead;
    private Spinner spinnerGenre;
    private CheckBox cbFavourite;
    private Button btnSaveBook;

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        dbHelper = new DatabaseHelper(this);

        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etTotalPages = findViewById(R.id.etTotalPages);
        etPagesRead = findViewById(R.id.etPagesRead);

        spinnerGenre = findViewById(R.id.spinnerGenre);
        cbFavourite = findViewById(R.id.cbFavourite);
        btnSaveBook = findViewById(R.id.btnSaveBook);

        String[] genres = {
                "Fiction", "Non-Fiction", "Mystery",
                "Fantasy", "Sci-Fi", "Biography",
                "Self-Help", "History", "Technology"
        };

        ArrayAdapter<String> genreAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        genres
                );

        spinnerGenre.setAdapter(genreAdapter);

        btnSaveBook.setOnClickListener(v -> saveBook());
    }

    private void saveBook() {

        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String totalStr = etTotalPages.getText().toString().trim();
        String readStr = etPagesRead.getText().toString().trim();

        if (title.isEmpty() || author.isEmpty() || totalStr.isEmpty()) {
            Toast.makeText(this, "Please fill all required details", Toast.LENGTH_SHORT).show();
            return;
        }

        int totalPages;
        int pagesRead;

        try {
            totalPages = Integer.parseInt(totalStr);
            pagesRead = readStr.isEmpty() ? 0 : Integer.parseInt(readStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid page numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        if (totalPages <= 0) {
            Toast.makeText(this, "Total pages must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }

        if (pagesRead < 0 || pagesRead > totalPages) {
            Toast.makeText(this, "Enter valid pages read", Toast.LENGTH_SHORT).show();
            return;
        }

        String genre = spinnerGenre.getSelectedItem().toString();

        String status;

        if (pagesRead == 0) {
            status = "To Read";
        } else if (pagesRead == totalPages) {
            status = "Completed";
        } else {
            status = "Currently Reading";
        }

        int isFavourite = cbFavourite.isChecked() ? 1 : 0;

        String today = new SimpleDateFormat(
                "dd-MM-yyyy",
                Locale.getDefault()
        ).format(new Date());

        Book newBook = new Book(
                title,
                author,
                genre,
                totalPages,
                pagesRead,
                status,
                isFavourite,
                today
        );

        dbHelper.addBook(newBook);

        Toast.makeText(this, "Book Saved!", Toast.LENGTH_SHORT).show();

        finish();
    }
}