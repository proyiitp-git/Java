
import java.util.Stack;

public class IsBalancedParenthesis 
{

    //https://www.geeksforgeeks.org/dsa/check-for-balanced-parentheses-in-an-expression/

    public static void main(String args[])
    {

          String str = "[()()]{}";
          boolean b = isBalanced(str);
          System.out.println(b);

    }
 
    static boolean isBalanced(String s)
    {

     Stack<Character> st = new Stack();

     for(char c : s.toCharArray())
     {

        if( c == '(' || c == '{' || c== '[' )
        {
          st.push(c);
        
        }
     
        else if( c == ')' || c == '}' || c== ']' )
        {

       
           char top = st.peek();
           
           if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) 
                    return false;
                

           st.pop();
        }
      }
      return st.isEmpty();
    }
  



  
}         
        
        
    
    

        



     

    
    



