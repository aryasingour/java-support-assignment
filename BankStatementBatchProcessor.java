package org.assignment;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
// FIX: imported AtomicInteger for thread-safe counter
import java.util.concurrent.atomic.AtomicInteger;

public class BankStatementBatchProcessor {

    // FIX: changed int to AtomicInteger
    // Root cause: processedCount++ is NOT atomic — it is three CPU instructions
    // (read, increment, write). With 10 threads, two threads can read the same
    // value, both increment to the same result, and one increment is lost.
    // AtomicInteger.incrementAndGet() does all three as one uninterruptible
    // instruction so no increment is ever lost.
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records)
            throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
                // FIX: replaced processedCount++ with incrementAndGet()
                processedCount.incrementAndGet();
            });
        }
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        // FIX: return int value from AtomicInteger
        return processedCount.get();
    }

    private void processRecord(StatementRecord record) {
        // existing logic — not changed
    }
}
