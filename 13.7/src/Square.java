public class Square extends GeometricObject implements Colorable{

    double side;

    public Square(double side){
        this.side=side;
    }
    @Override
    public double getArea(){
        return side*side;
    }
    @Override
    public void howToColor(){
        System.out.println("4 kenarada renk ver");
    }
    @Override
    public String toString(){
        return "kare kenarı: "+side+" Alanı: "+getArea();
    }

}
