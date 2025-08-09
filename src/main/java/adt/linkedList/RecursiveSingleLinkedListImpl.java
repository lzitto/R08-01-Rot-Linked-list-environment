package adt.linkedList;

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
        if (isEmpty()) {
            return null;
        } else if (this.data.equals(element)) {
            return this.data;
        } else {
            return next.search(element);
        }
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
            if (this.data.equals(element)) {
                this.data = next.getData();
                this.next = next.getNext();
            } else {
                next.remove(element);
            }
        }
    }

    @Override
    public T[] toArray() {
        T[] array = (T[]) new Object[size()];
        toArray(array, 0);
        return array;
    }

    private void toArray(T[] array, int index) {
        if (!isEmpty()) {
            array[index] = this.data;
            next.toArray(array, index + 1);
        }
    }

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
