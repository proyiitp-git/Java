import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequencyUsingCollectors {

    public static void main(String args[])
    {

      String sentence = " Java Selenium Java API Selenium Java";

      Map<String,Long> result = Arrays.stream(sentence.split("\\s+"))
                                .collect(Collectors.groupingBy(
                              word -> word,
                              Collectors.counting()

                            ));

    System.out.println(result);

    }
    
}
