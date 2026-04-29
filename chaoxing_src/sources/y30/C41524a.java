package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41524a implements LeadingMarginSpan {

    /* renamed from: a */
    public final C41116a f150873a;

    /* renamed from: b */
    public final Rect f150874b = AbstractC41532i.m168022b();

    /* renamed from: c */
    public final Paint f150875c = AbstractC41532i.m168021a();

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z11, Layout layout) {
        int iM166231o = this.f150873a.m166231o();
        this.f150875c.set(paint);
        this.f150873a.m166221a(this.f150875c);
        int i18 = i12 * iM166231o;
        int i19 = i11 + i18;
        int i21 = i18 + i19;
        this.f150874b.set(Math.min(i19, i21), i13, Math.max(i19, i21), i15);
        canvas.drawRect(this.f150874b, this.f150875c);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z11) {
        return this.f150873a.m166230n();
    }

    public C41524a(@NonNull C41116a c41116a) {
        this.f150873a = c41116a;
    }
}
