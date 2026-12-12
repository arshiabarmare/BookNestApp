# BookNest 📚
**Personal Library Manager & Reading Progress Tracker**

BookNest is an offline personal library management Android application designed to help users organise their book collection, monitor reading progress, set reading goals, and review reading habits. All book information is stored locally using SQLite, allowing full functionality without an internet connection.

---

## 🎯 Objectives
* Develop an offline Android application for managing and organising a personal book collection.
* Support reading-progress tracking, automatic completion percentages, reading goals, and reading statistics.

---

## ✨ Main Features

### Book Management
* **Full CRUD Operations:** Add, view, edit, and delete books from your personal library.
* **Detailed Metadata:** Maintain book title, author, genre, and page counts.
* **Reading Statuses:** Organise books into **To Read**, **Currently Reading**, and **Completed**.

### Reading & Organisation
* **Search & Filter:** Search books by title or author, and filter by genre or reading status.
* **Progress Tracking:** Update pages read and calculate completion percentages automatically (`(Pages Read ÷ Total Pages) × 100`).
* **Goals & Analytics:** Set personal reading goals and view overall reading statistics.
* **Quick Access:** Mark favourite books, browse the collection by genre, and view recently added entries.

---

## 📱 Application Screens
1. **Dashboard:** Displays book totals, reading-status summaries, recently added books, and goal progress.
2. **Add Book:** Form to enter book details, page count, current progress, status, and favourite selection.
3. **My Bookshelf:** Browse all saved books with quick access to details, edit/delete actions, status badges, and favourite indicators.
4. **Search & Filter:** Find books by title or author and filter results by genre or reading status.
5. **Reading Progress:** Update pages read and view live completion percentages and goal progress.
6. **Reading Statistics:** Visualise book counts, reading statuses, genre distribution, and goal achievement.

---

## 🛠️ Technology Stack

| Technology | Purpose |
| :--- | :--- |
| **Android Studio / Android SDK** | Development environment and platform tools |
| **Java** | Application logic, validation, and event handling |
| **XML** | User-interface layouts and navigation |
| **SQLite / SQLiteOpenHelper** | Offline local storage and database operations |
| **RecyclerView** | Displaying scrollable book lists |
| **Gradle** | Project build and dependency management |

---

## 🗄️ Database Schema (`Books` Table)

| Field | Data Type | Description |
| :--- | :--- | :--- |
| `book_id` | `INTEGER` | Unique book identifier (Primary Key) |
| `title` | `TEXT` | Book title |
| `author` | `TEXT` | Author name |
| `genre` | `TEXT` | Book category |
| `total_pages` | `INTEGER` | Total page count |
| `pages_read` | `INTEGER` | Pages completed |
| `status` | `TEXT` | Current reading status (`To Read`, `Currently Reading`, `Completed`) |
| `is_favourite` | `INTEGER` | Favourite flag (`0` or `1`) |
| `date_added` | `TEXT` | Date the book was added |

---

## 🚀 Getting Started
1. Clone this repository:
   ```bash
   git clone https://github.com/arshiabarmare/BookNestApp.git
   ```
2. Open the project in **Android Studio**.
3. Let Gradle sync the dependencies and run the app on an Android emulator or physical device.
