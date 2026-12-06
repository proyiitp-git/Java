import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class CountingMinMaxStream {

    public static void main(String[] args) {
        
    
    List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

    
    long number = numbers.stream()
                    .count();

    System.out.println("Total Count:"+number);

    numbers.stream()
                    .min(Comparator.naturalOrder())
                    .ifPresent(minnumber->System.out.println("Min Number:"+minnumber));

    numbers.stream()
                    .max(Comparator.naturalOrder())
                    .ifPresent(Maxnumber->System.out.println("Maxnumber:"+Maxnumber));
                 


    
    }
    
}
