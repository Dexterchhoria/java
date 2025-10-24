// 17 - File Input/Output

import java.io.*;
import java.util.Scanner;

public class FileIODemo {
    public static void main(String[] args) {
        // WRITING TO FILE
        System.out.println("--- Writing to File ---");
        try {
            FileWriter writer = new FileWriter("output.txt");
            writer.write("Hello, File!\n");
            writer.write("This is line 2\n");
            writer.write("Number: 42\n");
            writer.close();
            System.out.println("Data written to output.txt");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
        
        // READING FROM FILE
        System.out.println("\n--- Reading from File ---");
        try {
            File file = new File("output.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                System.out.println(line);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        
        // APPENDING TO FILE
        System.out.println("\n--- Appending to File ---");
        try {
            FileWriter writer = new FileWriter("output.txt", true);
            writer.write("Appended line\n");
            writer.close();
            System.out.println("Data appended");
        } catch (IOException e) {
            System.out.println("Error appending: " + e.getMessage());
        }
        
        // BUFFERED READER/WRITER
        System.out.println("\n--- Buffered Reader/Writer ---");
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("buffered.txt"));
            bw.write("Line 1");
            bw.newLine();
            bw.write("Line 2");
            bw.close();
            
            BufferedReader br = new BufferedReader(new FileReader("buffered.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
