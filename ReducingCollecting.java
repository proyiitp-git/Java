import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReducingCollecting {

    public static void main(String[] args) {
        
        //https://javaconceptoftheday.com/java-8-lambda-streams-coding-examples/
        
        List<Integer> numbers = Arrays.asList(1, 2, 4, 8, 16, 32, 64);
        Integer result = numbers.stream().reduce(0, Integer::sum);
        System.out.println(result);

        List<String> locations = Arrays.asList("London", "Singapore", "Chennai", "Colombo", "Dubai", "Mumbai");
        String resultString = locations.stream().reduce("", String::concat);
        System.out.println(resultString);

        List<String> names = Arrays.asList("Somy", "Nayana", "Ben", "Sanya", "Rahman", "Satya", "Bhima");

        List<String> namesstartwithS = names.stream()
                                                    .filter(name->name.startsWith("S"))
                                                    .collect(Collectors.toList());

        System.out.println(namesstartwithS);

        List<Integer> listnumbers = Arrays.asList(21, 44, 8, 55, 68, 17, 21, 3, 55);
		
        //Collecting distinct odd numbers into a list

        List<Integer> oddnumers = listnumbers.stream()
                                                .filter(number -> (number%2!=0))
                                                .distinct()
                                                .collect(Collectors.toList());
        System.out.println(oddnumers);

    }
    
}
