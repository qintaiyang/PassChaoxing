package com.networkbench.agent.impl.instrumentation.p411io;

import java.util.EventObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSStreamCompleteEvent extends EventObject {
    private static final long serialVersionUID = 1;
    private final long bytes;
    private final Exception exception;

    public NBSStreamCompleteEvent(Object obj, long j11, Exception exc) {
        super(obj);
        this.bytes = j11;
        this.exception = exc;
    }

    public long getBytes() {
        return this.bytes;
    }

    public Exception getException() {
        return this.exception;
    }

    public boolean isError() {
        return this.exception != null;
    }

    public NBSStreamCompleteEvent(Object obj, long j11) {
        this(obj, j11, null);
    }
}
