import java.util.Arrays;
import java.util.List;

public class AllAnyNoneMatchStream {

    public static void main(String[] args) {
        
        List<String> locations = Arrays.asList("London", "Singapore", "Chennai", "Colombo", "Dubai", "Mambai");

        boolean result = locations.stream()
                        .allMatch(location->location.startsWith("C"));

        System.out.println(result);  //false

        result = locations.stream()
                        .anyMatch(location->location.startsWith("C"));

        System.out.println(result);  //true


        result = locations.stream()
                        .noneMatch(location->location.startsWith("C"));

        System.out.println(result);  //true
                        
    }
    
}
