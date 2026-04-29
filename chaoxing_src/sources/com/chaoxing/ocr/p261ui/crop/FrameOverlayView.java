package com.chaoxing.ocr.p261ui.crop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import p582fq.C33129a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FrameOverlayView extends View {

    /* renamed from: n */
    public static final int f86911n = 1;

    /* renamed from: o */
    public static final int f86912o = 2;

    /* renamed from: p */
    public static final int f86913p = 3;

    /* renamed from: q */
    public static final int f86914q = 4;

    /* renamed from: a */
    public GestureDetector.SimpleOnGestureListener f86915a;

    /* renamed from: b */
    public int f86916b;

    /* renamed from: c */
    public int f86917c;

    /* renamed from: d */
    public int f86918d;

    /* renamed from: e */
    public int f86919e;

    /* renamed from: f */
    public int f86920f;

    /* renamed from: g */
    public Paint f86921g;

    /* renamed from: h */
    public Paint f86922h;

    /* renamed from: i */
    public GestureDetector f86923i;

    /* renamed from: j */
    public RectF f86924j;

    /* renamed from: k */
    public RectF f86925k;

    /* renamed from: l */
    public InterfaceC23476b f86926l;

    /* renamed from: m */
    public int f86927m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.crop.FrameOverlayView$a */
    public class C23475a extends GestureDetector.SimpleOnGestureListener {
        public C23475a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            FrameOverlayView.this.m94250k(f11, f12);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.crop.FrameOverlayView$b */
    public interface InterfaceC23476b {
        /* renamed from: a */
        void m94251a(RectF rectF);
    }

    public FrameOverlayView(Context context) {
        super(context);
        this.f86915a = new C23475a();
        this.f86916b = -1;
        this.f86917c = 20;
        this.f86918d = 100;
        this.f86919e = 6;
        this.f86920f = Color.argb(180, 0, 0, 0);
        this.f86921g = new Paint(1);
        this.f86922h = new Paint(1);
        this.f86924j = new RectF();
        this.f86925k = new RectF();
        setLayerType(1, null);
        this.f86921g.setColor(-1);
        this.f86921g.setStyle(Paint.Style.STROKE);
        this.f86921g.setStrokeWidth(6.0f);
        this.f86922h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f86927m = 0;
        m94245f();
    }

    /* renamed from: c */
    public final void m94242c(Canvas canvas, float f11, float f12, int i11, int i12) {
        canvas.drawLine(f11, f12, f11 + i11, f12 + i12, this.f86921g);
    }

    /* renamed from: j */
    public void m94249j() {
        this.f86927m = 1;
    }

    /* renamed from: k */
    public final void m94250k(float f11, float f12) {
        if (f11 > 0.0f) {
            float f13 = this.f86925k.left;
            float f14 = f13 - f11;
            int i11 = this.f86917c;
            if (f14 < i11) {
                f11 = f13 - i11;
            }
        } else if (this.f86925k.right - f11 > getWidth() - this.f86917c) {
            f11 = (this.f86925k.right - getWidth()) + this.f86917c;
        }
        if (f12 > 0.0f) {
            float f15 = this.f86925k.top;
            float f16 = f15 - f12;
            int i12 = this.f86917c;
            if (f16 < i12) {
                f12 = f15 - i12;
            }
        } else if (this.f86925k.bottom - f12 > getHeight() - this.f86917c) {
            f12 = (this.f86925k.bottom - getHeight()) + this.f86917c;
        }
        this.f86925k.offset(-f11, -f12);
        invalidate();
    }

    private float getMinimumFrameHeight() {
        return this.f86918d * 2.4f;
    }

    private float getMinimumFrameWidth() {
        return this.f86918d * 2.4f;
    }

    /* renamed from: b */
    public final void m94241b(Canvas canvas) {
        this.f86921g.setStrokeWidth(this.f86919e);
        RectF rectF = this.f86925k;
        m94242c(canvas, rectF.left - (this.f86919e / 2), rectF.top, this.f86918d, 0);
        RectF rectF2 = this.f86925k;
        m94242c(canvas, rectF2.left, rectF2.top, 0, this.f86918d);
        RectF rectF3 = this.f86925k;
        m94242c(canvas, rectF3.right + (this.f86919e / 2), rectF3.top, -this.f86918d, 0);
        RectF rectF4 = this.f86925k;
        m94242c(canvas, rectF4.right, rectF4.top, 0, this.f86918d);
        RectF rectF5 = this.f86925k;
        m94242c(canvas, rectF5.right, rectF5.bottom, 0, -this.f86918d);
        RectF rectF6 = this.f86925k;
        m94242c(canvas, rectF6.right + (this.f86919e / 2), rectF6.bottom, -this.f86918d, 0);
        RectF rectF7 = this.f86925k;
        m94242c(canvas, rectF7.left - (this.f86919e / 2), rectF7.bottom, this.f86918d, 0);
        RectF rectF8 = this.f86925k;
        m94242c(canvas, rectF8.left, rectF8.bottom, 0, -this.f86918d);
    }

    /* renamed from: e */
    public final boolean m94244e(MotionEvent motionEvent) {
        int i11 = this.f86916b;
        if (i11 == 1) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            RectF rectF = this.f86925k;
            m94248i(x11, y11, rectF.right, rectF.bottom);
            return true;
        }
        if (i11 == 2) {
            m94248i(this.f86925k.left, motionEvent.getY(), motionEvent.getX(), this.f86925k.bottom);
            return true;
        }
        if (i11 == 3) {
            RectF rectF2 = this.f86925k;
            m94248i(rectF2.left, rectF2.top, motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (i11 != 4) {
            return false;
        }
        float x12 = motionEvent.getX();
        RectF rectF3 = this.f86925k;
        m94248i(x12, rectF3.top, rectF3.right, motionEvent.getY());
        return true;
    }

    /* renamed from: f */
    public final void m94245f() {
        this.f86923i = new GestureDetector(getContext(), this.f86915a);
        this.f86918d = C33129a.m134515a(18);
        this.f86919e = C33129a.m134515a(3);
    }

    /* renamed from: g */
    public final void m94246g() {
        InterfaceC23476b interfaceC23476b = this.f86926l;
        if (interfaceC23476b != null) {
            interfaceC23476b.m94251a(this.f86925k);
        }
    }

    public Rect getFrameRect() {
        Rect rect = new Rect();
        RectF rectF = this.f86925k;
        rect.left = (int) rectF.left;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
        return rect;
    }

    /* renamed from: h */
    public final void m94247h(int i11, int i12) {
        if (this.f86927m == 1) {
            RectF rectF = this.f86925k;
            rectF.left = (int) (i11 * 0.05d);
            rectF.top = (int) (i12 * 0.25d);
        } else {
            RectF rectF2 = this.f86925k;
            rectF2.left = (int) (i11 * 0.2d);
            rectF2.top = (int) (i12 * 0.2d);
        }
        RectF rectF3 = this.f86925k;
        rectF3.right = i11 - rectF3.left;
        rectF3.bottom = i12 - rectF3.top;
    }

    /* renamed from: i */
    public final void m94248i(float f11, float f12, float f13, float f14) {
        if (f14 - f12 < getMinimumFrameHeight()) {
            RectF rectF = this.f86925k;
            float f15 = rectF.top;
            f14 = rectF.bottom;
            f12 = f15;
        }
        if (f13 - f11 < getMinimumFrameWidth()) {
            RectF rectF2 = this.f86925k;
            float f16 = rectF2.left;
            f13 = rectF2.right;
            f11 = f16;
        }
        this.f86925k.set(Math.max(this.f86917c, f11), Math.max(this.f86917c, f12), Math.min(getWidth() - this.f86917c, f13), Math.min(getHeight() - this.f86917c, f14));
        invalidate();
    }

    public void setOnFrameChangeListener(InterfaceC23476b interfaceC23476b) {
        this.f86926l = interfaceC23476b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m94243d(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    return m94244e(motionEvent);
                }
            } else {
                this.f86916b = -1;
            }
            return false;
        }
        float f11 = this.f86918d;
        this.f86924j.set(motionEvent.getX() - f11, motionEvent.getY() - f11, motionEvent.getX() + f11, motionEvent.getY() + f11);
        RectF rectF = this.f86924j;
        RectF rectF2 = this.f86925k;
        if (rectF.contains(rectF2.left, rectF2.top)) {
            this.f86916b = 1;
            return true;
        }
        RectF rectF3 = this.f86924j;
        RectF rectF4 = this.f86925k;
        if (rectF3.contains(rectF4.right, rectF4.top)) {
            this.f86916b = 2;
            return true;
        }
        RectF rectF5 = this.f86924j;
        RectF rectF6 = this.f86925k;
        if (rectF5.contains(rectF6.right, rectF6.bottom)) {
            this.f86916b = 3;
            return true;
        }
        RectF rectF7 = this.f86924j;
        RectF rectF8 = this.f86925k;
        if (!rectF7.contains(rectF8.left, rectF8.bottom)) {
            return false;
        }
        this.f86916b = 4;
        return true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(this.f86920f);
        this.f86921g.setStrokeWidth(C33129a.m134515a(1));
        canvas.drawRect(this.f86925k, this.f86921g);
        canvas.drawRect(this.f86925k, this.f86922h);
        m94241b(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        m94247h(i11, i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM94243d = m94243d(motionEvent);
        RectF rectF = this.f86925k;
        RectF rectF2 = new RectF(rectF.left - 60.0f, rectF.top - 60.0f, rectF.right + 60.0f, rectF.bottom + 60.0f);
        if (!zM94243d && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
            this.f86923i.onTouchEvent(motionEvent);
            return true;
        }
        return zM94243d;
    }

    public FrameOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86915a = new C23475a();
        this.f86916b = -1;
        this.f86917c = 20;
        this.f86918d = 100;
        this.f86919e = 6;
        this.f86920f = Color.argb(180, 0, 0, 0);
        this.f86921g = new Paint(1);
        this.f86922h = new Paint(1);
        this.f86924j = new RectF();
        this.f86925k = new RectF();
        setLayerType(1, null);
        this.f86921g.setColor(-1);
        this.f86921g.setStyle(Paint.Style.STROKE);
        this.f86921g.setStrokeWidth(6.0f);
        this.f86922h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f86927m = 0;
        m94245f();
    }

    public FrameOverlayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f86915a = new C23475a();
        this.f86916b = -1;
        this.f86917c = 20;
        this.f86918d = 100;
        this.f86919e = 6;
        this.f86920f = Color.argb(180, 0, 0, 0);
        this.f86921g = new Paint(1);
        this.f86922h = new Paint(1);
        this.f86924j = new RectF();
        this.f86925k = new RectF();
        setLayerType(1, null);
        this.f86921g.setColor(-1);
        this.f86921g.setStyle(Paint.Style.STROKE);
        this.f86921g.setStrokeWidth(6.0f);
        this.f86922h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f86927m = 0;
        m94245f();
    }
}
