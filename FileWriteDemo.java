// Q5. Write a Java program to write data into a file.

import java.io.FileWriter;
import java.io.IOException;

class FileWriteDemo 
{
    public static void main(String[] args) 
    {
        try {
            FileWriter fw = new FileWriter("output.txt");
            fw.write("Hello, this is Java File I/O");
            fw.close();
            System.out.println("Data written to file");
        } catch (IOException e) 
        {
            System.out.println("File error");
        }
    }
}
