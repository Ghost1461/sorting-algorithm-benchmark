package HW;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextWriter {
    public void writeToFile(int[] array, String algorithm, String size, String type, Path directory) throws IOException {
        Files.createDirectories(directory);
        Path file = directory.resolve(algorithm + "_" + size + "_" + type + "_output.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (int number : array) {
                writer.write(Integer.toString(number));
                writer.newLine();
            }
        }
    }
}
