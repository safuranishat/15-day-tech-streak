public class StudentMarks {
    public static void main(String[] args) {

        int sub1Marks = 82;
        int sub2Marks = 91;
        int sub3Marks = 86;

        int totalMarks = sub1Marks + sub2Marks + sub3Marks;
        double averageMarks = totalMarks / 3.0;

        System.out.println("Subject 1: " + sub1Marks);
        System.out.println("Subject 2: " + sub2Marks);
        System.out.println("Subject 3: " + sub3Marks);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Marks: " + averageMarks);
    }
}
