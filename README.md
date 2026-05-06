<p align="center">
  <img src="src/main/resources/images/bbau_logo.jpg" alt="BBAU Logo" width="150" />
</p>

<h1 align="center">📚 BBAU Library Management System</h1>

<p align="center">
  <strong>A modern, feature-rich Library Management System built for Babasaheb Bhimrao Ambedkar University</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-17-blue?style=for-the-badge&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/MongoDB-5.0-green?style=for-the-badge&logo=mongodb&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge" />
</p>

<p align="center">
  <img src="https://img.shields.io/github/stars/Om-pandey-developer/Library-Management-System?style=social" />
  <img src="https://img.shields.io/github/forks/Om-pandey-developer/Library-Management-System?style=social" />
</p>

---

## 🌟 Overview

**BBAU Library Management System** is a full-featured desktop application designed to digitize and streamline the library operations of Babasaheb Bhimrao Ambedkar University. Built with **JavaFX** for a polished, responsive GUI and backed by **MongoDB** for robust data persistence, the system supports distinct workflows for **administrators** and **student members**.

> 🎓 Developed as a university project showcasing clean **MVC architecture**, real-world **business logic**, and modern **Java 21** features.

---

## ✨ Key Features

### 🔐 Authentication & Authorization
- Secure role-based login system (**Admin** / **Member**)
- Session-aware navigation with user context preservation
- Auto-seeded demo credentials for instant testing

### 🛡️ Admin Dashboard
- **Add Books** — Register new books with ISBN, title, author, price, and copy count
- **Delete Books** — Remove outdated or damaged entries from the catalog
- **Inventory View** — Real-time, sortable table of the entire book collection
- **Status Feedback** — Instant success/error notifications on every action

### 📖 Member Dashboard
- **Browse Catalog** — View all available books with live availability status
- **Search Books** — Quickly find books by title with real-time filtering
- **Issue Books** — Borrow books with automatic inventory management
- **Return Books** — Return borrowed books with overdue fine calculation
- **Active Loans** — Track all currently borrowed books and due dates

### 💰 Smart Fine Engine
- **40-day loan period** per book
- **25% of book price** charged as fine for overdue returns
- Automatic fine calculation on return with clear user feedback

### 📦 Pre-Seeded Database
The application auto-seeds **10 engineering textbooks** spanning 5 departments:

| Department | Books |
|:---|:---|
| 🖥️ Computer Science | The C Programming Language, Introduction to Algorithms |
| 🏗️ Civil Engineering | Design of Concrete Structures, Structural Analysis |
| ⚙️ Mechanical Engineering | Shigley's Mechanical Engineering Design, Fundamentals of Thermodynamics |
| ⚡ Electrical Engineering | Fundamentals of Electric Circuits, Electric Machinery Fundamentals |
| 📡 Electronics & Communication | Microelectronic Circuits, Digital Communications |

---

## 🏗️ Architecture

The project follows a clean **MVC (Model-View-Controller)** pattern with a dedicated **Service** and **DAO** layer:

```
src/main/java/com/university/lms/
├── MainApplication.java          # App entry point & database seeder
├── controller/
│   ├── LoginController.java      # Authentication logic
│   ├── AdminDashboardController  # Admin CRUD operations
│   └── MemberDashboardController # Member borrowing workflow
├── dao/
│   ├── MongoConnection.java      # Singleton MongoDB client
│   ├── BookDAO.java              # Book persistence operations
│   ├── LoanDAO.java              # Loan persistence operations
│   └── UserDAO.java              # User persistence operations
├── model/
│   ├── Book.java                 # Book entity with inventory tracking
│   ├── Loan.java                 # Loan entity with fine calculation
│   ├── Member.java               # Student member (extends User)
│   └── User.java                 # Base user entity
├── service/
│   ├── AuthService.java          # Authentication service
│   └── LibraryService.java       # Core business logic (issue/return)
└── util/
    └── UIHelpers.java            # FXML navigation utilities

src/main/resources/
├── css/
│   └── theme.css                 # BBAU institutional theme (Navy & Gold)
├── fxml/
│   ├── LoginView.fxml            # Login screen layout
│   ├── AdminDashboard.fxml       # Admin interface layout
│   └── MemberDashboard.fxml      # Member interface layout
└── images/
    └── bbau_logo.jpg             # University branding asset
```

---

## 🎨 UI Theme

The application features a custom **institutional theme** inspired by BBAU's official branding:

| Element | Color | Usage |
|:---|:---:|:---|
| 🔵 Navy Blue | `#002366` | Primary buttons, headers, navbar, accents |
| 🟡 Gold | `#FFD700` | Accent buttons, navbar titles, highlights |
| ⬜ Light Gray | `#f4f6f8` | Application background |
| ⬛ Dark Navy | `#001a4d` | Hover states |

---

## 🚀 Getting Started

### Prerequisites

| Requirement | Version |
|:---|:---|
| **Java JDK** | 21 or higher |
| **Apache Maven** | 3.9+ |
| **MongoDB** | 5.0+ (running locally on `localhost:27017`) |

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Om-pandey-developer/Library-Management-System.git
   cd Library-Management-System
   ```

2. **Start MongoDB**
   ```bash
   # Make sure MongoDB is running on localhost:27017
   mongod
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn javafx:run
   ```

### 🔑 Default Credentials

| Role | Username | Password |
|:---|:---|:---|
| **Admin** | `admin` | `admin123` |
| **Student** | `student` | `student123` |

---

## 🛠️ Tech Stack

<table>
  <tr>
    <td align="center"><strong>Language</strong></td>
    <td>Java 21</td>
  </tr>
  <tr>
    <td align="center"><strong>UI Framework</strong></td>
    <td>JavaFX 17 (FXML + CSS)</td>
  </tr>
  <tr>
    <td align="center"><strong>Database</strong></td>
    <td>MongoDB 5.0 (Sync Driver)</td>
  </tr>
  <tr>
    <td align="center"><strong>Build Tool</strong></td>
    <td>Apache Maven</td>
  </tr>
  <tr>
    <td align="center"><strong>Logging</strong></td>
    <td>SLF4J + Logback</td>
  </tr>
  <tr>
    <td align="center"><strong>Architecture</strong></td>
    <td>MVC + Service Layer + DAO Pattern</td>
  </tr>
</table>

---

## 📋 Business Rules

| Rule | Description |
|:---|:---|
| **Loan Duration** | Each book is issued for **40 days** |
| **Max Active Loans** | A member can borrow up to **2 books** simultaneously |
| **Overdue Fine** | **25% of book price** if returned after the due date |
| **ISBN Uniqueness** | Books are uniquely identified by their ISBN |

---

## 🗂️ Database Schema

The application uses **3 MongoDB collections**:

```
university_library_db
├── users        → { _id, username, password, name, role, enrollmentId, activeLoansCount }
├── books        → { _id, isbn, title, author, price, availableCopies }
└── loans        → { _id, bookId, memberId, issueDate, dueDate, returnDate, status }
```

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

---

## 📄 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Om Pandey**

- GitHub: [@Om-pandey-developer](https://github.com/Om-pandey-developer)

---

<p align="center">
  <strong>⭐ If you found this project helpful, please consider giving it a star!</strong>
</p>

<p align="center">
  Made with ❤️ at Babasaheb Bhimrao Ambedkar University
</p>
