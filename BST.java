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
        return size;
    }

    @Override
    public boolean findKey(K key) {
        if(empty() || key == null)
            return false;
        BSTNode<K,T> q = root , p = root;
        while(p != null){
            q = p;
            if (p.key.compareTo(key) == 0){
                current = p;
                return true;
            }
            else if (p.key.compareTo(key) > 0)
                p = p.left;
            else 
                p = p.right;
        }
        current = q;
        return false;
    }

    @Override
    public T retrieve() {
        return current.data;
    }

    @Override
    public boolean insert(K key, T data) {
        if(key == null)
            return false;
        BSTNode<K,T> p = current;
        if(findKey(key)){
            current = p;
            return false;
        }
        else{
            p = new BSTNode<K,T>(key , data); 
            if(empty()){
                root = current = p;
            }
            else if(current.key.compareTo(p.key) < 0){
                current.right = p;
                current = current.right;
            }
            else{
                current.left = p;
                current = current.left;
            }    
            size++;
            return true;
        }
    }

@Override
public boolean removeKey(K key) {
   if(key == null)
        return false;
    BSTNode<K,T> q = null, p = root;
    while(p != null){
        int c = p.key.compareTo(key);
        if(c == 0)
            break;
        q = p;
        if(c < 0)
            p = p.right;
        else
            p = p.left;
    }
    if (p == null)
        return false;
    else{// we faound what we wants to delete
        
        // case 3
        if(p.left != null && p.right != null){
            BSTNode<K,T> Pmin = p , min = p.right;
            while(min.left != null){
                Pmin = min;
                min = min.left;
            }
            p.data = min.data;
            p.key = min.key;
            if (Pmin == p)
                Pmin.right = min.right;
            else
                Pmin.left = min.right;
            
        }
        else{ // case 1,2
            BSTNode<K,T> chiled;
            if(p.left != null)
                chiled = p.left;
            else
                chiled = p.right;
            if (q == null){
                root = chiled;
            }
            else if(q.left == p)
                q.left = chiled;
            else
                q.right = chiled;
        }
        size --;
        current = root;
        return true;
    }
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
        return recHeight(root);
    }
    private int recHeight(BSTNode<K,T> node){
        if(node==null)
            return 0;

        int l=recHeight(node.left);
        int r=recHeight(node.right);

        if(l > r)
            return 1+l;
        else
            return 1+r;
    }
}
