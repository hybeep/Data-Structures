package DataStructures;

import java.util.EmptyStackException;

public class Stack<T> {
    
    protected int size;
    protected ListElement<T> last;

    public Stack() {
        this.size = 0;
    }
    
    public int push(T data) {
        if (this.size == 0) {
            ListElement<T> newElem = new ListElement<T>(data);
            newElem.setPrevious(newElem);
            this.last = newElem;
        } else {
            ListElement<T> newElem = new ListElement<T>(data, this.last);
            this.last = newElem;
        }
        this.size += 1;
        return this.size;
    }

    public T pop() {
        if (this.size == 0)
            throw new EmptyStackException();
        T data = this.last.getData();
        this.last = this.last.getPrevious();
        this.size -= 1;
        return data;
    }

    public T peek() {
        if (this.size == 0)
            throw new EmptyStackException();
        return this.last.getData();
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

}
