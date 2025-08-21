package Logistics;

public class ds {
 String bookingid;
 String deliveryType;
 String status;
 public ds(String bookingid, String deliveryType, String status) {
     this.bookingid = bookingid;
     this.deliveryType = deliveryType;
     this.status = status;
 }
 public String toString() {
     return bookingid+" " + deliveryType +" "+ status;
 }
}

class CustomQueue {
    Node front;
    Node rear;
    class Node {
        ds data;
        Node next;

        public Node(ds data) {
            this.data = data;
            this.next = null;
        }
    }

    public CustomQueue() {

        this.front = null;
        this.rear = null;

    }
    public void enqueue(ds item) {
        Node newNode = new Node(item);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }
    public ds dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return null;
        }
        ds item = front.data;
        front = front.next;

        if (front == null)
            rear = null;

        return item;
    }
    //todo never calling display queue
    public void displayQueue() {
        Node temp = front;
        while (temp != null) {

            System.out.println( temp.data.toString());
            temp = temp.next;
        }
    }
    public boolean isEmpty() {
        if(front == null&&rear == null)
            return true;
        else
            return false;
    }

}


