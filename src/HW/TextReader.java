package HW;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextReader {
    public int[] Read(String filename, int size) throws IOException {
        int[] array = new int[size];
        try (BufferedReader br = Files.newBufferedReader(Path.of(filename))) {
            int i = 0;
            String line;
            while ((line = br.readLine()) != null) {
                if (i == size) throw new IOException("Too many numbers in " + filename);
                array[i++] = Integer.parseInt(line.trim());
            }
            if (i != size) throw new IOException("Expected " + size + " integers, found " + i);
        }
        return array;
    }
}
