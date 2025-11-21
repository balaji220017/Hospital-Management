# Hospital Management (Java)

This project is a small demo Java application that manages patients.

Key points
- Packaged Java sources under `src/com/hospital/...` using packages:
  - `com.hospital.app` - application entrypoint
  - `com.hospital.db` - database connection helper
  - `com.hospital.model` - domain model (`Patient`)
  - `com.hospital.service` - application service (`PatientService`)
  - `com.hospital.store` - local file fallback store (`LocalPatientStore`)

Why this is ready
- The app will attempt to connect to a MySQL database using the settings in
  `com.hospital.db.DBConnection`. If the DB is not reachable (or the JDBC
  driver isn't on the classpath), the app automatically falls back to a
  simple CSV-backed store `patients.csv` so you can run it without installing
  MySQL.

Quick run (no MySQL required)
1. Compile the project (Windows cmd):

```
if not exist bin mkdir bin
javac -d bin src\com\hospital\model\*.java
javac -d bin -cp bin src\com\hospital\db\*.java
javac -d bin -cp bin src\com\hospital\store\*.java
javac -d bin -cp bin src\com\hospital\service\*.java
javac -d bin -cp bin src\com\hospital\app\*.java
```

2. Run the app:

```
java -cp bin com.hospital.app.Main
```

The app will create `patients.csv` on the first insert. This is intended for
development/demo only.

Run with MySQL

1. Create the database/table using `database.sql` in the repo.
2. Download MySQL Connector/J and place the JAR into a `lib` folder next to
   the project.
3. Run with the connector on the classpath:

```
java -cp "bin;lib\mysql-connector-java-8.0.xx.jar" com.hospital.app.Main
```

Optional: build with Maven

A minimal `pom.xml` is included that tells Maven to use the existing `src`
directory as the source root. Use Maven if you want to add dependencies such as
the MySQL connector or an embedded DB (H2) quickly.

```
mvn compile
mvn -Dexec.mainClass="com.hospital.app.Main" -Dexec.classpathScope=compile org.codehaus.mojo:exec-maven-plugin:3.1.0:exec
```

Files added by maintenance
- `build.bat` — convenience script to compile all package sources on Windows.
- `run.bat` — convenience script to run the app.
- `pom.xml` — minimal Maven POM with `src` as sourceDirectory.

If you want, I can convert the repo to a standard Maven layout (`src/main/java`)
and add H2 as an embedded DB so the app runs without any manual classpath setup.
# Hospital Management System (Java + MySQL)

## Structure
- `src/` – Java source code
- `database.sql` – MySQL DB setup
- `README.md` – Instructions

## How to Run
1. Import `hospital` database using `database.sql`
2. Update MySQL username/password in `DBConnection.java`
3. Compile:
   ```
   javac -d bin src/*.java
   ```
4. Run:
   ```
   java -cp bin Main
   ```
