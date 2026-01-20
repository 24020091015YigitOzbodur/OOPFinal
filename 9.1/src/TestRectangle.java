public class TestRectangle {
    public void main(){

        Rectangle r1=new Rectangle();
        Rectangle r2=new Rectangle(4,40);

        System.out.println("ilk dortgen:");
        System.out.println("Cevre: " +r1.getPerimeter());
        System.out.println("Alan: "+r1.getArea());


        System.out.println("ikinci dortgen:");
        System.out.println("Cevre: "+r2.getPerimeter());
        System.out.println("Alan: "+r2.getArea());
    }
}
