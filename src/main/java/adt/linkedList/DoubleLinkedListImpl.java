package adt.linkedList;

public class DoubleLinkedListImpl<T> extends SingleLinkedListImpl<T> implements DoubleLinkedList<T> {

    protected DoubleLinkedListNode<T> last;

    public DoubleLinkedListImpl() {
        this.head = new DoubleLinkedListNode<>(); // head como nó duplo
        this.last = (DoubleLinkedListNode<T>) this.head;
    }

    @Override
    public void insert(T element) {
        if (element != null) {
            if (isEmpty()) {
                DoubleLinkedListNode<T> newNode = new DoubleLinkedListNode<>(element, new DoubleLinkedListNode<>(), new DoubleLinkedListNode<>());
                this.head = newNode;
                this.last = newNode;
            } else {
                DoubleLinkedListNode<T> nil = new DoubleLinkedListNode<>();
                DoubleLinkedListNode<T> newNode = new DoubleLinkedListNode<>(element, nil, last);
                last.setNext(newNode);
                this.last = newNode;
            }
        }
    }

    @Override
    public void insertFirst(T element) {
        if (element != null) {
            if (isEmpty()) {
                DoubleLinkedListNode<T> newNode = new DoubleLinkedListNode<>(element, new DoubleLinkedListNode<>(), new DoubleLinkedListNode<>());
                this.head = newNode;
                this.last = newNode;
            } else {
                DoubleLinkedListNode<T> newNode = new DoubleLinkedListNode<>(element, (DoubleLinkedListNode<T>) head, new DoubleLinkedListNode<>());
                ((DoubleLinkedListNode<T>) head).setPrevious(newNode);
                head = newNode;
            }
        }
    }

    @Override
    public void remove(T element) {
        if (element != null && !isEmpty()) {
            if (head.getData().equals(element)) {
                removeFirst();
            } else if (last.getData().equals(element)) {
                removeLast();
            } else {
                DoubleLinkedListNode<T> current = (DoubleLinkedListNode<T>) head;
                while (!current.isNIL()) {
                    if (current.getData().equals(element)) {
                        DoubleLinkedListNode<T> prev = current.getPrevious();
                        DoubleLinkedListNode<T> next = (DoubleLinkedListNode<T>) current.getNext();
                        prev.setNext(next);
                        next.setPrevious(prev);
                        break;
                    }
                    current = (DoubleLinkedListNode<T>) current.getNext();
                }
            }
        }
    }

    @Override
    public void removeFirst() {
        if (!isEmpty()) {
            if (head == last) { // Só um elemento
                head = new DoubleLinkedListNode<>();
                last = (DoubleLinkedListNode<T>) head;
            } else {
                head = head.getNext();
                ((DoubleLinkedListNode<T>) head).setPrevious(new DoubleLinkedListNode<>());
            }
        }
    }

    @Override
    public void removeLast() {
        if (!isEmpty()) {
            if (head == last) { // Só um elemento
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
