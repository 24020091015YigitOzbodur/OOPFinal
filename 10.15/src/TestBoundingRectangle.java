import java.util.Scanner;


public class TestBoundingRectangle {
    public static void main(){


        Scanner input= new Scanner(System.in);

        double minX=Double.MAX_VALUE;
        double maxX=-Double.MAX_VALUE;
        double minY=Double.MAX_VALUE;
        double maxY=-Double.MAX_VALUE;

        System.out.println("5 nokta giriniz (x,y) ");

        for (int i=0;i<5;i++){
            double x= input.nextDouble();
            double y= input.nextDouble();

            if(x<minX) minX= x;
            if(x>maxX) maxX=x;
            if(x<minY) minY=y;
            if(x>maxY) maxY=y;
        }

        double width = maxX - minX;
        double height  = maxY - minY;

        double centerX  = (maxX + minX)/2;
        double centerY = (maxY + minY)/2;


        MyRectangle2D rectangle=
                new MyRectangle2D(centerX, centerY,width,height);

        System.out.println("sinirlayici dortgenin merkezi ("
        + rectangle.x+", "+rectangle.y+ ")");
        System.out.println("Genislik: " + rectangle.width);
        System.out.println("Yukseklik: " + rectangle.height);










    }
}
