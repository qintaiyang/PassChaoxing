package io.noties.markwon.ext.custom.ref;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import io.noties.markwon.ext.custom.ref.RefPlugin;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.custom.ref.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34202a extends ReplacementSpan {

    /* renamed from: h */
    public static final int f129620h = 0;

    /* renamed from: a */
    public final String f129621a;

    /* renamed from: b */
    public final RefPlugin.C34200c f129622b;

    /* renamed from: c */
    public final Paint f129623c = new Paint();

    /* renamed from: d */
    public final Paint f129624d = new TextPaint();

    /* renamed from: e */
    public float f129625e;

    /* renamed from: f */
    public float f129626f;

    /* renamed from: g */
    public final int f129627g;

    /* renamed from: a */
    public final void m137503a() {
        this.f129623c.setAntiAlias(true);
        this.f129623c.setColor(this.f129622b.f129615e);
        this.f129623c.setStyle(Paint.Style.FILL);
        this.f129624d.setAntiAlias(true);
        this.f129624d.setColor(this.f129622b.f129613c);
        this.f129624d.setTextSize(this.f129622b.f129612b);
        this.f129624d.setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: b */
    public final void m137504b() {
        this.f129625e = this.f129624d.measureText(this.f129621a);
        Paint.FontMetrics fontMetrics = this.f129624d.getFontMetrics();
        this.f129626f = fontMetrics.descent - fontMetrics.ascent;
    }

    public C34202a(String str, RefPlugin.C34200c c34200c, int i11) {
        this.f129621a = str;
        this.f129622b = c34200c;
        this.f129627g = i11;
        m137503a();
        m137504b();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
        float fMin;
        float fMax;
        float f12;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f13 = fontMetrics.descent - fontMetrics.ascent;
        int i16 = this.f129622b.f129614d;
        if (i16 > 0) {
            fMin = Math.min(i16, f13);
        } else {
            fMin = f13;
        }
        if (this.f129621a.length() > 1) {
            fMax = Math.max(this.f129625e + (this.f129622b.f129618h * 2.0f), fMin);
        } else {
            fMax = fMin;
        }
        RefPlugin.C34200c c34200c = this.f129622b;
        RefPlugin.BgGravity bgGravity = c34200c.f129617g;
        if (bgGravity == RefPlugin.BgGravity.top) {
            f12 = i14 + fontMetrics.ascent;
        } else if (bgGravity == RefPlugin.BgGravity.bottom) {
            f12 = (i14 + fontMetrics.descent) - fMin;
        } else {
            f12 = ((f13 - fMin) / 2.0f) + i14 + fontMetrics.ascent;
        }
        float f14 = c34200c.f129616f;
        if (f14 <= 0.0f) {
            f14 = fMin / 2.0f;
        }
        float f15 = f11 + 0.0f;
        canvas.drawRoundRect(new RectF(f15, f12, f15 + fMax, f12 + fMin), f14, f14, this.f129623c);
        canvas.drawText(this.f129621a, f15 + (fMax / 2.0f), ((f12 + ((fMin - this.f129626f) / 2.0f)) - this.f129624d.getFontMetrics().top) - this.f129627g, this.f129624d);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float fMin = fontMetrics.descent - fontMetrics.ascent;
        int i13 = this.f129622b.f129614d;
        if (i13 > 0) {
            fMin = Math.min(fMin, i13);
        }
        if (this.f129621a.length() == 1) {
            return (int) fMin;
        }
        return (int) Math.max(this.f129625e + (this.f129622b.f129618h * 2.0f), fMin);
    }
}
