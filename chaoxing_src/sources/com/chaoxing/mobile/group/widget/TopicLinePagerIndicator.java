package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import f80.C32991b;
import h80.C33604a;
import h80.C33605b;
import i80.InterfaceC33879c;
import j80.C35089a;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicLinePagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: m */
    public static final int f57062m = 0;

    /* renamed from: n */
    public static final int f57063n = 1;

    /* renamed from: o */
    public static final int f57064o = 2;

    /* renamed from: a */
    public int f57065a;

    /* renamed from: b */
    public Interpolator f57066b;

    /* renamed from: c */
    public Interpolator f57067c;

    /* renamed from: d */
    public float f57068d;

    /* renamed from: e */
    public float f57069e;

    /* renamed from: f */
    public float f57070f;

    /* renamed from: g */
    public float f57071g;

    /* renamed from: h */
    public float f57072h;

    /* renamed from: i */
    public Paint f57073i;

    /* renamed from: j */
    public List<C35089a> f57074j;

    /* renamed from: k */
    public List<Integer> f57075k;

    /* renamed from: l */
    public RectF f57076l;

    public void setMode(int mode) {
        if (mode == 2 || mode == 0 || mode == 1) {
            this.f57065a = mode;
            return;
        }
        throw new IllegalArgumentException("mode " + mode + " not supported.");
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> dataList) {
        this.f57074j = dataList;
    }

    /* renamed from: b */
    public final void m61882b(Context context) {
        Paint paint = new Paint(1);
        this.f57073i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f57069e = C33605b.m135900a(context, 3.0d);
        this.f57071g = C33605b.m135900a(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.f57075k;
    }

    public Interpolator getEndInterpolator() {
        return this.f57067c;
    }

    public float getLineHeight() {
        return this.f57069e;
    }

    public float getLineWidth() {
        return this.f57071g;
    }

    public int getMode() {
        return this.f57065a;
    }

    public Paint getPaint() {
        return this.f57073i;
    }

    public float getRoundRadius() {
        return this.f57072h;
    }

    public Interpolator getStartInterpolator() {
        return this.f57066b;
    }

    public float getXOffset() {
        return this.f57070f;
    }

    public float getYOffset() {
        return this.f57068d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f57076l;
        float f11 = this.f57072h;
        canvas.drawRoundRect(rectF, f11, f11, this.f57073i);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        float fM139151b;
        float fM139151b2;
        float fM139151b3;
        float f11;
        float f12;
        int i11;
        List<C35089a> list = this.f57074j;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<Integer> list2 = this.f57075k;
        if (list2 != null && list2.size() > 0) {
            this.f57073i.setColor(C33604a.m135899a(positionOffset, this.f57075k.get(Math.abs(position) % this.f57075k.size()).intValue(), this.f57075k.get(Math.abs(position + 1) % this.f57075k.size()).intValue()));
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f57074j, position);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f57074j, position + 1);
        int i12 = this.f57065a;
        if (i12 == 0) {
            float f13 = c35089aM134071h.f132583a;
            f12 = this.f57070f;
            fM139151b = f13 + f12;
            f11 = c35089aM134071h2.f132583a + f12;
            fM139151b2 = c35089aM134071h.f132585c - f12;
            i11 = c35089aM134071h2.f132585c;
        } else {
            if (i12 != 1) {
                fM139151b = c35089aM134071h.f132587e + ((c35089aM134071h.m139151b() - this.f57071g) / 2.0f);
                float fM139151b4 = c35089aM134071h2.f132587e + ((c35089aM134071h2.m139151b() - this.f57071g) / 2.0f);
                fM139151b2 = ((c35089aM134071h.m139151b() + this.f57071g) / 2.0f) + c35089aM134071h.f132587e;
                fM139151b3 = ((c35089aM134071h2.m139151b() + this.f57071g) / 2.0f) + c35089aM134071h2.f132587e;
                f11 = fM139151b4;
                this.f57076l.left = fM139151b + ((f11 - fM139151b) * this.f57066b.getInterpolation(positionOffset));
                this.f57076l.right = fM139151b2 + ((fM139151b3 - fM139151b2) * this.f57067c.getInterpolation(positionOffset));
                this.f57076l.top = (getHeight() - this.f57069e) - this.f57068d;
                this.f57076l.bottom = getHeight() - this.f57068d;
                invalidate();
            }
            float f14 = c35089aM134071h.f132587e;
            f12 = this.f57070f;
            fM139151b = f14 + f12;
            f11 = c35089aM134071h2.f132587e + f12;
            fM139151b2 = c35089aM134071h.f132589g - f12;
            i11 = c35089aM134071h2.f132589g;
        }
        fM139151b3 = i11 - f12;
        this.f57076l.left = fM139151b + ((f11 - fM139151b) * this.f57066b.getInterpolation(positionOffset));
        this.f57076l.right = fM139151b2 + ((fM139151b3 - fM139151b2) * this.f57067c.getInterpolation(positionOffset));
        this.f57076l.top = (getHeight() - this.f57069e) - this.f57068d;
        this.f57076l.bottom = getHeight() - this.f57068d;
        invalidate();
    }

    public void setEndInterpolator(Interpolator endInterpolator) {
        this.f57067c = endInterpolator;
        if (endInterpolator == null) {
            this.f57067c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float lineHeight) {
        this.f57069e = lineHeight;
    }

    public void setLineWidth(float lineWidth) {
        this.f57071g = lineWidth;
    }

    public void setRoundRadius(float roundRadius) {
        this.f57072h = roundRadius;
    }

    public void setStartInterpolator(Interpolator startInterpolator) {
        this.f57066b = startInterpolator;
        if (startInterpolator == null) {
            this.f57066b = new LinearInterpolator();
        }
    }

    public void setXOffset(float xOffset) {
        this.f57070f = xOffset;
    }

    public void setYOffset(float yOffset) {
        this.f57068d = yOffset;
    }

    public TopicLinePagerIndicator(Context context) {
        super(context);
        this.f57066b = new LinearInterpolator();
        this.f57067c = new LinearInterpolator();
        this.f57076l = new RectF();
        m61882b(context);
    }

    public void setColors(Integer... colors) {
        this.f57075k = Arrays.asList(colors);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int state) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int position) {
    }
}
