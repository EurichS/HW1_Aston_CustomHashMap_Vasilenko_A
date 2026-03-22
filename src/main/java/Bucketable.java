interface Bucketable<K, V> {
    void put(int hash, K key, V value);

    V get(int hash, K key);

    V remove(int hash, K key);



    Bucketable<K, V> treeify(int minTreeifyCapacity, int treeifyThreshold);

    Bucketable<K, V> untreeify(int untreeifyThreshold);

    public java.util.List<Node<K, V>> getAllNodes();
}
