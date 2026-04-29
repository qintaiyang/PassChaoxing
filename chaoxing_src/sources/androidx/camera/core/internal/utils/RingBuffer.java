package androidx.camera.core.internal.utils;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface RingBuffer<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnRemoveCallback<T> {
        void onRemove(@NonNull T t11);
    }

    @NonNull
    T dequeue();

    void enqueue(@NonNull T t11);

    int getMaxCapacity();

    boolean isEmpty();
}
