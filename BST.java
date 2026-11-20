/*
 * Shared file. The owner of each method is written above it.
 *   BST core (constructor, empty, size, findKey, retrieve, insert, removeKey): Abdulrahman Aldawood
 *   inOrder, rangeSearch, nbKeyComp: Nawaf bin Jurayyan
 *   height: Mohammed Saud Altamimi
 */
public class BST<K extends Comparable<K>, T> implements IBST<K, T> {

    // TODO (Abdulrahman Aldawood): fields (root, current, size counter)

    // ======================= Abdulrahman Aldawood =======================
    public BST() {
        // TODO (Abdulrahman Aldawood)
    }

    @Override
    public boolean empty() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public boolean findKey(K key) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public T retrieve() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public boolean insert(K key, T data) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public boolean removeKey(K key) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    // ======================= Nawaf bin Jurayyan =======================
    @Override
    public LinkedList<T> inOrder() {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<T> rangeSearch(K low, K high) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public int nbKeyComp(K key) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    // ======================= Mohammed Saud Altamimi =======================
    @Override
    public int height() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }
}
