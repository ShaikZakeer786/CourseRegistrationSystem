package net.globalneochain.CourseRegistrationSystem;

public class BaseCourse {

    // protected → accessible in child class
    protected int courseId;
    protected String courseName;

    // Constructor
    public BaseCourse(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }
}

