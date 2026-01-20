public class Staff extends Employee{

    String title;

    public Staff(String name,String office,double salary,MyDate dateHired, String title){
        super(name,office,salary,dateHired);
        this.title=title;

    }

    @Override
    public String toString(){
        return "kadro: "+name;
    }
}
