public class DecisionDemo {
    public static void main(String[] args) {

        int marks = 96;
        int attendance = 91;
        boolean feesPaid = true;
        String grade = "A";

        // if, else if and else
        if (marks >= 90) {
            System.out.println("Excellent!");
        } else if (marks >= 70) {
            System.out.println("Good performance!");
        } else {
            System.out.println("Keep practising!");
        }

        // AND (&&), OR (||), NOT (!)
        if (marks >= 75 && attendance >= 75) {
            System.out.println("Eligible for certificate.");
        }

        if (marks >= 90 || attendance >= 90) {
            System.out.println("High achiever!");
        }

        if (!feesPaid) {
            System.out.println("Please pay your fees.");
        } else {
            System.out.println("Fees paid.");
        }

        // Comparing primitive values
        if (marks == 96) {
            System.out.println("Marks are 96.");
        }

        // Comparing Strings using equals()
        if (grade.equals("A")) {
            System.out.println("Grade A student.");
        }

        // switch statement
        switch (grade) {
            case "A":
                System.out.println("Excellent grade!");
                break;
            case "B":
                System.out.println("Good grade!");
                break;
            case "C":
                System.out.println("Average grade!");
                break;
            default:
                System.out.println("Grade not available.");
        }
    }
}