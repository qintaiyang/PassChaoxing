package net.lucode.hackware.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import g80.InterfaceC33284a;
import h80.C33605b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CircleNavigator extends View implements InterfaceC33284a {

    /* renamed from: a */
    public int f140076a;

    /* renamed from: b */
    public int f140077b;

    /* renamed from: c */
    public int f140078c;

    /* renamed from: d */
    public int f140079d;

    /* renamed from: e */
    public int f140080e;

    /* renamed from: f */
    public int f140081f;

    /* renamed from: g */
    public Interpolator f140082g;

    /* renamed from: h */
    public Paint f140083h;

    /* renamed from: i */
    public List<PointF> f140084i;

    /* renamed from: j */
    public float f140085j;

    /* renamed from: k */
    public boolean f140086k;

    /* renamed from: l */
    public InterfaceC37940a f140087l;

    /* renamed from: m */
    public float f140088m;

    /* renamed from: n */
    public float f140089n;

    /* renamed from: o */
    public int f140090o;

    /* renamed from: p */
    public boolean f140091p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lucode.hackware.magicindicator.buildins.circlenavigator.CircleNavigator$a */
    public interface InterfaceC37940a {
        /* renamed from: a */
        void m156247a(int i11);
    }

    /* renamed from: a */
    public final void m156239a(Canvas canvas) {
        this.f140083h.setStyle(Paint.Style.STROKE);
        this.f140083h.setStrokeWidth(this.f140078c);
        int size = this.f140084i.size();
        for (int i11 = 0; i11 < size; i11++) {
            PointF pointF = this.f140084i.get(i11);
            canvas.drawCircle(pointF.x, pointF.y, this.f140076a, this.f140083h);
        }
    }

    /* renamed from: b */
    public final void m156240b(Canvas canvas) {
        this.f140083h.setStyle(Paint.Style.FILL);
        if (this.f140084i.size() > 0) {
            canvas.drawCircle(this.f140085j, (int) ((getHeight() / 2.0f) + 0.5f), this.f140076a, this.f140083h);
        }
    }

    /* renamed from: d */
    public boolean m156242d() {
        return this.f140091p;
    }

    /* renamed from: g */
    public boolean m156243g() {
        return this.f140086k;
    }

    public InterfaceC37940a getCircleClickListener() {
        return this.f140087l;
    }

    public int getCircleColor() {
        return this.f140077b;
    }

    public int getCircleCount() {
        return this.f140081f;
    }

    public int getCircleSpacing() {
        return this.f140079d;
    }

    public int getRadius() {
        return this.f140076a;
    }

    public Interpolator getStartInterpolator() {
        return this.f140082g;
    }

    public int getStrokeWidth() {
        return this.f140078c;
    }

    /* renamed from: j */
    public final void m156246j() {
        this.f140084i.clear();
        if (this.f140081f > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i11 = this.f140076a;
            int i12 = (i11 * 2) + this.f140079d;
            int paddingLeft = i11 + ((int) ((this.f140078c / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i13 = 0; i13 < this.f140081f; i13++) {
                this.f140084i.add(new PointF(paddingLeft, height));
                paddingLeft += i12;
            }
            this.f140085j = this.f140084i.get(this.f140080e).x;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f140083h.setColor(this.f140077b);
        m156239a(canvas);
        m156240b(canvas);
    }

    @Override // g80.InterfaceC33284a
    public void onPageScrolled(int i11, float f11, int i12) {
        if (!this.f140091p || this.f140084i.isEmpty()) {
            return;
        }
        int iMin = Math.min(this.f140084i.size() - 1, i11);
        int iMin2 = Math.min(this.f140084i.size() - 1, i11 + 1);
        PointF pointF = this.f140084i.get(iMin);
        PointF pointF2 = this.f140084i.get(iMin2);
        float f12 = pointF.x;
        this.f140085j = f12 + ((pointF2.x - f12) * this.f140082g.getInterpolation(f11));
        invalidate();
    }

    @Override // g80.InterfaceC33284a
    public void onPageSelected(int i11) {
        this.f140080e = i11;
        if (this.f140091p) {
            return;
        }
        this.f140085j = this.f140084i.get(i11).x;
        invalidate();
    }

    public void setCircleClickListener(InterfaceC37940a interfaceC37940a) {
        if (!this.f140086k) {
            this.f140086k = true;
        }
        this.f140087l = interfaceC37940a;
    }

    public void setCircleColor(int i11) {
        this.f140077b = i11;
        invalidate();
    }

    public void setCircleCount(int i11) {
        this.f140081f = i11;
    }

    public void setCircleSpacing(int i11) {
        this.f140079d = i11;
        m156246j();
        invalidate();
    }

    public void setFollowTouch(boolean z11) {
        this.f140091p = z11;
    }

    public void setRadius(int i11) {
        this.f140076a = i11;
        m156246j();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f140082g = interpolator;
        if (interpolator == null) {
            this.f140082g = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i11) {
        this.f140078c = i11;
        invalidate();
    }

    public void setTouchable(boolean z11) {
        this.f140086k = z11;
    }

    public CircleNavigator(Context context) {
        super(context);
        this.f140082g = new LinearInterpolator();
        this.f140083h = new Paint(1);
        this.f140084i = new ArrayList();
        this.f140091p = true;
        m156241c(context);
    }

    /* renamed from: c */
    public final void m156241c(Context context) {
        this.f140090o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f140076a = C33605b.m135900a(context, 3.0d);
        this.f140079d = C33605b.m135900a(context, 8.0d);
        this.f140078c = C33605b.m135900a(context, 1.0d);
    }

    /* renamed from: h */
    public final int m156244h(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        return (this.f140076a * 2) + (this.f140078c * 2) + getPaddingTop() + getPaddingBottom();
    }

    /* renamed from: i */
    public final int m156245i(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        int i12 = this.f140081f;
        return (this.f140076a * i12 * 2) + ((i12 - 1) * this.f140079d) + getPaddingLeft() + getPaddingRight() + (this.f140078c * 2);
    }

    @Override // g80.InterfaceC33284a
    public void notifyDataSetChanged() {
        m156246j();
        invalidate();
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        m156246j();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(m156245i(i11), m156244h(i12));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f140087l != null && Math.abs(x11 - this.f140088m) <= this.f140090o && Math.abs(y11 - this.f140089n) <= this.f140090o) {
                int i11 = 0;
                float f11 = Float.MAX_VALUE;
                for (int i12 = 0; i12 < this.f140084i.size(); i12++) {
                    float fAbs = Math.abs(this.f140084i.get(i12).x - x11);
                    if (fAbs < f11) {
                        i11 = i12;
                        f11 = fAbs;
                    }
                }
                this.f140087l.m156247a(i11);
            }
        } else if (this.f140086k) {
            this.f140088m = x11;
            this.f140089n = y11;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // g80.InterfaceC33284a
    /* renamed from: e */
    public void mo135068e() {
    }

    @Override // g80.InterfaceC33284a
    /* renamed from: f */
    public void mo135069f() {
    }

    @Override // g80.InterfaceC33284a
    public void onPageScrollStateChanged(int i11) {
    }
}
