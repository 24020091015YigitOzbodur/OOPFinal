public class TestGeometricObject {
    public static void main(String[] args){


        Circle c1=new Circle(5);
        Circle c2=new Circle(3);

        GeometricObject largerCircle= GeometricObject.max(c1,c2);

        System.out.println("Buyuk olan Daire: ");
        System.out.println(largerCircle);

        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = new Rectangle(3, 6);

        GeometricObject largerRectangle= GeometricObject.max(r1,r2);

        System.out.println("Daha büyük olan dörtgen: ");
        System.out.println(largerRectangle);









    }
}
