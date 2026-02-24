public class StudySession {
    Course course;
    double minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() {
        return course;
    }

    public double getMinutes() {
        return minutes;
    }

    public double hours(){
        return minutes /60;
    }

    public String toString(){
        return String.format("StudySession {course = %s, minutes=%d}", course, minutes);
    }
}
