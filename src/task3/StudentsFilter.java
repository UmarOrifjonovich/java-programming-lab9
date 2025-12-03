package task3;

import java.io.*;

public class StudentsFilter {
    public static void main(String[] args) {

        String inputFile = "studentsGroup4.txt";
        String outputFile = "studentsWith5.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.trim().split("\\s+");
                String grade = parts[parts.length - 1];

                if (grade.equals("5")) {
                    writer.write(line);
                    writer.newLine();
                }
            }

            System.out.println("studentsWith5.txt file created successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
