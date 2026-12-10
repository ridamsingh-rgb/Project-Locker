# 📁 Project Locker
### College Minor & Major Project Repository Management System

Project Locker is a Java-based desktop application developed to manage and organize college Minor and Major projects in a centralized system.

It provides an easy-to-use graphical interface that allows administrators to upload, manage, search, filter, and view project information.

The application uses Java Swing for the user interface and MySQL for storing project information.

---

## 🎯 Project Objective

The main objective of Project Locker is to digitize the process of managing college project records.

It helps reduce manual paperwork, organize academic projects, and make project information easier to search and access.

---

## ✨ Features

- **Admin Login:** Login functionality for authorized administrators.
- **Project Upload:** Upload project files and folders.
- **Manage Projects:** Add, update, and delete project records.
- **Search Projects:** Search projects using available project information.
- **Filter Projects:** Filter projects by project type and academic year.
- **Project Details:** View complete project information.
- **File Browsing:** Browse uploaded project folders and open individual files.
- **Dashboard:** Access application modules from a centralized dashboard.
- **Cloud Database:** Store project metadata in a Railway-hosted MySQL database.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core Programming Language |
| Java Swing | Graphical User Interface |
| JDBC | Database Connectivity |
| MySQL | Database Management |
| MySQL Connector/J | Java-MySQL Connectivity |
| IntelliJ IDEA | Development Environment |
| Git | Version Control |
| GitHub | Source Code Hosting |
| Railway | Cloud Database Hosting |
| jpackage | Windows Application Packaging |

---

## 📂 Project Modules

### 1. Admin Login
Allows authorized administrators to access the application.

### 2. Dashboard
Provides centralized access to the main application modules.

### 3. Project Upload
Allows administrators to upload project files and folders with project information.

### 4. Manage Projects
Provides functionality to:
- Add new projects.
- Update existing projects.
- Delete projects.
- View project records.

### 5. Search & Filter Projects
Allows users to search and filter projects using available project information, including project type and academic year.

### 6. Project Details
Displays detailed project information and provides file and folder browsing functionality.

---

## 🗄️ Database

Project Locker uses a MySQL database named:

`project_locker`

The database stores:
- Administrator account information.
- Project titles.
- Project descriptions.
- Project types.
- Academic years.
- Project file paths and related information.

The database is hosted on Railway, allowing the application to connect to a cloud database.

---

## 💻 Download Windows Application

You can download the ready-to-run Windows application from GitHub Releases.

**Latest Release:**

[Project Locker v1.0.0 – Download](https://github.com/ridamsingh-rgb/Project-Locker/releases/tag/v1.0.0)

### Download Instructions

1. Open the GitHub Releases page.
2. Find `ProjectLocker-Windows.zip`.
3. Download the ZIP file.
4. Extract the downloaded ZIP file.
5. Open the extracted `ProjectLocker` folder.
6. Double-click `ProjectLocker.exe`.

The application package includes its Java runtime, so a separate Java installation is not required.

---

## ⚙️ Database Configuration for Windows

The application connects to the Railway cloud MySQL database using environment variables.

Before running the application on a new computer, configure the following five environment variables.

| Variable Name | Description |
|---|---|
| `DB_HOST` | Railway public database host |
| `DB_PORT` | Railway public TCP proxy port |
| `DB_NAME` | MySQL database name |
| `DB_USER` | MySQL username |
| `DB_PASSWORD` | MySQL database password |

### Step 1: Get Database Credentials

1. Open your Railway Dashboard.
2. Open the Project Locker project.
3. Select the MySQL service.
4. Open the Variables section.
5. Copy the required database credentials.

For the public host and port, check the MySQL service's Networking section and use its current TCP Proxy details.

**Important:** Use the public TCP proxy port, not the internal MySQL port `3306`.

### Step 2: Open Windows Environment Variables

1. Open the Windows Start menu.
2. Search for `Edit the system environment variables`.
3. Open the option.
4. Click on `Environment Variables`.

### Step 3: Add Environment Variables

Under User Variables, click New and add the following variables one by one:

```text
DB_HOST
DB_PORT
DB_NAME
DB_USER
DB_PASSWORD
```

Enter the corresponding values obtained from Railway.

Click OK to save the configuration.

### Step 4: Run the Application

After configuring all five environment variables:

1. Open the extracted `ProjectLocker` folder.
2. Double-click `ProjectLocker.exe`.
3. The application will connect to the configured cloud database.

**Note:** Keep database credentials private. Never upload database passwords to GitHub or share them publicly.

---

## 📋 System Requirements

For the packaged Windows application:

- Windows operating system.
- Internet connection.
- Downloaded Project Locker Windows package.
- Configured Railway database environment variables.
- Access to the configured cloud database.

A separate JDK installation is not required for the packaged application.

---

## 📁 Project Structure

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
├── .idea/
├── .gitignore
└── README.md
```

---

## ⚠️ Important Notes & Current Limitations

- Project Locker is currently a Java Swing desktop application.
- The current application provides administrator login functionality; separate student and faculty accounts are not implemented.
- An internet connection is required to access the Railway cloud database.
- Each new computer requires database environment configuration.
- Project metadata is stored in the cloud database.
- Uploaded project files and folders are currently stored locally on the computer where they are uploaded.
- Files uploaded on one computer are not automatically available on other computers.
- A shared cloud file storage system and backend API would be required for centralized file access.

---

## 🔮 Future Scope

The project can be enhanced with:

- Separate student and faculty login.
- Role-based access control.
- Project approval system.
- Advanced search and filtering.
- Centralized cloud file storage.
- Project analytics and reporting.
- Automated database backups.
- Web-based access for students and teachers.

---

## 👩‍💻 Academic Project Information

**Project Name:** Project Locker

**Project Type:** College Minor & Major Project

**Application Type:** Desktop Application

**Primary Language:** Java

**University:** Veer Bahadur Singh Purvanchal University

---

## 📜 License

This project is developed for academic purposes.

---

⭐ If you find this project useful, consider giving the GitHub repository a star!