import java.io.*;
import java.util.*;

public class FileHandler {
    static String fileName = "../data/books.txt";

    public static void saveBooks(ArrayList<String> books) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            for (String book : books) {
                bw.write(book);
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    public static ArrayList<String> loadBooks() {
        ArrayList<String> books = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                books.add(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("No previous data found");
        }
        return books;
    }
}