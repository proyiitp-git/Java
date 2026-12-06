public class ArmstrongNumber {

    public static void main(String args[])
    {
      armstrongnumber(153);
    }

    static void armstrongnumber(int number)
    {

        int copyofnumber = number;
        int numberofdigits = String.valueOf(number).length();
        int sum = 0;

        while(copyofnumber !=0)
        {
        
            int lastdigit = copyofnumber % 10;
            int lastdigittothepowerofNumberofDigits = 1;

            for(int i=0;i<numberofdigits;i++)
            {
            lastdigittothepowerofNumberofDigits = lastdigittothepowerofNumberofDigits * lastdigit;

            }

            sum = sum + lastdigittothepowerofNumberofDigits;

            copyofnumber = copyofnumber / 10;
        }

        if(sum == number)
        {
            System.out.println("Number is armstrong number");
        }
        else
        {
            System.out.println("Number is not armstrong number");

        }



        
    }
    
}
