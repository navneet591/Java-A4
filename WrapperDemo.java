// Q8. Write a Java program using Wrapper Class.

class WrapperDemo 
{
    public static void main(String[] args) 
    {
        int a = 10;
        Integer obj = Integer.valueOf(a);

        int b = obj.intValue(); 

        System.out.println("Primitive value: " + a);
        System.out.println("Wrapper object: " + obj);
        System.out.println("Unboxed value: " + b);
    }
}

