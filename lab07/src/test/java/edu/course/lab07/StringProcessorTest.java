package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StringProcessorTest {

    @Test
    void processesStringsWithoutChangingOriginalList() {
        StringProcessor processor = new StringProcessor();
        List<String> strings = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> original = new ArrayList<>(strings);
        List<String> result = processor.process(strings);
        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(original, strings);
    }
}
