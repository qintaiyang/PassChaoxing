package androidx.core.view;

import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface NestedScrollingChild {
    boolean dispatchNestedFling(float f11, float f12, boolean z11);

    boolean dispatchNestedPreFling(float f11, float f12);

    boolean dispatchNestedPreScroll(int i11, int i12, @Nullable int[] iArr, @Nullable int[] iArr2);

    boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, @Nullable int[] iArr);

    boolean hasNestedScrollingParent();

    boolean isNestedScrollingEnabled();

    void setNestedScrollingEnabled(boolean z11);

    boolean startNestedScroll(int i11);

    void stopNestedScroll();
}
