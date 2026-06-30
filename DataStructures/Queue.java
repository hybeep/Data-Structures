package DataStructures;

import java.io.Serializable;
import java.util.EmptyStackException;

public class Queue<T> implements Serializable{
    
    protected int size;
    protected ListElement<T> first, last;

    public Queue() {
        this.size = 0;
    }
    
    public int add(T data) {
        if (this.size == 0) {
            ListElement<T> newElem = new ListElement<T>(data);
            this.first = newElem;
            this.last = newElem;
        } else {
            ListElement<T> newElem = new ListElement<T>(data);
            this.last.setNext(newElem);
            this.last = newElem;
        }
        this.size += 1;
        return this.size;
    }

    public T remove() {
        if (this.size == 0)
            throw new EmptyStackException();
        T data = this.first.getData();
        this.first = this.first.getNext();
        this.size -= 1;
        return data;
    }

    public T peek() {
        if (this.size == 0)
            throw new EmptyStackException();
        return this.first.getData();
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

}
