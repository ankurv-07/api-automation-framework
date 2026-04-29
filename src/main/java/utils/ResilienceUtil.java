package utils;

import io.github.resilience4j.circuitbreaker.*;
import io.github.resilience4j.retry.*;

import java.time.Duration;
import java.util.function.Supplier;

public class ResilienceUtil {

    private static final RetryConfig retryConfig = RetryConfig.custom()
            .maxAttempts(3)
            .waitDuration(Duration.ofMillis(800))
            .retryExceptions(RuntimeException.class)
            .build();

    private static final CircuitBreakerConfig cbConfig = CircuitBreakerConfig.custom()
            .failureRateThreshold(50)
            .waitDurationInOpenState(Duration.ofSeconds(5))
            .slidingWindowSize(5)
            .build();

    private static final Retry retry = Retry.of("apiRetry", retryConfig);
    private static final CircuitBreaker cb = CircuitBreaker.of("apiCB", cbConfig);

    public static <T> T execute(Supplier<T> supplier) {

        Supplier<T> decorated =
                CircuitBreaker.decorateSupplier(cb,
                        Retry.decorateSupplier(retry, supplier));

        return decorated.get();
    }
}