public class Rectangle extends GeometricObject {

    double width;
    double height;

    public Rectangle(double width,double height){
        this.width=width;
        this.height=height;

    }
    @Override
    public double getArea(){
        return width*height;
    }
    public String toString(){
        return "Dörtgenin genişliği: "+width+" \nYuksekliği: "+height+" \nAlanı: "+getArea();
    }


}
