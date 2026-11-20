/*
 * Shared file. The owner of each method is written above it.
 *   BST core (constructor, empty, size, findKey, retrieve, insert, removeKey): Abdulrahman Aldawood
 *   inOrder, rangeSearch, nbKeyComp: Nawaf bin Jurayyan
 *   height: Mohammed Saud Altamimi
 */
public class BST<K extends Comparable<K>, T> implements IBST<K, T> {

    // TODO (Abdulrahman Aldawood): fields (root, current, size counter)
    public BSTNode<K, T> root; 
    public BSTNode<K, T> current;
    public int size;
    // ======================= Abdulrahman Aldawood =======================
    public BST() {
        root = current = null;
        size = 0;
    }

    @Override
    public boolean empty() {
        return root == null;
    }

    @Override
    public int size() {
        // TODO (Abdulrahman Aldawood)
        return 0;
    }

    @Override
    public boolean findKey(K key) {
        // TODO (Abdulrahman Aldawood)
        return false;
    }

    @Override
    public T retrieve() {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public boolean insert(K key, T data) {
        // TODO (Abdulrahman Aldawood)
        return false;
    }

    @Override
    public boolean removeKey(K key) {
        // TODO (Abdulrahman Aldawood)
        return false;
    }

    // ======================= Nawaf bin Jurayyan =======================
    @Override
    public LinkedList<T> inOrder() {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public LinkedList<T> rangeSearch(K low, K high) {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public int nbKeyComp(K key) {
        // TODO (Nawaf bin Jurayyan)
        return 0;
    }

    // ======================= Mohammed Saud Altamimi =======================
    @Override
    public int height() {
        // TODO (Mohammed Saud Altamimi)
        return 0;
    }
}
