import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class CustomHashMapTest {
    private CustomHashMap<String, Integer> map=new CustomHashMap<>();



    @Test
    void testConstructors() {
        CustomHashMap<String, Integer> defaultMap = new CustomHashMap<>();
        assertEquals(16, defaultMap.getTable().length);
        assertEquals(0.75f, defaultMap.getLoadFactor());
        assertEquals(12, defaultMap.getThreshold()); // 16 * 0.75


    }

    @Test
    void testPutAndGet() {
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        assertEquals(1, map.get("one"));
        assertEquals(2, map.get("two"));
        assertEquals(3, map.get("three"));
        assertNull(map.get("four"));
    }

    // Тест 4: Перезапись значений
    @Test
    void testOverwriteValues() {
        map.put("key", 10);
        assertEquals(10, map.get("key"));

        map.put("key", 20);
        assertEquals(20, map.get("key"));
    }
    @Test
    void testNullKeys() {
        map.put(null, 100);
        assertEquals(100, map.get(null));

        map.put(null, 200);
        assertEquals(200, map.get(null));
    }
    @Test
    void testRemove() {
        map.put("removeKey", 500);
        assertEquals(500, map.get("removeKey"));

        Integer removedValue = map.remove("removeKey");
        assertEquals(500, removedValue);
        assertNull(map.get("removeKey"));

        // Удаление несуществующего ключа
        assertNull(map.remove("nonExistentKey"));
    }
    @Test
    void testHashCollisions() {
        // Создаём ключи с одинаковым хэшем (упрощённо)
        String key1 = "Aa";
        String key2 = "BB";

        int hash1 = map.hash(key1);
        int hash2 = map.hash(key2);
        int index1 = map.getBucketIndex(hash1);
        int index2 = map.getBucketIndex(hash2);

        // В реальной реализации нужно проверить обработку коллизий
        map.put(key1, 1);
        map.put(key2, 2);

        assertEquals(1, map.get(key1));
        assertEquals(2, map.get(key2));
    }
    @Test
    void testHashFunction() {
        assertNotNull(map.hash("test"));
        assertEquals(0, map.hash(null));

        // Проверка, что одинаковые строки дают одинаковый хэш
        String str = "sameString";
        int hash1 = map.hash(str);
        int hash2 = map.hash(str);
        assertEquals(hash1, hash2);
    }
    @Test
    void testBucketIndexCalculation() {
        int capacity = 16;
        int mask = capacity - 1;

        for (int i = 0; i < 100; i++) {
            int hash = map.hash("key" + i);
            int index = map.getBucketIndex(hash);

            // Индекс должен быть в диапазоне [0, capacity-1]
            assertTrue(index >= 0);
            assertTrue(index < capacity);

            // Должен совпадать с побитовым И с маской
            assertEquals(hash & mask, index);
        }
    }
}