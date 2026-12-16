package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    @Test
    void newStackIsEmpety() {
        Stack<String> stack = new Stack<>();

        assertTrue(stack.isEmpty());
    }

    @Test
    void newStackHasZeroSize() {
        Stack<Integer> stack = new Stack<>();

        assertEquals(0, stack.size());
    }

    @Test
    void pushAddsElement() {
        Stack<String> stack = new Stack<>();

        stack.push("Lando");

        assertEquals(1, stack.size());
        assertFalse(stack.isEmpty());
    }

    @Test
    void pushAddsMultipleElements() {
        Stack<Integer> stack = new Stack<>();

        stack.push(3);
        stack.push(43);
        stack.push(63);

        assertEquals(3, stack.size());
    }

    @Test
    void pushRejectsNull() {
        Stack<String> stack = new Stack<>();

        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
        assertTrue(stack.isEmpty());
    }

    @Test
    void peekReturnsLastElements() {
        Stack<Integer> stack = new Stack<>();

        stack.push(21);
        stack.push(55);
        stack.push(5);

        assertEquals(5, stack.peek());
    }

    @Test
    void peekDoesNotRemoveElement() {
        Stack<String> stack = new Stack<>();

        stack.push("George");

        assertEquals("George", stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    void peekThrowsExceptionWhenEmpty() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, () -> stack.peek());
    }

    @Test
    void popReturnsAndRemovesLastElement() {
        Stack<Integer> stack = new Stack<>();

        stack.push(31);
        stack.push(87);

        assertEquals(87, stack.pop());
        assertEquals(1, stack.size());
        assertEquals(31, stack.peek());
    }

    @Test
    void popFollowsLifoOrder() {
        Stack<String> stack = new Stack<>();

        stack.push("VER");
        stack.push("LIN");
        stack.push("LEC");

        assertEquals("LEC", stack.pop());
        assertEquals("LIN", stack.pop());
        assertEquals("VER", stack.pop());

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void popThrowsExceptionWhenEmpty() {
        Stack<String> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, () -> stack.pop());
    }
}
