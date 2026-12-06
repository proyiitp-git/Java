public class MissingNumber {

    public static void main(String args[])
    {

     int[] arr = {(int) 1.2,3,4,6,7};
     int n = 7;
     int actual = 0;

     int expected = n * (n+1)/2;
     
     for(int num : arr)
     {
         actual = actual + num;

     }

     System.out.println("Missing Number:" + (expected-actual));



    }
    
}
