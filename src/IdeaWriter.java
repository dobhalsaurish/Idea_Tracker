import java.io.File;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
public class IdeaWriter {
    public static void writeIdea(String filePath, String fileContent) {
        File file = new File(filePath);
        file.getParentFile().mkdirs();
        byte[] fileContentAsBytes = fileContent.getBytes();

        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            outputStream.write(fileContentAsBytes);
            System.out.println("Idea saved successfully to " + filePath);
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            System.err.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("IOException");
            System.err.println(e.getMessage());
        }
    }
}
