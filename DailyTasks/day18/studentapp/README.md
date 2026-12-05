# Day 18 – Maven Packaging and Executable JAR

## Aim
To create a Java application using Maven, manage external dependencies, convert Java objects into JSON format using Gson, and package the application as an executable JAR file.

## Description
In this task, a Java application is developed using Apache Maven. The application demonstrates how to use the Gson library to convert a Java object into JSON format.

A Student class is used to store student details such as name and age. In the Main class, a Student object is created with the name "Santhiya" and age 20. The Gson library converts the student object into a JSON string, which is displayed in the console.

The application is packaged into an executable JAR using Maven plugins.

## Technologies Used
- Java 21
- Apache Maven
- Gson Library (2.13.1)
- Maven JAR Plugin
- Maven Shade Plugin

## Project Structure

```text
studentapp/
│
├── pom.xml
├── README.md
├── output.txt
│
└── src/
    └── main/
        └── java/
            └── Main.java
```

## Concepts Covered
- Maven project creation and configuration.
- Adding external dependencies using pom.xml.
- Creating Java classes and objects.
- JSON conversion using the Gson library.
- Maven build lifecycle.
- Packaging Java applications into executable JAR files.
- Running an application using the command line.

## Steps to Execute

**Step 1:** Open the terminal in the studentapp project directory.

**Step 2:** Build the Maven project using:

```bash
mvn clean package
```

**Step 3:** Run the generated executable JAR:

```bash
java -jar target/Module4Practice-1.0-SNAPSHOT.jar
```

## Output

```text
Student JSON:
{"name":"Santhiya","age":20}
```

## Result
Successfully created a Maven-based Java application, converted a Student object into JSON format using the Gson library, and packaged the application as an executable JAR file.
