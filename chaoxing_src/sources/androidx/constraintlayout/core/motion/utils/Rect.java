package androidx.constraintlayout.core.motion.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Rect {
    public int bottom;
    public int left;
    public int right;

    /* renamed from: top, reason: collision with root package name */
    public int f152642top;

    public int height() {
        return this.bottom - this.f152642top;
    }

    public int width() {
        return this.right - this.left;
    }
}
