package org.junit.runners.model;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TestTimedOutException extends Exception {
    private static final long serialVersionUID = 31935685163547539L;
    private final TimeUnit timeUnit;
    private final long timeout;

    public TimeUnit getTimeUnit() {
        return this.timeUnit;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public TestTimedOutException(long j11, TimeUnit timeUnit) {
        super(String.format("test timed out after %d %s", Long.valueOf(j11), timeUnit.name().toLowerCase()));
        this.timeUnit = timeUnit;
        this.timeout = j11;
    }
}
