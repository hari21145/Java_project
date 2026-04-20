package com.student.main;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;

import com.student.model.Student;
import com.student.service.*;

public class MainApp {

    public static void main(String[] args) {

        // ArrayList
        ArrayListService arrayService = new ArrayListService();
        ArrayList<Student> list = arrayService.createList();
        arrayService.display(list);

        // Duplicate handling
        DuplicateService duplicateService = new DuplicateService();
        duplicateService.addStudent(list, new Student(2, "Duplicate", "Java"));

        // LinkedList
        LinkedListService linkedService = new LinkedListService();
        LinkedList<Student> linkedList = linkedService.convert(list);
        linkedService.modifyList(linkedList);

        // HashSet
        HashSetService hashSetService = new HashSetService();
        HashSet<Student> hashSet = hashSetService.createSet();
        hashSetService.display(hashSet);

        // LinkedHashSet
        LinkedHashSetService linkedHashSetService = new LinkedHashSetService();
        LinkedHashSet<Student> linkedHashSet = linkedHashSetService.createSet();
        linkedHashSetService.display(linkedHashSet);

        // Iterator
        IteratorService iteratorService = new IteratorService();
        iteratorService.traverse(hashSet);
    }
}




