public class Course{
    private String name;
    private String instructor;
    private int credits;

    Course(String name, String instructor, int credits){
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    String getName(){
        return name;
    }

    String getInstructor(){
        return instructor;
    }

    int getCredits(){
        return credits;
    }

    @Override
    public String toString(){
        return "Course {name=" + name + ", instructor="+instructor +", credits=" +credits+"}";
    }
}
