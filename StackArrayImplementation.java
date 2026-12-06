public class StackArrayImplementation {

    
    
    private int capacity;
    private int[] arr;
    private int top;

    
    
    public StackArrayImplementation(int size)
    {
        capacity = size;
        arr = new int[capacity];
        top = -1;

    }


    public void push(int x)
    {
       
        
        if(top == (capacity - 1))
        {
            System.out.println("stack overflow");
            return;
        }

        arr[++top] = x;

    }

    public int pop()
    {

      if(top == -1)
      {
      
        System.out.println("Stack underflow");
        return -1;
        
      }

      return arr[top--];
    }
    

    public int peek()
    {
      if(top == -1)
      {
        System.out.println("Stack is empty");
        return -1;
      }

      return arr[top];

    }

    public void printArray()
    {
        for(int i = 0;i<arr.length; i++)
            System.out.println(arr[i]);

    }


    public static void main(String args[])
    {
    
    
    StackArrayImplementation stack = new StackArrayImplementation(4);
    
    stack.push(1);
    stack.push(2);
    stack.push(3);
    stack.push(4);
    //stack.push(5);
    
    stack.printArray();

    stack.pop();
    
    stack.peek();

       
  
   
    // popping one element
        System.out.println("Popped: " + stack.pop());

        // checking top element
        System.out.println("Top element: " + stack.peek());
    }



    
}
