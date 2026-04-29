package com.chaoxing.imageeditlibrary.editimage.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import mc.InterfaceC37727b;
import tc.C40274e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CropImageView extends View implements InterfaceC37727b {

    /* renamed from: w */
    public static int f24189w = 1;

    /* renamed from: x */
    public static int f24190x = 2;

    /* renamed from: y */
    public static int f24191y = 3;

    /* renamed from: a */
    public int f24192a;

    /* renamed from: b */
    public Context f24193b;

    /* renamed from: c */
    public float f24194c;

    /* renamed from: d */
    public float f24195d;

    /* renamed from: e */
    public int f24196e;

    /* renamed from: f */
    public int f24197f;

    /* renamed from: g */
    public RectF f24198g;

    /* renamed from: h */
    public RectF f24199h;

    /* renamed from: i */
    public RectF f24200i;

    /* renamed from: j */
    public RectF f24201j;

    /* renamed from: k */
    public RectF f24202k;

    /* renamed from: l */
    public Paint f24203l;

    /* renamed from: m */
    public Bitmap f24204m;

    /* renamed from: n */
    public Rect f24205n;

    /* renamed from: o */
    public RectF f24206o;

    /* renamed from: p */
    public RectF f24207p;

    /* renamed from: q */
    public RectF f24208q;

    /* renamed from: r */
    public RectF f24209r;

    /* renamed from: s */
    public RectF f24210s;

    /* renamed from: t */
    public RectF f24211t;

    /* renamed from: u */
    public float f24212u;

    /* renamed from: v */
    public boolean f24213v;

    public CropImageView(Context context) {
        super(context);
        this.f24192a = 46;
        this.f24196e = f24189w;
        this.f24198g = new RectF();
        this.f24199h = new RectF();
        this.f24200i = new RectF();
        this.f24201j = new RectF();
        this.f24202k = new RectF();
        this.f24205n = new Rect();
        this.f24210s = new RectF();
        this.f24211t = new RectF();
        this.f24212u = -1.0f;
        this.f24213v = false;
        m28289a(context);
    }

    /* renamed from: h */
    public static final void m28288h(RectF rectF, float f11, float f12) {
        rectF.left += f11;
        rectF.right += f11;
        rectF.top += f12;
        rectF.bottom += f12;
    }

    /* renamed from: a */
    public final void m28289a(Context context) {
        this.f24193b = context;
        this.f24203l = C40274e.m163534c(context);
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C7489R.drawable.image_edit_sticker_rotate);
        this.f24204m = bitmapDecodeResource;
        this.f24205n.set(0, 0, bitmapDecodeResource.getWidth(), this.f24204m.getHeight());
        int i11 = this.f24192a;
        this.f24206o = new RectF(0.0f, 0.0f, i11, i11);
        this.f24207p = new RectF(this.f24206o);
        this.f24208q = new RectF(this.f24206o);
        this.f24209r = new RectF(this.f24206o);
    }

    /* renamed from: b */
    public final int m28290b(float f11, float f12) {
        if (this.f24206o.contains(f11, f12)) {
            return 1;
        }
        if (this.f24207p.contains(f11, f12)) {
            return 2;
        }
        if (this.f24208q.contains(f11, f12)) {
            return 3;
        }
        return this.f24209r.contains(f11, f12) ? 4 : -1;
    }

    /* renamed from: c */
    public final void m28291c(float f11, float f12) {
        this.f24211t.set(this.f24202k);
        int i11 = this.f24197f;
        if (i11 == 1) {
            RectF rectF = this.f24202k;
            rectF.left = f11;
            rectF.top = f12;
        } else if (i11 == 2) {
            RectF rectF2 = this.f24202k;
            rectF2.right = f11;
            rectF2.top = f12;
        } else if (i11 == 3) {
            RectF rectF3 = this.f24202k;
            rectF3.left = f11;
            rectF3.bottom = f12;
        } else if (i11 == 4) {
            RectF rectF4 = this.f24202k;
            rectF4.right = f11;
            rectF4.bottom = f12;
        }
        float f13 = this.f24212u;
        if (f13 < 0.0f) {
            m28294i();
            invalidate();
            return;
        }
        if (i11 == 1 || i11 == 2) {
            RectF rectF5 = this.f24202k;
            rectF5.bottom = ((rectF5.right - rectF5.left) / f13) + rectF5.top;
        } else if (i11 == 3 || i11 == 4) {
            RectF rectF6 = this.f24202k;
            rectF6.top = rectF6.bottom - ((rectF6.right - rectF6.left) / f13);
        }
        RectF rectF7 = this.f24202k;
        float f14 = rectF7.left;
        RectF rectF8 = this.f24210s;
        if (f14 < rectF8.left || rectF7.right > rectF8.right || rectF7.top < rectF8.top || rectF7.bottom > rectF8.bottom || rectF7.width() < this.f24192a || this.f24202k.height() < this.f24192a) {
            this.f24202k.set(this.f24211t);
        }
        invalidate();
    }

    /* renamed from: f */
    public void m28292f(RectF rectF, float f11) {
        float fWidth;
        float fHeight;
        this.f24212u = f11;
        if (f11 < 0.0f) {
            setCropRect(rectF);
            return;
        }
        this.f24210s.set(rectF);
        this.f24202k.set(rectF);
        if (this.f24202k.width() >= this.f24202k.height()) {
            fHeight = this.f24202k.height() / 2.0f;
            fWidth = this.f24212u * fHeight;
        } else {
            fWidth = rectF.width() / 2.0f;
            fHeight = fWidth / this.f24212u;
        }
        m28287e(this.f24202k, fWidth / this.f24202k.width(), fHeight / this.f24202k.height());
        invalidate();
    }

    /* renamed from: g */
    public final void m28293g(float f11, float f12) {
        this.f24211t.set(this.f24202k);
        m28288h(this.f24202k, f11, f12);
        float f13 = this.f24210s.left;
        RectF rectF = this.f24202k;
        float f14 = f13 - rectF.left;
        if (f14 > 0.0f) {
            m28288h(rectF, f14, 0.0f);
        }
        float f15 = this.f24210s.right;
        RectF rectF2 = this.f24202k;
        float f16 = f15 - rectF2.right;
        if (f16 < 0.0f) {
            m28288h(rectF2, f16, 0.0f);
        }
        float f17 = this.f24210s.top;
        RectF rectF3 = this.f24202k;
        float f18 = f17 - rectF3.top;
        if (f18 > 0.0f) {
            m28288h(rectF3, 0.0f, f18);
        }
        float f19 = this.f24210s.bottom;
        RectF rectF4 = this.f24202k;
        float f21 = f19 - rectF4.bottom;
        if (f21 < 0.0f) {
            m28288h(rectF4, 0.0f, f21);
        }
        invalidate();
    }

    public RectF getCropRect() {
        return new RectF(this.f24202k);
    }

    @Override // mc.InterfaceC37727b
    public Boolean getIsOperation() {
        return Boolean.valueOf(this.f24213v);
    }

    public float getRatio() {
        return this.f24212u;
    }

    /* renamed from: i */
    public final void m28294i() {
        if (this.f24202k.width() < this.f24192a) {
            RectF rectF = this.f24202k;
            RectF rectF2 = this.f24211t;
            rectF.left = rectF2.left;
            rectF.right = rectF2.right;
        }
        if (this.f24202k.height() < this.f24192a) {
            RectF rectF3 = this.f24202k;
            RectF rectF4 = this.f24211t;
            rectF3.top = rectF4.top;
            rectF3.bottom = rectF4.bottom;
        }
        RectF rectF5 = this.f24202k;
        float f11 = rectF5.left;
        RectF rectF6 = this.f24210s;
        float f12 = rectF6.left;
        if (f11 < f12) {
            rectF5.left = f12;
        }
        float f13 = rectF5.right;
        float f14 = rectF6.right;
        if (f13 > f14) {
            rectF5.right = f14;
        }
        float f15 = rectF5.top;
        float f16 = rectF6.top;
        if (f15 < f16) {
            rectF5.top = f16;
        }
        float f17 = rectF5.bottom;
        float f18 = rectF6.bottom;
        if (f17 > f18) {
            rectF5.bottom = f18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z11 = this.f24213v;
        if (!z11) {
            return z11;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int i11 = action & 255;
        if (i11 == 0) {
            int iM28290b = m28290b(x11, y11);
            if (iM28290b > 0) {
                this.f24197f = iM28290b;
                this.f24196e = f24191y;
            } else if (this.f24202k.contains(x11, y11)) {
                this.f24196e = f24190x;
            }
            zOnTouchEvent = true;
        } else if (i11 == 1) {
            this.f24196e = f24189w;
        } else if (i11 == 2) {
            int i12 = this.f24196e;
            if (i12 == f24191y) {
                m28291c(x11, y11);
            } else if (i12 == f24190x) {
                m28293g(x11 - this.f24194c, y11 - this.f24195d);
            }
        } else if (i11 == 3) {
        }
        this.f24194c = x11;
        this.f24195d = y11;
        return zOnTouchEvent;
    }

    public void setCropRect(RectF rectF) {
        this.f24210s.set(rectF);
        this.f24202k.set(rectF);
        m28286d(this.f24202k, 0.5f);
        invalidate();
    }

    @Override // mc.InterfaceC37727b
    public void setIsOperation(boolean z11) {
        this.f24213v = z11;
    }

    public void setRatio(float f11) {
        this.f24212u = f11;
    }

    /* renamed from: d */
    public static void m28286d(RectF rectF, float f11) {
        m28287e(rectF, f11, f11);
    }

    /* renamed from: e */
    public static void m28287e(RectF rectF, float f11, float f12) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f13 = ((f11 * fWidth) - fWidth) / 2.0f;
        float f14 = ((f12 * fHeight) - fHeight) / 2.0f;
        rectF.left -= f13;
        rectF.top -= f14;
        rectF.right += f13;
        rectF.bottom += f14;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float f11 = width;
            this.f24198g.set(0.0f, 0.0f, f11, this.f24202k.top);
            RectF rectF = this.f24199h;
            RectF rectF2 = this.f24202k;
            rectF.set(0.0f, rectF2.top, rectF2.left, rectF2.bottom);
            RectF rectF3 = this.f24200i;
            RectF rectF4 = this.f24202k;
            rectF3.set(rectF4.right, rectF4.top, f11, rectF4.bottom);
            this.f24201j.set(0.0f, this.f24202k.bottom, f11, height);
            canvas.drawRect(this.f24198g, this.f24203l);
            canvas.drawRect(this.f24199h, this.f24203l);
            canvas.drawRect(this.f24200i, this.f24203l);
            canvas.drawRect(this.f24201j, this.f24203l);
            int i11 = this.f24192a >> 1;
            RectF rectF5 = this.f24206o;
            RectF rectF6 = this.f24202k;
            float f12 = rectF6.left;
            float f13 = i11;
            float f14 = rectF6.top;
            rectF5.set(f12 - f13, f14 - f13, f12 + f13, f14 + f13);
            RectF rectF7 = this.f24207p;
            RectF rectF8 = this.f24202k;
            float f15 = rectF8.right;
            float f16 = rectF8.top;
            rectF7.set(f15 - f13, f16 - f13, f15 + f13, f16 + f13);
            RectF rectF9 = this.f24208q;
            RectF rectF10 = this.f24202k;
            float f17 = rectF10.left;
            float f18 = rectF10.bottom;
            rectF9.set(f17 - f13, f18 - f13, f17 + f13, f18 + f13);
            RectF rectF11 = this.f24209r;
            RectF rectF12 = this.f24202k;
            float f19 = rectF12.right;
            float f21 = rectF12.bottom;
            rectF11.set(f19 - f13, f21 - f13, f19 + f13, f21 + f13);
            canvas.drawBitmap(this.f24204m, this.f24205n, this.f24206o, (Paint) null);
            canvas.drawBitmap(this.f24204m, this.f24205n, this.f24207p, (Paint) null);
            canvas.drawBitmap(this.f24204m, this.f24205n, this.f24208q, (Paint) null);
            canvas.drawBitmap(this.f24204m, this.f24205n, this.f24209r, (Paint) null);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24192a = 46;
        this.f24196e = f24189w;
        this.f24198g = new RectF();
        this.f24199h = new RectF();
        this.f24200i = new RectF();
        this.f24201j = new RectF();
        this.f24202k = new RectF();
        this.f24205n = new Rect();
        this.f24210s = new RectF();
        this.f24211t = new RectF();
        this.f24212u = -1.0f;
        this.f24213v = false;
        m28289a(context);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24192a = 46;
        this.f24196e = f24189w;
        this.f24198g = new RectF();
        this.f24199h = new RectF();
        this.f24200i = new RectF();
        this.f24201j = new RectF();
        this.f24202k = new RectF();
        this.f24205n = new Rect();
        this.f24210s = new RectF();
        this.f24211t = new RectF();
        this.f24212u = -1.0f;
        this.f24213v = false;
        m28289a(context);
    }
}
