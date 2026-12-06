public class SquareRoot {


    //https://www.geeksforgeeks.org/dsa/square-root-of-an-integer/
    public static void main(String args[])
    {

     //int n = floorsqrt(11);
     int n = sqrtUsingBinarySearch(11);
     System.out.println(n);

    }


// static int floorsqrt(int n)
    // {

    //     int res = 1;

    //     while((res * res) <=n)
    //     {
    //         res++;
    //     }

    //     return res -1;
    // } 
    


    static int sqrtUsingBinarySearch(int n)
    {


      int lo = 1, hi = n;
      int res = 1;
        
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            
            // if square of mid is less than or equal to n 
            // update the result and search in upper half
           if (mid * mid <= n){
                res = mid;
                lo = mid + 1;
            }
            
            // if square of mid exceeds n, 
            // search in the lower half
            else {
                hi = mid - 1;
            }
        }
      return res;
    }

}
    

