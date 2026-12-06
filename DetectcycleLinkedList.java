import java.util.HashSet;

class DetectcycleLinkedList {

  //https://www.geeksforgeeks.org/dsa/detect-loop-in-a-linked-list/

    public static void main(String args[])
    {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        
        head.next.next.next.next = head.next;

        boolean cycle = detectcycle(head);
        System.out.println(cycle);

    }

    static boolean detectcycle(Node head)
    {

    HashSet<Node> set = new HashSet<>();

    Node curr = head;

    while(curr!=null)
    {

      if(set.contains(curr))
        return true;

      set.add(curr);
      curr = curr.next;
    }
      return false;
    }
}
