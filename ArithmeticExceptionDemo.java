/* Q1. What is Exception Handling in Java?

Answer:
Exception Handling is a mechanism to handle runtime errors so that the normal flow of the program does not stop.
Java uses try, catch, finally, throw, and throws keywords for exception handling. */


// Q2. Write a Java program to handle Arithmetic Exception.

class ArithmeticExceptionDemo 
{
    public static void main(String[] args) 
    {
        try 
        {
            int a = 10, b = 0;
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) 
        {
            System.out.println("Cannot divide by zero");
        }
    }
}

