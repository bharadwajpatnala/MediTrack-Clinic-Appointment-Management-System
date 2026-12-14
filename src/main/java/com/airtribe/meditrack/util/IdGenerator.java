package com.airtribe.meditrack.util;
import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {

    private static final IdGenerator INSTANCE = new IdGenerator();

    private final AtomicInteger sequence = new AtomicInteger(1000);

    private IdGenerator() {

    }

    public static IdGenerator getInstance() {
        return INSTANCE;
    }

    public String next(String prefix) {
        return prefix + sequence.incrementAndGet();
    }
}
