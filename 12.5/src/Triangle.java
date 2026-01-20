import java.util.Date;

public class Triangle extends GeometricObject {

    private double side1=1.0;
    private double side2=1.0;
    private double side3=1.0;


    public Triangle(){
    }

    public Triangle(double side1,double side2,double side3 ) throws IllegalTriangleException {

                if(side1+side2<=side3 ||
                side1+side3<=side2 ||
                side2+side3<=side1){

                throw new IllegalTriangleException(
                        "iki kenarın toplamı üçüncü kenardan büyük olmak zorundadır");
            }
            this.side1 = side1;
            this.side2 = side2;
            this.side3 = side3;
            }

    public double getArea(){
        double s = getPerimeter() / 2;
        return Math.sqrt(
                s * (s - side1) * (s - side2) * (s - side3)
        );
    }

    public double getPerimeter(){
        return side1+side2+side3;
    }

    @Override
    public String toString(){
        return "Ucgen: 1. kenar = " + side1+
                "2. kenar= " + side2+
                "3. kenar= " + side3;
    }







}
