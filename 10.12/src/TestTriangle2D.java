public class TestTriangle2D {
    public static void main(){


        Triangle2D t1=new Triangle2D(2,2,5,2,3,6);

        System.out.println("Alan "+t1.getArea());
        System.out.println("Cevre "+t1.getPerimeter());

        System.out.println("Noktayi icerir mi (3,3): " +t1.contains(3,3));
        System.out.println("Noktayi icerir mi (0,0): " +t1.contains(0,0));

        Triangle2D t2=new Triangle2D(3,3,4,4,5,3);

        System.out.println("t2 Ucgenini icerir mi: "+t1.contains(t2));

        Triangle2D t3=new Triangle2D(1,1,2,2,3,1);

        System.out.println("t3 Ucgeniyle kesisir mi: "+t1.overlaps(t3));
    }
}
