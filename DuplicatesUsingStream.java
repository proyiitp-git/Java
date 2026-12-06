
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicatesUsingStream {

    public static void main(String args[])
    {

     List<Integer> numbers = Arrays.asList(1,2,2,3,4,4,5,6,6);

     Set<Integer> set = new HashSet<>();

     List<Integer> duplicatelist = numbers.stream()
                                   .filter(n -> !set.add(n))
                                   .collect(Collectors.toList());

    System.out.println(duplicatelist);




    }
    
}
