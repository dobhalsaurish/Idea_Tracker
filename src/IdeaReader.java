import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
public class IdeaReader {
    public static String readIdea(String filePath) {
        String fileContent = "";
        File file = new File(filePath);

        try (FileInputStream inputStream = new FileInputStream(file)) {
            byte[] fileContentsAsBytes = inputStream.readAllBytes();
            fileContent = new String(fileContentsAsBytes);

            System.out.println("\n--- Idea Contents ---");
            System.out.println(fileContent);
            System.out.println("---------------------\n");
        } catch (FileNotFoundException e) {
            System.err.println("File not found");
            System.err.println(e.getMessage());
        } catch (IOException e) {
            System.err.println("Error reading file");
            System.err.println(e.getMessage());
        }

        return fileContent;
    }
}
