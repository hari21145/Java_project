package com.student.service;

import java.util.ArrayList;
import java.util.LinkedList;
import com.student.model.Student;

	public class LinkedListService {

	    public LinkedList<Student> convert(ArrayList<Student> list) {
	        return new LinkedList<>(list);
	    }

	    public void modifyList(LinkedList<Student> linkedList) {
	        linkedList.addFirst(new Student(100, "NewStudent", "AI"));
	        linkedList.removeLast();

	        System.out.println("LinkedList after modifications:");
	        for (Student s : linkedList) {
	            System.out.println(s);
	        }
	    }
	}

