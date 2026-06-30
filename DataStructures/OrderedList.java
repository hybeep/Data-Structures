package DataStructures;

public class OrderedList<N extends Number> extends List<N> { //Ordered list of numbers without repetitions.
    
    public OrderedList() {
        super();
    } 

    public OrderedList(List<N> toCopy) {
        super();
        int sizeToCopy = toCopy.size();
        for (int i = 0; i < sizeToCopy; i++)
            this.add(toCopy.get(i));
    }

    @Override
    public int add(N data) {
        if (this.binarySearch(data) != -1)
            return this.size;
        ListElement<N> newElem;
        int k = binarySearchPos(data);
        if (this.size == 0) {
            newElem = new ListElement<N>(data);
            newElem.setPrevious(newElem);
            newElem.setNext(newElem);
            this.first = newElem;
            this.last = newElem;
        } else if (k == this.size) {
            newElem = new ListElement<N>(data, this.last, this.first);
            this.last.setNext(newElem);
            this.first.setPrevious(newElem);
            this.last = newElem;
        } else {
            ListElement<N> kElem = this.getListElement(k);
            ListElement<N> kPreviousElem = kElem.getPrevious();
            newElem = new ListElement<N>(data, kPreviousElem, kElem);
            kPreviousElem.setNext(newElem);
            kElem.setPrevious(newElem);
            if (k == 0)
                this.first = kElem;
        }
        this.size += 1;
        return this.size;
    }

    @Override
    public int add(N data, int k) {
        //this.remove(k);
        this.add(data);
        return this.size;
    }

    @Override
    public int addList(List<N> list2) {
        int size2 = list2.size();
        for (int i = 0; i < size2; i++)
            this.add(list2.get(i));
        return this.size;
    }

    @Override
    public int addList(List<N> list2, int k) {
        return this.addList(list2);
    }

    @Override
    public void set(int k, N data) {
        this.remove(k);
        this.add(data);
    }

    public int binarySearch(N data) {
        if (this.size == 0)
            return -1;
        int min = 0, max = size - 1, t;
        Double dData = data.doubleValue();
        while (max != min) {
            t = (max - min) / 2;
            ListElement<N> midElem = this.getListElement(min + t);
            if (midElem.getData().doubleValue() < dData)
                min = max - t;
            else
                max = min + t;
        }
        if (this.getListElement(min).getData().doubleValue() == dData)
            return min;
        return -1;
    }

    public int binarySearchPos(N data) {
        if (this.size == 0)
            return 0;
        int min = 0, max = this.size, t;
        Double dData = data.doubleValue();
        while (max != min) {
            t = (max - min) / 2;
            ListElement<N> midElem = this.getListElement(min + t);
            if (midElem.getData().doubleValue() < dData)
                min = max - t;
            else
                max = min + t;
        }
        return min;
    }

}
