package DataStructures;

import java.io.Serializable;

public class ListElement<T> implements Serializable{

    private T data;
    private ListElement<T> previous, next;

    public ListElement(T data, ListElement<T> previous, ListElement<T> next) {
        this.data = data;
        this.previous = previous;
        this.next = next;
    }

    public ListElement(ListElement<T> previous, ListElement<T> next) {
        this.previous = previous;
        this.next = next;
    }

    public ListElement(ListElement<T> previous, T data) {
        this.data = data;
        this.previous = previous;
    }

    public ListElement(T data, ListElement<T> next) {
        this.data = data;
        this.next = next;
    }

    public ListElement(T data) {
        this.data = data;
    }

    public ListElement() {}

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public ListElement<T> getPrevious() {
        return this.previous;
    }

    public void setPrevious(ListElement<T> previous) {
        this.previous = previous;
    }

    public ListElement<T> getNext() {
        return this.next;
    }

    public void setNext(ListElement<T> next) {
        this.next = next;
    }

}
