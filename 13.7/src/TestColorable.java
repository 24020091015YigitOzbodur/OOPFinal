public class TestColorable {
    public static void main(String[] args){


        GeometricObject[] objects= new GeometricObject[3];

        objects[1]=new Square(3);
        objects[2]=new Square(8);
        objects[0]=new Square(2);

        for(GeometricObject obj:objects){
            if(obj instanceof Colorable){
                ((Colorable) obj).howToColor();
            }
        }
    }
}
