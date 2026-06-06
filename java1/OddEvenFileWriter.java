//Q-13
import java.io.*;

public class OddEvenFileWriter {
    public static void main(String[] args) {
        try {
            // Create FileWriter objects for even and odd files
            FileWriter evenWriter = new FileWriter("D:\\java\\ch-3\\even_numbers.txt");
            FileWriter oddWriter = new FileWriter("D:\\java\\ch-3\\odd_numbers.txt");

            // Loop through numbers 1 to 50
            for (int i = 1; i <= 50; i++) {
                if (i % 2 == 0) {
                    evenWriter.write(i + "\n");
                } else {
                    oddWriter.write(i + "\n");
                }
            }

            // Close both writers
            evenWriter.close();
            oddWriter.close();

            System.out.println("Odd and even numbers have been written to separate files.");
        } catch (IOException e) {
            System.out.println("An error occurred:");
            e.printStackTrace();
        }
    }
}
