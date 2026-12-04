import java.util.Scanner;

public class StudentMarksManager {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String anotherStudent;

        do {
            System.out.print("Enter the student's name: ");
            String name = input.nextLine();

            int mathsMarks = readMarks(input, "Maths");
            int hindiMarks = readMarks(input, "Hindi");
            int englishMarks = readMarks(input, "English");
            double average = calculateAverage(mathsMarks, hindiMarks, englishMarks);
            int total = mathsMarks + hindiMarks + englishMarks;
            String grade = calculateGrade(average);

            System.out.println("\nStudent result report");
            System.out.println("Name: " + name);
            System.out.println("Maths marks: " + mathsMarks);
            System.out.println("Hindi marks: " + hindiMarks);
            System.out.println("English marks: " + englishMarks);
            System.out.println("Total marks: " + total);
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grade);

            input.nextLine();
            System.out.print("\nWould you like to enter another student's details? (yes/no): ");
            anotherStudent = input.nextLine();
        } while (anotherStudent.equalsIgnoreCase("yes"));

        System.out.println("Thank you for using Student Marks Manager.");
        input.close();
    }

    public static double calculateAverage(int maths, int hindi, int english) {
        return (maths + hindi + english) / 3.0;
    }

    public static String calculateGrade(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static int readMarks(Scanner input, String subject) {
        int marks;

        do {
            System.out.print("Enter " + subject + " marks (0-100): ");
            marks = input.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Please enter a value between 0 and 100.");
            }
        } while (marks < 0 || marks > 100);

        return marks;
    }
}
