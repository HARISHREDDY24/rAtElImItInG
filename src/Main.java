public class Main {

    public static void main(String[] args) throws InterruptedException {

        // 5 requests per minute
        RateLimitConfig config = new RateLimitConfig(5, 60_000);

        // 🔄 CHANGE HERE to switch algorithm
        RateLimiter limiter = RateLimiterFactory.getRateLimiter(
                RateLimiterFactory.Strategy.SLIDING_WINDOW,
                config);

        RateLimiterService service = new RateLimiterService(limiter);

        String user = "T1";

        for (int i = 1; i <= 7; i++) {
            if (service.canCallExternal(user)) {
                System.out.println("Allowed request: " + i);
            } else {
                System.out.println("Blocked request: " + i);
            }
        }
    }
}