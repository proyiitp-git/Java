
import java.util.PriorityQueue;




public class KthLargestElement {

    //https://www.geeksforgeeks.org/dsa/kth-largest-element-in-an-array/

    public static void main(String args[])
    {

       Integer[] arr = {2,4,7,1,9,6,8};
       int k = 2;
       kthlargestElement(arr,k);

    }

    static void kthlargestElement(Integer[] arr,int k)
    {

        // Min heap to store K largest elements
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int val: arr)
        {
           // Add current element to the min heap
            pq.add(val);

            // If heap exceeds size K, remove smallest element
            if(pq.size() > k)
            {
                pq.poll();
            }
        }

        // Top of the heap is the K'th largest element
        System.out.println( pq.peek());

        //Time : O(nlogk) Space : O(k)
    }


    // static void kthlargestElement(Integer[] arr,int k)
    // {

    //   Arrays.sort(arr,Collections.reverseOrder());
    //   for(int n:arr)
    //   System.out.print(n+" ");

    //   System.out.println("\n");

    //   System.out.println("Kth=" +k + " Largest Element:" +arr[k-1]);

    //   // Time : O(nlogn) and  Space : O(1)
    // }
    
    
}
