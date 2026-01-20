public class Test {
    public void main(){


        MyDate date= new MyDate(2020,1,1);

        Person person=new Person("Yigit");

        Employee employee=new Employee("Tarık","A101",1000,date);

        Student student=new Student("Ahmet","Junior");

        Faculty faculty=new Faculty("Furkan","Migros",3000,date,8,"Dizici");

        Staff staff=new Staff("Ramazan","Şok",2000,date,"Kasiyer");

        System.out.println(person.toString());
        System.out.println(student.toString());
        System.out.println(employee.toString());
        System.out.println(faculty.toString());
        System.out.println(staff.toString());








    }
}
