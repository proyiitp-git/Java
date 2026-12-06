public class PermutationRecusively {


    //https://javaconceptoftheday.com/permutations-of-string-in-java-recursively/

    public static void main(String args[])
    {

      int count = stringpermutation("","JSPK");
      System.out.println("Count:"+count);
      System.out.println("Permutation count:"+ factorial(count));

    }

    static int stringpermutation(String permutation, String input)
    {

        int count= 0;

        if(input.length() ==0)
        {
            System.out.println("Permutation: "+permutation);
        }

        else
        {
          for(int i =0 ; i < input.length() ; i++)
          {

           stringpermutation(permutation+ input.charAt(i), input.substring(0,i)+input.substring(i+1,input.length())); 
           count++;
          }

        
        
        }

    return count;
        
    }

    static int factorial(int n)
    {

        // int result = 1;

        // for(int i = 2 ; i <= num ; i++)
        // {

        //   result = result * i;
        // }

        // return result;

        if (n == 0 || n == 1) {
            return 1; // Base case
        }

        return (n * factorial(n-1));
    }
    
}
