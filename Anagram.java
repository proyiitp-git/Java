
import java.util.Arrays;

public class Anagram {

    static void anagram(String s1, String s2)
    {

     //Remove the spaces   
     String copyofs1 = s1.replaceAll("\\s", "");
     String copyofs2 = s2.replaceAll("\\s","");

     System.out.println(copyofs1);
     System.out.println(copyofs2);

     //Convert to lowercase and toCharArray

     if(copyofs1.length()==copyofs2.length())
     {

     char[] chararray1 = copyofs1.toLowerCase().toCharArray();
     char[] chararray2 = copyofs2.toLowerCase().toCharArray();
     
          
     //sort

     Arrays.sort(chararray1);
     Arrays.sort(chararray2);

     if(Arrays.equals(chararray1,chararray2))
        System.out.println("Both String are Anagram");
    else
        System.out.println("Both String are Not Anagram");

    }
}

    public static void main(String args[])
    {
   
            anagram("Hitler woman","Mother in law");
    }
}
