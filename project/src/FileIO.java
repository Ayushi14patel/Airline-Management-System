//fileIO
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileIO {
    
    public static void generateReport(String filename, List<String> reportData) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String line : reportData) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Report generated successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
