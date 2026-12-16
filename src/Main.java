/**
 * Driver program: creates students, modifies them, builds a course
 * and runs array-processing tasks.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("===== 1. Creating students =====");
        Student[] students = {
                new Student("Aruzhan Bekova", "S001", "Software Engineering"),
                new Student("Dias Nurlanov", "S002", "Computer Science"),
                new Student("Aliya Seitkali", "S003", "Cybersecurity"),
                new Student("Timur Akhmetov", "S004", "Data Science"),
                new Student("Madina Omarova", "S005", "Software Engineering")
        };
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\n===== 2. Updating GPA and credits =====");
        double[] gpas = {3.8, 3.2, 3.6, 2.9, 3.9};
        int[] credits = {60, 75, 45, 90, 30};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            System.out.println(students[i]);
        }

        System.out.println("\n===== 3. Error handling =====");
        try {
            students[0].updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
        try {
            students[1].addCredits(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println("\n===== 4. Course =====");
        Course oop = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 5);
        for (int i = 0; i < students.length; i++) {
            oop.addStudent(students[i], i);
        }
        oop.addStudent(students[0], 10); // invalid index demo
        System.out.println(oop);
        System.out.println("Highest-credit student: " + oop.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", oop.courseAverageGPA());

        System.out.println("\n===== 5. Array processing =====");
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
