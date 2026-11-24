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
        if(root == null)
        return new LinkedList<>(); // empty list, not null
    LinkedList<T> list = new LinkedList<>();
    inOrderRec(root, list);
     return list;
    }
    private void inOrderRec(BSTNode<K,T> node, LinkedList<T> list){
        if(node == null)
        return ;
        inOrderRec(node.left, list);
        list.insert(node.data);
        inOrderRec(node.right,list);
    }

    @Override
    public LinkedList<T> rangeSearch(K low, K high) {
        // TODO (Nawaf bin Jurayyan)
      if(root == null)
        return new LinkedList<>(); // empty list, not null
    LinkedList<T> list = new LinkedList<>();
    rangeSearchRec(root, low, high, list);
    return list;
    }
    private void rangeSearchRec(BSTNode<K,T> node, K low, K high, LinkedList<T> list){
         if(node == null)
            return;
        // will go in in-order traversal and check if the key is in the range or not
         if(node.key.compareTo(low) > 0)
            rangeSearchRec(node.left, low, high, list);
        
         if(node.key.compareTo(low) >= 0 && node.key.compareTo(high) <= 0)
            list.insert(node.data);
        
         if(node.key.compareTo(high) < 0)
            rangeSearchRec(node.right, low, high, list);
            }

    @Override
    public int nbKeyComp(K key) {
        // TODO (Nawaf bin Jurayyan)
        if (root == null || key == null)
            return 0;

        return numberOfComparnods(root, key);

    }

    private int numberOfComparnods(BSTNode<K,T> node, K key) {
        if(node == null) return 0;
        
        int com = node.key.compareTo(key);
        
        if(com == 0)
            return 1;
        else if(com>0)
            return 1+ numberOfComparnods(node.left, key);
        else
            return 1+ numberOfComparnods(node.right, key);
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
