package net.globalneochain.CourseRegistrationSystem;

public class Course extends BaseCourse implements Comparable<Course> {

    // private field
    private int duration;

    // static final → common & fixed for all courses
    private static final int MAX_STUDENTS = 30;

    // Constructor
    public Course(int courseId, String courseName, int duration) {
        super(courseId, courseName);
        this.duration = duration;
    }

    // Getters only (no setters)
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getDuration() {
        return duration;
    }

    public static int getMaxStudents() {
        return MAX_STUDENTS;
    }

    // Used to remove duplicates (based on courseId)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;
        Course other = (Course) obj;
        return this.courseId == other.courseId;
    }

    @Override
    public int hashCode() {
        return courseId;
    }

    // Sorting based on courseId
    @Override
    public int compareTo(Course c) {
        return this.courseId - c.courseId;
    }

    // For printing object
    @Override
    public String toString() {
        return courseId + " - " + courseName + " (" + duration + " months)";
    }
}

