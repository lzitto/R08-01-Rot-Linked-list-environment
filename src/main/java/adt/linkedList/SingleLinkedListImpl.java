package adt.linkedList;

import java.lang.reflect.Array;

public class SingleLinkedListImpl<T> implements LinkedList<T> {

    protected SingleLinkedListNode<T> head;

    public SingleLinkedListImpl() {
        this.head = new SingleLinkedListNode<T>();
    }

    @Override
    public boolean isEmpty() {
        return head.isNIL();
    }

    @Override
    public int size() {
        int count = 0;
        SingleLinkedListNode<T> aux = head;
        while (!aux.isNIL()) {
            count++;
            aux = aux.getNext();
        }
        return count;
    }

    @Override
    public T search(T element) {
        if (element == null) return null;
        SingleLinkedListNode<T> aux = head;
        while (!aux.isNIL()) {
            if (element.equals(aux.getData())) {
                return aux.getData();
            }
            aux = aux.getNext();
        }
        return null;
    }

    @Override
    public void insert(T element) {
        if (element == null) return;

        SingleLinkedListNode<T> aux = head;
        while (!aux.isNIL()) {
            aux = aux.getNext();
        }
        aux.setData(element);
        aux.setNext(new SingleLinkedListNode<T>());
    }

    @Override
    public void remove(T element) {
        if (isEmpty() || element == null) return;

        if (element.equals(head.getData())) {
            head = head.getNext();
            return;
        }

        SingleLinkedListNode<T> aux = head;
        while (!aux.isNIL() && !aux.getNext().isNIL()) {
            if (element.equals(aux.getNext().getData())) {
                aux.setNext(aux.getNext().getNext());
                return;
            }
            aux = aux.getNext();
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        int size = size();
        if (size == 0) {
            return (T[]) new Object[0];
        }
        T firstData = head.getData();
        T[] array = (T[]) Array.newInstance(firstData.getClass(), size);
        SingleLinkedListNode<T> aux = head;
        int i = 0;
        while (!aux.isNIL()) {
            array[i++] = aux.getData();
            aux = aux.getNext();
        }
        return array;
    }

    public SingleLinkedListNode<T> getHead() {
        return head;
    }

    public void setHead(SingleLinkedListNode<T> head) {
        this.head = head;
    }
}
