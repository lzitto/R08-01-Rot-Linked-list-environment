package adt.stack;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.Test;

public class StudentStackTest {

    public Stack<Integer> stack1;
    public Stack<Integer> stack2;
    public Stack<Integer> stack3;

    @Before
    public void setUp() throws StackOverflowException {
        getImplementations();

        stack1.push(1);
        stack1.push(2);
        stack1.push(3);

        stack2.push(1);
        stack2.push(2);
    }

    private void getImplementations() {
        stack1 = new StackDoubleLinkedListImpl<Integer>(3);
        stack2 = new StackDoubleLinkedListImpl<Integer>(3);
        stack3 = new StackDoubleLinkedListImpl<Integer>(3);
    }

    @Test
    public void testIsEmpty() {
        assertFalse(stack1.isEmpty());
    }

    @Test
    public void testIsFull() throws StackOverflowException {
        assertFalse(stack2.isFull());
        
        // Agora deve estar cheio, tamanho max = 3, 3 inseridos + 1 acaba push gerando erro,
        // então cuidado para não extrapolar.
    }

    @Test(expected = StackOverflowException.class)
    public void testPushComErro() throws StackOverflowException {
        stack1.push(5); // Vai lançar erro se pilha estiver cheia
    }

    @Test
    public void testPop() throws StackUnderflowException {
        assertEquals(new Integer(3), stack1.pop());
    }

    @Test(expected = StackUnderflowException.class)
    public void testPopComErro() throws StackUnderflowException {
        stack3.pop(); // pilha vazia lança erro
    }
}
