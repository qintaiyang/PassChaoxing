package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LinePagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: m */
    public static final int f140124m = 0;

    /* renamed from: n */
    public static final int f140125n = 1;

    /* renamed from: o */
    public static final int f140126o = 2;

    /* renamed from: a */
    public int f140127a;

    /* renamed from: b */
    public Interpolator f140128b;

    /* renamed from: c */
    public Interpolator f140129c;

    /* renamed from: d */
    public float f140130d;

    /* renamed from: e */
    public float f140131e;

    /* renamed from: f */
    public float f140132f;

    /* renamed from: g */
    public float f140133g;

    /* renamed from: h */
    public float f140134h;

    /* renamed from: i */
    public Paint f140135i;

    /* renamed from: j */
    public List<C35089a> f140136j;

    /* renamed from: k */
    public List<Integer> f140137k;

    /* renamed from: l */
    public RectF f140138l;

    public void setMode(int i11) {
        if (i11 == 2 || i11 == 0 || i11 == 1) {
            this.f140127a = i11;
            return;
        }
        throw new IllegalArgumentException("mode " + i11 + " not supported.");
    }

    /* renamed from: b */
    private void m156264b(Context context) {
        Paint paint = new Paint(1);
        this.f140135i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f140131e = C33605b.m135900a(context, 3.0d);
        this.f140133g = C33605b.m135900a(context, 10.0d);
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> list) {
        this.f140136j = list;
    }

    public List<Integer> getColors() {
        return this.f140137k;
    }

    public Interpolator getEndInterpolator() {
        return this.f140129c;
    }

    public float getLineHeight() {
        return this.f140131e;
    }

    public float getLineWidth() {
        return this.f140133g;
    }

    public int getMode() {
        return this.f140127a;
    }

    public Paint getPaint() {
        return this.f140135i;
    }

    public float getRoundRadius() {
        return this.f140134h;
    }

    public Interpolator getStartInterpolator() {
        return this.f140128b;
    }

    public float getXOffset() {
        return this.f140132f;
    }

    public float getYOffset() {
        return this.f140130d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f140138l;
        float f11 = this.f140134h;
        canvas.drawRoundRect(rectF, f11, f11, this.f140135i);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int i11, float f11, int i12) {
        float fM139155f;
        float fM139155f2;
        float fM139155f3;
        float f12;
        float f13;
        int i13;
        List<C35089a> list = this.f140136j;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<Integer> list2 = this.f140137k;
        if (list2 != null && list2.size() > 0) {
            this.f140135i.setColor(C33604a.m135899a(f11, this.f140137k.get(Math.abs(i11) % this.f140137k.size()).intValue(), this.f140137k.get(Math.abs(i11 + 1) % this.f140137k.size()).intValue()));
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f140136j, i11);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f140136j, i11 + 1);
        int i14 = this.f140127a;
        if (i14 == 0) {
            float f14 = c35089aM134071h.f132583a;
            f13 = this.f140132f;
            fM139155f = f14 + f13;
            f12 = c35089aM134071h2.f132583a + f13;
            fM139155f2 = c35089aM134071h.f132585c - f13;
            i13 = c35089aM134071h2.f132585c;
        } else {
            if (i14 != 1) {
                fM139155f = c35089aM134071h.f132583a + ((c35089aM134071h.m139155f() - this.f140133g) / 2.0f);
                float fM139155f4 = c35089aM134071h2.f132583a + ((c35089aM134071h2.m139155f() - this.f140133g) / 2.0f);
                fM139155f2 = ((c35089aM134071h.m139155f() + this.f140133g) / 2.0f) + c35089aM134071h.f132583a;
                fM139155f3 = ((c35089aM134071h2.m139155f() + this.f140133g) / 2.0f) + c35089aM134071h2.f132583a;
                f12 = fM139155f4;
                this.f140138l.left = fM139155f + ((f12 - fM139155f) * this.f140128b.getInterpolation(f11));
                this.f140138l.right = fM139155f2 + ((fM139155f3 - fM139155f2) * this.f140129c.getInterpolation(f11));
                this.f140138l.top = (getHeight() - this.f140131e) - this.f140130d;
                this.f140138l.bottom = getHeight() - this.f140130d;
                invalidate();
            }
            float f15 = c35089aM134071h.f132587e;
            f13 = this.f140132f;
            fM139155f = f15 + f13;
            f12 = c35089aM134071h2.f132587e + f13;
            fM139155f2 = c35089aM134071h.f132589g - f13;
            i13 = c35089aM134071h2.f132589g;
        }
        fM139155f3 = i13 - f13;
        this.f140138l.left = fM139155f + ((f12 - fM139155f) * this.f140128b.getInterpolation(f11));
        this.f140138l.right = fM139155f2 + ((fM139155f3 - fM139155f2) * this.f140129c.getInterpolation(f11));
        this.f140138l.top = (getHeight() - this.f140131e) - this.f140130d;
        this.f140138l.bottom = getHeight() - this.f140130d;
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f140129c = interpolator;
        if (interpolator == null) {
            this.f140129c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f11) {
        this.f140131e = f11;
    }

    public void setLineWidth(float f11) {
        this.f140133g = f11;
    }

    public void setRoundRadius(float f11) {
        this.f140134h = f11;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f140128b = interpolator;
        if (interpolator == null) {
            this.f140128b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f11) {
        this.f140132f = f11;
    }

    public void setYOffset(float f11) {
        this.f140130d = f11;
    }

    public LinePagerIndicator(Context context) {
        super(context);
        this.f140128b = new LinearInterpolator();
        this.f140129c = new LinearInterpolator();
        this.f140138l = new RectF();
        m156264b(context);
    }

    public void setColors(Integer... numArr) {
        this.f140137k = Arrays.asList(numArr);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int i11) {
    }
}
