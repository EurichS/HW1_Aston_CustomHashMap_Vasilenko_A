import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
class TreeNodeBucket<K, V> implements Bucketable<K, V> {
    private TreeNode<K, V> root;
    private int size;

    @Override
    public void put(int hash, K key, V value) {
        if (root == null) {
            root = new TreeNode<>(hash, key, value, null);
            size=1;
            return;
        }


        TreeNode<K, V> existingNode = root.getTree(root, key, hash);
        if (existingNode != null) {
            existingNode.value = value;
            return;
        }


        root = root.putTree(root, key, value, hash);
        size++;
    }

    @Override
    public V get(int hash, K key) {
        TreeNode<K, V> node = root.getTree(root, key, hash);
        return (node != null) ? node.value : null;
    }

    @Override
    public V remove(int hash, K key) {
        if (root == null) {
            return null;
        }
        TreeNode<K, V> existingNode = root.getTree(root, key, hash);
        if (existingNode == null) {
            return null;
        }
        V oldValue = existingNode.value;
        root = root.removeTree(root, key, hash);
        size--;
        return oldValue;
    }



    // Этот метод не должен вызываться для TreeNodeBucket
    @Override
    public Bucketable<K, V> treeify(int minTreeifyCapacity, int treeifyThreshold) {

        return this;
    }

    @Override
    public Bucketable<K, V> untreeify(int untreeifyThreshold) {

        if (size <= untreeifyThreshold) {
            LinkedListBucket<K, V> listBucket = new LinkedListBucket<>();

            Node<K, V> head = root.toLinkedList();
            listBucket.setRoot(head) ;
            listBucket.setSize(size);
            return listBucket;
        }
        return this;
    }

    @Override
    public java.util.List<Node<K, V>> getAllNodes() {
        java.util.List<Node<K, V>> nodes = new java.util.ArrayList<>(size);
        if (root != null) {

            collectNodes(root, nodes);
        }
        return nodes;
    }

    private void collectNodes(TreeNode<K, V> node, java.util.List<Node<K, V>> nodes) {
        if (node != null) {
            nodes.add(node);
            collectNodes(node.left, nodes);
            collectNodes(node.right, nodes);
        }
    }
}