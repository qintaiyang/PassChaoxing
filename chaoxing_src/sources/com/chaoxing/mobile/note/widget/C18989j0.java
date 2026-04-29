package com.chaoxing.mobile.note.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18989j0 extends ReplacementSpan {

    /* renamed from: a */
    public int f69546a;

    /* renamed from: b */
    public int f69547b;

    /* renamed from: c */
    public int f69548c;

    /* renamed from: d */
    public int f69549d;

    /* renamed from: e */
    public int f69550e;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x11, int top2, int y11, int bottom, Paint paint) {
        paint.setColor(this.f69547b);
        paint.setAntiAlias(true);
        float f11 = y11;
        RectF rectF = new RectF(x11, paint.ascent() + f11, this.f69546a + x11, paint.descent() + f11);
        int i11 = this.f69550e;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        paint.setColor(this.f69548c);
        canvas.drawText(text, start, end, x11 + this.f69550e, f11, paint);
    }

    public C18989j0(int color, int textColor, int radius) {
        this.f69547b = color;
        this.f69548c = textColor;
        this.f69550e = radius;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm2) {
        int iMeasureText = (int) (paint.measureText(text, start, end) + (this.f69550e * 2));
        this.f69546a = iMeasureText;
        return iMeasureText;
    }
}
