package com.example.booknest;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    private TextView tvTotalBooks, tvCompletedBooks;
    private TextView tvReadingBooks, tvToReadBooks;
    private TextView tvGoalStatus, tvRecentBook;
    private TextView tvContinueReading;

    private TextView navHome, navMyBooks;
    private TextView navStatistics, navMore;

    private ProgressBar progressBarGoal;
    private Button btnAddBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        // Connect TextViews
        tvTotalBooks = findViewById(R.id.tvTotalBooks);
        tvCompletedBooks = findViewById(R.id.tvCompletedBooks);
        tvReadingBooks = findViewById(R.id.tvReadingBooks);
        tvToReadBooks = findViewById(R.id.tvToReadBooks);

        tvGoalStatus = findViewById(R.id.tvGoalStatus);
        tvRecentBook = findViewById(R.id.tvRecentBook);
        tvContinueReading = findViewById(R.id.tvContinueReading);

        // Connect ProgressBar
        progressBarGoal = findViewById(R.id.progressBarGoal);

        // Connect Add Book Button
        btnAddBook = findViewById(R.id.btnAddBook);

        btnAddBook.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    AddBookActivity.class);
            startActivity(intent);
        });

        // Connect Bottom Navigation
        navHome = findViewById(R.id.navHome);
        navMyBooks = findViewById(R.id.navMyBooks);
        navStatistics = findViewById(R.id.navStatistics);
        navMore = findViewById(R.id.navMore);

        navHome.setOnClickListener(v ->
                Toast.makeText(this, "You are on Home",
                        Toast.LENGTH_SHORT).show());

        navMyBooks.setOnClickListener(v ->
                Toast.makeText(this, "My Books coming next!",
                        Toast.LENGTH_SHORT).show());

        navStatistics.setOnClickListener(v ->
                Toast.makeText(this, "Statistics coming next!",
                        Toast.LENGTH_SHORT).show());

        navMore.setOnClickListener(v ->
                Toast.makeText(this, "More options coming next!",
                        Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardData();
    }

    private void loadDashboardData() {

        List<Book> allBooks = dbHelper.getAllBooks();

        int total = allBooks.size();

        int completed = dbHelper.getCountByStatus("Completed");
        int reading = dbHelper.getCountByStatus("Currently Reading");
        int toRead = dbHelper.getCountByStatus("To Read");

        // Display Book Counts
        tvTotalBooks.setText(String.valueOf(total));
        tvCompletedBooks.setText(String.valueOf(completed));
        tvReadingBooks.setText(String.valueOf(reading));
        tvToReadBooks.setText(String.valueOf(toRead));

        // Reading Goal
        SharedPreferences prefs =
                getSharedPreferences("BookNestPrefs", MODE_PRIVATE);

        int goal = prefs.getInt("reading_goal", 10);

        tvGoalStatus.setText(
                completed + " of " + goal + " books completed");

        int goalPercent = 0;

        if (goal > 0) {
            goalPercent = Math.min((completed * 100) / goal, 100);
        }

        progressBarGoal.setProgress(goalPercent);

        // Recently Added Book
        if (!allBooks.isEmpty()) {

            Book latest = allBooks.get(0);

            tvRecentBook.setText(
                    latest.getTitle() + " by " + latest.getAuthor()
                            + "\nStatus: " + latest.getStatus()
                            + " (" + latest.getCompletionPercentage() + "%)");

        } else {

            tvRecentBook.setText(
                    "No books added yet. Tap '+ Add a Book' to start!");
        }

        // Continue Reading Book
        Book currentBook = null;

        for (Book book : allBooks) {

            if (book.getStatus().equals("Currently Reading")) {
                currentBook = book;
                break;
            }
        }

        if (currentBook != null) {

            tvContinueReading.setText(
                    currentBook.getTitle()
                            + "\nBy " + currentBook.getAuthor()
                            + "\nProgress: "
                            + currentBook.getCompletionPercentage() + "%");

        } else {

            tvContinueReading.setText(
                    "No book currently being read.");
        }
    }
}