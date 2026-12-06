
import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicatesArrayWithoutSet {

    public static void main(String args[])
    {

     int[] arr = {1,2,2,3,3,3,4,4,4,4,5,6};

     List<Integer> list = new ArrayList<>();

     for( int num : arr)
     {

        if(!list.contains(num))
            {
                list.add(num);
            } 
     }

     System.err.println("VALUE:"+list);


    }
    
}
