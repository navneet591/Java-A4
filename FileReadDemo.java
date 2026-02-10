// Q6. Write a Java program to read data from a file.

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

class FileReadDemo 
{
    public static void main(String[] args) 
    {
        try {
            FileReader fr = new FileReader("output.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) 
            {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) 
        {
            System.out.println("File not found");
        }
    }
}



// Q7. What are Wrapper Classes in Java?

// Answer:
// Wrapper classes convert primitive data types into objects.
// They are used in collections and frameworks.

//| Primitive | Wrapper   |
//| --------- | --------- |
//| int       | Integer   |
//| double    | Double    |
//| char      | Character |
//| boolean   | Boolean   |

