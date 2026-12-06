
import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

//Find even, odd, sum, maximum, minimum and average using stream

public class StatisticsUsingStream {

    public static void main(String args[])
    {

     List<Integer> numbers = new ArrayList<>();
     numbers.add(10);
     numbers.add(15);
     numbers.add(20);
     numbers.add(25);
     numbers.add(30);
    
     System.out.println(numbers.stream()
               .filter(n -> n % 2 == 0)
               .collect(Collectors.toList()));

     System.out.println(numbers.stream()
               .filter(n -> n %2 !=0)
               .collect(Collectors.toList()));

     IntSummaryStatistics stats = numbers.stream()
                                .mapToInt(Integer:: intValue)
                                .summaryStatistics();

    System.out.println("Min:" + stats.getMin());
    System.out.println("Max:" + stats.getMax());
    System.out.println("Average:" + stats.getAverage());



     

    }
    
}
