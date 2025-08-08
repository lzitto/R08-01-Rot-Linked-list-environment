package adt.stack;

import adt.linkedList.DoubleLinkedList;
import adt.linkedList.DoubleLinkedListImpl;

public class StackDoubleLinkedListImpl<T> implements Stack<T> {

    protected DoubleLinkedList<T> top;
    protected int maxSize; // capacidade máxima

    public StackDoubleLinkedListImpl(int maxSize) {
        this.maxSize = maxSize;
        this.top = new DoubleLinkedListImpl<T>();
    }

    @Override
    public void push(T element) throws StackOverflowException {
        if (isFull()) {
            throw new StackOverflowException();
        }
        if (element != null) {
            top.insert(element);
        }
    }

    @Override
    public T pop() throws StackUnderflowException {
        if (isEmpty()) {
            throw new StackUnderflowException();
        }
        T lastElement = getLastElement();
        top.remove(lastElement);
        return lastElement;
    }

    @Override
    public T top() {
        if (isEmpty()) {
            return null;
        }
        return getLastElement();
    }

    @Override
    public boolean isEmpty() {
        return top.isEmpty();
    }

    @Override
    public boolean isFull() {
        return top.size() == maxSize;
    }

    private T getLastElement() {
        T[] array = top.toArray();
        return array[array.length - 1];
    }
}

