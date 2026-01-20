import java.util.Date;
public class Employee extends Person{

    String office;
    double salary;
    private MyDate dateHired;

    public Employee(){
        super();
    }

    public Employee(String name,String office,double salary,MyDate dateHired){

        super(name);
        this.office=office;
        this.salary=salary;
        this.dateHired=dateHired;

    }


    @Override
    public String toString(){
        return "Çalışan: "+ name;
    }




}
