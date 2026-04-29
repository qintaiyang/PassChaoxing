package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import f80.C32991b;
import h80.C33605b;
import i80.InterfaceC33879c;
import j80.C35089a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WrapPagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: a */
    public int f74405a;

    /* renamed from: b */
    public int f74406b;

    /* renamed from: c */
    public int f74407c;

    /* renamed from: d */
    public float f74408d;

    /* renamed from: e */
    public Interpolator f74409e;

    /* renamed from: f */
    public Interpolator f74410f;

    /* renamed from: g */
    public List<C35089a> f74411g;

    /* renamed from: h */
    public Paint f74412h;

    /* renamed from: i */
    public final RectF f74413i;

    /* renamed from: b */
    private void m80019b(Context context) {
        Paint paint = new Paint(1);
        this.f74412h = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f74405a = C33605b.m135900a(context, 6.0d);
        this.f74406b = C33605b.m135900a(context, 10.0d);
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> dataList) {
        this.f74411g = dataList;
    }

    public Interpolator getEndInterpolator() {
        return this.f74410f;
    }

    public int getFillColor() {
        return this.f74407c;
    }

    public int getHorizontalPadding() {
        return this.f74406b;
    }

    public Paint getPaint() {
        return this.f74412h;
    }

    public float getRoundRadius() {
        return this.f74408d;
    }

    public Interpolator getStartInterpolator() {
        return this.f74409e;
    }

    public int getVerticalPadding() {
        return this.f74405a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f74412h.setColor(this.f74407c);
        RectF rectF = this.f74413i;
        float f11 = this.f74408d;
        canvas.drawRoundRect(rectF, f11, f11, this.f74412h);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        List<C35089a> list = this.f74411g;
        if (list == null || list.isEmpty()) {
            return;
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f74411g, position);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f74411g, position + 1);
        RectF rectF = this.f74413i;
        int i11 = c35089aM134071h.f132587e;
        rectF.left = (i11 - this.f74406b) + ((c35089aM134071h2.f132587e - i11) * this.f74410f.getInterpolation(positionOffset));
        RectF rectF2 = this.f74413i;
        rectF2.top = c35089aM134071h.f132588f - this.f74405a;
        int i12 = c35089aM134071h.f132589g;
        rectF2.right = this.f74406b + i12 + ((c35089aM134071h2.f132589g - i12) * this.f74409e.getInterpolation(positionOffset));
        this.f74413i.bottom = c35089aM134071h.f132590h + this.f74405a;
        invalidate();
    }

    public void setEndInterpolator(Interpolator endInterpolator) {
        this.f74410f = endInterpolator;
        if (endInterpolator == null) {
            this.f74410f = new LinearInterpolator();
        }
    }

    public void setFillColor(int fillColor) {
        this.f74407c = fillColor;
    }

    public void setHorizontalPadding(int horizontalPadding) {
        this.f74406b = horizontalPadding;
    }

    public void setRoundRadius(float roundRadius) {
        this.f74408d = roundRadius;
    }

    public void setStartInterpolator(Interpolator startInterpolator) {
        this.f74409e = startInterpolator;
        if (startInterpolator == null) {
            this.f74409e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int verticalPadding) {
        this.f74405a = verticalPadding;
    }

    public WrapPagerIndicator(Context context) {
        super(context);
        this.f74408d = 7.0f;
        this.f74409e = new LinearInterpolator();
        this.f74410f = new LinearInterpolator();
        this.f74413i = new RectF();
        m80019b(context);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int state) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int position) {
    }
}
