public class PalindromeNumber {

    //https://www.programiz.com/java-programming/examples/palindrome-number

    public static void main(String args[])
    {

      int num = 3553;
      int remainder;
      int reversednum = 0;
      int originalnumber = num;

      while(num!=0)
      {
        remainder = num % 10;
        System.out.println("Remainder:" +remainder);
        reversednum = (reversednum * 10) + remainder;
        System.out.println("Reversed Number:" +reversednum);
        num = num/10;
        System.out.println("Number:" +num);
      }

      System.out.println("Final Reversed Number" +reversednum);
      System.out.println("Final Number:" +num);

      if(originalnumber == reversednum)
        System.out.println("Number is palindrome");
    else
        System.out.println("Number is not palindrome");

    }
    
}
