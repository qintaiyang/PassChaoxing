package androidx.recyclerview.widget;

import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface ListUpdateCallback {
    void onChanged(int i11, int i12, @Nullable Object obj);

    void onInserted(int i11, int i12);

    void onMoved(int i11, int i12);

    void onRemoved(int i11, int i12);
}
