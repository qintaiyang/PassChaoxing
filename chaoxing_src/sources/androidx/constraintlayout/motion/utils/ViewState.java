package androidx.constraintlayout.motion.utils;

import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ViewState {
    public int bottom;
    public int left;
    public int right;
    public float rotation;

    /* renamed from: top, reason: collision with root package name */
    public int f152646top;

    public int height() {
        return this.bottom - this.f152646top;
    }

    public int width() {
        return this.right - this.left;
    }

    public void getState(View v11) {
        this.left = v11.getLeft();
        this.f152646top = v11.getTop();
        this.right = v11.getRight();
        this.bottom = v11.getBottom();
        this.rotation = v11.getRotation();
    }
}
