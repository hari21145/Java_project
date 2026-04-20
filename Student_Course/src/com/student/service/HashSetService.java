package com.student.service;

import java.util.HashSet;
import com.student.model.Student;

public class HashSetService {

    public HashSet<Student> createSet() {
        HashSet<Student> set = new HashSet<>();

        set.add(new Student(1, "Hari", "Java"));
        set.add(new Student(2, "Ravi", "Python"));
        set.add(new Student(3, "Anu", "C++"));
        set.add(new Student(1, "Hari", "Java")); 

        return set;
    }

    public void display(HashSet<Student> set) {
        System.out.println("HashSet Students:");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}
    



