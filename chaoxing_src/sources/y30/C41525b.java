package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import j40.AbstractC35045f;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41525b implements LeadingMarginSpan {

    /* renamed from: f */
    public static final boolean f150876f;

    /* renamed from: a */
    public C41116a f150877a;

    /* renamed from: b */
    public final Paint f150878b = AbstractC41532i.m168021a();

    /* renamed from: c */
    public final RectF f150879c = AbstractC41532i.m168023c();

    /* renamed from: d */
    public final Rect f150880d = AbstractC41532i.m168022b();

    /* renamed from: e */
    public final int f150881e;

    static {
        int i11 = Build.VERSION.SDK_INT;
        f150876f = 24 == i11 || 25 == i11;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z11, Layout layout) {
        int iMin;
        int iMax;
        if (z11 && AbstractC35045f.m139087b(i16, charSequence, this)) {
            this.f150878b.set(paint);
            this.f150877a.m166228h(this.f150878b);
            int iSave = canvas.save();
            try {
                int iM166230n = this.f150877a.m166230n();
                int iM166232p = this.f150877a.m166232p((int) ((this.f150878b.descent() - this.f150878b.ascent()) + 0.5f));
                int i18 = (iM166230n - iM166232p) / 2;
                if (f150876f) {
                    int width = i12 < 0 ? i11 - (layout.getWidth() - (iM166230n * this.f150881e)) : (iM166230n * this.f150881e) - i11;
                    int i19 = i11 + (i18 * i12);
                    int i21 = (i12 * iM166232p) + i19;
                    int i22 = i12 * width;
                    iMin = Math.min(i19, i21) + i22;
                    iMax = Math.max(i19, i21) + i22;
                } else {
                    if (i12 <= 0) {
                        i11 -= iM166230n;
                    }
                    iMin = i11 + i18;
                    iMax = iMin + iM166232p;
                }
                int iDescent = (i14 + ((int) (((this.f150878b.descent() + this.f150878b.ascent()) / 2.0f) + 0.5f))) - (iM166232p / 2);
                int i23 = iM166232p + iDescent;
                int i24 = this.f150881e;
                if (i24 == 0 || i24 == 1) {
                    this.f150879c.set(iMin, iDescent, iMax, i23);
                    this.f150878b.setStyle(this.f150881e == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.f150879c, this.f150878b);
                } else {
                    this.f150880d.set(iMin, iDescent, iMax, i23);
                    this.f150878b.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.f150880d, this.f150878b);
                }
                canvas.restoreToCount(iSave);
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave);
                throw th2;
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z11) {
        return this.f150877a.m166230n();
    }

    public C41525b(@NonNull C41116a c41116a, @IntRange(from = 0) int i11) {
        this.f150877a = c41116a;
        this.f150881e = i11;
    }
}
