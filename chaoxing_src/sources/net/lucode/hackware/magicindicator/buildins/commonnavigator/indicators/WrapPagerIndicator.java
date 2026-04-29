package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class WrapPagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: a */
    public int f140156a;

    /* renamed from: b */
    public int f140157b;

    /* renamed from: c */
    public int f140158c;

    /* renamed from: d */
    public float f140159d;

    /* renamed from: e */
    public Interpolator f140160e;

    /* renamed from: f */
    public Interpolator f140161f;

    /* renamed from: g */
    public List<C35089a> f140162g;

    /* renamed from: h */
    public Paint f140163h;

    /* renamed from: i */
    public RectF f140164i;

    /* renamed from: j */
    public boolean f140165j;

    /* renamed from: b */
    private void m156268b(Context context) {
        Paint paint = new Paint(1);
        this.f140163h = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f140156a = C33605b.m135900a(context, 6.0d);
        this.f140157b = C33605b.m135900a(context, 10.0d);
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> list) {
        this.f140162g = list;
    }

    public Interpolator getEndInterpolator() {
        return this.f140161f;
    }

    public int getFillColor() {
        return this.f140158c;
    }

    public int getHorizontalPadding() {
        return this.f140157b;
    }

    public Paint getPaint() {
        return this.f140163h;
    }

    public float getRoundRadius() {
        return this.f140159d;
    }

    public Interpolator getStartInterpolator() {
        return this.f140160e;
    }

    public int getVerticalPadding() {
        return this.f140156a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f140163h.setColor(this.f140158c);
        RectF rectF = this.f140164i;
        float f11 = this.f140159d;
        canvas.drawRoundRect(rectF, f11, f11, this.f140163h);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<C35089a> list = this.f140162g;
        if (list == null || list.isEmpty()) {
            return;
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f140162g, i11);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f140162g, i11 + 1);
        RectF rectF = this.f140164i;
        int i13 = c35089aM134071h.f132587e;
        rectF.left = (i13 - this.f140157b) + ((c35089aM134071h2.f132587e - i13) * this.f140161f.getInterpolation(f11));
        RectF rectF2 = this.f140164i;
        rectF2.top = c35089aM134071h.f132588f - this.f140156a;
        int i14 = c35089aM134071h.f132589g;
        rectF2.right = this.f140157b + i14 + ((c35089aM134071h2.f132589g - i14) * this.f140160e.getInterpolation(f11));
        RectF rectF3 = this.f140164i;
        rectF3.bottom = c35089aM134071h.f132590h + this.f140156a;
        if (!this.f140165j) {
            this.f140159d = rectF3.height() / 2.0f;
        }
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f140161f = interpolator;
        if (interpolator == null) {
            this.f140161f = new LinearInterpolator();
        }
    }

    public void setFillColor(int i11) {
        this.f140158c = i11;
    }

    public void setHorizontalPadding(int i11) {
        this.f140157b = i11;
    }

    public void setRoundRadius(float f11) {
        this.f140159d = f11;
        this.f140165j = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f140160e = interpolator;
        if (interpolator == null) {
            this.f140160e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i11) {
        this.f140156a = i11;
    }

    public WrapPagerIndicator(Context context) {
        super(context);
        this.f140160e = new LinearInterpolator();
        this.f140161f = new LinearInterpolator();
        this.f140164i = new RectF();
        m156268b(context);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int i11) {
    }
}
