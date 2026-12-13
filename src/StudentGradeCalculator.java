import java.util.Scanner;

public class StudentGradeCalculator {

    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        int java, python, maths, english, science;

        do {
            System.out.print("Enter Java marks: ");
            java = sc.nextInt();

            if (!isValidMarks(java)) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
        } while (!isValidMarks(java));

        do {
            System.out.print("Enter Python marks: ");
            python = sc.nextInt();

            if (!isValidMarks(python)) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
        } while (!isValidMarks(python));

        do {
            System.out.print("Enter Maths marks: ");
            maths = sc.nextInt();

            if (!isValidMarks(maths)) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
        } while (!isValidMarks(maths));

        do {
            System.out.print("Enter English marks: ");
            english = sc.nextInt();

            if (!isValidMarks(english)) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
        } while (!isValidMarks(english));

        do {
            System.out.print("Enter Science marks: ");
            science = sc.nextInt();

            if (!isValidMarks(science)) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
        } while (!isValidMarks(science));

        int total = java + python + maths + english + science;

        double percentage = total / 5.0;

        String grade;

        if (percentage >= 90) {
            grade = "A";
        } else if (percentage >= 80) {
            grade = "B";
        } else if (percentage >= 70) {
            grade = "C";
        } else if (percentage >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n===== STUDENT RESULT =====");

        System.out.println("Java Marks: " + java);
        System.out.println("Python Marks: " + python);
        System.out.println("Maths Marks: " + maths);
        System.out.println("English Marks: " + english);
        System.out.println("Science Marks: " + science);

        System.out.println("--------------------------");

        System.out.println("Total Marks: " + total + "/500");
        System.out.println("Average Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        System.out.println("==========================");

        sc.close();
    }
}