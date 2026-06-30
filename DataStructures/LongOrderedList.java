package DataStructures;

public class LongOrderedList<N extends Number> extends OrderedList<N> {

    final protected int DEFAULT_SUBSIZE = 1024;

    final protected int ORDER; // 0 orders least to greatest, any other greatest to least
    final protected int SUBSIZE;
    protected List<ListElement<N>> shortcuts;

    public LongOrderedList() {
        super();
        this.ORDER = 0;
        this.SUBSIZE = DEFAULT_SUBSIZE;
        this.shortcuts = new List<ListElement<N>>();
    }

    public LongOrderedList(int o) {
        super();
        this.ORDER = o;
        this.SUBSIZE = DEFAULT_SUBSIZE;
        this.shortcuts = new List<ListElement<N>>();
    }

    public LongOrderedList(int o, int subsize) {
        super();
        this.ORDER = o;
        this.SUBSIZE = subsize > 1 ? subsize : DEFAULT_SUBSIZE;
        this.shortcuts = new List<ListElement<N>>();
    }

    public LongOrderedList(int o, List<N> toCopy) {
        super();
        this.ORDER = o;
        int sizeToCopy = toCopy.size();
        int sub = (int) Math.sqrt(sizeToCopy);
        this.SUBSIZE = sub > 1 ? sub : DEFAULT_SUBSIZE;
        this.shortcuts = new List<ListElement<N>>();
        for (int i = 0; i < sizeToCopy; i++)
            this.add(toCopy.get(i));
    }

    @Override
    protected ListElement<N> getListElement(int k) {
        if (k < 0 || this.size <= k)
            throw new IndexOutOfBoundsException();
        //Notice that the list cannot be empty here.
        int numShortcut = k / SUBSIZE;
        int remain = k % SUBSIZE;
        ListElement<N> kElem = this.shortcuts.get(numShortcut);
        for (int i = 0; i < remain; i++)
            kElem = kElem.getNext();
        return kElem;
    }

    @Override
    public int add(N data) {
        if (this.binarySearch(data) != -1)
            return this.size;
        int k = binarySearchPos(data);
        super.add(data);
        int numShortcut = k % SUBSIZE == 0 ? k / SUBSIZE : (k / SUBSIZE) + 1;
        int shortcutsSize = this.shortcuts.size();
        for (int i = numShortcut; i < shortcutsSize; i++)
            this.shortcuts.set(i, this.shortcuts.get(i).getPrevious());
        if ((this.size - 1) % SUBSIZE == 0)
            this.shortcuts.add(this.last);
        return this.size;
    }

    public int order() {
        return this.ORDER;
    }

    public int subsize() {
        return this.SUBSIZE;
    }

}
