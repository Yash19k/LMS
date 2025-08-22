package Logistics;


public class linkedList {
    String lastName;
    String firstName;
    String email;
String bookingId;
    String mobile;
    double  fare;
    String age;
    String gender;
    public linkedList( String firstName, String lastName,  String mobile,String age,String gender,String email, double fare,String bookingId) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    this.mobile = mobile;
    this.bookingId=bookingId;
        this.age=age;
        this.fare = fare;
        this.gender = gender;
    }

}
class CustomLinkedList {
    Node head;
 class Node{
     linkedList data;
     Node next;
     public Node(linkedList data){
         this.data = data;
     }
 }
    void addLast(linkedList data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void sortByFare() {
        if (head == null || head.next == null) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                if (current.data.fare > current.next.data.fare) {
                    linkedList temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
    void sortByUserName() {
        if (head == null || head.next == null) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {

                if (current.data.email.compareToIgnoreCase(current.next.data.email) > 0) {
                    linkedList temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
    void display() {
        System.out.printf("%-15s %-15s %-15s %-5s %-10s %-25s %-12s %-10s\n",
                "First Name", "Last Name", "Mobile", "Age", "Gender", "Email", "Booking ID", "Fare");
        System.out.println("------------------------------------------------------------------------------------------------------------");

        Node temp = head;
        while (temp != null) {
            linkedList data = temp.data;
            System.out.printf("%-15s %-15s %-15s %-5s %-10s %-25s %-12s %-10.2f\n",
                    data.firstName, data.lastName, data.mobile, data.age, data.gender,
                    data.email, data.bookingId, data.fare);
            temp = temp.next;
        }
    }

}
