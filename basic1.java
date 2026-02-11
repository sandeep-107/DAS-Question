import java.rmi.server.RemoteServer;
import java.util.LinkedList;

public class basic1 {
    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public static void addFirst(int data){
        //create a node
        Node newNode = new Node(data);
        size++;
        //base case
        if(head == null){
            head = tail = newNode;
            return;
        }
    
        //newNode.Next -> head
        newNode.next = head;

        //newNode = Next 
        head = newNode;
    }
    public static void addLast(int data){
        //create a node
        Node newNode = new Node(data);
        size++;
        //base case
        if(head == null){
            head = tail = newNode;
            return;
        }
    
        //tail.Next -> head
        tail.next = newNode;

        //newNode = Next 
        tail = newNode;
    }
    public void addmidle(int data, int idx){
        //important case
        if(idx==0){
            addFirst(data);
            return;
        }
        //create a node
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i=0;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;

    }
    public int removeFirst(){
        if(size == 0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;

    }
    public int removeLast(){
        if(size == 0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data; //prev.next.data
            head = tail = null;
            size = 0;
            return val;
        }
        //prev : i = size-2
        Node prev = head;
        for(int i = 0; i<size-2; i++){
            prev = prev.next;
        } 
        int val = prev.next.data;//prev.next.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }
    public int itrSearch(int key){
        Node temp = head;
        int i = 0;

        while(temp != null){
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        //key not found
        return -1;
    }
    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        basic1 ll = new basic1();
        ll.addFirst(2);
        ll.print();
        ll.addFirst(1);
        ll.print();
        ll.addLast(4);
        ll.print();
        ll.addLast(5);
        ll.print();
        ll.addmidle(3, 2);
        ll.print();
        System.out.println("print the linkedlist size : " +ll.size);
        ll.removeFirst();
        ll.print();
        System.out.println("print the linkedlist size : " +ll.size);
        ll.removeLast();
        ll.print();
        System.out.println("print the linkedlist size : " +ll.size);
        System.out.println(ll.itrSearch(3));
        System.out.println(ll.itrSearch(10));

    }
}

