import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    TrainingModule trainingModule; // Has-a relationship

    // Default constructor
    public Employee() {
        this(0, "Unknown", "Not Assigned", new TrainingModule("No Module", 0));
    }

    // Parameterized constructor
    public Employee(int id, String name, String department, TrainingModule trainingModule) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.trainingModule = trainingModule;
    }

    void showDetails() {
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + department);
    }

    // Overloaded methods
    int calculateBonus(int base) {
        return base / 10; // 10% of base
    }

    int calculateBonus(int base, int rating) {
        return (base / 10) * rating / 5; // Bonus increases with rating
    }

    // Method to read employee details
    void readDetails(Scanner sc) {
        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        String idStr = sc.nextLine();
        if (EmployeeUtils.validateID(idStr)) {
            id = Integer.parseInt(idStr);
        } else {
            System.out.println("Invalid ID format! Setting ID to 0.");
            id = 0;
        }

        System.out.print("Enter Department: ");
        department = sc.nextLine();
    }
}

class TrainingModule {
    String title;
    int durationInHrs;

    public TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    @Override
    public String toString() {
        return "Training Module: " + title + " | Duration: " + durationInHrs + " hrs";
    }
}

class EmployeeUtils {
    static boolean validateID(String idStr) {
        return idStr.matches("\\d{5}"); // exactly 5 digits
    }
}

class StringAnalyzer {
    static void analyze(Scanner sc) {
        System.out.print("\nEnter a sentence: ");
        String sentence = sc.nextLine();

        // Reverse using StringBuilder
        StringBuilder sb = new StringBuilder(sentence);
        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + sb.reverse());

        // String vs StringBuilder vs StringBuffer mutability:
        // String is immutable, StringBuilder & StringBuffer are mutable.

        // Sample string methods
        String str1 = "HDFC";
        String str2 = "hdfc";
        System.out.println("\nString Comparison: " + str1 + " equals " + str2 + " → " + str1.equals(str2));
        System.out.println("String Comparison: " + str1 + " compareTo HDFC → " + str1.compareTo("HDFC"));
        System.out.println("charAt(1) of HDFC: " + str1.charAt(1));
        System.out.println("substring(1,3) of HDFC: " + str1.substring(1, 3));
        System.out.println("indexOf('D') in HDFC: " + str1.indexOf('D'));
    }
}

public class HDFCTrainingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Employee input & details
        Employee emp = new Employee();
        emp.readDetails(sc);

        // Assign training module
        emp.trainingModule = new TrainingModule("Java Basics", 10);

        System.out.println("\nEmployee Info:");
        emp.showDetails();
        System.out.println("Valid ID: " + EmployeeUtils.validateID(String.valueOf(emp.id)));
        System.out.println(emp.trainingModule);

        // Bonus calculations
        System.out.println("\nBonus (base 5000): " + emp.calculateBonus(5000));
        System.out.println("Bonus (base 5000, rating 5): " + emp.calculateBonus(5000, 5));

        // String analyzer
        StringAnalyzer.analyze(sc);

        // 1D Array scores
        System.out.print("\nEnter number of training scores: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        int sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;

        System.out.println("Enter " + n + " scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
            sum += scores[i];
            if (scores[i] > max) max = scores[i];
            if (scores[i] < min) min = scores[i];
        }
        double avg = (double) sum / n;
        System.out.println("Average: " + avg + " | Max: " + max + " | Min: " + min);

        // 2D Array multiplication table
        System.out.println("\nMultiplication Table:");
        int[][] table = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                table[i][j] = (i + 1) * (j + 1);
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }

        // Command-line args sum
        if (args.length == 3) {
            try {
                int argSum = Integer.parseInt(args[0]) + Integer.parseInt(args[1]) + Integer.parseInt(args[2]);
                System.out.println("\nSum from args: " + argSum);
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid command-line arguments!");
            }
        } else {
            System.out.println("\nPlease pass exactly 3 integers as command-line arguments to see sum.");
        }

        sc.close();
    }
}
