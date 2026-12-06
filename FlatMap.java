
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {
  
         List<List<Integer>> numbers = Arrays.asList(
            Arrays.asList(1,2),
            Arrays.asList(3,4),
            Arrays.asList(5,6)
         );

        List<Integer> result = numbers.stream()
                                .flatMap(List::stream)
                                .collect(Collectors.toList());
                                    

        System.out.println(result);


    }
}
