package net.globalneochain.CourseRegistrationSystem;

import java.util.*;

public class CourseService {

    // Q1: Add courses (with duplicates)
    public List<Course> addCourses() {
        List<Course> list = new ArrayList<>();

        list.add(new Course(101, "Java Full-stack", 12));
        list.add(new Course(102, "Python machine learning",8));
        list.add(new Course(103, "azure", 6));
        list.add(new Course(101, "Java Full-stack", 12)); // duplicate
        list.add(new Course(104, "Devops", 12));

        return list;
    }

    // Q2: Remove duplicates using Set
    public Set<Course> removeDuplicateCourses(List<Course> list) {
        return new HashSet<>(list);
    }

    // Q3: Sort courses using Comparable
    public List<Course> sortCourses(Set<Course> set) {
        List<Course> sortedList = new ArrayList<>(set);
        Collections.sort(sortedList);
        return sortedList;
    }

    // Q4: Store in LinkedHashMap (insertion order)
    public Map<Integer, Course> storeInLinkedHashMap(List<Course> list) {
        Map<Integer, Course> map = new LinkedHashMap<>();
        for (Course c : list) {
            map.put(c.getCourseId(), c);
        }
        return map;
    }

    // Q5: Store in TreeMap (sorted)
    public Map<Integer, Course> storeInTreeMap(List<Course> list) {
        Map<Integer, Course> map = new TreeMap<>();
        for (Course c : list) {
            map.put(c.getCourseId(), c);
        }
        return map;
    }

    // Q6: Retrieve course by ID
    public Course getCourseById(Map<Integer, Course> map, int id) {
        return map.get(id);
    }

    // Q7: Explain static final usage
    public void explainStaticFinalUsage() {
        System.out.println("MAX_STUDENTS is static because it is common for all courses.");
        System.out.println("MAX_STUDENTS is final because the value should not change.");
    }
}

