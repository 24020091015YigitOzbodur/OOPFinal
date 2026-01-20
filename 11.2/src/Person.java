public class Person {

    protected String name;
    protected String address;
    protected String phoneNumber;
    protected String email;

    public Person(){

    }

    public Person(String name){
        this.name=name;
    }

    @Override
    public String toString(){
        return "Person: "+name;
    }

}
