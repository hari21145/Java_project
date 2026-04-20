package com.student.service;

import java.util.ArrayList;
import com.student.model.Student;

public class ArrayListService {
	
	 public ArrayList<Student> createList() {
	        ArrayList<Student> list = new ArrayList<>();

	        list.add(new Student(1, "Hari", "Java"));
	        list.add(new Student(2, "Ravi", "Python"));
	        list.add(new Student(3, "Anu", "C++"));
	        list.add(new Student(4, "Kiran", "JavaScript"));
	        list.add(new Student(5, "Meena", "Data Science"));

	        return list;
	    }

	    public void display(ArrayList<Student> list) {
	        System.out.println("ArrayList Students:");
	        for (Student s : list) {
	            System.out.println(s);
	        }
	    }
	}



