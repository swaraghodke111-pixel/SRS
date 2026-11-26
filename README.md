# SRS
Student Registration System
Student Registration System
A desktop-based Student Registration System developed using Java
Swing. The application provides a graphical interface for entering
student details and managing registered student records.
Project Information
- Project name: Student Registration System
- Programming language: Java
- GUI technology: Java Swing
- External libraries: None
- Database: Not used; records are stored temporarily in memory
  while the application is running.
Features
- Register a student with the following details:
  - Student ID
  - Full name
  - Age
  - Gender
  - Email address
  - Phone number
  - Course
- Display registered students in a table.
- Search for a student using their Student ID.
- Delete the selected student record.
- Clear the registration form.
- Validate required fields, age, email format, phone number, and
  duplicate Student IDs.
- Display success and error messages.
Requirements
- Java Development Kit (JDK) installed.
- A terminal or command prompt.
- Any Java-compatible editor or IDE, such as VS Code, IntelliJ IDEA,
  or NetBeans.
  How to Use
1. Enter a unique Student ID.
2. Enter the student's full name and age.
3. Select the student's gender and course.
4. Enter a valid email address.
5. Enter a 10-digit phone number.
6. Click Register Student to add the record to the table.
7. To find a student, enter their ID in the search field and click
   Search ID.
8. To remove a record, select its row in the table and click Delete
   Selected.
9. Click Clear Form to reset the registration fields.
Validation Rules
- All registration fields must be filled in.
- Student IDs must be unique.
- Age must be a number greater than 0 and no greater than 120.
- Email must have a valid basic email format.
- Phone number must contain exactly 10 digits.
Important Note About Data Storage
This version uses an ArrayList and a Swing table model to keep student
records in memory. Records are not saved permanently. All registered
records are lost when the application is closed. A future version could
add Java file handling or a database for permanent storage.
Concepts Demonstrated
- Java classes and objects
- Java Swing components (JFrame, JPanel, JLabel, JTextField,
  JComboBox, JButton, and JTable)
- Event handling with action listeners
- ArrayList
- Input validation and exception handling
- Table model operations
- Dialog boxes using JOptionPane
Author
Swaranjali Ghodke, S.Y Btech, IT2128, Zeal College of Engineering.
License
This project is intended for educational and academic use.
