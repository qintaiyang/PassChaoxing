package androidx.test.espresso.core.internal.deps.guava.cache;

import androidx.test.espresso.core.internal.deps.guava.cache.LocalCache;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
interface ReferenceEntry<K, V> {
    long getAccessTime();

    int getHash();

    Object getKey();

    ReferenceEntry getNext();

    ReferenceEntry getNextInAccessQueue();

    ReferenceEntry getNextInWriteQueue();

    ReferenceEntry getPreviousInAccessQueue();

    ReferenceEntry getPreviousInWriteQueue();

    LocalCache.ValueReference getValueReference();

    long getWriteTime();

    void setAccessTime(long j11);

    void setNextInAccessQueue(ReferenceEntry referenceEntry);

    void setNextInWriteQueue(ReferenceEntry referenceEntry);

    void setPreviousInAccessQueue(ReferenceEntry referenceEntry);

    void setPreviousInWriteQueue(ReferenceEntry referenceEntry);

    void setValueReference(LocalCache.ValueReference valueReference);

    void setWriteTime(long j11);
}
