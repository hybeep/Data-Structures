package DataStructures;

public class Tuple<T>{
    
    final private int n;
    private ListElement<T> first, last;

    public Tuple(int n) {
        this.n = n > 0 ? n : 1;
        List<ListElement<T>> tupleElems = new List<ListElement<T>>();
        int max = this.n; 
        for (int i = 0; i < max; i++)
            tupleElems.add(new ListElement<T>());
        this.first = tupleElems.get(0);
        this.last = tupleElems.get(this.n - 1);
        this.first.setPrevious(this.last);
        this.last.setNext(this.first);
        for (int i = 1; i < max; i++)
            tupleElems.get(i).setPrevious(tupleElems.get(i - 1));
        max -= 1;
        for (int i = 0; i < max; i++)
            tupleElems.get(i).setNext(tupleElems.get(i + 1));
    }

    public Tuple(Tuple<T> toCopy) {
        this(toCopy.n());
        for (int i = 0; i < this.n; i++)
            this.set(i, toCopy.get(i));
    }

    protected ListElement<T> getListElement(int k) {
        if (k < 0 || this.n <= k)
            throw new IndexOutOfBoundsException();
        //Notice that the list cannot be empty here.
        ListElement<T> kElem = this.first;
        for (int i = 0; i < k; i++)
            kElem = kElem.getNext();
        return kElem;
    }

    public T get(int k) {
        if (!(0 <= k && k < this.n))
            throw new IndexOutOfBoundsException();
        return this.getListElement(k).getData();
    }

    public void set(int k, T data) {
        if (!(0 <= k && k < this.n))
            throw new IndexOutOfBoundsException();
        this.getListElement(k).setData(data);
    }

    public int n() {
        return this.n;
    }

}
