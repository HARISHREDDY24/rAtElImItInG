public class RateLimiterService {

    private final RateLimiter rateLimiter;

    public RateLimiterService(RateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }

    public boolean canCallExternal(String key) {
        return rateLimiter.allowRequest(key);
    }
}