
import java.util.Arrays;
import java.util.List;

public class RemovingDuplicatesStream {

    public static void main(String[] args) {
        
        int[] numbers = new int[] {10,12,8,10,6,5,3,3,1,8,12};
        //Removing duplicates

        Arrays.stream(numbers)
                      .distinct()
                      .forEach(System.out::println);


        List<String> names = Arrays.asList("Henry","Pavan","Pramod","Pavan","Henry");

        names.stream()
                    .distinct()
                    .forEach(name->System.out.print(name + "," +"\n"));



     



    }
    
}
