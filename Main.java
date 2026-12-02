class Student {
    String name;
    int score;

    // Constructor to initialize the object
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Method using if-else to determine grade
    public String calculateGrade() {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else {
            return "F";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating objects without terminal input
        Student student1 = new Student("Alice", 85);
        // Direct instantiation:
        Student s1 = new Student("Alice", 85);
        Student s2 = new Student("Bob", 62);

        System.out.println(s1.name + " got grade: " + s1.calculateGrade()); // Output: B
        System.out.println(s2.name + " got grade: " + s2.calculateGrade()); // Output: F
    }
}

