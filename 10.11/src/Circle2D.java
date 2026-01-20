public class Circle2D {

    double x,y;
    double radius;

    public Circle2D(){
        this(0,0,1);
    }
    public Circle2D(double x, double y, double radius){
        this.x=x;
        this.y=y;
        this.radius=radius;
    }
    public double getPerimeter(){
        return  2 * Math.PI * radius;
    }
    public double getArea(){
       return Math.PI * radius * radius;
    }
    public boolean contains(double x, double y){
        double distance= Math.sqrt(
                (x-this.x)*(x-this.x)+
                        (y-this.y)*(y-this.y)
        );
        return distance <= radius;
    }
    public boolean contains(Circle2D circle){
        double distance = Math.sqrt(
                (circle.x - this.x) * (circle.x - this.x) +
                        (circle.y - this.y) * (circle.y - this.y)
        );
        return distance + circle.radius <= this.radius;
    }
    public boolean overlaps(Circle2D circle){
        double distance=Math.sqrt(
                (circle.x - this.x) * (circle.x - this.x) +
                        (circle.y - this.y) * (circle.y - this.y)
        );
        return distance < this.radius + circle.radius;
    }
}
