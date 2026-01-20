public class TestMyRectangle2D {
    public static void main(){

        MyRectangle2D r1= new MyRectangle2D(2,2,5.5,4.9);

        System.out.println("Alan: "+ r1.getArea());
        System.out.println("Cevre: "+r1.getPerimeter());


        System.out.println("nokta dortgenin icinde mi  (3,3) " + r1.contains(3,3));
        System.out.println("nokta dortgenin icinde mi  (0,0) " + r1.contains(0,0));

        MyRectangle2D r2= new MyRectangle2D(4,5,1,1);
        System.out.println("r2 ucgenini icinde bulundurur mu "+r1.contains(r2));

        MyRectangle2D r3=new MyRectangle2D(3,5,2.3,5.4);
        System.out.println("r3 ucgeniyle kesisir mi: "+r1.overlaps(r3));








    }
}
