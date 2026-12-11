import java.util.Arrays;
import java.util.List;

public class takeWhileDropWhileStream {
    
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        System.out.println("Takewhile:");
        numbers.stream().takeWhile(number->number<=5).forEach(System.out::println);
        System.out.println("Dropwhile:");
        numbers.stream().dropWhile(number->number<=5).forEach(System.out::println);
    }
    
}
