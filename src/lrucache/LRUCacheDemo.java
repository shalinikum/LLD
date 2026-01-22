
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LRUCacheDemo {
    public static void main(String[] args){
        LRUCache<String, Integer> cache = new LRUCache<>(3);

        ExecutorService executor = Executors.newFixedThreadPool(5);

        Runnable putTask = () -> {
            for(int i=1; i <=5; i++){
                String key = "key" + i;
                cache.put(key, i);
                System.out.println(Thread.currentThread().getName() + "put " + key + " value:" + i);

                try {
                    Thread.sleep(50);
                } catch (InterruptedException ex) {
                    
                }

            }
        };


        Runnable getTask = () -> {
            for(int i=1; i <=5; i++){
                String key = "key" + i;
                int k = cache.get(key);
                System.out.println(Thread.currentThread().getName() + "get " + key + " value:" + k);

                try {
                    Thread.sleep(50);
                } catch (InterruptedException ex) {
                    
                }

            }
        };


        executor.submit(putTask);
        executor.submit(getTask);
        executor.submit(putTask);
        executor.submit(getTask);
        
    }
}
