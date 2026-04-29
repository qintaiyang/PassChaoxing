package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41526c extends MetricAffectingSpan implements LeadingMarginSpan {

    /* renamed from: a */
    public final C41116a f150882a;

    /* renamed from: b */
    public final Rect f150883b = AbstractC41532i.m168022b();

    /* renamed from: c */
    public final Paint f150884c = AbstractC41532i.m168021a();

    /* renamed from: a */
    public final void m168013a(TextPaint textPaint) {
        this.f150882a.m166222b(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z11, Layout layout) {
        int width;
        this.f150884c.setStyle(Paint.Style.FILL);
        this.f150884c.setColor(this.f150882a.m166234r(paint));
        if (i12 > 0) {
            width = canvas.getWidth();
        } else {
            i11 -= canvas.getWidth();
            width = i11;
        }
        this.f150883b.set(i11, i13, width, i15);
        canvas.drawRect(this.f150883b, this.f150884c);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z11) {
        return this.f150882a.m166235s();
    }

    public C41526c(@NonNull C41116a c41116a) {
        this.f150882a = c41116a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m168013a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m168013a(textPaint);
    }
}
