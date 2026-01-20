import java.util.Scanner;

public class TestTriangle {
    public void main(){
        Scanner input=new Scanner(System.in);

        System.out.println("Ucgenin 3 kenarını girin ");
        double s1=input.nextDouble();
        double s2=input.nextDouble();
        double s3=input.nextDouble();

        Triangle triangle=new Triangle(s1,s2,s3);

        System.out.println("Renk giriniz: ");
        String color=input.next();

        System.out.println("Ucgen dolu mu? (true/false) ");
        boolean filled =input.nextBoolean();

        triangle.setColor(color);
        triangle.setFilled(filled);

        System.out.println(triangle.toString());
        System.out.println("Alan: "+ triangle.getArea());
        System.out.println("Cevre: "+ triangle.getPerimeter());
        System.out.println("Renk: "+ triangle.getColor());
        System.out.println("Dolu mu? : "+ triangle.isFilled());



    }


}
