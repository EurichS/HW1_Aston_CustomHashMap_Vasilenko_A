import lombok.Getter;

@Getter
public class CustomHashMap<K, V> {

    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    private static final int TREEIFY_THRESHOLD = 8; // Порог для преобразования в дерево
    private static final int UNTREEIFY_THRESHOLD = 6; // Порог для преобразования обратно в список
    private static final int MIN_TREEIFY_CAPACITY = 64; // Минимальная емкость HashMap для преобразования в дерево
    private final float loadFactor;
    private final Bucketable<K, V>[] table;
    private int size;
    private final int  threshold; // Порог для изменения размера таблицы

    public CustomHashMap() {
        this(DEFAULT_INITIAL_CAPACITY, DEFAULT_LOAD_FACTOR);

    }

    public CustomHashMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    @SuppressWarnings("unchecked")
    public CustomHashMap(int initialCapacity, float loadFactor) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal initial capacity: " + initialCapacity);
        }
        if (loadFactor <= 0 || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Illegal load factor: " + loadFactor);
        }

        // Устанавливаем емкость, ближайшую к степени двойки
        int capacity = 1;
        while (capacity < initialCapacity) {
            capacity <<= 1;
        }

        this.table = (Bucketable<K, V>[]) new Bucketable[capacity];
        this.loadFactor = loadFactor;
        this.threshold = (int) (capacity * loadFactor);
        this.size = 0;
    }

    // Хэш-функция для распределения ключей по бакетам
    int hash(Object key) {
        int h;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }

    // Получение индекса бакета
    int getBucketIndex(int hash) {
        return hash & (table.length - 1);
    }
    public void put(K key,V value){
        int hash=this.hash(key);
        int index=getBucketIndex(this.hash(key));
        if(table[index]==null)
            table[index]=new LinkedListBucket<>();
        table[index].put(hash,key,value);
    }
    public V get(K key){
        if(table[getBucketIndex(this.hash(key))]!=null)
        return table[getBucketIndex(this.hash(key))].get(this.hash(key),key);
        else return null;
    }
    public V remove(K key){
        int hash=this.hash(key);
        if(table[getBucketIndex(hash)]!=null)
        return table[getBucketIndex(hash)].remove(hash,key);
        return null;
    }
}
