# Online Quiz Application (JavaFX + MySQL)
This is a starter project for an Online Quiz Application built with JavaFX and MySQL (JDBC). It includes:
- User registration & login (password hashing + salt)
- Admin quiz management (create/edit/delete quizzes & questions)
- Quiz taking UI (one question at a time, instant feedback)
- Scoring, attempt history and a simple leaderboard
- JDBC-based persistence to MySQL

## Setup Instructions
1. Install Java 11+ and JavaFX SDK. Set `PATH`/`JAVA_HOME` appropriately.
2. Install MySQL and create a database:
   - Run the SQL in `db/schema.sql` to create tables.
3. Add MySQL JDBC Connector (mysql-connector-java) to your project's classpath.
4. Modify DB connection settings in `src/com/quizapp/util/DBUtil.java` (`DB_URL`, `DB_USER`, `DB_PASS`).
5. Build & run using your IDE (IntelliJ/Eclipse) or `javac` + `java` with JavaFX module flags.
6. FXML files are in `resources/fxml/`. Run `MainApp` to start the app.

## Notes
- This is a starter template with core functionality implemented. You may extend Admin UIs, add validations, and integrate BCrypt for stronger hashing.
- Leaderboard is based on `attempts` table and shows top scorers by total score for each quiz.
