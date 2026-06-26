public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    private String teacher;

    public Course(String courseId, String courseName, int credits, String teacher) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.teacher = teacher;
    }

    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public int getCredits() { return credits; }
    public String getTeacher() { return teacher; }

    @Override
    public String toString() {
        return "Course{id='" + courseId + "', name='" + courseName + "', credits=" + credits + "}";
    }
}
