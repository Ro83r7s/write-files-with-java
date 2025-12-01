import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        //How to write a file using Java (4 popular options)

        //FileWriter = Good for small or medium-sized text files
        //BufferedWriter = Better performance for large amounts of text
        //PrintWriter = Best for structured data, like reports or logs
        //FileOutputStream = Best for binary files (e.g., images, audio files)

        //For better organization what I can do is to create a string of filepath and set equal to string:

        //String filePath = "C:\\Users\\test.txt";
        //String textContent = "I like pizza! \nIt is really good! \nBuy me pizza!";

        String filePath = "C:\\Users\\test.txt";
        //""" for large amount of text
        String textContent = """
                Roses are Red
                Violets are blue
                B----------
                test message
                """;


        //Writing a basic file using Java:
        // creating file writer object:
        //FileWriter writer = new FileWriter("test.txt");
        //I can consider this is a dangerous code, I want to enclose with try block
        // then importing classes
        //import java.io.FileWriter;
        //import java.io.IOException;
        //Good practise is to handle specific kind of exceptions first
        try(FileWriter writer = new FileWriter(filePath)){
            //in the try block in order to write a file using Java, using FileWriter
            // we take the name of the FileWriter name, pass it into a string
            writer.write(textContent);
            System.out.println("File has been written");
        }
        //I am adding  to catch and rename it e: Unhandled exception: java.io.IOException
        catch(FileNotFoundException e){
            System.out.println("Could not locate file location");

        }
        catch(IOException e){
            System.out.println("Could not write file");

        }

    }
}
