package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import j40.AbstractC35045f;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41530g extends MetricAffectingSpan implements LeadingMarginSpan {

    /* renamed from: a */
    public final C41116a f150888a;

    /* renamed from: b */
    public final Rect f150889b = AbstractC41532i.m168022b();

    /* renamed from: c */
    public final Paint f150890c = AbstractC41532i.m168021a();

    /* renamed from: d */
    public final int f150891d;

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z11) {
        return 0;
    }

    /* renamed from: a */
    public final void m168017a(TextPaint textPaint) {
        this.f150888a.m166225e(textPaint, this.f150891d);
    }

    /* renamed from: b */
    public int m168018b() {
        return this.f150891d;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z11, Layout layout) {
        int width;
        int i18 = this.f150891d;
        if ((i18 == 1 || i18 == 2) && AbstractC35045f.m139086a(i17, charSequence, this)) {
            this.f150890c.set(paint);
            this.f150888a.m166224d(this.f150890c);
            float strokeWidth = this.f150890c.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i19 = (int) ((i15 - strokeWidth) + 0.5f);
                if (i12 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i11;
                    i11 -= canvas.getWidth();
                }
                this.f150889b.set(i11, i19, width, i15);
                canvas.drawRect(this.f150889b, this.f150890c);
            }
        }
    }

    public C41530g(@NonNull C41116a c41116a, @IntRange(from = 1, m970to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int i11) {
        this.f150888a = c41116a;
        this.f150891d = i11;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m168017a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m168017a(textPaint);
    }
}
