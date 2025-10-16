package com.gradetracker;
import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class GradeTracker {
	 public static void main(String[] args) {
	        // Display welcome message
	        JOptionPane.showMessageDialog(null, 
	            "Welcome to Student Grade Calculator!", 
	            "Grade Calculator", 
	            JOptionPane.INFORMATION_MESSAGE);
	        
	        // Get student name
	        String studentName = JOptionPane.showInputDialog(null, 
	            "Enter student name:", 
	            "Student Information", 
	            JOptionPane.QUESTION_MESSAGE);
	        
	        if (studentName == null || studentName.trim().isEmpty()) {
	            JOptionPane.showMessageDialog(null, "No name entered. Exiting...");
	            return;
	        }
	        
	        // Get number of subjects
	        String subjectsInput = JOptionPane.showInputDialog(null, 
	            "Enter number of subjects:", 
	            "Subject Count", 
	            JOptionPane.QUESTION_MESSAGE);
	        
	        if (subjectsInput == null) return;
	        
	        int numSubjects;
	        try {
	            numSubjects = Integer.parseInt(subjectsInput);
	            if (numSubjects <= 0) {
	                JOptionPane.showMessageDialog(null, "Please enter a positive number!");
	                return;
	            }
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(null, "Invalid input!");
	            return;
	        }
	        
	        // Get marks for each subject
	        double[] marks = new double[numSubjects];
	        for (int i = 0; i < numSubjects; i++) {
	            String markInput = JOptionPane.showInputDialog(null, 
	                String.format("Enter marks for Subject %d (0-100):", i + 1), 
	                "Subject Marks", 
	                JOptionPane.QUESTION_MESSAGE);
	            
	            if (markInput == null) return;
	            
	            try {
	                marks[i] = Double.parseDouble(markInput);
	                if (marks[i] < 0 || marks[i] > 100) {
	                    JOptionPane.showMessageDialog(null, "Marks must be between 0 and 100!");
	                    i--; // Retry this subject
	                }
	            } catch (NumberFormatException e) {
	                JOptionPane.showMessageDialog(null, "Invalid marks entered!");
	                i--; // Retry this subject
	            }
	        }
	        
	        // Calculate results
	        double total = calculateTotal(marks);
	        double percentage = calculatePercentage(total, numSubjects);
	        String letterGrade = getLetterGrade(percentage);
	        
	        // Display results
	        String resultMessage = formatResults(studentName, marks, total, percentage, letterGrade);
	        JOptionPane.showMessageDialog(null, resultMessage, "Student Result", JOptionPane.INFORMATION_MESSAGE);
	        
	        // Save to file
	        saveToFile(studentName, marks, total, percentage, letterGrade);
	        
	        JOptionPane.showMessageDialog(null, "Results saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
	    }
	    
	    // Calculate total marks
	    public static double calculateTotal(double[] marks) {
	        double sum = 0;
	        for (double mark : marks) {
	            sum += mark;
	        }
	        return sum;
	    }
	    
	    // Calculate percentage
	    public static double calculatePercentage(double total, int numSubjects) {
	        return (total / (numSubjects * 100)) * 100;
	    }
	    
	    // Determine letter grade based on percentage
	    public static String getLetterGrade(double percentage) {
	        if (percentage >= 90) return "A+";
	        else if (percentage >= 80) return "A";
	        else if (percentage >= 70) return "B";
	        else if (percentage >= 60) return "C";
	        else if (percentage >= 50) return "D";
	        else return "F";
	    }
	    
	    // Format results as a string
	    public static String formatResults(String name, double[] marks, double total, double percentage, String grade) {
	        StringBuilder sb = new StringBuilder();
	        sb.append("=== STUDENT REPORT CARD ===\n\n");
	        sb.append(String.format("Student Name: %s\n\n", name));
	        sb.append("Subject-wise Marks:\n");
	        
	        for (int i = 0; i < marks.length; i++) {
	            sb.append(String.format("Subject %d: %.2f\n", i + 1, marks[i]));
	        }
	        
	        sb.append(String.format("\nTotal Marks: %.2f / %.2f\n", total, marks.length * 100.0));
	        sb.append(String.format("Percentage: %.2f%%\n", percentage));
	        sb.append(String.format("Letter Grade: %s\n", grade));
	        
	        return sb.toString();
	    }
	    
	    // Save results to file
	    public static void saveToFile(String name, double[] marks, double total, double percentage, String grade) {
	        // Generate filename with current date
	        LocalDateTime now = LocalDateTime.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        String filename = "results_" + now.format(formatter) + ".txt";
	        
	        try (FileWriter writer = new FileWriter(filename, true)) {
	            writer.write("=".repeat(50) + "\n");
	            writer.write(String.format("Date & Time: %s\n", 
	                now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))));
	            writer.write(String.format("Student Name: %s\n", name));
	            writer.write(String.format("Number of Subjects: %d\n\n", marks.length));
	            
	            writer.write("Subject-wise Marks:\n");
	            for (int i = 0; i < marks.length; i++) {
	                writer.write(String.format("  Subject %d: %.2f\n", i + 1, marks[i]));
	            }
	            
	            writer.write(String.format("\nTotal Marks: %.2f / %.2f\n", total, marks.length * 100.0));
	            writer.write(String.format("Percentage: %.2f%%\n", percentage));
	            writer.write(String.format("Letter Grade: %s\n", grade));
	            writer.write("=".repeat(50) + "\n\n");
	            
	        } catch (IOException e) {
	            JOptionPane.showMessageDialog(null, 
	                "Error saving file: " + e.getMessage(), 
	                "Error", 
	                JOptionPane.ERROR_MESSAGE);
	        }
	    }


}
