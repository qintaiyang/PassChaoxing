package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import f80.C32991b;
import h80.C33604a;
import h80.C33605b;
import i80.InterfaceC33879c;
import j80.C35089a;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BezierPagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: a */
    public List<C35089a> f140111a;

    /* renamed from: b */
    public float f140112b;

    /* renamed from: c */
    public float f140113c;

    /* renamed from: d */
    public float f140114d;

    /* renamed from: e */
    public float f140115e;

    /* renamed from: f */
    public float f140116f;

    /* renamed from: g */
    public float f140117g;

    /* renamed from: h */
    public float f140118h;

    /* renamed from: i */
    public Paint f140119i;

    /* renamed from: j */
    public Path f140120j;

    /* renamed from: k */
    public List<Integer> f140121k;

    /* renamed from: l */
    public Interpolator f140122l;

    /* renamed from: m */
    public Interpolator f140123m;

    /* renamed from: c */
    private void m156262c(Context context) {
        Paint paint = new Paint(1);
        this.f140119i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f140117g = C33605b.m135900a(context, 3.5d);
        this.f140118h = C33605b.m135900a(context, 2.0d);
        this.f140116f = C33605b.m135900a(context, 1.5d);
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> list) {
        this.f140111a = list;
    }

    /* renamed from: b */
    public final void m156263b(Canvas canvas) {
        this.f140120j.reset();
        float height = (getHeight() - this.f140116f) - this.f140117g;
        this.f140120j.moveTo(this.f140115e, height);
        this.f140120j.lineTo(this.f140115e, height - this.f140114d);
        Path path = this.f140120j;
        float f11 = this.f140115e;
        float f12 = this.f140113c;
        path.quadTo(f11 + ((f12 - f11) / 2.0f), height, f12, height - this.f140112b);
        this.f140120j.lineTo(this.f140113c, this.f140112b + height);
        Path path2 = this.f140120j;
        float f13 = this.f140115e;
        path2.quadTo(((this.f140113c - f13) / 2.0f) + f13, height, f13, this.f140114d + height);
        this.f140120j.close();
        canvas.drawPath(this.f140120j, this.f140119i);
    }

    public float getMaxCircleRadius() {
        return this.f140117g;
    }

    public float getMinCircleRadius() {
        return this.f140118h;
    }

    public float getYOffset() {
        return this.f140116f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f140113c, (getHeight() - this.f140116f) - this.f140117g, this.f140112b, this.f140119i);
        canvas.drawCircle(this.f140115e, (getHeight() - this.f140116f) - this.f140117g, this.f140114d, this.f140119i);
        m156263b(canvas);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<C35089a> list = this.f140111a;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<Integer> list2 = this.f140121k;
        if (list2 != null && list2.size() > 0) {
            this.f140119i.setColor(C33604a.m135899a(f11, this.f140121k.get(Math.abs(i11) % this.f140121k.size()).intValue(), this.f140121k.get(Math.abs(i11 + 1) % this.f140121k.size()).intValue()));
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f140111a, i11);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f140111a, i11 + 1);
        int i13 = c35089aM134071h.f132583a;
        float f12 = i13 + ((c35089aM134071h.f132585c - i13) / 2);
        int i14 = c35089aM134071h2.f132583a;
        float f13 = (i14 + ((c35089aM134071h2.f132585c - i14) / 2)) - f12;
        this.f140113c = (this.f140122l.getInterpolation(f11) * f13) + f12;
        this.f140115e = f12 + (f13 * this.f140123m.getInterpolation(f11));
        float f14 = this.f140117g;
        this.f140112b = f14 + ((this.f140118h - f14) * this.f140123m.getInterpolation(f11));
        float f15 = this.f140118h;
        this.f140114d = f15 + ((this.f140117g - f15) * this.f140122l.getInterpolation(f11));
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f140123m = interpolator;
        if (interpolator == null) {
            this.f140123m = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f11) {
        this.f140117g = f11;
    }

    public void setMinCircleRadius(float f11) {
        this.f140118h = f11;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f140122l = interpolator;
        if (interpolator == null) {
            this.f140122l = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f11) {
        this.f140116f = f11;
    }

    public BezierPagerIndicator(Context context) {
        super(context);
        this.f140120j = new Path();
        this.f140122l = new AccelerateInterpolator();
        this.f140123m = new DecelerateInterpolator();
        m156262c(context);
    }

    public void setColors(Integer... numArr) {
        this.f140121k = Arrays.asList(numArr);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int i11) {
    }
}
