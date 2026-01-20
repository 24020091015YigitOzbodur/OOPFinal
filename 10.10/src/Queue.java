public class Queue {


    private int[]elements;
    private int size;

    public Queue(){
        elements=new int[8];
        size=0;
    }

    public void enqueue(int v){

        if(size==elements.length){
            int[] newElements= new  int[elements.length*2];

            for(int i=0; i< elements.length;i++){
                newElements[i]=elements[i];
            }

            elements=newElements;

        }

        elements[size ]=v;
        size++;

    }

    public int dequeue(){

        int removed = elements[0];

        for(int i=0;i<size -1;i++){
            elements[i]=elements[i+1];
        }
        size--;

        return removed;
    }

    public boolean empty(){
        return size==0;
    }
    public int getSize(){
        return size;
    }




}
