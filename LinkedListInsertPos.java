public class LinkedListInsertPos {


    public static void main(String args[])
    {

     Node head = new Node(10);
     head.next = new Node(20);
     head.next.next = new Node(40);

     int val = 30, pos = 3;

     head = insertpos(head,pos, val);
     printnode(head);
     
    }

    static Node insertpos(Node head , int pos, int val)
    {
        
       Node curr = head;
        
        if(pos < 1)
            return head;

        if(pos == 1)
        {
           Node newnode = new Node(val);
           newnode.next = head;
           return head;
   
        }


        for(int i =1;i < pos-1 && curr!=null;i++)
        {
          curr = curr.next;

        }
        
        Node newnode = new Node(val);
        newnode.next = curr.next;
        curr.next = newnode;
        
        
        return head;
    }


    static void printnode(Node head)
    {
        Node curr = head;

        while(curr !=null)
        {
            System.out.println(curr.data);
            curr = curr.next;
       }
    }

    
}
