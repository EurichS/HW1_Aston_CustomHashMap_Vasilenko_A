import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
class LinkedListBucket<K, V> implements Bucketable<K, V> {
    private Node<K, V> root;
    private int size;

    @Override
    public void put(int hash, K key, V value) {
        if (root == null) {
            root = new Node<>(hash, key, value, null);
            size = 1;
            return;
        }

        Node<K, V> current = root;
        Node<K, V> prev = null;
        while (current != null) {
            if (current.hash == hash && (Objects.equals(key, current.key))) {
                current.value = value;
                return;

            }
            prev = current;
            current = current.next;
        }

        prev.next = new Node<>(hash, key, value, null);
        size++;
    }

    @Override
    public V get(int hash, K key) {
        Node<K, V> current = root;
        while (current != null) {
            if (current.hash == hash && (Objects.equals(key, current.key))) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public V remove(int hash, K key) {
        if (root == null) {
            return null;
        }

        Node<K, V> current = root;
        Node<K, V> prev = null;
        while (current != null) {
            if (current.hash == hash && (Objects.equals(key, current.key))) {
                V oldValue = current.value;
                if (prev == null) {
                    root = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return oldValue;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }


    @Override
    public Bucketable<K, V> treeify(int minTreeifyCapacity, int treeifyThreshold) {
        // Преобразуем связный список в дерево, если емкость HashMap достаточна
        if (minTreeifyCapacity > 0 && size < treeifyThreshold) {
            return this;
        }

        TreeNodeBucket<K, V> treeBucket = new TreeNodeBucket<>();
        Node<K, V> current = root;
        while (current != null) {
            treeBucket.put(current.hash, current.key, current.value); // Используем put для вставки в дерево
            current = current.next;
        }
        return treeBucket;
    }

    @Override
    public Bucketable<K, V> untreeify(int untreeifyThreshold) {
        // Этот метод не должен вызываться для LinkedListBucket
        return this;
    }

    @Override
    public java.util.List<Node<K, V>> getAllNodes() {
        java.util.List<Node<K, V>> nodes = new java.util.ArrayList<>(size);
        Node<K, V> current = root;
        while (current != null) {
            nodes.add(current);
            current = current.next;
        }
        return nodes;
    }
}