package adt.linkedList;

public class RecursiveDoubleLinkedListImpl<T> extends RecursiveSingleLinkedListImpl<T> implements DoubleLinkedList<T> {

    protected RecursiveDoubleLinkedListImpl<T> previous;

    public RecursiveDoubleLinkedListImpl() {
        this.data = null; // NIL
        this.next = new RecursiveDoubleLinkedListImpl<>();
        this.previous = null;
    }

    @Override
    public void insertFirst(T element) {
        if (element != null) {
            if (isEmpty()) {
                this.data = element;
                this.next = new RecursiveDoubleLinkedListImpl<>();
                ((RecursiveDoubleLinkedListImpl<T>) this.next).previous = this;
                this.previous = new RecursiveDoubleLinkedListImpl<>();
                ((RecursiveDoubleLinkedListImpl<T>) this.previous).next = this;
            } else {
                RecursiveDoubleLinkedListImpl<T> newHead = new RecursiveDoubleLinkedListImpl<>();
                newHead.data = this.data;
                newHead.next = this.next;
                ((RecursiveDoubleLinkedListImpl<T>) newHead.next).previous = newHead;
                newHead.previous = this;

                this.data = element;
                this.next = newHead;
            }
        }
    }

    @Override
    public void removeFirst() {
        if (!isEmpty()) {
            if (this.next.isEmpty()) {
                this.data = null;
                this.next = new RecursiveDoubleLinkedListImpl<>();
                this.previous = null;
            } else {
                this.data = this.next.getData();
                this.next = this.next.getNext();
                if (this.next instanceof RecursiveDoubleLinkedListImpl) {
                    ((RecursiveDoubleLinkedListImpl<T>) this.next).previous = this;
                }
            }
        }
    }

    @Override
    public void removeLast() {
        if (!isEmpty()) {
            if (this.next.isEmpty()) {
                this.data = null;
                this.next = new RecursiveDoubleLinkedListImpl<>();
            } else {
                ((RecursiveDoubleLinkedListImpl<T>) this.next).removeLast();
            }
        }
    }

    @Override
    public void insert(T element) {
        if (element != null) {
            if (isEmpty()) {
                this.data = element;
                this.next = new RecursiveDoubleLinkedListImpl<>();
                ((RecursiveDoubleLinkedListImpl<T>) this.next).previous = this;
                if (this.previous == null) {
                    this.previous = new RecursiveDoubleLinkedListImpl<>();
                    ((RecursiveDoubleLinkedListImpl<T>) this.previous).next = this;
                }
            } else {
                ((RecursiveDoubleLinkedListImpl<T>) this.next).insert(element);
            }
        }
    }

    public RecursiveDoubleLinkedListImpl<T> getPrevious() {
        return previous;
    }

    public void setPrevious(RecursiveDoubleLinkedListImpl<T> previous) {
        this.previous = previous;
    }
}
