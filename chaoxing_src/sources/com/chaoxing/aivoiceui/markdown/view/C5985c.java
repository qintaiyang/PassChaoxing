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
public class C5985c extends ReplacementSpan {

    /* renamed from: a */
    public Context f17710a;

    /* renamed from: b */
    public int f17711b;

    /* renamed from: c */
    public String f17712c;

    /* renamed from: d */
    public float f17713d;

    /* renamed from: e */
    public float f17714e;

    /* renamed from: f */
    public float f17715f;

    /* renamed from: g */
    public float f17716g;

    /* renamed from: h */
    public float f17717h;

    /* renamed from: i */
    public int f17718i;

    /* renamed from: j */
    public Paint f17719j;

    /* renamed from: k */
    public Paint f17720k;

    /* renamed from: d */
    public void m20544d(int i11) {
        this.f17716g = TypedValue.applyDimension(1, i11, this.f17710a.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public final void m20543c() {
        Paint paint = new Paint();
        this.f17719j = paint;
        paint.setColor(this.f17711b);
        this.f17719j.setStyle(Paint.Style.FILL);
        this.f17719j.setAntiAlias(true);
        TextPaint textPaint = new TextPaint();
        this.f17720k = textPaint;
        textPaint.setColor(this.f17718i);
        this.f17720k.setTextSize(this.f17717h);
        this.f17720k.setAntiAlias(true);
        this.f17720k.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
        Paint paint2 = new Paint();
        paint2.setColor(this.f17711b);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f12 = fontMetrics.descent;
        float f13 = fontMetrics.ascent;
        float f14 = i14 + (((f12 - f13) - this.f17713d) / 2.0f) + f13;
        RectF rectF = new RectF(f11, f14, this.f17714e + f11, this.f17713d + f14);
        float f15 = this.f17715f;
        canvas.drawRoundRect(rectF, f15, f15, paint2);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(this.f17718i);
        textPaint.setTextSize(this.f17717h);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        float f16 = fontMetrics2.bottom;
        float f17 = fontMetrics2.top;
        canvas.drawText(this.f17712c, f11 + (this.f17714e / 2.0f), (f14 + ((this.f17713d - (f16 - f17)) / 2.0f)) - f17, textPaint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.f17714e + this.f17716g);
    }

    public C5985c(Context context, int i11, int i12, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m20542b(context, i11, i12, str);
        this.f17714e = m20541a(str);
        m20543c();
    }

    /* renamed from: a */
    public final float m20541a(String str) {
        if (str.length() > 1) {
            Rect rect = new Rect();
            Paint paint = new Paint();
            paint.setTextSize(this.f17717h);
            paint.getTextBounds(str, 0, str.length(), rect);
            return rect.width() + (TypedValue.applyDimension(1, 4.0f, this.f17710a.getResources().getDisplayMetrics()) * 2.0f);
        }
        return this.f17713d;
    }

    /* renamed from: b */
    public final void m20542b(Context context, int i11, int i12, String str) {
        Context applicationContext = context.getApplicationContext();
        this.f17710a = applicationContext;
        this.f17711b = i11;
        this.f17712c = str;
        this.f17713d = TypedValue.applyDimension(1, 17.0f, applicationContext.getResources().getDisplayMetrics());
        this.f17716g = TypedValue.applyDimension(1, 2.0f, this.f17710a.getResources().getDisplayMetrics());
        this.f17715f = TypedValue.applyDimension(1, 16.0f, this.f17710a.getResources().getDisplayMetrics());
        this.f17717h = TypedValue.applyDimension(2, 11.0f, this.f17710a.getResources().getDisplayMetrics());
        this.f17718i = i12;
    }
}
