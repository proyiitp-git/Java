import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class findFirstfindAnyStream {

    public static void main(String[] args) {
        

        List<String> locations = Arrays.asList("Mumbai","London", "Singapore", "Chennai", "Colombo", "Dubai");

        Optional<String> findFirst = locations.stream().findFirst();
        findFirst.ifPresent(location->System.out.println(location));
        String result = findFirst.orElse("No Location found");
        System.out.println(result);
        result = findFirst.orElseGet(()-> "No Location found");
        System.out.println(result);

        Optional<String> findAny = locations.stream().findAny();
        //findAny.ifPresent(System.out::println);
        result = findAny.orElseGet(()-> "No Location found");
        System.out.println(result);

    }
    
}
