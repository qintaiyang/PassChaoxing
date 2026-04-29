package androidx.collection;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LongLongPair {
    private final long first;
    private final long second;

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof LongLongPair)) {
            return false;
        }
        LongLongPair longLongPair = (LongLongPair) obj;
        return longLongPair.first == this.first && longLongPair.second == this.second;
    }

    public final long getFirst() {
        return this.first;
    }

    public final long getSecond() {
        return this.second;
    }

    public int hashCode() {
        return C0990a.m1535a(this.first) ^ C0990a.m1535a(this.second);
    }

    @NotNull
    public String toString() {
        return '(' + this.first + ", " + this.second + ')';
    }

    public LongLongPair(long j11, long j12) {
        this.first = j11;
        this.second = j12;
    }

    public final long component1() {
        return getFirst();
    }

    public final long component2() {
        return getSecond();
    }
}
