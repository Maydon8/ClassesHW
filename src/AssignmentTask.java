public class AssignmentTask {
    String title;
    Course course;
    int estimatedHours;
    int daysUntilDue;
    boolean completed;

    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue, boolean completed) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public boolean isCompleted() {
        return completed;
    }

    void markCompleted(){
        completed = true;
    }

    //boolean isUrgent() returns true if daysUntilDue <= 2 and !completed.
    boolean isUrgent() {
        return daysUntilDue <= 2 & !completed;
    }

    @Override
    public String toString() {
        return "AssignmentTask{title = "+ title +
                ", course= "+ course.getName() +
                ", estHours= " + estimatedHours +
                ", dueIn= " + daysUntilDue +
                ", completed= " +completed+
                '}';
    }
}
