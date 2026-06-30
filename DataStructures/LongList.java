package DataStructures;

public class LongList<T> extends List<T> {
    
    /*
     * A LongList is a List with shortcuts to certain elements in order to
     * use less resources to reach an element in the list.
     */

    /* 
     * Let n be the size of the list, and s the separation between shortcuts, then:
     * O(s) = n/s + s
     * dO/ds = 1 - n/s^2
     * if dO/ds = 0, then
     * n/s^2 = 1, i.e. n = s^2
     * then O(s) = s^2/s + s = 2s = 2sqrt(n)
     * In a list with 1_000_000 elements, a separation between shortcuts of 1_000
     * would be faster than any other configuration.  
     */

    final protected int DEFAULT_SUBSIZE = 1024;

    final protected int SUBSIZE;
    protected List<ListElement<T>> shortcuts;

    public LongList() {
        super();
        this.shortcuts = new List<ListElement<T>>();
        this.SUBSIZE = DEFAULT_SUBSIZE;
    }

    public LongList(int subsize) {
        super();
        this.shortcuts = new List<ListElement<T>>();
        this.SUBSIZE = subsize > 1 ? subsize : DEFAULT_SUBSIZE;
    }

    public LongList(List<T> toCopy) {
        super();
        this.shortcuts = new List<ListElement<T>>();
        int sizeToCopy = toCopy.size();
        int sub = (int) Math.sqrt(sizeToCopy);
        this.SUBSIZE = sub > 1 ? sub : DEFAULT_SUBSIZE;
        for (int i = 0; i < sizeToCopy; i++)
            this.add(toCopy.get(i));
    }

    @Override
    protected ListElement<T> getListElement(int k) {
        if (k < 0 || this.size <= k)
            throw new IndexOutOfBoundsException();
        //Notice that the list cannot be empty here.
        int numShortcut = k / SUBSIZE;
        int remain = k % SUBSIZE;
        ListElement<T> kElem = this.shortcuts.get(numShortcut);
        for (int i = 0; i < remain; i++)
            kElem = kElem.getNext();
        return kElem;
    }

    @Override
    public int add(T data) {
        super.add(data);
        if ((this.size - 1) % SUBSIZE == 0)
            this.shortcuts.add(this.last);
        return this.size;
    }

    @Override
    public int add(T data, int k) {
        super.add(data, k);
        int numShortcut = k % SUBSIZE == 0 ? k / SUBSIZE : (k / SUBSIZE) + 1;
        int shortcutsSize = this.shortcuts.size();
        for (int i = numShortcut; i < shortcutsSize; i++)
            this.shortcuts.set(i, this.shortcuts.get(i).getPrevious());
        if ((this.size - 1) % SUBSIZE == 0)
            this.shortcuts.add(this.last);
        return this.size;
    }

    @Override
    public T remove(int k) {
        T data = super.remove(k);
        if (size == 0) {
            this.shortcuts = new List<ListElement<T>>();
        } else { //Here 'size' > 1.
            int numShortcut = k % SUBSIZE == 0 ? k / SUBSIZE : (k / SUBSIZE) + 1;
            int shortcutsSize = this.shortcuts.size();
            for (int i = numShortcut; i < shortcutsSize; i++)
                this.shortcuts.set(i, this.shortcuts.get(i).getNext());
            if (this.size % SUBSIZE == 0)
                this.shortcuts.remove(shortcutsSize - 1);
        }
        return data;
    }

    public int subsize() {
        return this.SUBSIZE;
    }

}