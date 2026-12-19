
package wordcounter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextFileReader {

    // Read text from a file
    public static String readFile(String filePath)
            throws IOException {

        Path path = Path.of(filePath);

        // Check whether file exists
        if (!Files.exists(path)) {

            throw new IOException("File Does Not Exist!");
        }

        // Check whether path points to a file
        if (!Files.isRegularFile(path)) {

            throw new IOException("Invalid File Path!");
        }

        // Read complete file content
        return Files.readString(path);
    }
}
