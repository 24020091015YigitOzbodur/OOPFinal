public class Rectangle extends GeometricObject implements Comparable<Rectangle>{

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public int compareTo(Rectangle other){
        return Double.compare(this.getArea(),other.getArea());
    }

    public boolean equals(Object obj){

        if(this==obj)
            return true;
        if(!(obj instanceof Rectangle))
            return false;
        Rectangle other=(Rectangle) obj;
        return Double.compare(this.getArea(),other.getArea())==0;
    }

    @Override
    public String toString() {
        return "Rectangle area: " + getArea();
    }
}
