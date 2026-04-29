package com.networkbench.agent.impl.kshark.internal.hppc;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LongLongPair {
    private final long first;
    private final long second;

    public static /* synthetic */ LongLongPair copy$default(LongLongPair longLongPair, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = longLongPair.first;
        }
        if ((i11 & 2) != 0) {
            j12 = longLongPair.second;
        }
        return longLongPair.copy(j11, j12);
    }

    public final long component1() {
        return this.first;
    }

    public final long component2() {
        return this.second;
    }

    @NotNull
    public final LongLongPair copy(long j11, long j12) {
        return new LongLongPair(j11, j12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongLongPair)) {
            return false;
        }
        LongLongPair longLongPair = (LongLongPair) obj;
        return this.first == longLongPair.first && this.second == longLongPair.second;
    }

    public final long getFirst() {
        return this.first;
    }

    public final long getSecond() {
        return this.second;
    }

    public int hashCode() {
        long j11 = this.first;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        long j12 = this.second;
        return i11 + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public String toString() {
        return "LongLongPair(first=" + this.first + ", second=" + this.second + ")";
    }

    public LongLongPair(long j11, long j12) {
        this.first = j11;
        this.second = j12;
    }
}
