package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoxTest {

    @Test
    void worksWithString() {
        Box<String> box = new Box<>("Franco");
        assertEquals("Franco", box.get());
        box.set("Alpine");
        assertEquals("Alpine", box.get());
        // box.set(10); Ошибка компиляции
    }

    @Test
    void worksWithInteger() {
        Box<Integer> box = new Box<>(10);
        assertEquals(10, box.get());
        box.set(20);
        assertEquals(20, box.get());
    }
}
