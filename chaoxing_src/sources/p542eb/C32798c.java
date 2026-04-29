package p542eb;

import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eb.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32798c {
    /* renamed from: a */
    public int m133344a(RectF[] rectFArr, int i11, RectF rectF) {
        RectF rectF2;
        if (i11 == 0) {
            return 1001;
        }
        if (i11 == 1) {
            return (rectFArr == null || rectFArr.length <= 0 || (rectF2 = rectFArr[0]) == null || !rectF.contains(rectF2)) ? 1003 : 1000;
        }
        return 1002;
    }
}
