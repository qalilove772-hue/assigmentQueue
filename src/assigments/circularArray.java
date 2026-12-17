package assigments;

public class circularArray<T> {
    private int front , rear , count;
    private final static int DEFAULTCAPACITY = 4;
    private T[] queue;


    public  circularArray(){
        this(DEFAULTCAPACITY);

    }
    public circularArray(int initialCapacity){
        front = rear = count = 0;
        queue = (T[]) new Object[initialCapacity];
    }

    //OPERATIONS

    //enqueue

    public void enqueue(T element){
        if (isFull()){
            expandCapacity();
        }
        queue[rear] = element;
        rear = (rear + 1)% queue.length;
        count++;
    }
    //expandCapacity

    public void expandCapacity(){
        T[] Array = (T[]) (new Object[queue.length * 2]);
        int index = front;
        for (int i =0; i<count; i++){

             Array[i] = queue[index];
             index = (index + 1)% queue.length;
        }
        front = 0;
        rear = count;
        queue = Array;
    }

    //dequeue

    public T dequeue(){
        if (isEmpty()){
            System.out.println("queue is empty");
            return null;
        }
        T removeElement = queue[front];
        queue[front] = null;
        front = (front + 1)% queue.length;
        count--;
        return removeElement;
    }
    //first

    public T first(){
      if (isEmpty()){
          System.out.println("queue is empty");
          return null;
      }
      return queue[front];
    }
    //size

    public int size(){
        return count;
    }
    //isEmpty

    public boolean isEmpty(){
        return count == 0;
    }
    //isFull
    public boolean isFull(){
        return count == queue.length;
    }

    public void displayQueue(){
        if (isEmpty()){
            System.out.println("queue is empty");
            return;
        }
        int index = front;
        for (int i = 0; i<count; i++){
            System.out.println(queue[index] + " ");
            index =(index + 1) % queue.length;
        }
    }
}
