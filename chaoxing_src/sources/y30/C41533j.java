package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j40.AbstractC35045f;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41533j implements LeadingMarginSpan {

    /* renamed from: a */
    public final C41116a f150896a;

    /* renamed from: b */
    public final String f150897b;

    /* renamed from: c */
    public final Paint f150898c = AbstractC41532i.m168021a();

    /* renamed from: d */
    public int f150899d;

    /* renamed from: a */
    public static void m168024a(@NonNull TextView textView, @NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            C41533j[] c41533jArr = (C41533j[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), C41533j.class);
            if (c41533jArr != null) {
                TextPaint paint = textView.getPaint();
                for (C41533j c41533j : c41533jArr) {
                    c41533j.f150899d = (int) (paint.measureText(c41533j.f150897b) + 0.5f);
                }
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z11, Layout layout) {
        if (z11 && AbstractC35045f.m139087b(i16, charSequence, this)) {
            this.f150898c.set(paint);
            this.f150896a.m166228h(this.f150898c);
            int iMeasureText = (int) (this.f150898c.measureText(this.f150897b) + 0.5f);
            int iM166230n = this.f150896a.m166230n();
            if (iMeasureText > iM166230n) {
                this.f150899d = iMeasureText;
                iM166230n = iMeasureText;
            } else {
                this.f150899d = 0;
            }
            canvas.drawText(this.f150897b, i12 > 0 ? (i11 + (iM166230n * i12)) - iMeasureText : i11 + (i12 * iM166230n) + (iM166230n - iMeasureText), i14, this.f150898c);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z11) {
        return Math.max(this.f150899d, this.f150896a.m166230n());
    }

    public C41533j(@NonNull C41116a c41116a, @NonNull String str) {
        this.f150896a = c41116a;
        this.f150897b = str;
    }
}
