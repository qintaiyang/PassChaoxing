package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import f80.C32991b;
import i80.InterfaceC33879c;
import j80.C35089a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WrapPagerIndicatorForWorkShift extends View implements InterfaceC33879c {

    /* renamed from: a */
    public int f74414a;

    /* renamed from: b */
    public int f74415b;

    /* renamed from: c */
    public int f74416c;

    /* renamed from: d */
    public float f74417d;

    /* renamed from: e */
    public Interpolator f74418e;

    /* renamed from: f */
    public Interpolator f74419f;

    /* renamed from: g */
    public List<C35089a> f74420g;

    /* renamed from: h */
    public Paint f74421h;

    /* renamed from: i */
    public final RectF f74422i;

    /* renamed from: j */
    public boolean f74423j;

    /* renamed from: b */
    private void m80020b(Context context) {
        Paint paint = new Paint(1);
        this.f74421h = paint;
        paint.setStyle(Paint.Style.FILL);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f74414a = (int) (8.0f * f11);
        this.f74415b = (int) (f11 * 0.0f);
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> dataList) {
        this.f74420g = dataList;
    }

    public Interpolator getEndInterpolator() {
        return this.f74419f;
    }

    public int getFillColor() {
        return this.f74416c;
    }

    public int getHorizontalPadding() {
        return this.f74415b;
    }

    public Paint getPaint() {
        return this.f74421h;
    }

    public float getRoundRadius() {
        return this.f74417d;
    }

    public Interpolator getStartInterpolator() {
        return this.f74418e;
    }

    public int getVerticalPadding() {
        return this.f74414a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f74421h.setColor(this.f74416c);
        RectF rectF = this.f74422i;
        float f11 = this.f74417d;
        canvas.drawRoundRect(rectF, f11, f11, this.f74421h);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        List<C35089a> list = this.f74420g;
        if (list == null || list.isEmpty()) {
            return;
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f74420g, position);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f74420g, position + 1);
        this.f74422i.left = c35089aM134071h.f132583a + this.f74415b + ((c35089aM134071h2.f132587e - c35089aM134071h.f132587e) * this.f74419f.getInterpolation(positionOffset));
        RectF rectF = this.f74422i;
        rectF.top = c35089aM134071h.f132588f - this.f74414a;
        rectF.right = (c35089aM134071h.f132585c - this.f74415b) + ((c35089aM134071h2.f132589g - c35089aM134071h.f132589g) * this.f74418e.getInterpolation(positionOffset));
        RectF rectF2 = this.f74422i;
        rectF2.bottom = c35089aM134071h.f132590h + this.f74414a;
        if (!this.f74423j) {
            this.f74417d = rectF2.height() / 2.0f;
        }
        invalidate();
    }

    public void setEndInterpolator(Interpolator endInterpolator) {
        this.f74419f = endInterpolator;
        if (endInterpolator == null) {
            this.f74419f = new LinearInterpolator();
        }
    }

    public void setFillColor(int fillColor) {
        this.f74416c = fillColor;
    }

    public void setHorizontalPadding(int horizontalPadding) {
        this.f74415b = horizontalPadding;
    }

    public void setRoundRadius(float roundRadius) {
        this.f74417d = roundRadius;
        this.f74423j = true;
    }

    public void setStartInterpolator(Interpolator startInterpolator) {
        this.f74418e = startInterpolator;
        if (startInterpolator == null) {
            this.f74418e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int verticalPadding) {
        this.f74414a = verticalPadding;
    }

    public WrapPagerIndicatorForWorkShift(Context context) {
        super(context);
        this.f74418e = new LinearInterpolator();
        this.f74419f = new LinearInterpolator();
        this.f74422i = new RectF();
        m80020b(context);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int state) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int position) {
    }
}
