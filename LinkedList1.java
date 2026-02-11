import java.util.LinkedList;
public class LinkedList1 {
    int size1 = 5;
    int size2 = 4;

    // class Node{
    // int data;
    // Node next;
    // public Node(int data){
    //     this.data = data;
    //     this.next = null;
    // }
    // }
    //   public static Node head;
    // public static Node tail;
    // public static int size;

    // public void print(){
    //     Node temp = head;
    //     while(temp != null){
    //         System.out.print(temp.data+"->");
    //         temp = temp.next;
    //     }
    //     System.out.println("null");
    // }
    

    public static void main(String[] args) {
        LinkedList<Integer> l1 =  new LinkedList<>();
        l1.addFirst(1);
        l1.addLast(2);
        l1.addLast(3);
        l1.addLast(6);
        l1.addLast(7);
       System.out.println(l1);


        LinkedList<Integer> l2 = new LinkedList<>();
        l2.addFirst(4);
        l2.addLast(5);
        l2.addLast(6);
        l2.addLast(7);
        System.out.println(l2);
    }
}
