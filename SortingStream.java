
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;



public class SortingStream {

    public static void main(String[] args) {
        

        List<Integer> list = Arrays.asList(3,2,7,4,9,7,8);


        System.err.println("Sorting a list in natural order along with unique vales");
        
        list.stream()
                    .sorted()
                    .distinct()
                    .forEach(number->System.out.println(number));

         System.err.println("Print in Reverse Order");

         list.stream()
                    .sorted(Comparator.reverseOrder())
                    .forEach(number->System.out.println(number));

        System.err.println("Sorting a set in natural order");

        Set<String> nameset = Set.of("Henry", "Pavan", "Somy", "Azhar", "Ira");

        nameset.stream()
                        .sorted(Comparator.naturalOrder())
                        .forEach(number->System.out.println(number));

        System.out.println("Sorting a set in reverse order");

        nameset.stream()
                        .sorted(Comparator.reverseOrder())
                        .forEach(number->System.out.println(number));




         System.out.println("Sorting a map in natural order of keys");


         Map<Integer,String> idToNameMap = new HashMap<Integer,String>();  
            idToNameMap.put(123, "Henry");
            idToNameMap.put(321, "Pavan");
            idToNameMap.put(231, "Somy");
            idToNameMap.put(213, "Azhar");
            idToNameMap.put(132, "Ira");


        idToNameMap.entrySet().stream()
                            .sorted(Map.Entry.comparingByKey())
                            .forEach(entry->System.out.println(entry.getKey() + ":" + entry.getValue()));

         System.out.println("Sorting a map in reverse order of keys");

         idToNameMap.entrySet().stream()
                                        .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                                        .forEach(entry->System.out.println(entry.getKey() + ":"+ entry.getValue()));


        System.out.println("Sorting a map in natural order of values");

        idToNameMap.entrySet().stream()
                                      .sorted(Map.Entry.comparingByValue(Comparator.naturalOrder()))
                                      .forEach(entry->System.out.println(entry.getKey() + ":" + entry.getValue()));

        

        idToNameMap.entrySet().stream()
                                      .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                                      .forEach(entry->System.out.println(entry.getKey() + ":" + entry.getValue()));

        







    }
    
}
