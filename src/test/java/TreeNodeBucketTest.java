import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TreeNodeBucketTest {
    private TreeNodeBucket<String, Integer> bucket;

    @BeforeEach
    void setUp() {
        bucket = new TreeNodeBucket<>();
    }

    @Test
    void testPut_SingleElement() {
        bucket.put(1, "key1", 100);

        assertEquals(1, bucket.getSize());
        assertEquals(Integer.valueOf(100), bucket.get(1, "key1"));
    }

    @Test
    void testPut_MultipleElements() {
        bucket.put(1, "key1", 100);
        bucket.put(2, "key2", 200);
        bucket.put(3, "key3", 300);

        assertEquals(3, bucket.getSize());
        assertEquals(Integer.valueOf(100), bucket.get(1, "key1"));
        assertEquals(Integer.valueOf(200), bucket.get(2, "key2"));
        assertEquals(Integer.valueOf(300), bucket.get(3, "key3"));
    }

    @Test
    void testPut_UpdateExistingKey() {
        bucket.put(1, "key1", 100);
        bucket.put(1, "key1", 200); // Обновление существующего ключа

        assertEquals(1, bucket.getSize());
        assertEquals(Integer.valueOf(200), bucket.get(1, "key1"));
    }

    @Test
    void testPut_DifferentKeysSameHash() {
        // Имитируем коллизию хешей
        bucket.put(1, "key1", 100);
        bucket.put(1, "key2", 200); // Другой ключ с тем же хешем

        assertEquals(2, bucket.getSize());
        assertEquals(Integer.valueOf(100), bucket.get(1, "key1"));
        assertEquals(Integer.valueOf(200), bucket.get(1, "key2"));
    }

}