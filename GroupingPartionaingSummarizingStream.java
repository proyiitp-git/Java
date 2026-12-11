import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingPartionaingSummarizingStream {

    public static void main(String[] args) {
        
        //https://javaconceptoftheday.com/java-8-lambda-streams-coding-examples/

        //Collectors.groupingBy()
        
        List<String> names = Arrays.asList("Somy", "Nayana", "Ben", "Sanya", "Rahman", "Satya", "Bhima");

        Map<Character,List<String>>  namesGroupedByFirstLetter = names.stream()
                                                    .collect(Collectors.groupingBy(name->name.charAt(0)));

        System.out.println(namesGroupedByFirstLetter);

        Map<Integer,List<String>> namesGroupedByLength = names.stream()
                                                            .collect(Collectors.groupingBy(String::length));

        System.out.println(namesGroupedByLength);


       //Collectors.partitioningBy() method 

        List<Integer> numbers = Arrays.asList(25, 50, 32, 11, 70, 10, 17, 89, 40);


        Map<Boolean, List<Integer>> numbersPartitionedByMultiplesOf10 = numbers.stream()
                                                    .collect(Collectors.partitioningBy(number->number%10==0));
        
        System.out.println(numbersPartitionedByMultiplesOf10);

        // Summarizing

        List<Integer> summarynumbers = Arrays.asList(25, 50, 32, 11, 70, 10, 17, 89, 40);

        IntSummaryStatistics summary = summarynumbers.stream()
                                        .collect(Collectors.summarizingInt(Integer::intValue));

        System.out.println("Count:"+summary.getCount());
        System.out.println("Average:"+summary.getAverage());
        System.out.println("Max:"+summary.getMax());
        System.out.println("Min:"+summary.getMin());
        System.out.println("Sum:"+summary.getSum());



        
    }
    
}
