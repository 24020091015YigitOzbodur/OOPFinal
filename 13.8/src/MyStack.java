import java.util.ArrayList;

public class MyStack {

    ArrayList<Object> list;

    public MyStack(){
        list = new ArrayList<>();
    }
    public MyStack(MyStack other){
        list=new ArrayList<>();
        for(Object o:other.list){
            list.add(o);
        }
    }
    public boolean isEmpty(){
        return list.isEmpty();
    }
    public int getSize(){
        return list.size();
    }
    public Object peek(){
        return list.get(list.size()-1);
    }
    public Object pop(){
        Object o=list.get(list.size()-1);
        list.remove(list.size()-1);
        return 0;
    }
    public void push(Object o){
        list.add(o);
    }
    @Override
    public String toString(){
        return "Stack: "+ list.toString();
    }
}
