package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.markdown.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5459c extends ReplacementSpan {

    /* renamed from: a */
    public Context f15983a;

    /* renamed from: b */
    public int f15984b;

    /* renamed from: c */
    public String f15985c;

    /* renamed from: d */
    public float f15986d;

    /* renamed from: e */
    public float f15987e;

    /* renamed from: f */
    public float f15988f;

    /* renamed from: g */
    public float f15989g;

    /* renamed from: h */
    public float f15990h;

    /* renamed from: i */
    public int f15991i;

    /* renamed from: j */
    public Paint f15992j;

    /* renamed from: k */
    public Paint f15993k;

    /* renamed from: d */
    public void m17285d(int i9) {
        this.f15989g = TypedValue.applyDimension(1, i9, this.f15983a.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public final void m17284c() {
        Paint paint = new Paint();
        this.f15992j = paint;
        paint.setColor(this.f15984b);
        this.f15992j.setStyle(Paint.Style.FILL);
        this.f15992j.setAntiAlias(true);
        TextPaint textPaint = new TextPaint();
        this.f15993k = textPaint;
        textPaint.setColor(this.f15991i);
        this.f15993k.setTextSize(this.f15990h);
        this.f15993k.setAntiAlias(true);
        this.f15993k.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i9, int i10, float f10, int i11, int i12, int i13, Paint paint) {
        Paint paint2 = new Paint();
        paint2.setColor(this.f15984b);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f11 = fontMetrics.descent;
        float f12 = fontMetrics.ascent;
        float f13 = i12 + (((f11 - f12) - this.f15986d) / 2.0f) + f12;
        RectF rectF = new RectF(f10, f13, this.f15987e + f10, this.f15986d + f13);
        float f14 = this.f15988f;
        canvas.drawRoundRect(rectF, f14, f14, paint2);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(this.f15991i);
        textPaint.setTextSize(this.f15990h);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        float f15 = fontMetrics2.bottom;
        float f16 = fontMetrics2.top;
        canvas.drawText(this.f15985c, f10 + (this.f15987e / 2.0f), (f13 + ((this.f15986d - (f15 - f16)) / 2.0f)) - f16, textPaint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.f15987e + this.f15989g);
    }

    public C5459c(Context context, int i9, int i10, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m17283b(context, i9, i10, str);
        this.f15987e = m17282a(str);
        m17284c();
    }

    /* renamed from: a */
    public final float m17282a(String str) {
        if (str.length() > 1) {
            Rect rect = new Rect();
            Paint paint = new Paint();
            paint.setTextSize(this.f15990h);
            paint.getTextBounds(str, 0, str.length(), rect);
            return rect.width() + (TypedValue.applyDimension(1, 4.0f, this.f15983a.getResources().getDisplayMetrics()) * 2.0f);
        }
        return this.f15986d;
    }

    /* renamed from: b */
    public final void m17283b(Context context, int i9, int i10, String str) {
        Context applicationContext = context.getApplicationContext();
        this.f15983a = applicationContext;
        this.f15984b = i9;
        this.f15985c = str;
        this.f15986d = TypedValue.applyDimension(1, 17.0f, applicationContext.getResources().getDisplayMetrics());
        this.f15989g = TypedValue.applyDimension(1, 2.0f, this.f15983a.getResources().getDisplayMetrics());
        this.f15988f = TypedValue.applyDimension(1, 16.0f, this.f15983a.getResources().getDisplayMetrics());
        this.f15990h = TypedValue.applyDimension(2, 11.0f, this.f15983a.getResources().getDisplayMetrics());
        this.f15991i = i10;
    }
}
