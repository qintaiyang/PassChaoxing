package tc;

import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tc.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40275f {
    /* renamed from: a */
    public static void m163539a(Rect rect, Rect rect2, int i11) {
        if (rect == null || rect2 == null) {
            return;
        }
        int i12 = rect.left;
        int i13 = rect.top;
        int iWidth = rect.right;
        int i14 = rect.bottom;
        if (rect.width() <= rect2.width()) {
            iWidth = rect2.width() + i12;
        }
        rect.set(i12, i13, iWidth, i14 + i11 + Math.max(rect2.height(), 60));
    }

    /* renamed from: b */
    public static void m163540b(RectF rectF, RectF rectF2, int i11) {
        if (rectF == null || rectF2 == null) {
            return;
        }
        float f11 = rectF.left;
        float f12 = rectF.top;
        float fWidth = rectF.right;
        float f13 = rectF.bottom;
        if (rectF.width() <= rectF2.width()) {
            fWidth = rectF2.width() + f11;
        }
        rectF.set(f11, f12, fWidth, f13 + i11 + rectF2.height());
    }

    /* renamed from: c */
    public static void m163541c(RectF rectF, float f11, float f12, float f13) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        double d11 = f13;
        float fSin = (float) Math.sin(Math.toRadians(d11));
        float fCos = (float) Math.cos(Math.toRadians(d11));
        float f14 = fCenterX - f11;
        float f15 = fCenterY - f12;
        rectF.offset(((f11 + (f14 * fCos)) - (f15 * fSin)) - fCenterX, ((f12 + (f15 * fCos)) + (f14 * fSin)) - fCenterY);
    }

    /* renamed from: d */
    public static void m163542d(RectF rectF, float f11) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f12 = ((f11 * fWidth) - fWidth) / 2.0f;
        float f13 = ((f11 * fHeight) - fHeight) / 2.0f;
        rectF.left -= f12;
        rectF.top -= f13;
        rectF.right += f12;
        rectF.bottom += f13;
    }
}
