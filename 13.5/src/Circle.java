public class Circle extends GeometricObject  {

    double radius;

    public Circle(double radius){
        this.radius=radius;
    }
    @Override
    public double getArea(){
        return Math.PI*radius*radius;
    }

    @Override
    public String toString(){
        return "Daire YariCapi: "+radius+" \nAlanı: "+getArea();
    }
}
