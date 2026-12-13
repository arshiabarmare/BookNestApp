package com.example.booknest;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "BookNest.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_BOOKS = "Books";
    private static final String COL_ID = "book_id";
    private static final String COL_TITLE = "title";
    private static final String COL_AUTHOR = "author";
    private static final String COL_GENRE = "genre";
    private static final String COL_TOTAL_PAGES = "total_pages";
    private static final String COL_PAGES_READ = "pages_read";
    private static final String COL_STATUS = "status";
    private static final String COL_FAVOURITE = "is_favourite";
    private static final String COL_DATE_ADDED = "date_added";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_BOOKS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT NOT NULL, " +
                COL_AUTHOR + " TEXT NOT NULL, " +
                COL_GENRE + " TEXT, " +
                COL_TOTAL_PAGES + " INTEGER, " +
                COL_PAGES_READ + " INTEGER, " +
                COL_STATUS + " TEXT, " +
                COL_FAVOURITE + " INTEGER DEFAULT 0, " +
                COL_DATE_ADDED + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        onCreate(db);
    }

    // 1. Add a new book
    public long addBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, book.getTitle());
        values.put(COL_AUTHOR, book.getAuthor());
        values.put(COL_GENRE, book.getGenre());
        values.put(COL_TOTAL_PAGES, book.getTotalPages());
        values.put(COL_PAGES_READ, book.getPagesRead());
        values.put(COL_STATUS, book.getStatus());
        values.put(COL_FAVOURITE, book.getIsFavourite());
        values.put(COL_DATE_ADDED, book.getDateAdded());
        return db.insert(TABLE_BOOKS, null, values);
    }

    // 2. Get all books (newest first)
    public List<Book> getAllBooks() {
        List<Book> bookList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOOKS + " ORDER BY " + COL_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                bookList.add(cursorToBook(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return bookList;
    }

    // 3. Update an entire book
    public int updateBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, book.getTitle());
        values.put(COL_AUTHOR, book.getAuthor());
        values.put(COL_GENRE, book.getGenre());
        values.put(COL_TOTAL_PAGES, book.getTotalPages());
        values.put(COL_PAGES_READ, book.getPagesRead());
        values.put(COL_STATUS, book.getStatus());
        values.put(COL_FAVOURITE, book.getIsFavourite());
        return db.update(TABLE_BOOKS, values, COL_ID + "=?", new String[]{String.valueOf(book.getBookId())});
    }

    // 4. Update reading progress & auto-update status
    public void updateReadingProgress(int bookId, int pagesRead, int totalPages) {
        SQLiteDatabase db = this.getWritableDatabase();
        String newStatus = "Currently Reading";
        if (pagesRead <= 0) {
            newStatus = "To Read";
        } else if (pagesRead >= totalPages) {
            pagesRead = totalPages;
            newStatus = "Completed";
        }
        ContentValues values = new ContentValues();
        values.put(COL_PAGES_READ, pagesRead);
        values.put(COL_STATUS, newStatus);
        db.update(TABLE_BOOKS, values, COL_ID + "=?", new String[]{String.valueOf(bookId)});
    }

    // 5. Toggle favourite status
    public void toggleFavourite(int bookId, int currentFav) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FAVOURITE, currentFav == 1 ? 0 : 1);
        db.update(TABLE_BOOKS, values, COL_ID + "=?", new String[]{String.valueOf(bookId)});
    }

    // 6. Delete a book
    public void deleteBook(int bookId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BOOKS, COL_ID + "=?", new String[]{String.valueOf(bookId)});
    }

    // 7. Count books by status (for Dashboard & Statistics)
    public int getCountByStatus(String status) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_BOOKS + " WHERE " + COL_STATUS + "=?", new String[]{status});
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    private Book cursorToBook(Cursor cursor) {
        return new Book(
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTHOR)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_GENRE)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_TOTAL_PAGES)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_PAGES_READ)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVOURITE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE_ADDED))
        );
    }
}
