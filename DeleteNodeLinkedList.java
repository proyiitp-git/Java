public class DeleteNodeLinkedList {


    //https://www.geeksforgeeks.org/dsa/delete-a-linked-list-node-at-a-given-position/
    public static void main(String args[])
    {
        // Node newnode = new Node(1);
        // newnode.next = new Node(2);
        // newnode.next.next = new Node(3);
        // newnode.next.next.next = new Node(4);

        Node head = null;
        Node tail = null;

        for (int i = 1; i <= 4; i++) {
            Node newNode = new Node(i);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
}

       int x;
       head = delete(head,3);
       printlinkedlist(head);


    }

    static Node delete(Node head,int x)
    {

     if(x==1)
     {
        head = head.next;
        head=null;
        return head;

     }

     //Traverse the node

     Node prev = head;
     Node temp = head;
     for(int i =1 ; i < x; i++)
     {

        prev = temp;
        temp = temp.next;
     }

     prev.next = temp.next;
     temp = null;
     return head;

    }

    static void printlinkedlist(Node head)
    {

       
        while(head !=null)
        {

          System.out.println(head.data);
          head = head.next;

        }


    }
    
}
