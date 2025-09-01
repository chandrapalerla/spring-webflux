package com.springwebflux.util;

import org.slf4j.MDC;
import reactor.core.publisher.Mono;

public class CorrelationIdUtil {
    public static final String CORRELATION_ID_KEY = "correlationId";

    public static Mono<String> getCorrelationId() {
        return Mono.deferContextual(ctx -> {
            if (ctx.hasKey(CORRELATION_ID_KEY)) {
                return Mono.just(ctx.get(CORRELATION_ID_KEY));
            } else {
                return Mono.justOrEmpty(MDC.get(CORRELATION_ID_KEY));
            }
        });
    }
}
