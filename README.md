<div align="center">

# QuizMaster

### Smart Quiz & Examination System

A native Android application for creating quizzes, attempting timed multiple-choice tests, and reviewing performance — with separate experiences for teachers and students.

**Java · Android Studio · XML · SQLite**

</div>

---

## Overview

QuizMaster is an Android-based quiz and examination application built as an academic project. It provides two role-based workflows:

- **Teachers** can create quizzes, add multiple-choice questions, view the quizzes they have created, and review student results.
- **Students** can browse available quizzes, read instructions, complete timed attempts, view their results, check their attempt history, and see the leaderboard.

The application stores its data locally using **SQLite**. Login-session details are maintained using **Android SharedPreferences**.

> **Project scope:** This repository contains a local-device Android application. It does not currently include a remote server, cloud database, or online synchronization service.

---

## Contents

- [Features](#features)
- [Application Flow](#application-flow)
- [Screens and Modules](#screens-and-modules)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Database Structure](#database-structure)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Getting Started](#getting-started)
- [How to Use](#how-to-use)
- [Quiz Evaluation](#quiz-evaluation)
- [Testing Checklist](#testing-checklist)
- [Known Limitations](#known-limitations)
- [Possible Improvements](#possible-improvements)
- [Project Details](#project-details)

---

## Features

### Authentication and sessions
- Register a new account as a **Teacher** or **Student**.
- Log in using an email address and password.
- Validate required registration fields and matching password confirmation.
- Prevent registration with an email address that is already in use.
- Keep the user's login session with SharedPreferences.
- Route an existing session to the appropriate role dashboard when the app opens.
- Log out and clear the saved session.

### Teacher
- Open a dedicated teacher dashboard.
- Create a quiz with a title, subject, description, duration, and total marks.
- Add multiple-choice questions to a quiz.
- Provide four answer options (A, B, C, and D).
- Set the correct option and marks for each question.
- View quizzes created by the logged-in teacher.
- View student attempts and results associated with that teacher's quizzes.

### Student
- Open a dedicated student dashboard.
- Browse quizzes stored in the application database.
- Read quiz instructions before starting.
- Attempt multiple-choice questions.
- Move between questions using Previous and Next.
- See question progress and a countdown timer.
- Submit an attempt manually or automatically when the timer finishes.
- View obtained marks, percentage, correct answers, incorrect answers, and unanswered questions.
- Review previous attempts.
- View a leaderboard showing the highest-percentage attempts.

---

## Application Flow

```mermaid
flowchart TD
    A[Launch QuizMaster] --> B[Splash Screen]
    B --> C{Existing session?}
    C -- No --> D[Login / Register]
    C -- Yes --> E{User role}
    D --> F[Authenticate user]
    F --> E
    E -- Teacher --> G[Teacher Dashboard]
    E -- Student --> H[Student Dashboard]
    G --> I[Create Quiz]
    I --> J[Add Questions]
    J --> K[My Quizzes]
    K --> L[Teacher Results]
    H --> M[Available Quizzes]
    M --> N[Quiz Instructions]
    N --> O[Timed Quiz Attempt]
    O --> P[Automatic Evaluation]
    P --> Q[Result Screen]
    Q --> R[Quiz History / Leaderboard]
```

---

## Screens and Modules

| Screen / Activity | Purpose |
|---|---|
| `SplashActivity` | Displays the splash screen and checks the saved login session. |
| `LoginActivity` | Authenticates an existing user. |
| `RegisterActivity` | Registers a teacher or student account. |
| `TeacherDashboardActivity` | Teacher home screen and dashboard information. |
| `StudentDashboardActivity` | Student home screen and available quiz area. |
| `CreateQuizActivity` | Creates a quiz and stores its details. |
| `AddQuestionActivity` | Adds multiple-choice questions to a quiz. |
| `MyQuizzesActivity` | Displays quizzes created by the teacher. |
| `QuizInstructionsActivity` | Displays information before a quiz begins. |
| `AttemptQuizActivity` | Runs the timed quiz and handles question navigation and submission. |
| `ResultActivity` | Displays the result and saves the attempt. |
| `QuizHistoryActivity` | Displays a student's previous attempts. |
| `LeaderboardActivity` | Displays the top attempts by percentage. |
| `TeacherResultsActivity` | Displays results for quizzes created by a teacher. |

The project also contains model classes, RecyclerView adapters, a database helper, and a session manager.

---

## Technology Stack

| Technology | Use in the project |
|---|---|
| Java | Android application logic |
| XML | Screen and list-item layouts |
| Android Studio | Development environment |
| Android SDK | Android platform APIs |
| SQLite | Local database |
| SharedPreferences | Login-session storage |
| AndroidX AppCompat | AppCompat activity support |
| Material Components | Material UI components |
| ConstraintLayout | UI layout support |
| RecyclerView | Adapter-based list presentation |
| Gradle Kotlin DSL | Build and dependency configuration |

### Project configuration

| Setting | Value |
|---|---|
| Application name | QuizMaster |
| Application ID | `com.example.openendedlab` |
| Namespace | `com.example.openendedlab` |
| Minimum SDK | API 24 |
| Compile SDK | API 36 (minor API level 1) |
| Target SDK | API 36 |
| Java compatibility | Java 11 |
| Version name | `1.0` |
| Version code | `1` |

---

## Architecture

The code is organized by responsibility rather than placing all application logic in a single class.

```text
User Interface (Activities + XML)
                |
                v
       Application Logic
                |
        +-------+-------+
        |               |
        v               v
  DatabaseHelper   SessionManager
        |               |
        v               v
      SQLite      SharedPreferences
```

### Main packages

| Package | Responsibility |
|---|---|
| `com.example.openendedlab` | Application activities and screen logic |
| `com.example.openendedlab.adapters` | RecyclerView adapters for quizzes, history, results, and leaderboard |
| `com.example.openendedlab.database` | SQLite database creation and data-access methods |
| `com.example.openendedlab.models` | Java model classes for users, quizzes, questions, and attempts |
| `com.example.openendedlab.utils` | Session management utilities |

---

## Database Structure

The database helper creates a local SQLite database named **`QuizMasterDB`**, currently at database version `1`.

It defines four tables:

### 1. `users`

Stores registered user accounts.

| Column | Description |
|---|---|
| `id` | Auto-increment primary key |
| `name` | User name |
| `email` | User email; unique |
| `password` | Stored password |
| `role` | User role, such as Teacher or Student |

### 2. `quizzes`

Stores quizzes created by teachers.

| Column | Description |
|---|---|
| `quiz_id` | Auto-increment primary key |
| `teacher_id` | ID of the quiz creator |
| `title` | Quiz title |
| `subject` | Quiz subject |
| `description` | Quiz description |
| `duration` | Quiz duration |
| `total_marks` | Configured total marks |
| `created_at` | Creation timestamp |

### 3. `questions`

Stores questions linked to a quiz.

| Column | Description |
|---|---|
| `question_id` | Auto-increment primary key |
| `quiz_id` | Related quiz ID |
| `question_text` | Question statement |
| `option_a` | Option A |
| `option_b` | Option B |
| `option_c` | Option C |
| `option_d` | Option D |
| `correct_answer` | Correct option |
| `marks` | Marks assigned to the question |

### 4. `attempts`

Stores submitted student results.

| Column | Description |
|---|---|
| `attempt_id` | Auto-increment primary key |
| `student_id` | Student who attempted the quiz |
| `quiz_id` | Attempted quiz |
| `obtained_marks` | Marks earned |
| `total_marks` | Total marks for the attempt |
| `percentage` | Calculated percentage |
| `correct_answers` | Correct-answer count |
| `incorrect_answers` | Incorrect-answer count |
| `unanswered` | Unanswered-question count |
| `attempt_date` | Attempt timestamp |

### Data relationships

- One teacher can create multiple quizzes.
- One quiz can contain multiple questions.
- One quiz can have multiple student attempts.
- Each attempt is associated with a student and a quiz.

These relationships are represented through IDs and SQL queries in `DatabaseHelper`. The current schema does not declare SQL foreign-key constraints.

---

## Project Structure

The important source files are organized as follows:

```text
openendedlab/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── java/com/example/openendedlab/
│       │   │   ├── adapters/
│       │   │   │   ├── HistoryAdapter.java
│       │   │   │   ├── LeaderboardAdapter.java
│       │   │   │   ├── QuizAdapter.java
│       │   │   │   └── ResultsAdapter.java
│       │   │   ├── database/
│       │   │   │   └── DatabaseHelper.java
│       │   │   ├── models/
│       │   │   │   ├── Attempt.java
│       │   │   │   ├── Question.java
│       │   │   │   ├── Quiz.java
│       │   │   │   └── User.java
│       │   │   ├── utils/
│       │   │   │   └── SessionManager.java
│       │   │   ├── AddQuestionActivity.java
│       │   │   ├── AttemptQuizActivity.java
│       │   │   ├── CreateQuizActivity.java
│       │   │   ├── LeaderboardActivity.java
│       │   │   ├── LoginActivity.java
│       │   │   ├── MainActivity.java
│       │   │   ├── MyQuizzesActivity.java
│       │   │   ├── QuizHistoryActivity.java
│       │   │   ├── QuizInstructionsActivity.java
│       │   │   ├── RegisterActivity.java
│       │   │   ├── ResultActivity.java
│       │   │   ├── SplashActivity.java
│       │   │   ├── StudentDashboardActivity.java
│       │   │   ├── TeacherDashboardActivity.java
│       │   │   └── TeacherResultsActivity.java
│       │   ├── res/
│       │   │   ├── drawable/
│       │   │   ├── layout/
│       │   │   ├── mipmap-*/
│       │   │   ├── values/
│       │   │   └── xml/
│       │   └── AndroidManifest.xml
│       ├── test/
│       └── androidTest/
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

> Generated build output and local IDE configuration are intentionally not shown in this source-code overview.

---

## Requirements

Before opening the project, install:

- **Android Studio** with Android SDK support.
- A compatible JDK / bundled Gradle JDK.
- Android SDK Platform 36 as required by the project configuration.
- An Android emulator or a physical Android device running Android 7.0 (API 24) or later.

An internet connection may be required the first time Gradle downloads the Android Gradle Plugin and dependencies.

---

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

Replace the URL with your actual GitHub repository URL.

### 2. Open the project

1. Start Android Studio.
2. Select **Open**.
3. Choose the downloaded `openendedlab` project directory — the directory containing `settings.gradle.kts`.
4. Wait for Gradle Sync to complete.

### 3. Run the application

1. Start an Android emulator or connect an Android phone with USB debugging enabled.
2. Select the `app` run configuration.
3. Press **Run** (the green play button).
4. Wait for the application to install and launch.

### 4. Build an APK

In Android Studio, select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

The debug APK is normally generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## How to Use

### Teacher

1. Launch QuizMaster.
2. Register and select the **Teacher** role, or log in with an existing teacher account.
3. Open the teacher dashboard.
4. Create a quiz and enter its details.
5. Add questions, four options, the correct answer, and marks.
6. Open My Quizzes to view created quizzes.
7. Open the teacher results screen to review student attempts.

### Student

1. Register and select the **Student** role, or log in with an existing student account.
2. Open the student dashboard.
3. Choose an available quiz.
4. Read the quiz instructions.
5. Start the quiz and select answers.
6. Use Previous and Next to navigate between questions.
7. Submit the quiz, or allow the countdown to finish.
8. Review the result.
9. Open Quiz History or Leaderboard to review performance.

---

## Quiz Evaluation

During an attempt, selected answers are kept in memory while the student navigates between questions.

When the quiz is submitted:

- A question with no selected option is counted as unanswered.
- A selected option matching the stored correct answer is counted as correct.
- A selected option that does not match is counted as incorrect.
- Marks for correct answers are added to the obtained score.
- The result screen calculates the percentage and stores an attempt record.

The percentage formula is:

\[
\text{Percentage} =
\frac{\text{Obtained Marks}}{\text{Total Marks}} \times 100
\]

The result screen displays:
- Obtained marks and total marks
- Percentage
- Correct answers
- Incorrect answers
- Unanswered questions

The attempt record is saved to the `attempts` table by `ResultActivity`.

---

## Testing Checklist

Use this checklist when testing the app on an emulator or physical device. Mark a case as passed only after you have actually performed it.

| Test | Expected behavior | Status |
|---|---|---|
| Register with valid details | Account is created | Not verified |
| Register using an existing email | Registration is rejected | Not verified |
| Submit mismatched passwords | Validation message is shown | Not verified |
| Log in with valid credentials | Correct dashboard opens | Not verified |
| Log in with invalid credentials | Login is rejected | Not verified |
| Create a quiz as a teacher | Quiz is stored | Not verified |
| Add questions to a quiz | Questions are associated with that quiz | Not verified |
| Browse quizzes as a student | Available quizzes are displayed | Not verified |
| Navigate between questions | Previous / Next navigation works | Not verified |
| Submit a quiz | Result is calculated and displayed | Not verified |
| Let the timer expire | Quiz is submitted automatically | Not verified |
| Open quiz history | Saved attempts are displayed | Not verified |
| Open leaderboard | Highest-percentage attempts are displayed | Not verified |
| Log out and relaunch | Login screen is shown | Not verified |

---

## Known Limitations

The following points are important when using this project beyond a classroom demonstration:

1. **Local database:** Quiz, account, question, and attempt data are stored on the device. They are not synchronized across devices.
2. **Password storage:** The current implementation stores and compares passwords directly in SQLite. This is not suitable for production. A secure password-hashing approach should be implemented before real-world use.
3. **No remote authentication:** There is no server-side identity verification or cloud account service in the current project.
4. **No cloud backup:** Removing app data or uninstalling the application can remove its locally stored data.
5. **Attempt state:** Selected answers are held in memory during the quiz activity; persistent draft/resume support is not implemented.
6. **Test evidence:** The repository does not establish that every test case above has been executed. Verify behavior on a device before publishing test claims.

---

## Possible Improvements

- Add Firebase or a secure backend for cloud storage and multi-device synchronization.
- Implement secure password hashing and stronger authentication.
- Add password reset and account recovery.
- Add quiz categories, search, and difficulty levels.
- Add image-based questions.
- Add question and option randomization.
- Add configurable negative marking.
- Add detailed performance charts and teacher analytics.
- Add notifications for newly published quizzes.
- Add result export as PDF or CSV.
- Add automated unit and UI tests.
- Add database migrations and foreign-key constraints.
- Improve accessibility and support for more screen sizes.

---

## Project Details

| Field | Information |
|---|---|
| Project | QuizMaster – Smart Quiz & Examination System |
| Application type | Native Android application |
| Language | Java |
| UI | XML |
| Local database | SQLite |
| Session storage | SharedPreferences |
| IDE | Android Studio |
| Application ID | `com.example.openendedlab` |
| Minimum Android version | Android 7.0 (API 24) |
| Version | 1.0 |

## License

No license file was present in the supplied project archive. Unless a license is added to this repository, the project should not be assumed to be available under an open-source license.

---

<div align="center">

**QuizMaster — Create. Attempt. Evaluate. Improve.**

</div>
