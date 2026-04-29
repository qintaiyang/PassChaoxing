package me.kareluo.p767ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PopLayout extends FrameLayout implements View.OnLayoutChangeListener {

    /* renamed from: j */
    public static final String f139203j = "PopLayout";

    /* renamed from: k */
    public static final int f139204k = 0;

    /* renamed from: l */
    public static final int f139205l = 1;

    /* renamed from: m */
    public static final int f139206m = 2;

    /* renamed from: n */
    public static final int f139207n = 3;

    /* renamed from: o */
    public static final int f139208o = 16;

    /* renamed from: p */
    public static final int f139209p = 16;

    /* renamed from: q */
    public static final Xfermode f139210q = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);

    /* renamed from: a */
    public int f139211a;

    /* renamed from: b */
    public int f139212b;

    /* renamed from: c */
    public int f139213c;

    /* renamed from: d */
    public Paint f139214d;

    /* renamed from: e */
    public Path f139215e;

    /* renamed from: f */
    public Path f139216f;

    /* renamed from: g */
    public Path f139217g;

    /* renamed from: h */
    public Matrix f139218h;

    /* renamed from: i */
    public int f139219i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: me.kareluo.ui.PopLayout$a */
    public interface InterfaceC37739a {
        /* renamed from: a */
        void mo155230a(int i11, int i12);
    }

    public PopLayout(Context context) {
        this(context, null, 0);
    }

    public PopLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m155238a(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C37740R.styleable.PopLayout);
        this.f139219i = typedArrayObtainStyledAttributes.getInt(C37740R.styleable.PopLayout_siteMode, 3);
        this.f139212b = typedArrayObtainStyledAttributes.getDimensionPixelSize(C37740R.styleable.PopLayout_radiusSize, getResources().getDimensionPixelSize(C37740R.dimen.pop_radius));
        this.f139213c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C37740R.styleable.PopLayout_bulgeSize, getResources().getDimensionPixelSize(C37740R.dimen.bulge_size));
        this.f139211a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C37740R.styleable.PopLayout_offsetSize, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (getBackground() == null) {
            setBackgroundColor(0);
        }
        Paint paint = new Paint(1);
        this.f139214d = paint;
        paint.setXfermode(f139210q);
        this.f139216f = new Path();
        this.f139215e = new Path();
        this.f139217g = new Path();
        this.f139218h = new Matrix();
        m155240c();
        m155241d();
        m155239b();
        addOnLayoutChangeListener(this);
    }

    /* renamed from: c */
    public final void m155240c() {
        this.f139216f.reset();
        this.f139216f.lineTo(this.f139213c << 1, 0.0f);
        Path path = this.f139216f;
        int i11 = this.f139213c;
        path.lineTo(i11, i11);
        this.f139216f.close();
    }

    /* renamed from: d */
    public final void m155241d() {
        this.f139215e.reset();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i11 = this.f139212b;
        if (measuredWidth <= i11 || measuredHeight <= i11) {
            return;
        }
        int iM155242e = m155242e(this.f139211a);
        this.f139215e.addRect(new RectF(0.0f, 0.0f, measuredWidth, measuredHeight), Path.Direction.CW);
        Path path = this.f139215e;
        int i12 = this.f139213c;
        RectF rectF = new RectF(i12, i12, measuredWidth - i12, measuredHeight - i12);
        int i13 = this.f139212b;
        path.addRoundRect(rectF, i13, i13, Path.Direction.CCW);
        this.f139215e.setFillType(Path.FillType.INVERSE_EVEN_ODD);
        int i14 = this.f139219i;
        if (i14 == 0) {
            this.f139218h.setRotate(180.0f, this.f139213c, 0.0f);
            this.f139218h.postTranslate(0.0f, this.f139213c);
            this.f139216f.transform(this.f139218h, this.f139217g);
            this.f139215e.addPath(this.f139217g, iM155242e - this.f139213c, 0.0f);
            return;
        }
        if (i14 == 1) {
            this.f139218h.setRotate(90.0f, this.f139213c, 0.0f);
            this.f139216f.transform(this.f139218h, this.f139217g);
            this.f139215e.addPath(this.f139217g, 0.0f, iM155242e);
        } else {
            if (i14 == 2) {
                this.f139218h.setRotate(-90.0f, this.f139213c, 0.0f);
                this.f139218h.postTranslate(-this.f139213c, 0.0f);
                this.f139216f.transform(this.f139218h, this.f139217g);
                this.f139215e.addPath(this.f139217g, measuredWidth - this.f139213c, iM155242e);
                return;
            }
            if (i14 != 3) {
                return;
            }
            this.f139218h.setTranslate(-this.f139213c, 0.0f);
            this.f139216f.transform(this.f139218h, this.f139217g);
            this.f139215e.addPath(this.f139217g, iM155242e, measuredHeight - this.f139213c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m155242e(int i11) {
        int width;
        int i12 = this.f139213c << 1;
        int i13 = this.f139219i;
        if (i13 == 0) {
            width = getWidth();
        } else if (i13 == 1 || i13 == 2) {
            width = getHeight();
        } else if (i13 != 3) {
            width = 0;
        }
        int iMax = Math.max(i11, this.f139212b + i12);
        if (width <= 0) {
            return iMax;
        }
        int iMin = Math.min(iMax, (width - this.f139212b) - i12);
        return this.f139212b + i12 > iMin ? width >> 1 : iMin;
    }

    public int getBugleSize() {
        return this.f139213c;
    }

    public int getOffset() {
        return this.f139211a;
    }

    public int getRadiusSize() {
        return this.f139212b;
    }

    public int getSiteMode() {
        return this.f139219i;
    }

    public void setBulgeSize(int i11) {
        if (this.f139213c != i11) {
            this.f139213c = i11;
            m155240c();
            m155241d();
            postInvalidate();
        }
    }

    public void setOffset(int i11) {
        if (this.f139211a != i11) {
            this.f139211a = i11;
            m155241d();
            postInvalidate();
        }
    }

    public void setRadiusSize(int i11) {
        if (this.f139212b != i11) {
            this.f139212b = i11;
            m155241d();
            postInvalidate();
        }
    }

    public void setSiteMode(int i11) {
        if (this.f139219i != i11) {
            this.f139219i = i11;
            m155239b();
            m155241d();
            postInvalidate();
        }
    }

    public PopLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f139211a = 0;
        this.f139212b = 16;
        this.f139213c = 16;
        this.f139219i = 3;
        m155238a(context, attributeSet, i11);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
        m155239b();
    }

    /* renamed from: b */
    public final void m155239b() {
        if (getChildCount() > 0) {
            KeyEvent.Callback childAt = getChildAt(0);
            if (childAt instanceof InterfaceC37739a) {
                ((InterfaceC37739a) childAt).mo155230a(this.f139219i, this.f139213c);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        super.draw(canvas);
        canvas.drawPath(this.f139215e, this.f139214d);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        m155241d();
        postInvalidate();
    }

    @TargetApi(21)
    public PopLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f139211a = 0;
        this.f139212b = 16;
        this.f139213c = 16;
        this.f139219i = 3;
        m155238a(context, attributeSet, i11);
    }
}
