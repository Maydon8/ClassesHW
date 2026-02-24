import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CampusLifeApp {
    public static void main(String[] args) {
        Course PL = new Course("PL", "Miss Azhar", 4);
        Course DM = new Course("DM", "Mister Sherali", 4);
        Course Calculus = new Course("Calculus", "Mister Chebsi", 2);
        ArrayList<Course> courseList = new ArrayList<>(List.of(PL,DM, Calculus));

        AssignmentTask pl1 = new AssignmentTask("Classes 1", PL, 1, 1, true);
        AssignmentTask dm1 = new AssignmentTask("Proofs", DM, 1, 2, false);
        AssignmentTask calculus1 = new AssignmentTask("Integral", Calculus, 2, 2, true);
        AssignmentTask pl2 = new AssignmentTask("Classes 2", PL, 1, 1, false);
        ArrayList<AssignmentTask> AssignmentList = new ArrayList<>(List.of(pl1, dm1, calculus1, pl2));

        StudySession plSession1 =new StudySession(PL, 135);
        StudySession plSession2 =new StudySession(PL, 45);
        StudySession CalculusSession1 = new StudySession(Calculus, 90);
        StudySession CalculusSession2 = new StudySession(Calculus, 90);
        StudySession DMSession = new StudySession(DM, 90);
        ArrayList<StudySession> SessionsList = new ArrayList<>(List.of(plSession1, plSession2, CalculusSession1, CalculusSession2, DMSession));

        //All courses
        System.out.println("All courses: \n");
        for (Course i : courseList)
            System.out.println(i.toString()+"\n");

        //All Assignments
        System.out.println("All assignments: \n" );
        for (AssignmentTask i : AssignmentList){
            if (!i.isUrgent()) {
                System.out.println(i + "\n");
            }else System.out.println("\u001B[31m"+i+"\n \u001B[0m");
        }

        //total estimated hours
        int estHourSum = 0;
        for (AssignmentTask i : AssignmentList){
            if(!i.isCompleted())
                estHourSum+=i.getEstimatedHours();
        }
        System.out.println("Total estimated hours remaining: "+estHourSum+"\n");

        //Study time per course
        HashMap<String, Double> timePerCourse = new HashMap<>();
        double plTime = 0;
        double dmTime = 0;
        double calcTime = 0;
        for (StudySession i : SessionsList)
            if (i.getCourse() == PL){
                plTime+= i.hours();
            }else if(i.getCourse() == DM){
                dmTime+=i.hours();
            }else
                calcTime+=i.hours();
        timePerCourse.put(PL.getName(), plTime);
        timePerCourse.put(DM.getName(), dmTime);
        timePerCourse.put(Calculus.getName(), calcTime);

        for (Map.Entry<String, Double> i : timePerCourse.entrySet()){
            System.out.println("Time per courses: "+i+"\n");
        }

        //After updating assignment
        pl2.markCompleted();
        System.out.println(pl2);
        estHourSum = 0;
        for (AssignmentTask i : AssignmentList){
            if(!i.isCompleted())
                estHourSum+=i.getEstimatedHours();
        }
        System.out.println("Total estimated hours remaining: "+estHourSum+"\n");
    }
}
