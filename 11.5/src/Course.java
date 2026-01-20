import java.util.ArrayList;

public class Course {


    String courseName;
    ArrayList<String> students;

    public Course(String courseName){
        this.courseName=courseName;
        students=new ArrayList<>();
    }
    public void addStudent(String student){
        students.add(student);

    }
    public void removeStudent(String student){
        students.remove(student);
    }

    public int getNumberOfStudents(){
        return students.size();
    }

    public ArrayList<String>getStudents(){
        return students;
    }




}
