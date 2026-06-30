package DataStructures;

public class BinaryTree<T> {

    private T info;
    private BinaryTree<T> r, l;
    
    public BinaryTree(T info) {
		this.info = info;
    }

	public BinaryTree(BinaryTree<T> bt) {
		this.info = bt.getInfo();
		if (bt.hasL())
			this.l = new BinaryTree<T>(bt.getL());
		if (bt.hasR())
			this.r = new BinaryTree<T>(bt.getR());
	}

    public BinaryTree(T info, T lInfo, T rInfo) {
		this.info = info;
		this.l = new BinaryTree<T>(lInfo);
		this.r = new BinaryTree<T>(rInfo);
    }

	public BinaryTree(T info, BinaryTree<T> l, BinaryTree<T> r) {
		this.info = info;
		this.l = l;
		this.r = r;
	}

	public BinaryTree(T info, BinaryTree<T> l, T rInfo) {
		this.info = info;
		this.l = l;
		this.r = new BinaryTree<T>(rInfo);
    }

	public BinaryTree(T info, T lInfo, BinaryTree<T> r) {
		this.info = info;
		this.l = new BinaryTree<T>(lInfo);
		this.r = r;
    }

	public BinaryTree(T info, T sInfo, int side) {
		this.info = info;
		if (side == 0)
			this.l = new BinaryTree<T>(sInfo);
		else
			this.r = new BinaryTree<T>(sInfo);
	}

    public BinaryTree(T info, BinaryTree<T> sTree, int side) {
		this.info = info;
		if (side == 0)
			this.l = sTree;
		else
			this.r = sTree;
    }

    public T getInfo() {
		return this.info;
	}

	public void setInfo(T info) {
		this.info = info;
	}

	public BinaryTree<T> getL() {
		return this.l;
	}
	
	public void setL(BinaryTree<T> l) {
		this.l = l;
	}

	public BinaryTree<T> getR() {
		return this.r;
	}

	public void setR(BinaryTree<T> r) {
		this.r = r;
	}

	public boolean hasL() {
		return this.l != null;
	}

	public boolean hasR() {
		return this.r != null;
	}

}