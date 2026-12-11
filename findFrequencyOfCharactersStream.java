import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class findFrequencyOfCharactersStream {

    public static void main(String[] args) {
        
        
        //https://javaconceptoftheday.com/java-8-lambda-streams-coding-examples/
        
        String inputstring = "Javaconceptoftheday";

        Map<Character,Long> countOfChracter 
        = inputstring.chars()
                            .mapToObj(c->(char)c)
                            .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

    
    
    
    System.out.println(countOfChracter)  ;                  
}
    
}
