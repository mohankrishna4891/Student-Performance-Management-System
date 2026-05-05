package service;

import model.Student;
import exception.*;

import java.util.*;

public class StudentService {

    private Map<Integer, Student> studentMap = new HashMap<>();

    // Add Student
    public void addStudent(int id, String name) throws DuplicateStudentException {

        if(studentMap.containsKey(id)) {
            throw new DuplicateStudentException("Student ID already exists");
        }

        studentMap.put(id, new Student(id, name));
        System.out.println("Student added successfully!");
    }

    // Add marks
    public void addMarks(int id, String subject, int marks) throws InvalidMarksException {

        if(marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks should be between 0 and 100");
        }

        Student student = studentMap.get(id);

        if(student == null) {
            System.out.println("Student not found");
            return;
        }

        student.addOrUpdateMarks(subject, marks);
        System.out.println("Marks updated successfully!");
    }

    // View student
    public void viewStudent(int id) {
        Student student = studentMap.get(id);

        if(student == null) {
            System.out.println("Student not found");
        } else {
            System.out.println(student);
        }
    }

    // Delete student using iterator
    public void deleteStudent(int id) {

        Iterator<Map.Entry<Integer, Student>> iterator =
                studentMap.entrySet().iterator();

        while(iterator.hasNext()) {
            Map.Entry<Integer, Student> entry = iterator.next();
            if(entry.getKey() == id) {
                iterator.remove();
                System.out.println("Student deleted successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    // Search student
    public void searchStudent(int id) {
        viewStudent(id);
    }

    // Sort by ID
    public void sortById() {
        List<Student> list = new ArrayList<>(studentMap.values());
        Collections.sort(list);

        for(Student s : list) {
            System.out.println(s);
        }
    }

    // Sort by Name
    public void sortByName() {
        List<Student> list = new ArrayList<>(studentMap.values());
        list.sort((a,b) -> a.getName().compareTo(b.getName()));

        for(Student s : list) {
            System.out.println(s);
        }
    }

    // Sort by Average Marks
    public void sortByAverage() {
        List<Student> list = new ArrayList<>(studentMap.values());
        list.sort((a,b) ->
                Double.compare(b.calculateAverage(), a.calculateAverage()));

        for(Student s : list) {
            System.out.println(s);
        }
    }

    // Top performers
    public void topPerformers(int n) {
        PriorityQueue<Student> pq =
                new PriorityQueue<>(
                        (a,b) -> Double.compare(
                                                b.calculateAverage(),
                                                a.calculateAverage()
                        )
                );
        pq.addAll(studentMap.values());

        for (int i = 0; i < n && !pq.isEmpty(); i++) {
            System.out.println(pq.poll());
        }
    }

    public void viewAllStudents() {
        if(studentMap.isEmpty()) {
            System.out.println("No students available");
            return;
        }
        for(Student s : studentMap.values()) {
            System.out.println(s);
        }
    }
}
