import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowRateLimiter implements RateLimiter {

    private final RateLimitConfig config;
    private final ConcurrentHashMap<String, Deque<Long>> store = new ConcurrentHashMap<>();

    public SlidingWindowRateLimiter(RateLimitConfig config) {
        this.config = config;
    }

    @Override
    public synchronized boolean allowRequest(String key) {
        long now = System.currentTimeMillis();

        store.putIfAbsent(key, new LinkedList<>());
        Deque<Long> queue = store.get(key);

        // remove old requests
        while (!queue.isEmpty() &&
                now - queue.peekFirst() >= config.getWindowSizeInMillis()) {
            queue.pollFirst();
        }

        if (queue.size() < config.getMaxRequests()) {
            queue.addLast(now);
            return true;
        }

        return false;
    }
}