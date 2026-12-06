public class PalindromeString {


    //https://www.programiz.com/java-programming/examples/palindrome-number

    public static void main(String args[])
    {

     String str = "Radar";
     String reverse = "";

     int strlength = str.length();

  
     for(int i = strlength-1;i>=0;--i)
     {
       reverse = reverse + str.charAt(i);
     }

     if(reverse.toLowerCase().equals(str.toLowerCase()))
     
        System.out.println("String is palindrome");
     
        else

        System.out.println("String is not palindrome");
    }
    
}
