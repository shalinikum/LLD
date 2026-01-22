
import java.util.HashMap;
import java.util.Map;

public class LRUCache<K,V> {
    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final DoublyLinkedList<K,V> dll;
    
    public LRUCache(int capacity) {
        if(capacity <= 0)throw new IllegalArgumentException("Capacity must be greater than zero");
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.dll = new DoublyLinkedList<>();
    }

    public synchronized  V get(K key){
        if(!map.containsKey(key))return null;
        Node<K,V> node = map.get(key);
        dll.moveToFront(node);
        return node.value;
    }

    public synchronized void put(K key, V value){
        if(map.containsKey(key)){
            dll.moveToFront(map.get(key));
            map.get(key).value = value;
        }else{
            if(map.size() == capacity){
                K k = dll.removeLast().key;
                map.remove(k);
            }
            Node<K, V> node = new Node<>(key, value);
            dll.addFirst(node);
            map.put(key, node);
        }
    }

    public synchronized void remove(K key){
        if(!map.containsKey(key))return;
        Node<K,V> node = map.get(key);
        map.remove(key);
        dll.remove(node);
    }
    
}
