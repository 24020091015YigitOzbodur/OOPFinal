import java.util.ArrayList;

public class MaxArrayList {


    public static Integer max(ArrayList<Integer> list){
        if(list==null||list.size()==0){
            return null;
        }

        int max =list.get(0);

        for(int i=0;i<list.size();i++){
            if(list.get(i)>max){
                max=list.get(i);
            }
        }
        return max;
    }





}
