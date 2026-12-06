import java.util.Arrays;
import java.util.List;

public class FlatteningStream {

    public static void main(String[] args) {
        
    List<String> namelist1 = Arrays.asList("Anvi", "Ira", "Suvarna");
    List<String> namelist2 = Arrays.asList("Satya", "Ibrahim", "Joe");
    List<String> namelist3 = Arrays.asList("Somy", "Hema", "Ben");


    List<List<String>> namelist = Arrays.asList(namelist1,namelist2,namelist3);

    //Before Flattening
    System.out.println(namelist);
    
    
    List<String> names = namelist.stream()
                    .flatMap(list->list.stream())
                    .toList();

    //After Flattening
    System.out.println(names);




    




    }
    
}
