public class RateLimiterFactory {

    public enum Strategy {
        FIXED_WINDOW,
        SLIDING_WINDOW
    }

    public static RateLimiter getRateLimiter(Strategy strategy, RateLimitConfig config) {

        switch (strategy) {
            case FIXED_WINDOW:
                return new FixedWindowRateLimiter(config);

            case SLIDING_WINDOW:
                return new SlidingWindowRateLimiter(config);

            default:
                throw new IllegalArgumentException("Invalid strategy");
        }
    }
}