public class Faculty extends Employee{

    double officeHours;
    String rank;

    public Faculty(String name,String office,double salary,MyDate dateHired,double officeHours,String rank){

        super(name,office,salary,dateHired);
        this.officeHours=officeHours;
        this.rank=rank;
    }
    @Override
    public String toString(){
        return "Faculty: "+name;
    }

}
