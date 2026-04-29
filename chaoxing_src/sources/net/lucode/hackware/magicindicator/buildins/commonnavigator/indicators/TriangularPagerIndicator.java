package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import f80.C32991b;
import h80.C33605b;
import i80.InterfaceC33879c;
import j80.C35089a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TriangularPagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: a */
    public List<C35089a> f140145a;

    /* renamed from: b */
    public Paint f140146b;

    /* renamed from: c */
    public int f140147c;

    /* renamed from: d */
    public int f140148d;

    /* renamed from: e */
    public int f140149e;

    /* renamed from: f */
    public int f140150f;

    /* renamed from: g */
    public boolean f140151g;

    /* renamed from: h */
    public float f140152h;

    /* renamed from: i */
    public Path f140153i;

    /* renamed from: j */
    public Interpolator f140154j;

    /* renamed from: k */
    public float f140155k;

    /* renamed from: b */
    private void m156266b(Context context) {
        Paint paint = new Paint(1);
        this.f140146b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f140147c = C33605b.m135900a(context, 3.0d);
        this.f140150f = C33605b.m135900a(context, 14.0d);
        this.f140149e = C33605b.m135900a(context, 8.0d);
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> list) {
        this.f140145a = list;
    }

    /* renamed from: c */
    public boolean m156267c() {
        return this.f140151g;
    }

    public int getLineColor() {
        return this.f140148d;
    }

    public int getLineHeight() {
        return this.f140147c;
    }

    public Interpolator getStartInterpolator() {
        return this.f140154j;
    }

    public int getTriangleHeight() {
        return this.f140149e;
    }

    public int getTriangleWidth() {
        return this.f140150f;
    }

    public float getYOffset() {
        return this.f140152h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        this.f140146b.setColor(this.f140148d);
        if (this.f140151g) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, (getHeight() - this.f140152h) - this.f140149e, getWidth(), ((getHeight() - this.f140152h) - this.f140149e) + this.f140147c, this.f140146b);
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, (getHeight() - this.f140147c) - this.f140152h, getWidth(), getHeight() - this.f140152h, this.f140146b);
        }
        this.f140153i.reset();
        if (this.f140151g) {
            this.f140153i.moveTo(this.f140155k - (this.f140150f / 2), (getHeight() - this.f140152h) - this.f140149e);
            this.f140153i.lineTo(this.f140155k, getHeight() - this.f140152h);
            this.f140153i.lineTo(this.f140155k + (this.f140150f / 2), (getHeight() - this.f140152h) - this.f140149e);
        } else {
            this.f140153i.moveTo(this.f140155k - (this.f140150f / 2), getHeight() - this.f140152h);
            this.f140153i.lineTo(this.f140155k, (getHeight() - this.f140149e) - this.f140152h);
            this.f140153i.lineTo(this.f140155k + (this.f140150f / 2), getHeight() - this.f140152h);
        }
        this.f140153i.close();
        canvas2.drawPath(this.f140153i, this.f140146b);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<C35089a> list = this.f140145a;
        if (list == null || list.isEmpty()) {
            return;
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f140145a, i11);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f140145a, i11 + 1);
        int i13 = c35089aM134071h.f132583a;
        float f12 = i13 + ((c35089aM134071h.f132585c - i13) / 2);
        int i14 = c35089aM134071h2.f132583a;
        this.f140155k = f12 + (((i14 + ((c35089aM134071h2.f132585c - i14) / 2)) - f12) * this.f140154j.getInterpolation(f11));
        invalidate();
    }

    public void setLineColor(int i11) {
        this.f140148d = i11;
    }

    public void setLineHeight(int i11) {
        this.f140147c = i11;
    }

    public void setReverse(boolean z11) {
        this.f140151g = z11;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f140154j = interpolator;
        if (interpolator == null) {
            this.f140154j = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i11) {
        this.f140149e = i11;
    }

    public void setTriangleWidth(int i11) {
        this.f140150f = i11;
    }

    public void setYOffset(float f11) {
        this.f140152h = f11;
    }

    public TriangularPagerIndicator(Context context) {
        super(context);
        this.f140153i = new Path();
        this.f140154j = new LinearInterpolator();
        m156266b(context);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int i11) {
    }
}
