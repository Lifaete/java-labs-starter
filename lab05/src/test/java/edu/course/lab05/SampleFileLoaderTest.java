package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SampleFileLoaderTest {
    @TempDir
    Path tempDir;

    private final SampleFileLoader loader = new SampleFileLoader();

    private Path createFile(String... lines) throws IOException {
        Path file = tempDir.resolve("samples.txt");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void loadsCorrectFile() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "s-101;cat;camera-1;128;READY");
        LoadResult result = loader.load(file);
        
        assertEquals(1, result.getSamples().size());
        assertEquals(0, result.getErrors().size());

        assertEquals("S-101", result.getSamples().get(0).getId());
        assertEquals("cat", result.getSamples().get(0).getLabel());
        assertEquals(128, result.getSamples().get(0).getFeatureCount());
    }

    @Test
    void supportsUnicodeText() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;кошка;камера-1;128;READY");
        LoadResult result = loader.load(file);

        assertEquals(1, result.getSamples().size());
        assertEquals("кошка", result.getSamples().get(0).getLabel());
    }

    @Test
    void detectsEmptyField() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;;camera-1;128;READY");
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("label", result.getErrors().get(0).getField());
    }

    @Test
    void detectsInvalidNumber() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;cat;camera-1;abc;READY");
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("featureCount", result.getErrors().get(0).getField());
    }

    @Test
    void detectsUnknownStatus() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;cat;camera-1;128;UNKNOWN");
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void detectsWrongNumberOfColumns() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;cat;camera-1;128");
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("row", result.getErrors().get(0).getField());
    }

    @Test
    void loadsCorrectSamplesAndCollectsErrors() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;cat;camera-1;128;READY", "S-102;dog;camera-2;abc;READY", "S-103;bird;camera-3;64;DONE");
        LoadResult result = loader.load(file);

        assertEquals(2, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("S-101", result.getSamples().get(0).getId());
        assertEquals("S-103", result.getSamples().get(1).getId());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void throwsExceptionWhenFileDoesNotExist() {
        Path file = tempDir.resolve("missing.txt");
        DataLoadingException exception = assertThrows(DataLoadingException.class, () -> loader.load(file));
        assertNotNull(exception.getCause());
    }

    @Test
    void rejectsInvalidHeader() throws IOException {
        Path file = createFile("wrong;header", "S-101;cat;camera-1;128;READY");
        assertThrows(DataLoadingException.class, () -> loader.load(file));
    }

    @Test
    void rejectsNonPositiveFeatureCount() throws IOException {
        Path file = createFile("id;label;source;featureCount;status", "S-101;cat;camera-1;0;READY");
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("featureCount", result.getErrors().get(0).getField());
    }

    @Test
    void readsNumbersFromTemporaryFile() throws IOException {
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(3, lines.size());
        assertEquals("10", lines.get(0));
        assertEquals("bad", lines.get(1));
        assertEquals("20", lines.get(2));
    }

    @Test
    void convertsValidNumbers() {
        List<String> lines = List.of("10", "20");
        List<Integer> numbers = new ArrayList<>();
        for (String line : lines) {
            numbers.add(Integer.parseInt(line));
        }
        assertEquals(List.of(10, 20), numbers);
    }

    @Test
    void invalidNumberThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> Integer.parseInt("bad"));
    }
}
