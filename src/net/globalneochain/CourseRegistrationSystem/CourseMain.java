package net.globalneochain.CourseRegistrationSystem;

import java.util.*;

public class CourseMain {

    public static void main(String[] args) {

        CourseService service = new CourseService();

        // Q1
        List<Course> courseList = service.addCourses();
        System.out.println("All Courses (With Duplicates):");
        courseList.forEach(System.out::println);

        // Q2
        Set<Course> uniqueCourses = service.removeDuplicateCourses(courseList);
        System.out.println("\nAfter Removing Duplicates:");
        uniqueCourses.forEach(System.out::println);

        // Q3
        List<Course> sortedCourses = service.sortCourses(uniqueCourses);
        System.out.println("\nSorted Courses:");
        sortedCourses.forEach(System.out::println);

        // Q4
        Map<Integer, Course> linkedMap = service.storeInLinkedHashMap(courseList);
        System.out.println("\nLinkedHashMap (Insertion Order):");
        linkedMap.forEach((k, v) -> System.out.println(v));

        // Q5
        Map<Integer, Course> treeMap = service.storeInTreeMap(courseList);
        System.out.println("\nTreeMap (Sorted by Course ID):");
        treeMap.forEach((k, v) -> System.out.println(v));

        // Q6
        System.out.println("\nGet Course By ID 102:");
        System.out.println(service.getCourseById(treeMap, 102));

        // Q7
        System.out.println("\nStatic Final Explanation:");
        service.explainStaticFinalUsage();
    }
}
