package dataStructures;

/**
 * @author Pedro Catarino (60597) pm.catarino@campus.fct.unl.pt
 * @author Miguel Matos Barreto (61891) mm.barreto@campus.fct.unl.pt
 **/

public class BSTKeyOrderIterator<K, V> implements Iterator<Entry<K, V>> {
    private static final long serialVersionUID = 0L;
    protected BSTNode<K, V> root;
    protected Stack<BSTNode<K, V>> path;

    public BSTKeyOrderIterator(BSTNode<K, V> root) {
        this.path = new StackInList<BSTNode<K, V>>();
        this.root = root;
        this.rewind();
    }

    @Override
    public boolean hasNext() {
        return (!path.isEmpty());
    }

    @Override
    @SuppressWarnings("unchecked")
    public Entry<K, V> next() throws NoSuchElementException {
        if (!this.hasNext())
            throw new NoSuchElementException();

        BSTNode<K, V> node = path.pop();

        if (node.getRight() != null)
            minNode(node.getRight());

        return node.getEntry();
    }

    @Override
    public void rewind() {
        path = new StackInList<BSTNode<K, V>>();
        minNode(root);
    }

    private void minNode(BSTNode<K, V> node) {
        while (node != null) {
            path.push(node);
            node = node.getLeft();
        }
    }

}