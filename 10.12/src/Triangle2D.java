public class Triangle2D {


    double x1,y1;
    double x2,y2;
    double x3,y3;

    public Triangle2D(){
        this(0,0,1,1,2,5);
    }

    public Triangle2D(double x1, double y1,double x2,double y2, double x3, double y3){
        this.x1=x1;
        this.y1=y1;

        this.x2=x2;
        this.y2=y2;

        this.x3=x3;
        this.y3=y3;

    }

    double getArea(){
        return Math.abs(
                x1 * (y2 - y3) +
                        x2 * (y3 - y1) +
                        x3 * (y1 - y2)
        ) / 2.0;
    }
    double getPerimeter(){

        double side1 = Math.sqrt(
                (x2 - x1) * (x2 - x1) +
                        (y2 - y1) * (y2 - y1)
        );

        double side2 = Math.sqrt(
                (x3 - x2) * (x3 - x2) +
                        (y3 - y2) * (y3 - y2)
        );

        double side3 = Math.sqrt(
                (x1 - x3) * (x1 - x3) +
                        (y1 - y3) * (y1 - y3)
        );

        return side1 + side2 + side3;

    }

    public boolean contains(double x, double y) {

        Triangle2D t1 = new Triangle2D(x, y, x1, y1, x2, y2);
        Triangle2D t2 = new Triangle2D(x, y, x2, y2, x3, y3);
        Triangle2D t3 = new Triangle2D(x, y, x3, y3, x1, y1);

        double totalArea = getArea();
        double sumArea = t1.getArea() + t2.getArea() + t3.getArea();

        return Math.abs(totalArea - sumArea) < 1e-9;
    }
    public boolean contains(Triangle2D t) {
        return contains(t.x1, t.y1)
                && contains(t.x2, t.y2)
                && contains(t.x3, t.y3);
    }

    public boolean overlaps(Triangle2D t) {
        return contains(t.x1, t.y1)
                || contains(t.x2, t.y2)
                || contains(t.x3, t.y3)
                || t.contains(x1, y1)
                || t.contains(x2, y2)
                || t.contains(x3, y3);
    }



}
