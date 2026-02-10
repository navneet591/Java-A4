// Q3. Explain finally block with an example.

// Answer:
// The finally block always executes whether an exception occurs or not. It is mainly used for cleanup operations.

class FinallyDemo 
{
    public static void main(String[] args) 
    {
        try {
            int x = 5 / 0;
        } catch (Exception e) {
            System.out.println("Exception handled");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}




// Q4. What is File I/O in Java?

// Answer:
// File I/O in Java is used to read data from a file and write data into a file.
// Java provides classes like File, FileWriter, FileReader, and BufferedReader.