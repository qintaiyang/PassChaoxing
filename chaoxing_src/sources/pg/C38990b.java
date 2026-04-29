package pg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C38990b extends ReplacementSpan {

    /* renamed from: a */
    public int f141966a;

    /* renamed from: a */
    public final TextPaint m158986a(Paint srcPaint) {
        TextPaint textPaint = new TextPaint(srcPaint);
        textPaint.setTextSize(C6514d.m23595d(C8104e.m30969l().m30979m(), this.f141966a));
        return textPaint;
    }

    public C38990b(int fontSizeSp) {
        this.f141966a = fontSizeSp;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x11, int top2, int y11, int bottom, Paint paint) {
        CharSequence charSequenceSubSequence = text.subSequence(start, end);
        TextPaint textPaintM158986a = m158986a(paint);
        Paint.FontMetricsInt fontMetricsInt = textPaintM158986a.getFontMetricsInt();
        canvas.drawText(charSequenceSubSequence.toString(), x11, y11 - (((((fontMetricsInt.descent + y11) + y11) + fontMetricsInt.ascent) / 2) - ((bottom + top2) / 2)), textPaintM158986a);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm2) {
        return (int) m158986a(paint).measureText(text.subSequence(start, end).toString());
    }
}
