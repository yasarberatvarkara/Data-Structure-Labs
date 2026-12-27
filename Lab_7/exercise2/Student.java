/*
 * CENG201 - Lab 7
 * Student Name: Yaşar Berat Varkara
 * Student ID: 230446011
 * Lab Date: 27.12.2026
 */
package exercise2;
class Student {
    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
