public class LRUCacheDemo {
    public static void main(String[] args){
        LRUCache<String, Integer> cache = new LRUCache<>(3);
        Node<String, Integer> node1 = new Node<>("shalini", 1);
        Node<String, Integer> node2 = new Node<>("Roma", 2);
        Node<String, Integer> node3 = new Node<>("Arnav", 5);
        Node<String, Integer> node4 = new Node<>("Alex", 9);
        cache.put("Shalini", 1);
        cache.put("Alex", 9);
        cache.put("Roma", 2);
        System.out.println(cache.get("Shalini"));

        cache.put("Arnav", 5);
        System.out.println(cache.get("Alex"));
        
    }
}
