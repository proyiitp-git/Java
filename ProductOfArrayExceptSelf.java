
import java.util.Arrays;

public class ProductOfArrayExceptSelf {


    //https://www.geeksforgeeks.org/dsa/a-product-array-puzzle/
    
    public static void main(String args[])
    {

        int[] arr = {10, 3, 5, 6, 2};
        int[] res = productExceptSelf(arr);
        for(int a : res)
        {
          System.out.println(a + " ");

        }
        
    }
    
    static int[] productExceptSelf(int[] arr)
    {
        int n = arr.length;

        int[] res = new int[n];
        Arrays.fill(res,1);

        for(int i=0;i<n;i++)
        {
         
            for(int j =1;j<n;j++)
            {
                if(i!=j)
                {

                  res[i] = res[i] * arr[j];

                }
            }
          
        }

        return res;
    

    }
}
