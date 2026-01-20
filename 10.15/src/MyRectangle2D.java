public class MyRectangle2D {

    double x,y;
    double width;
    double height;

    public MyRectangle2D(){
        this(0, 0, 1, 1);
    }
    public MyRectangle2D(double x, double y, double width, double height){
        this.x=x;
        this.y=y;
        this.width=width;
        this.height=height;
    }
    public double getArea(){
        return width*height;
    }
    public double getPerimeter(){
        return 2* (width+height);
    }
    public boolean contains(double px, double py){
        double left = x - width / 2;
        double right = x + width / 2;
        double bottom = y - height / 2;
        double top = y + height / 2;

        return px >= left && px <= right && py >= bottom && py <= top;

    }
    public boolean contains(MyRectangle2D r){
        double rLeft = r.x - r.width / 2;
        double rRight = r.x + r.width / 2;
        double rBottom = r.y - r.height / 2;
        double rTop = r.y + r.height / 2;

        return contains(rLeft, rBottom)
                && contains(rLeft, rTop)
                && contains(rRight, rBottom)
                && contains(rRight, rTop);
    }

    public boolean overlaps(MyRectangle2D r){

        double left = x - width / 2;
        double right = x + width / 2;
        double bottom = y - height / 2;
        double top = y + height / 2;

        double rLeft = r.x - r.width / 2;
        double rRight = r.x + r.width / 2;
        double rBottom = r.y - r.height / 2;
        double rTop = r.y + r.height / 2;

        return !(rRight < left ||
                rLeft > right ||
                rTop < bottom ||
                rBottom > top);
    }
}
