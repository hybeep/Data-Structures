package DataStructures;

import java.io.Serializable;
import java.lang.IndexOutOfBoundsException;

public class List<T> implements Serializable{ //Circular list restricted to indexes as linear list.
    
    protected int size; //Number of elements in the list.
    protected ListElement<T> first, last; //First and last elements of the list viewed as a linear list.

    public List() {
        this.size = 0;
    }

    public List(List<T> toCopy) {
        this.size = 0;
        int sizeToCopy = toCopy.size();
        ListElement<T> el = toCopy.first;
        for (int i = 0; i < sizeToCopy; i++) {
            this.add(el.getData());
            el = el.getNext();
        }
    }

    protected ListElement<T> getListElement(int k) {
        if (k < 0 || this.size <= k)
            throw new IndexOutOfBoundsException();
        //Notice that the list cannot be empty here.
        ListElement<T> kElem = this.first;
        for (int i = 0; i < k; i++)
            kElem = kElem.getNext();
        return kElem;
    }

    public int add(T data) {
        ListElement<T> newElem;
        if (this.size == 0) {
            newElem = new ListElement<T>(data);
            newElem.setPrevious(newElem);
            newElem.setNext(newElem);
            this.first = newElem;
            this.last = newElem;
        } else {
            newElem = new ListElement<T>(data, this.last, this.first);
            this.last.setNext(newElem);
            this.first.setPrevious(newElem);
            this.last = newElem;
        }
        this.size += 1;
        return this.size;
    }

    public int add(T data, int k) {
        if (k == this.size)
            return this.add(data);
            
        ListElement<T> kElem = getListElement(k);
        ListElement<T> kPreviousElem = kElem.getPrevious();
        ListElement<T> newElem = new ListElement<T>(data, kPreviousElem, kElem);
        kPreviousElem.setNext(newElem);
        kElem.setPrevious(newElem);
        if (k == 0)
            this.first = newElem;
        this.size += 1;
        return this.size;
    }

    public int addList(List<T> list2) {
        int size2 = list2.size();
        ListElement<T> el = list2.first;
        for (int i = 0; i < size2; i++) {
            this.add(el.getData());
            el = el.getNext();
        }
        return this.size;
    }

    public int addList(List<T> list2, int k) {
        ListElement<T> kelem = this.getListElement(k);
        ListElement<T> k_1elem = kelem.getPrevious();
        int size2 = list2.size();
        List<T> list2Copy = new List<T>(list2);
        k_1elem.setNext(list2Copy.first);
        kelem.setPrevious(list2Copy.last);
        list2Copy.first.setPrevious(k_1elem);
        list2Copy.last.setNext(kelem);
        if (k == 0)
            this.first = list2Copy.first;
        this.size += size2;
        return this.size;
    }

    public T get(int k) {
        return this.getListElement(k).getData();
    }

    public void set(int k, T data) {
        this.getListElement(k).setData(data);
    }

    public T remove(int k) {
        ListElement<T> kElem = this.getListElement(k);
        if (this.size == 1) { //'k' must be 0, since 0 <= 'k' and 'k' < 'size' = 1
            this.size = 0; //this doesn't remove list[0], but because the only method that can add elements
            //to the list at this point is add(T), when a new element is added it modifies first and last
        } else { //Here 'size' > 1.
            ListElement<T> kPreviousElem = kElem.getPrevious();
            ListElement<T> kNextElem = kElem.getNext();
            kPreviousElem.setNext(kNextElem);
            kNextElem.setPrevious(kPreviousElem);
            if (k == 0)
                this.first = kNextElem;
            if (k + 1 == size)
                this.last = kPreviousElem;
            this.size -= 1;
        }
        return kElem.getData();
    }

    public int removeByValue(T data) {
        ListElement<T> el = this.first;
        int count= 0;
        for (int i = 0; i < this.size; i++) {
            if (el.getData() == data) {
                this.remove(i);
                count += 1;
                i -= 1;
            }
            el = el.getNext();
        }
        return count;
    }

    
    public void reverse() {
        if (this.size == 0 || this.size == 1)
            return;

        ListElement<T> el = this.first;
        for (int i = 0; i < this.size; i++) {
            ListElement<T> nextElem = el.getNext();
            ListElement<T> prevElem = el.getPrevious();
            el.setPrevious(nextElem);
            el.setNext(prevElem);
            el = nextElem;
        }
        ListElement<T> first = this.first;
        ListElement<T> last = this.last;
        this.first = last;
        this.last = first;
    }
    
    
    public List<T> slice(int a, int b) { //[a,b)
        if (!(0 <= a && a < b && b <= this.size))
            return new List<T>();
        List<T> slice = new List<T>();
        ListElement<T> el = this.getListElement(a);
        int r = b - a;
        for (int i = 0; i < r; i++) {
            slice.add(el.getData());
            el = el.getNext();
        }
        return slice;
    }

    public List<List<T>> getPermutationsList() {
        List<List<T>> perms = new List<List<T>>();
        if (size == 1) {
            perms.add(this);
        } else if (size > 1) {
            T elemN = this.last.getData();
            List<T> list_n = new List<T>(this);
            list_n.remove(size - 1); //list_n == original list without the nth element 
            List<List<T>> perms_n = list_n.getPermutationsList();//permutations of list without the i-th element
            for (int i = size - 1; 0 <= i; i--) {
                int fn_1 = perms_n.size(); // (n-1)!
                ListElement<List<T>> el = perms_n.first;
                for (int j = 0; j < fn_1; j++) {
                    List<T> l = new List<T>(el.getData());
                    l.add(elemN, i);
                    perms.add(l);
                    el = el.getNext();
                }
            }
        }
        return perms;
    }

    public int size() {
        return this.size;
    }

}
