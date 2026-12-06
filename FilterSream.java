import java.util.Arrays;
import java.util.List;

public class FilterSream {

    public static void main(String args[])
    {

      List<String> names = Arrays.asList("London","Python","Burma","Java","New Jersey");

      System.out.println("Location contains character greater than 5 ");
      names.stream()
                    .filter(string->string.length()>5)
                    .forEach(string->System.out.println(string));


     System.out.println("Location contains chracter 'o' ");
     names.stream()
                    .filter(string->string.contains("o"))
                    .forEach(string->System.out.println(string));

    }
    
}
