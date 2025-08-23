package p1;


class Node{

    int data;
    Node next;

    Node(int data){

        this.data = data;

    }
}
public class LinkedList {
    public static void main(String[] args) {


        Node data1 = new Node(100);
        Node data2 = new Node(500);
        Node data3 = new Node(1000);

        Node head = data1;
        head.next = data2;
        data2.next = data3;
        data3.next = null;

        LinkedList data = new LinkedList();

        data.travers(head);
    }
    public void travers(Node head){

        while(head != null){

            System.out.println(head.data);
            head = head.next;
        }
    }
}

