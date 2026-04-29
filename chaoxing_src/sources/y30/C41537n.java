package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41537n implements LeadingMarginSpan {

    /* renamed from: a */
    public final C41116a f150902a;

    /* renamed from: b */
    public final Rect f150903b = AbstractC41532i.m168022b();

    /* renamed from: c */
    public final Paint f150904c = AbstractC41532i.m168021a();

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z11, Layout layout) {
        int width;
        int i18 = i13 + ((i15 - i13) / 2);
        this.f150904c.set(paint);
        this.f150902a.m166229i(this.f150904c);
        int strokeWidth = (int) ((((int) (this.f150904c.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
        if (i12 > 0) {
            width = canvas.getWidth();
        } else {
            width = i11;
            i11 -= canvas.getWidth();
        }
        this.f150903b.set(i11, i18 - strokeWidth, width, i18 + strokeWidth);
        canvas.drawRect(this.f150903b, this.f150904c);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z11) {
        return 0;
    }

    public C41537n(@NonNull C41116a c41116a) {
        this.f150902a = c41116a;
    }
}
