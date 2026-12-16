/**
 * Course holds an array of Student objects (composition: a Course "has" Students).
 */
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    /** Inserts a student at the given index. Returns false if the index or student is invalid. */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add null student");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-" + (students.length - 1) + ")");
            return false;
        }
        students[index] = s;
        return true;
    }

    /** Average GPA of all enrolled (non-null) students. */
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** Student with the maximum number of credits, or null if the course is empty. */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    private int enrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return String.format("Course{name='%s', instructor='%s', enrolled=%d/%d, averageGPA=%.2f}",
                courseName, instructor, enrolledCount(), students.length, courseAverageGPA());
    }
}
