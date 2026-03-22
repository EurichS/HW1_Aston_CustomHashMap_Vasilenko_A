// Узел для бинарного дерева
class TreeNode<K, V> extends Node<K, V> {
    TreeNode<K, V> parent;
    TreeNode<K, V> left;
    TreeNode<K, V> right;

    public TreeNode(int hash, K key, V value, Node<K, V> next) {
        super(hash, key, value, next);
    }


    public TreeNode<K, V> putTree(TreeNode<K, V> root, K key, V value, int hash) {
        if (root == null) {
            return new TreeNode<>(hash, key, value, null);
        }

        int cmp = compareKeys(key, root.key);

        if (cmp <0) {
            root.left = putTree(root.left, key, value, hash);
            if (root.left != null) root.left.parent = root;
        } else if (cmp > 0) {
            root.right = putTree(root.right, key, value, hash);
            if (root.right != null) root.right.parent = root;
        } else {

            root.value = value;
        }
        return root;
    }


    public TreeNode<K, V> getTree(TreeNode<K, V> root, K key, int hash) {
        if (root == null) {
            return null;
        }

        int cmp = compareKeys(key, root.key);

        if (cmp <0) {
            return getTree(root.left, key, hash);
        } else if (cmp > 0) {
            return getTree(root.right, key, hash);
        } else {
            return root;
        }
    }


    public TreeNode<K, V> removeTree(TreeNode<K, V> root, K key, int hash) {
        if (root == null) {
            return null;
        }

        int cmp = compareKeys(key, root.key);

        if (cmp <0) {
            root.left = removeTree(root.left, key, hash);
            if (root.left != null) root.left.parent = root;
        } else if (cmp > 0) {
            root.right = removeTree(root.right, key, hash);
            if (root.right != null) root.right.parent = root;
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {

                // Узел имеет двух потомков
                TreeNode<K, V> successor = findMin(root.right);
                root.key = successor.key;
                root.value = successor.value;
                root.hash = successor.hash;
                root.right = removeTree(root.right, successor.key, successor.hash);
                if (root.right != null) root.right.parent = root;
            }
        }
        return root;
    }




    private TreeNode<K, V> findMin(TreeNode<K, V> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }


    @SuppressWarnings("unchecked")
    private int compareKeys(K k1, K k2) {
        if (k1 == k2) return 0;
        if (k1 != null && k2 != null) {
            if (k1.getClass() == k2.getClass() && k1 instanceof Comparable) {
                return ((Comparable) k1).compareTo(k2);
            }
        }
        // Если ключи не Comparable или разных типов, используем хэш-коды
        return Integer.compare(k1.hashCode(), k2.hashCode());
    }

    // Вспомогательный метод для преобразования дерева в связный список
    public Node<K, V> toLinkedList() {

        java.util.List<Node<K, V>> nodes = new java.util.ArrayList<>();
        inOrderTraversal(this, nodes);

        if (nodes.isEmpty()) {
            return null;
        }

        Node<K, V> head = nodes.get(0);
        Node<K, V> current = head;
        for (int i = 1; i <nodes.size(); i++) {
            current.next = nodes.get(i);
            current = current.next;
        }
        current.next = null;
        return head;
    }

    private void inOrderTraversal(TreeNode<K, V> node, java.util.List<Node<K, V>> nodes) {
        if (node != null) {
            inOrderTraversal(node.left, nodes);
            nodes.add(new Node<>(node.hash, node.key, node.value, null));
            inOrderTraversal(node.right, nodes);
        }
    }
}