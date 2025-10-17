# GradeTracker
GradeTracker is a Java-based student grade calculator that uses a Swing GUI to record marks, calculate total, percentage, and letter grades, and generate formatted report cards. It validates inputs and saves results with timestamps to text files, making academic record management simple and efficient.
Project Overview

//About project
The GradeTracker is a Java-based GUI application that allows users to input a student’s marks across subjects, calculates their total, percentage, and letter grade, then displays and saves the results to a text file. It’s a simple data-processing utility built using Java Swing for user interaction and File I/O for data persistence.

Main Features
Interactive UI: Built using JOptionPane dialogs for taking inputs and displaying results without using the console.

Validation: Ensures valid student names, numeric marks, and valid subject counts.

Computation Logic: Calculates total marks, percentage, and a letter grade based on academic standards.

Data Storage: Writes each student’s report to a .txt file with timestamps.

Formatted Output: Presents a professional, readable grade report both on-screen and in a saved file.

Technical Details
Language & Libraries: Core Java, using javax.swing.JOptionPane for GUI and java.io.FileWriter for file output.

Core Concepts Used:

Control structures: loops, if-else, try-catch

File handling: appending results to a text file with a timestamp-based filename

Exception handling: managing invalid input and file I/O errors gracefully

Utility classes: LocalDateTime and DateTimeFormatter for date-time formatting

Execution Flow
Display welcome message

Collect student name and number of subjects

Input subject marks (each validated to be between 0–100)

Compute:

Total = sum of all marks

Percentage = (total / (number of subjects * 100)) * 100

Grade based on percentage thresholds (A+, A, B, etc.)

Display grade report using JOptionPane

Save report in a text file (results_<date>.txt)

Example Use Case
If a student enters 5 subjects with marks 80, 90, 85, 75, 70,
the program calculates a total of 400, percentage 80%, and ass
