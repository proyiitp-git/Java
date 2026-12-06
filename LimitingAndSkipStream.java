import java.util.Arrays;
import java.util.List;


public class LimitingAndSkipStream {

    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        System.out.println("Limiting to fist 3 numbers");
        numbers.stream()
                        .limit(3)
                        .forEach(System.out::println);


        System.out.println("Skipping first 3 numbers");

        numbers.stream()
                        .skip(3)
                        .forEach(System.out::println);
    }
    
}
