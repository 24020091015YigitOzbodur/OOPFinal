public class Student extends Person {

    public static final String FRESHMAN = "freshman";
    public static final String SOPHOMORE = "sophomore";
    public static final String JUNIOR = "junior";
    public static final String SENIOR = "senior";

    private String status;

    public Student(String name,String status){
        this.name=name;
        this.status=status;

    }
    @Override
    public String toString(){
        return "Student: "+name;
    }
}
