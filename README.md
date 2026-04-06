🚀 Pluggable Rate Limiting System
📌 Overview

This project implements a pluggable rate limiting system for controlling access to external paid resources in a backend service.

Unlike traditional API rate limiting, this system applies limits only when an external resource call is about to happen, ensuring efficient usage of paid services.

🎯 Problem Statement
Not every API request consumes quota
Rate limiting should happen only before external API calls
Support multiple rate limiting algorithms
Easily extendable for future strategies
✨ Features
✅ Fixed Window Counter
✅ Sliding Window Counter
✅ Pluggable architecture (Strategy Pattern)
✅ Thread-safe implementation
✅ Configurable limits (per minute, per hour, etc.)
✅ Supports multiple keys:
Per user
Per tenant
Per API key
Per provider
🏗️ System Design
🔹 Core Components
RateLimiter (Interface)
Common contract for all algorithms
FixedWindowRateLimiter
Simple counter-based approach
SlidingWindowRateLimiter
More accurate time-based approach
RateLimitConfig
Stores limit and time window
RateLimiterFactory
Creates rate limiter based on strategy
RateLimiterService
Used by business logic before external calls
🧩 Class Diagram




⚙️ How It Works
Client calls API
Business logic executes
If external call is required:
RateLimiter is checked
If allowed:
External API is called
If denied:
Request is rejected or handled gracefully
▶️ How to Run
javac src/*.java
java -cp src Main
🧪 Example

Configuration:

Limit: 5 requests per minute
Key: Tenant T1

Output:

Allowed request: 1
Allowed request: 2
Allowed request: 3
Allowed request: 4
Allowed request: 5
Blocked request: 6
Blocked request: 7
🔄 Switching Algorithms

Easily switch strategies without changing business logic:

RateLimiter limiter = RateLimiterFactory.getRateLimiter(
    RateLimiterFactory.Strategy.FIXED_WINDOW,
    config
);

or

RateLimiterFactory.Strategy.SLIDING_WINDOW
⚖️ Algorithm Comparison
Feature	Fixed Window	Sliding Window
Accuracy	❌ Low	✅ High
Memory Usage	✅ Low	❌ Higher
Complexity	✅ Simple	❌ Moderate
Burst Handling	❌ Poor	✅ Good
🧠 Design Principles Used
Strategy Pattern → Pluggable algorithms
Single Responsibility Principle
Open/Closed Principle
Thread Safety using ConcurrentHashMap & Synchronization
🚀 Future Enhancements
Token Bucket Algorithm
Leaky Bucket Algorithm
Distributed Rate Limiting using Redis
Per-endpoint and hierarchical limits
Metrics & monitoring
📁 Project Structure
ratelimitingg/
│
├── src/
│   ├── RateLimiter.java
│   ├── RateLimitConfig.java
│   ├── FixedWindowRateLimiter.java
│   ├── SlidingWindowRateLimiter.java
│   ├── RateLimiterFactory.java
│   ├── RateLimiterService.java
│   └── Main.java
│
├── class-diagram.png
└── README.md
👨‍💻 Author

Harish Reddy

⭐ If you found this useful

Give this repo a ⭐ on GitHub!
