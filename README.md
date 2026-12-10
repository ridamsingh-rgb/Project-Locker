# 📁 Project Locker
### College Minor & Major Project Repository Management System

Project Locker is a Java-based desktop application designed to manage and organize college minor and major projects in one centralized system. It allows administrators to upload, manage, search, filter, and view project details through a simple graphical user interface.

The application uses Java Swing for the user interface and MySQL for storing project information.

---

## 🎯 Project Objective

The main objective of Project Locker is to provide a digital platform for maintaining college project records, reducing manual record management, and making project information easier to access and organize.

---

## ✨ Features

- **Admin Login:** Secure login for authorized administrators.
- **Project Upload:** Upload project files and folders.
- **Manage Projects:** Add, update, and delete project records.
- **Search Projects:** Search projects using available project information.
- **Filter Projects:** Filter projects by project type and academic year.
- **Project Details:** View complete project information.
- **File Browsing:** Browse uploaded project folders and open individual files.
- **Dashboard:** Access project management features from a centralized dashboard.
- **Cloud Database:** Store project metadata in a Railway-hosted MySQL database.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| JDBC | Database connectivity |
| MySQL | Database management |
| MySQL Connector/J | Java-MySQL connectivity |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |
| Railway | Cloud database hosting |
| jpackage | Windows application packaging |

---

## 🗄️ Database

Project Locker uses a MySQL database named `project_locker`.

The database stores information related to:
- Administrator accounts
- Project titles and descriptions
- Project types
- Academic years
- Project file paths and other project details

---

## 💻 Application Modules

### 1. Admin Login
Allows authorized administrators to log in to the application.

### 2. Dashboard
Provides access to the main application modules.

### 3. Project Upload
Allows administrators to upload project files and folders along with project information.

### 4. Manage Projects
Provides functionality to:
- Add new projects
- Update existing projects
- Delete projects
- View project records

### 5. Search & Filter Projects
Allows users to find projects using search and available filters.

### 6. Project Details
Displays detailed project information and provides file and folder browsing functionality.

---

## ⚙️ Installation & Setup

### Prerequisites

For development and local execution, you need:

- Java Development Kit (JDK)
- MySQL Server or access to a configured MySQL database
- IntelliJ IDEA (recommended)
- MySQL Connector/J

### Step 1: Clone the Repository

```bash
git clone https://github.com/ridamsingh-rgb/Project-Locker.git
```

### Step 2: Open the Project

Open the cloned project folder in IntelliJ IDEA.

### Step 3: Configure Database

Configure the following environment variables before running the application:

| Variable | Description |
|---|---|
| DB_HOST | MySQL database host |
| DB_PORT | MySQL database port |
| DB_NAME | Database name |
| DB_USER | Database username |
| DB_PASSWORD | Database password |

Use your own database credentials. Never publish database passwords or private credentials on GitHub.

### Step 4: Run the Application

Run the main class:

```text
ui.HomePage
```

The application will open its home page.

---

## 🖥️ Windows Application

A Windows application package is provided through the GitHub Releases section.

The package includes a Java runtime, so a separate Java installation is not required to launch the packaged application.

**Important:**
- An active internet connection is required to access the cloud database.
- Database environment variables must be configured for cloud database access.
- Uploaded project files and folders are currently stored locally on the computer where the application is running.
- The Windows application package should be extracted before running `ProjectLocker.exe`.

---

## 📂 Project Structure

```text
Project-Locker/
│
├── src/
│   ├── connection/
│   ├── dao/
│   ├── model/
│   ├── ui/
│   └── META-INF/
│
├── uploads/
│
├── .gitignore
└── README.md
```

---

## 🔮 Future Scope

The project can be enhanced in the future with:

- Student and faculty login
- Role-based access control
- Project approval system
- Advanced search and filtering
- Cloud-based project file storage
- Project analytics and reporting
- Improved security and backup facilities

---

## 👩‍💻 Developed For

**College Minor & Major Project**

Veer Bahadur Singh Purvanchal University

**Project Name:** Project Locker

**Project Type:** Desktop Application

**Primary Language:** Java

---

## 📜 License

This project is developed for academic purposes.

---

⭐ If you find this project useful, consider giving the repository a star!
