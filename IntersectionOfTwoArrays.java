import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoArrays {

    public static void main(String args[])
    {

     int[] a = {1, 2, 3, 4, 5};
      int[] b = {3, 6, 4, 6, 7};

        Set<Integer> set = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for(int n: a){
            set.add(n);
        }

        for(int n:b){
            if(set.contains(n))
            {
                result.add(n);
            }
        }

        System.out.println(result);


    }



    
    
}
