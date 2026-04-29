package p1046wc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41186c extends AbstractC41184a {
    @Override // p1046wc.AbstractC41184a
    /* renamed from: d */
    public void mo166570d(Context context) {
        Paint paint = new Paint();
        this.f149506b = paint;
        paint.setColor(-1);
        this.f149506b.setStyle(Paint.Style.STROKE);
        this.f149506b.setShadowLayer(6.0f, 1.0f, 1.0f, Color.parseColor("#40000000"));
        this.f149506b.setAntiAlias(true);
        this.f149506b.setStrokeWidth(C6514d.m23592a(context, 1.5f));
        TextPaint textPaint = new TextPaint();
        this.f149505a = textPaint;
        textPaint.setStyle(Paint.Style.FILL);
        this.f149505a.setTextAlign(Paint.Align.CENTER);
        this.f149505a.setAntiAlias(true);
        Paint paint2 = this.f149505a;
        if (paint2 instanceof TextPaint) {
            ((TextPaint) paint2).density = context.getResources().getDisplayMetrics().density;
        }
        this.f149505a.setTextAlign(Paint.Align.LEFT);
    }

    /* renamed from: e */
    public void m166572e(Typeface typeface) {
        this.f149505a.setTypeface(typeface);
    }

    /* renamed from: f */
    public void m166573f(String str, int i11) {
        this.f149505a.setColor(Color.parseColor(str));
        this.f149505a.setAlpha(m166567a(i11));
    }

    /* renamed from: g */
    public void m166574g(float f11) {
        this.f149505a.setTextSize(f11);
    }

    public C41186c(Context context) {
        super(context);
    }
}
