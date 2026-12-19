
# LH Medical Treatment Management System

## 1. Project Overview

This Java application is a console-based prototype for managing medical treatment courses at LH Medical Company.

The system supports client registration, treatment course creation, practitioner allocation, medical service management, allergy checking, cost estimation, treatment approval, course cancellation and restarting, prescriptions and invoice generation.

## 2. Technologies Used

- Java 17
- Apache Maven
- JUnit 5
- Visual Studio Code

## 3. Project Structure

- `model`: Core domain classes.
- `billing`: Billing interfaces and implementations.
- `service`: Treatment and hospital management logic.
- `validation`: Business rule validation.
- `controller`: Console application entry point.
- `src/test/java/tests`: Automated unit tests.
- `documentation`: OCL constraints, business rules and design documentation.

## 4. Requirements

Ensure that Java 17 and Apache Maven are installed.

## 5. Running the Application

Open the project folder in Visual Studio Code.

Open the PowerShell terminal and execute:

```powershell
& "C:\Program Files\Apache\Maven\apache-maven-3.10.3\bin\mvn.cmd" clean compile
```

Then run the application:

```powershell
& "C:\Program Files\Apache\Maven\apache-maven-3.10.3\bin\mvn.cmd" exec:java "-Dexec.mainClass=controller.Main" "-Dexec.classpathScope=compile"
```

Use the numbered menu options to interact with the application. Enter `0` to exit.

## 6. Running Unit Tests

Execute:

```powershell
& "C:\Program Files\Apache\Maven\apache-maven-3.10.3\bin\mvn.cmd" clean test
```

The project contains 21 JUnit tests covering treatment course operations, validation rules, billing and overall system functionality.

The latest recorded test result was 21 tests passed, with zero failures and zero errors.

## 7. Test Data

Use fictional information when manually testing the application.

Example:
- Client ID: CL002
- Client Name: Ahmed Ali
- Email: ahmed@example.com
- Course ID: TC002
- Allergy: Penicillin
- Restart Fee: 150

Do not enter real patient information.

## 8. Important Limitations

This is an educational prototype. Data is stored in memory and is lost when the application closes. It is not designed for real clinical use and does not include production-grade authentication, database persistence or patient-data security.
