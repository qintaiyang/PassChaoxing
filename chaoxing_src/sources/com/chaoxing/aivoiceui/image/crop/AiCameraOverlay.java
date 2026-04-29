package com.chaoxing.aivoiceui.image.crop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import p538e7.C32735a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCameraOverlay extends View {

    /* renamed from: a */
    public final Path f17593a;

    /* renamed from: b */
    public final Rect f17594b;

    /* renamed from: c */
    public final C32735a f17595c;

    /* renamed from: d */
    public int f17596d;

    /* renamed from: e */
    public int f17597e;

    /* renamed from: f */
    public int f17598f;

    /* renamed from: g */
    public float f17599g;

    /* renamed from: h */
    @ColorInt
    public int f17600h;

    /* renamed from: i */
    public int f17601i;

    /* renamed from: j */
    public boolean f17602j;

    public AiCameraOverlay(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void setRotation(float f11) {
        this.f17601i = (int) f11;
        postInvalidate();
    }

    public AiCameraOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m20445a() {
        if (this.f17602j) {
            int width = getWidth() - (this.f17596d * 2);
            int iMin = Math.min(getHeight(), this.f17598f);
            int width2 = (getWidth() - width) / 2;
            int height = (getHeight() - iMin) / 2;
            this.f17594b.set(width2, height, width + width2, iMin + height);
            this.f17597e = this.f17594b.width();
            this.f17602j = false;
        }
    }

    /* renamed from: b */
    public void m20446b(int i11, int i12, int i13) {
        float f11 = i13;
        this.f17595c.m133132k(f11);
        this.f17596d = i11;
        this.f17598f = i12;
        this.f17599g = f11;
        this.f17602j = true;
        postInvalidate();
    }

    public int getVerticalWidth() {
        return this.f17597e;
    }

    public void setBgColor(@ColorInt int i11) {
        this.f17600h = i11;
    }

    public void setCropWidth(int i11) {
        int iWidth = (i11 - this.f17594b.width()) / 2;
        Rect rect = this.f17594b;
        rect.left -= iWidth;
        rect.right += iWidth;
        postInvalidate();
    }

    public AiCameraOverlay(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17593a = new Path();
        this.f17594b = new Rect();
        this.f17595c = new C32735a(getContext());
        this.f17600h = -1711276032;
        this.f17602j = true;
    }

    public int getHorizontalWidth() {
        return getHeight() - (this.f17596d * 2);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        m20445a();
        this.f17595c.setBounds(this.f17594b);
        canvas.save();
        canvas.rotate(this.f17601i, getWidth() / 2.0f, getHeight() / 2.0f);
        this.f17593a.reset();
        Path path = this.f17593a;
        RectF rectFM133129h = this.f17595c.m133129h(this.f17594b);
        float f11 = this.f17599g;
        path.addRoundRect(rectFM133129h, f11, f11, Path.Direction.CW);
        canvas.clipPath(this.f17593a, Region.Op.DIFFERENCE);
        canvas.drawColor(this.f17600h);
        this.f17595c.draw(canvas);
        canvas.restore();
    }
}
