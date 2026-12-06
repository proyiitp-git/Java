import java.util.ArrayList;

public class ArrayListAndLambdaExpression {

    public static void main(String args[])
    {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println("ArrayList:"+ list);

        //https://www.programiz.com/java-programming/library/arraylist/foreach

        list.forEach((e) ->{
         e = e*10;
         System.out.println(e);

        });


        list.forEach((e1) -> {

        e1 = e1*e1;
        System.out.println(e1);
     
        });


    }
    
}
