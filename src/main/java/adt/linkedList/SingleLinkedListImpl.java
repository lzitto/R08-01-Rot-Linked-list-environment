package adt.linkedList;

public class SingleLinkedListImpl<T> implements LinkedList<T> {

    protected SingleLinkedListNode<T> head;

    public SingleLinkedListImpl() {
        this.head = new SingleLinkedListNode<>();
    }

    @Override
    public boolean isEmpty() {
        return head.isNIL();
    }

    @Override
    public int size() {
        int size = 0;
        SingleLinkedListNode<T> aux = head;
        while (!aux.isNIL()) {
            size++;
            aux = aux.getNext();
        }
        return size;
    }

    @Override
    public T search(T element) {
        T result = null;
        if (element != null) {
            SingleLinkedListNode<T> aux = head;
            while (!aux.isNIL()) {
                if (aux.getData().equals(element)) {
                    result = aux.getData();
                    break;
                }
                aux = aux.getNext();
            }
        }
        return result;
    }

    @Override
    public void insert(T element) {
        if (element != null) {
            if (isEmpty()) {
                head = new SingleLinkedListNode<>(element, new SingleLinkedListNode<>());
            } else {
                SingleLinkedListNode<T> aux = head;
                while (!aux.getNext().isNIL()) {
                    aux = aux.getNext();
                }
                aux.setNext(new SingleLinkedListNode<>(element, new SingleLinkedListNode<>()));
            }
        }
    }

    @Override
    public void remove(T element) {
        if (element != null && !isEmpty()) {
            if (head.getData().equals(element)) {
                head = head.getNext();
            } else {
                SingleLinkedListNode<T> aux = head;
                while (!aux.getNext().isNIL() && !aux.getNext().getData().equals(element)) {
                    aux = aux.getNext();
                }
                if (!aux.getNext().isNIL()) {
                    aux.setNext(aux.getNext().getNext());
                }
            }
        }
    }

    @Override
    public T[] toArray() {
        T[] array = (T[]) new Object[size()];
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
