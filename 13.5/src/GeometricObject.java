public abstract class GeometricObject implements Comparable<GeometricObject>{


    public abstract double getArea();

    @Override
    public int compareTo(GeometricObject o){
        if(this.getArea()> o.getArea()){
            return 1;
        }
        else if(this.getArea()<o.getArea()){
            return -1;
        }
        else{
            return 0;
        }
    }

    public static GeometricObject max(
            GeometricObject o1,
            GeometricObject o2){

        if (o1.compareTo(o2)>=0){
            return o1;
        }
        else{
            return o2;
        }
    }
}
