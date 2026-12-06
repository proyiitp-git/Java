import java.util.HashMap;
import java.util.Map.Entry;

public class HashMapEntrySetAndLambda {

    public static void main(String args[])
    {

       HashMap<String,Integer> map = new HashMap<>(); 

       map.put("One",1);
       map.put("Two",2);
       map.put("Three",3);

       //https://www.programiz.com/java-programming/library/hashmap/entryset
       
       for(Entry<String,Integer> en: map.entrySet())
       {
        System.out.println(en);

       }

       //Java HashMap forEach()
       //https://www.programiz.com/java-programming/library/hashmap/foreach

       map.forEach((key,value) -> 
       {

        System.out.println(key + ":" +value);

       });


    }




    
}
