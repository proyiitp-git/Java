public class LinkedList {

    public static void main(String args[])
    {

    Node head = new Node(10);

    head.next = new Node(20);

    head.next.next = new Node(30);

    head.next.next.next = new Node(40);

    head = insertAtFront(head,5);
    
    traverseAndPrintlist(head);

    
}

    static Node insertAtFront(Node head,int x)
    {

        Node newNode = new Node(x);
        newNode.next = head;
        return newNode;

    }



  static void traverseAndPrintlist(Node head)
  {
    Node temp = head;
    while( temp !=null)
    {
        System.out.println(temp.data);
        temp = temp.next;
    }
  }
    
}
