
import java.util.HashMap;
import java.util.Set;

public class DuplicatecharcterCount {


    
    
    static void duplicateChracterCount(String inputString)
    {
        char[] strString = inputString.toCharArray();
     HashMap<Character,Integer> countHashMap = new HashMap<Character,Integer>();

     for(char c : strString)
     {
      if (countHashMap.containsKey(c))
      {
          countHashMap.put(c,countHashMap.get(c)+1);
      }
      else
        countHashMap.put(c,1);
      }
      
      Set<Character> str = countHashMap.keySet();

      for(char ch: str)
      {
      
      if(countHashMap.get(ch)>1)
    
      System.out.println("Set View: " + ch + ":" + countHashMap.get(ch));
     
      }

    }
    

    public static void main(String args[])
    {
        duplicateChracterCount("Pramod Kumar Roy");

    }
    
}
