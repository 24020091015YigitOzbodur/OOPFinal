import java.util.Arrays;

public class TestSortGeometricObject {

        public static void main(String[]args){

            GeometricObject[] objects= new GeometricObject[4];


            objects[0]= new Circle(3);
            objects[1] = new Rectangle(4, 5);
            objects[2]= new Circle(2);
            objects[3] = new Rectangle(2, 3);

            Arrays.sort(objects);

            System.out.println("Alanlar kucukten buyuge sirali:");

            for (GeometricObject obj : objects) {
                System.out.println(obj.getArea());
            }


        }
}
