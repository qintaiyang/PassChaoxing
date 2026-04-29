package androidx.test.espresso.core.internal.deps.guava.cache;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface AbstractCache$StatsCounter {
    void recordEviction();

    void recordHits(int i11);

    void recordLoadException(long j11);

    void recordLoadSuccess(long j11);

    void recordMisses(int i11);
}
