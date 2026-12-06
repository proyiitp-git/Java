import java.util.Arrays;
import java.util.List;


public class FindOddEvenUsingStream {


    public static void main(String args[])
    {

      List<Integer> numbers = Arrays.asList(16, 21, 90, 11, 71, 20, 5, 42, 35);

      numbers.stream()
                    .filter(number->(number%2==0))
                    .forEach(number->System.out.println(number + ":is even"));


      numbers.stream()
                    .filter(number->(number%2!=0))
                    .forEach(number->System.out.println(number + "is Odd"));

      
      // OR
      
                    numbers.stream()
                    .forEach(number -> {
                        if (number % 2 == 0) {
                            System.out.println(number + " is even");
                        } else {
                            System.out.println(number + " is odd");
                        }
                    });


    }
    
}
  

