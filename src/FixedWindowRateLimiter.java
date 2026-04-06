import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowRateLimiter implements RateLimiter {

    private static class Window {
        long startTime;
        int count;

        Window(long startTime) {
            this.startTime = startTime;
            this.count = 0;
        }
    }

    private final RateLimitConfig config;
    private final ConcurrentHashMap<String, Window> store = new ConcurrentHashMap<>();

    public FixedWindowRateLimiter(RateLimitConfig config) {
        this.config = config;
    }

    @Override
    public synchronized boolean allowRequest(String key) {
        long currentTime = System.currentTimeMillis();

        store.putIfAbsent(key, new Window(currentTime));
        Window window = store.get(key);

        // reset window if expired
        if (currentTime - window.startTime >= config.getWindowSizeInMillis()) {
            window.startTime = currentTime;
            window.count = 0;
        }

        if (window.count < config.getMaxRequests()) {
            window.count++;
            return true;
        }

        return false;
    }
}