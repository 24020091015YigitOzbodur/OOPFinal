import java.util.Scanner;

public class TestTriangle {
    public static void main(String [] args){


        Scanner input=new Scanner(System.in);

        try{
            System.out.println(" 3 kenar giriniz");

            double s1=input.nextDouble();
            double s2=input.nextDouble();
            double s3=input.nextDouble();

            Triangle triangle=new Triangle(s1,s2,s3);

            System.out.println(triangle);
            System.out.println("Alan: "+triangle.getArea());
            System.out.println("Çevre: "+triangle.getPerimeter());
        }
        catch(IllegalTriangleException ex){
            System.out.println(ex.getMessage());
        }
    }
}
