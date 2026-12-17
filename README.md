<div align="center">

# BookNest | Digital Book Reading Application

*A cozy digital space for discovering and reading books.*

</div>

---

## 1. Project Overview

**BookNest** is an Android-based digital book-reading application designed for offline-friendly, distraction-free reading.

* Includes a built-in collection of approximately **15–20 books** packaged directly with the application.
* Allows users to register, sign in, explore books by search or genre, and read page by page.
* Supports personal reading libraries, whole-book and individual page bookmarks, reading-progress tracking, and reading statistics.

---

## 2. Objectives

* Develop a user-friendly Android application for digital book reading.
* Provide seamless book browsing, bookmarking, and reading-progress tracking.

---

## 3. Main Features

* **User Registration & Login:** Tabbed Sign In and Create Account screens with password visibility toggle and "Remember Me" persistence.
* **Built-in Book Collection:** Pre-bundled books complete with cover artwork, descriptions, and formatted text assets.
* **Book Search & Genre Filters:** Search by book title or author and filter across 9 genres (*Fiction, Non-Fiction, Mystery, Fantasy, Sci-Fi, Biography, Self-Help, History, Technology*).
* **Book Details:** Displays cover art, author, genre badge, language, total page count, synopsis, and a quick-launch **Read Now** action.
* **Page-by-Page Reader:** Distraction-free serif reading view with decorative chapter headers, page indicator (`Current / Total`), and **Previous / Next** navigation.
* **Personal Library:** Two-column book grid filterable by reading status (*All Books, Reading, Completed, To Read*) with in-library search.
* **Book & Page Bookmarks:** Dedicated **Saved** screen with separate tabs for bookmarked books and specific saved pages with text previews.
* **Individual Reading Progress & Statistics:** Tracks total books read, total pages read, currently reading count, and per-book completion progress bars.

---

## 4. Application Screens

The application consists of eight core screens connected via a five-tab bottom navigation bar (**Home, Explore, My Library, Saved, Stats**):

1. **Login & Registration:** Tabbed authentication screen for existing and new readers.
2. **Home:** Personalized greeting header, **Continue Reading** progress card (appears once reading starts), and a **Featured Book** spotlight.
3. **Explore Books:** Search bar, horizontal genre filter chips, and the complete built-in catalog.
4. **Book Details:** Full metadata card with synopsis, quick info (Genre, Language, Pages), and **Read Now** button.
5. **Reader:** Classic serif page-by-page reading interface with top bookmark action and bottom page controls.
6. **My Library:** Categorized personal collection organized by reading status tabs.
7. **Saved:** Dual-tab bookmark manager for saved books and saved reading pages.
8. **Reading Statistics:** Visual summary cards for Books Read, Pages Read, Currently Reading, and individual completion bars.

---

## 5. Color Theme & Typography

BookNest uses a calm, nature-inspired palette paired with serif headings/reading text and clean sans-serif UI labels:

| Role | Color Name | Hex Code | Usage |
| :--- | :--- | :---: | :--- |
| **Background** | Soft Sage | `#E8EFE4` | Main screen background |
| **Surface** | Warm Ivory | `#F8F5EC` | Cards and elevated surfaces |
| **Primary Accent** | Muted Green | `#789078` | Buttons, highlights, progress bars |
| **Dark Accent** | Deep Forest | `#344C3D` | Headings and selected navigation |
| **Secondary Accent** | Warm Taupe | `#A98262` | Borders and decorative accents |
| **Text** | Soft Charcoal | `#5C5A50` | Body text and labels |

---

## 6. Technology Stack

| Technology | Purpose |
| :--- | :--- |
| **Android Studio** | Development environment for building and testing the Android application |
| **Java** | Application logic, event handling, validation, and feature implementation |
| **XML** | Designing screen layouts, text fields, buttons, cards, and navigation elements |
| **SQLite / SQLiteOpenHelper** | Creating and managing the local database and performing data operations |
| **RecyclerView** | Displaying scrollable book collections and saved-item lists efficiently |
| **SharedPreferences** | Storing small local preferences, such as the "Remember Me" session state |
| **Gradle** | Managing project builds and dependencies |

---

## 7. Database Design

The local SQLite database consists of **five relational tables**:

| Table | Columns | Purpose |
| :--- | :--- | :--- |
| **`Users`** | `user_id`, `full_name`, `email`, `password_hash`, `created_at` | Stores registered user accounts with hashed passwords |
| **`Books`** | `book_id`, `title`, `author`, `genre`, `language`, `description`, `total_pages`, `cover_image`, `content_asset` | Stores metadata and asset references for the built-in book catalog |
| **`UserLibrary`** | `library_id`, `user_id`, `book_id`, `status`, `added_at` | Tracks user library entries (`To Read`, `Reading`, `Completed`) with unique `(user_id, book_id)` |
| **`ReadingProgress`** | `progress_id`, `user_id`, `book_id`, `current_page`, `pages_read`, `updated_at` | Tracks per-user, per-book page progress with unique `(user_id, book_id)` |
| **`Bookmarks`** | `bookmark_id`, `user_id`, `book_id`, `bookmark_type`, `page_number`, `created_at` | Supports both whole-book (`BOOK`) and single-page (`PAGE`) bookmarks |

<div align="center">

**Reading Progress Formula**

`Completion Percentage = (Pages Read ÷ Total Pages) × 100`

</div>

---

## 8. Setup & Installation

1. Clone this repository:
   ```bash
   git clone https://github.com/arshiabarmare/BookNestApp.git
   ```
2. Open the project folder in **Android Studio**.
3. Allow **Gradle** to sync dependencies automatically.
4. Run the app on an Android Emulator or physical Android device (`API 24+`).
