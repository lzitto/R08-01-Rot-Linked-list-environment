package adt.linkedList;

public class DoubleLinkedListImpl<T> extends SingleLinkedListImpl<T> implements DoubleLinkedList<T> {

    protected DoubleLinkedListNode<T> last;

    public DoubleLinkedListImpl() {
        this.head = new DoubleLinkedListNode<>();
        this.last = (DoubleLinkedListNode<T>) head;
    }

    @Override
    public void insert(T element) {
        if (element != null) {
            DoubleLinkedListNode<T> newNode = new DoubleLinkedListNode<>();
            newNode.setData(element);
            newNode.setNext(new DoubleLinkedListNode<>());
            newNode.setPrevious(last);

            if (isEmpty()) {
                head = newNode;
            } else {
                last.setNext(newNode);
            }
            last = newNode;
        }
    }

    @Override
    public void insertFirst(T element) {
        if (element != null) {
            DoubleLinkedListNode<T> newNode = new DoubleLinkedListNode<>();
            newNode.setData(element);
            newNode.setNext((DoubleLinkedListNode<T>) head);
            newNode.setPrevious(new DoubleLinkedListNode<>());

            if (isEmpty()) {
                last = newNode;
            } else {
                ((DoubleLinkedListNode<T>) head).setPrevious(newNode);
            }
            head = newNode;
        }
    }

    @Override
    public void removeFirst() {
        if (!isEmpty()) {
            head = head.getNext();
            if (head.isNIL()) {
                last = (DoubleLinkedListNode<T>) head;
            } else {
                ((DoubleLinkedListNode<T>) head).setPrevious(new DoubleLinkedListNode<>());
            }
        }
    }

    @Override
    public void removeLast() {
        if (!isEmpty()) {
            if (head == last) {
                head = new DoubleLinkedListNode<>();
                last = (DoubleLinkedListNode<T>) head;
            } else {
                last = last.getPrevious();
                last.setNext(new DoubleLinkedListNode<>());
            }
        }
    }

    public DoubleLinkedListNode<T> getLast() {
        return last;
    }

    public void setLast(DoubleLinkedListNode<T> last) {
        this.last = last;
    }
}
