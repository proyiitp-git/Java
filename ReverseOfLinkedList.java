public class ReverseOfLinkedList {

    public static void main(String args[])
    {

      Node head = new Node(1);
      head.next = new Node(2);
      head.next.next = new Node(3);
      head.next.next.next = new Node(4);

     //printlist(head);
     head = reverselist(head);
     printlist(head);

    }
    
    //https://www.geeksforgeeks.org/dsa/reverse-a-linked-list/

    static Node reverselist(Node head)
    {

      Node curr = head, prev = null, next;

      while(curr != null)
      {

        //Store the next node
        next = curr.next;
        // Link the curr node to prev node
        curr.next = prev;

        //Move both the pointers
        prev = curr;
        curr = next;

        
      }


        return prev;
    }

    static void printlist(Node head)
    {

     Node curr = head;

     while( curr!=null )
     {
        
        System.out.println(curr.data);
        curr = curr.next;
     }


    }



}
