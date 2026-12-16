# Email Administration Application

A Java-based Email Administration System built using Java Swing and Jakarta Mail API. This application allows administrators to create, manage, and organize employee email accounts through a graphical user interface.

## Features

- **Employee Account Creation:** Create employee email accounts.
- **Automatic Email Generation:** Generate company email addresses based on employee names and departments.
- **Secure Password Generation:** Generate random passwords using Java SecureRandom.
- **Department Management:** Support for IT, HR, Finance, Marketing, Sales, and Operations.
- **Alternate Email:** Store employee recovery email addresses.
- **Mailbox Capacity:** Assign mailbox storage capacities.
- **Employee Management:** View and delete employee accounts.
- **SMTP Verification:** Verify SMTP server connectivity and authentication.
- **Input Validation:** Validate employee names and alternate email addresses.
- **Graphical Interface:** User-friendly Java Swing interface.

## Technologies Used

- Java 25
- Java Swing
- Jakarta Mail API 2.1.5
- Eclipse Angus Mail 2.0.5
- Maven
- IntelliJ IDEA

## Project Structure

```text
EmailAdministration/
│
├── src/
│   └── main/
│       └── java/
│           └── EmailAdministration.java
│
├── pom.xml
├── README.md
└── .gitignore
```

## Prerequisites

Before running this application, install:

1. Java JDK 25 or compatible JDK.
2. IntelliJ IDEA.
3. Apache Maven (or use the Maven wrapper).
4. Internet connection for downloading Maven dependencies.

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/your-username/EmailAdministration.git
```

### 2. Open the project

Open the project in IntelliJ IDEA.

### 3. Download dependencies

Reload the Maven project to download the required Jakarta Mail dependencies.

### 4. Run the application

Open:

```text
src/main/java/EmailAdministration.java
```

Run the `main()` method.

## How to Use

1. Launch the application.
2. Enter the employee's name.
3. Select the employee's department.
4. Enter an alternate email address (optional).
5. Select mailbox capacity.
6. Click **Create Email Account**.
7. The application automatically generates a company email address and random password.
8. View employee accounts in the table.
9. Select an employee and click **View Account Details** to see account information.
10. Select an employee and click **Delete Account** to remove the record.

## SMTP Configuration

To verify SMTP credentials:

1. Click **Verify SMTP Credentials**.
2. Enter the SMTP server hostname.
3. Enter the SMTP port.
4. Enter your email address.
5. Enter your SMTP App Password.
6. Click OK.

Example Gmail configuration:

```text
SMTP Host: smtp.gmail.com
SMTP Port: 587
```

Gmail generally requires an App Password with 2-Step Verification enabled.

**Security:** Never upload real email passwords, App Passwords, or other credentials to GitHub.

## Important Notes

- This project currently simulates enterprise email account administration.
- Generated company email addresses are demonstration addresses.
- Actual enterprise mailbox provisioning requires integration with an email provider's administrative API.
- Employee records are stored in memory and are lost when the application closes.
- SMTP verification checks server authentication but does not create mailboxes.

## Future Improvements

- MySQL database integration.
- Administrator login and authentication.
- Persistent employee records.
- Password encryption and secure credential management.
- Email sending functionality.
- Employee search and filtering.
- Edit employee account functionality.
- Integration with enterprise email administration APIs.
- Improved dashboard and reporting.

## Author

Developed as a Java application development project.

## License

This project is available for educational and learning purposes.