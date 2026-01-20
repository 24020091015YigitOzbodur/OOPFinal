public class Course {

    private String courseName;
    private String[] students=new String[100];
    private int numberOfStudents=0;

    public Course(String courseName){
        this.courseName= courseName;
    }

    public void addStudent(String student){

        if (numberOfStudents==students.length){
            String[] newStudents=new String[students.length * 2];
        for(int i =0;i<students.length;i++){
            newStudents[i]=students[i];
        }
        students=newStudents;
        }

        students[numberOfStudents]=student;
        numberOfStudents++;
    }

    public String[] getStudents(){
        String[] result=new String[numberOfStudents];
        for(int i=0;i<numberOfStudents;i++){
            result[i]= students[i];
        }
        return result;
    }


    public int getNumberOfStudents(){
        return numberOfStudents;
    }

    public String getCourseName(){
        return courseName;
    }

    public void dropStudent(String student){
        int index=-1;
        for (int i=0;i<numberOfStudents;i++){
            if(students[i].equals(student)){
                index=1;
                break;
            }
        }
        if(index==-1){
            return;
        }
        for (int i= index;i< numberOfStudents-1;i++){
            students[i]=students[i+1];
        }
        students[numberOfStudents - 1] = null;
        numberOfStudents--;
    }
    public void clear(){
        for(int i=0;i<numberOfStudents;i++){
            students[i]=null;
        }
        numberOfStudents=0;
    }

}
