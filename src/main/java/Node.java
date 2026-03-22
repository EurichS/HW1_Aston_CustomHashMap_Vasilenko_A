import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
class Node<K, V> {
    int hash;
    @Getter
    K key;
    @Getter
    @Setter
    V value;
    @Getter
    @Setter
    Node<K, V> next;


    @Override
    public String toString() {
        return "Node{" +
                "key=" + key +
                ", value=" + value +
                ", hash=" + hash +
                '}';
    }
}