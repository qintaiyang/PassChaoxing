package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.constraintlayout.core.motion.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1006d {
    static {
        String str = TypedValues.MotionScene.NAME;
    }

    /* renamed from: b */
    public static int m1544b(int i11) {
        if (i11 != 600) {
            return i11 != 601 ? -1 : 1;
        }
        return 2;
    }

    /* renamed from: a */
    public static int m1543a(String str) {
        str.getClass();
        if (!str.equals(TypedValues.MotionScene.S_DEFAULT_DURATION)) {
            if (!str.equals(TypedValues.MotionScene.S_LAYOUT_DURING_TRANSITION)) {
                return -1;
            }
            return 601;
        }
        return 600;
    }
}
