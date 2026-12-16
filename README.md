# Assignment 1 — Object-Oriented Student Management System

## A. Project Overview
This project is a small Java console application that manages students and courses.
It demonstrates the core topics of the first weeks of the OOP course:

- **Data types, variables, conditions, loops and arrays** — used in all calculations (average GPA, totals, searching for max values).
- **Classes, objects, constructors, methods and fields** — `Student` and `Course` are separate classes with their own state and behaviour.
- **Encapsulation and data hiding** — all fields are `private` and can only be changed through getters/setters that validate input.
- **Composition** — a `Course` contains an array of `Student` objects.
- **Arrays of objects** — `Main` processes an array of five students with static helper methods.

## B. Class Descriptions

### Student
| Field | Type | Meaning |
|---|---|---|
| `name` | String | full name |
| `id` | String | student ID |
| `major` | String | academic program |
| `gpa` | double | current GPA (0.0–4.0) |
| `credits` | int | total earned credits |

- **Constructor** `Student(name, id, major)` — sets the given values and initializes `gpa = 0.0`, `credits = 0`.
- **Getters/setters** for all fields. Setters reject invalid data (empty strings, GPA outside 0–4, negative credits) with `IllegalArgumentException`.
- `addCredits(int c)` — increases credits (only positive values).
- `updateGPA(double newGPA)` — sets a new GPA using the validated setter.
- `isHonors()` — returns `true` if GPA ≥ 3.5.
- `toString()` — readable description of the student.

### Course
- **Fields:** `courseName`, `instructor`, `students[]` (array of `Student`).
- **Constructor** `Course(courseName, instructor, size)` — creates an empty array of the given size.
- `addStudent(Student s, int index)` — puts a student into the array; prints an error and returns `false` for an invalid index or `null` student.
- `courseAverageGPA()` — average GPA of enrolled students (empty slots are skipped).
- `highestCreditStudent()` — student with the most credits.
- `toString()` — course summary (name, instructor, enrolled count, average GPA).

**Composition:** `Course` *has* `Student` objects — the students are stored inside the course and the course uses their public methods (`getGpa()`, `getCredits()`) without touching private fields.

### Main (driver)
Creates five students, updates their GPA and credits, shows error handling, fills a `Course`, prints the highest-credit student and average GPA, and runs three static array methods:
- `Student getTopStudent(Student[] arr)` — highest GPA
- `int countHonors(Student[] arr)` — number of honors students
- `int totalCredits(Student[] arr)` — sum of credits

## C. How to Compile and Run
```bash
cd src
javac *.java
java Main
```

## D. Screenshots
Program output:

![Program output](docs/screenshots/output.png)

## E. Reflection
While working on this assignment I practiced designing classes from a specification and turning requirements into fields, constructors and methods. I learned how encapsulation works in practice: because every field is private, the only way to change a student's GPA or credits is through methods that check the data, so the object can never end up in an invalid state (for example, a GPA of 5.0 or negative credits). Working with an array of objects inside `Course` also showed how composition lets one class reuse another class's behaviour.

The main challenges were handling empty slots (`null`) in the student array when calculating averages and maximums, and deciding how to react to invalid indexes without crashing the program. OOP principles made the code easier to read and test: each class has one clear responsibility, and changes inside `Student` do not break `Course` or `Main` as long as the public methods stay the same.
