package com.chaoxing.mobile.fanya.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13270c extends ImageSpan {

    /* renamed from: a */
    public final int f45556a;

    /* renamed from: b */
    public final int f45557b;

    public C13270c(@NonNull Drawable drawable) {
        this(drawable, 0, 0);
    }

    public C13270c(@NonNull Drawable drawable, int marginLeft, int marginRight) {
        super(drawable);
        this.f45556a = marginLeft;
        this.f45557b = marginRight;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence text, int start, int end, float x11, int top2, int y11, int bottom, @NonNull Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        float f11 = this.f45556a + x11;
        int i11 = paint.getFontMetricsInt().descent;
        canvas.translate(f11, ((y11 + i11) - ((i11 - r3.ascent) / 2)) - ((drawable.getBounds().bottom - drawable.getBounds().top) / 2));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence text, int start, int end, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i11 = fontMetricsInt2.descent;
            int i12 = fontMetricsInt2.ascent;
            int i13 = i12 + ((i11 - i12) / 2);
            int i14 = (bounds.bottom - bounds.top) / 2;
            int i15 = i13 - i14;
            fontMetricsInt.ascent = i15;
            fontMetricsInt.top = i15;
            int i16 = i13 + i14;
            fontMetricsInt.bottom = i16;
            fontMetricsInt.descent = i16;
        }
        return this.f45556a + bounds.right + this.f45557b;
    }
}
