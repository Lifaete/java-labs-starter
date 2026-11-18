package edu.course.lab04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

class BookTest {

    @Test
    void findsBookByAnotherEqualInstance() {
        Book first = new Book("4344", "Java");
        Book second = new Book("4344", "Java Programming");

        Map<Book, String> books = new HashMap<>();
        books.put(first, "Полка 1");

        assertEquals("Полка 1", books.get(second));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book first = new Book("316", "Java");
        Book second = new Book("814", "Java");

        assertNotEquals(first, second);
    }
}
