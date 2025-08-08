package adt.linkedList;

import java.lang.reflect.Array;

public class RecursiveSingleLinkedListImpl<T> implements LinkedList<T> {

    protected T data;
    protected RecursiveSingleLinkedListImpl<T> next;

    public RecursiveSingleLinkedListImpl() {
        this.data = null;
        this.next = null;
    }

    @Override
    public boolean isEmpty() {
        return this.data == null;
    }

    @Override
    public int size() {
        if (isEmpty()) {
            return 0;
        }
        return 1 + next.size();
    }

    @Override
    public T search(T element) {
        if (isEmpty() || element == null) {
            return null;
        }
        if (element.equals(this.data)) {
            return this.data;
        }
        return next.search(element);
    }

    @Override
    public void insert(T element) {
        if (element != null) {
            if (isEmpty()) {
                this.data = element;
                this.next = new RecursiveSingleLinkedListImpl<>();
            } else {
                next.insert(element);
            }
        }
    }

    @Override
    public void remove(T element) {
        if (!isEmpty() && element != null) {
            if (element.equals(this.data)) {
                // Copia os dados do próximo para o atual
                this.data = next.data;
                this.next = next.next;
            } else {
                next.remove(element);
            }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        int size = size();
        T[] array = (T[]) new Object[size];
        fillArray(array, 0);
        return array;
    }

    private void fillArray(T[] array, int index) {
        if (!isEmpty()) {
            array[index] = this.data;
            next.fillArray(array, index + 1);
        }
    }

    // Getters e setters
    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public RecursiveSingleLinkedListImpl<T> getNext() {
        return next;
    }

    public void setNext(RecursiveSingleLinkedListImpl<T> next) {
        this.next = next;
    }
}
