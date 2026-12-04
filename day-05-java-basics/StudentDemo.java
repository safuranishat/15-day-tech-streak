class Student {

    private String name;
    private int age;

    // Constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method
    public void introduce() {
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
    }

    // Getter method
    public String getName() {
        return name;
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student s1 = new Student("Safura", 20);
        Student s2 = new Student("Safa", 21);

        s1.introduce();
        s2.introduce();

        System.out.println("Student name: " + s1.getName());
    }
}
