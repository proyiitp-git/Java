
import java.util.ArrayList;

public class ArrayListLambdasWithStreamAPI {

    public static void main(String args[])
    {

     ArrayList<String> list = new ArrayList<>();
     list.add("Nepal,Kathmandu");
     list.add("Nepal,Pokhara");
     list.add("India,Delhi");
     list.add("USA,New Work");
     list.add("Africa,Nigaria");
     list.add("Africa,Nigaria");
     list.add("Africa,Nigaria");

     //https://www.programiz.com/java-programming/lambda-expression

     list.stream()
            .filter((p) -> p.endsWith("Nigaria"))
            .map((p) -> p.toUpperCase())
            .sorted()
            .forEach((p) -> System.out.println(p));


    }
    
}
