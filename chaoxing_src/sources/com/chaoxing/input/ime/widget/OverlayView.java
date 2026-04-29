package com.chaoxing.input.ime.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OverlayView extends View {

    /* renamed from: a */
    public Paint f24673a;

    /* renamed from: b */
    public RectF f24674b;

    /* renamed from: c */
    public float f24675c;

    /* renamed from: d */
    @ColorInt
    public int f24676d;

    /* renamed from: e */
    public PorterDuffXfermode f24677e;

    public OverlayView(Context context) {
        this(context, null);
    }

    public void setRadius(int i11) {
        this.f24675c = i11;
        invalidate();
    }

    public OverlayView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setColor(@ColorInt int i11) {
        this.f24676d = i11;
    }

    public OverlayView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint(1);
        this.f24673a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f24673a.setColor(0);
    }

    /* renamed from: a */
    public void m28731a() {
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f24675c > 0.0f) {
            if (this.f24674b == null || getWidth() != ((int) this.f24674b.width()) || getHeight() != ((int) this.f24674b.height())) {
                this.f24674b = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            }
            canvas.saveLayer(this.f24674b, null, 31);
            canvas.drawColor(this.f24676d);
            if (this.f24677e == null) {
                this.f24677e = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            }
            this.f24673a.setXfermode(this.f24677e);
            RectF rectF = this.f24674b;
            float f11 = this.f24675c;
            canvas.drawRoundRect(rectF, f11, f11, this.f24673a);
            this.f24673a.setXfermode(null);
            canvas.restore();
        }
    }
}
