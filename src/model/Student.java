package model;

import java.util.*;

public class Student implements Comparable<Student> {

    private int id;
    private String name;

    // subject -> marks
    private Map<String, Integer> subjectMarks;

    // unique subjects
    private Set<String> subjects;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.subjectMarks = new HashMap<>();
        this.subjects = new HashSet<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getSubjectMarks() {
        return subjectMarks;
    }

    public void addOrUpdateMarks(String subject, int marks) {
        subjectMarks.put(subject, marks);
        subjects.add(subject);
    }

    public double calculateAverage() {
        if (subjectMarks.isEmpty()) {
            return 0;
        }
        int sum = 0;

        for (int marks : subjectMarks.values()) {
            sum += marks;
        }
        return (double) sum / subjectMarks.size();
    }

    public String calculateGrade() {
        double avg = calculateAverage();

        if(avg >= 90) return "A";
        else if(avg >= 75) return "B";
        else if(avg >= 60) return "C";
        else return "D";
    }

    @Override
    public int compareTo(Student s) {
        return this.id - s.id;
    }

    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Marks: " + subjectMarks +
                ", Average: " + calculateAverage() +
                ", Grade: " + calculateGrade();
    }
}
