package com.chaoxing.reader.bookreader;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.Scroller;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23520m extends AbstractScaleGestureDetectorOnScaleGestureListenerC23519l {
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo94766m(Canvas canvas) {
        C23520m c23520m;
        Throwable th2;
        C23508a c23508a;
        try {
            C23508a c23508a2 = this.f87480g;
            if (c23508a2 != null) {
                try {
                    c23508a2.m94596k(true);
                } catch (Throwable th3) {
                    th2 = th3;
                    c23520m = this;
                    try {
                        th2.printStackTrace();
                        c23508a = c23520m.f87480g;
                        if (c23508a == null) {
                        }
                    } finally {
                    }
                }
            }
            super.mo94766m(canvas);
            RectF rectF = this.f87517G;
            if (rectF.left > 0.0f) {
                rectF.offsetTo(0.0f, rectF.top);
            } else {
                float f11 = rectF.right;
                int i11 = this.f87477d;
                if (f11 < i11) {
                    rectF.offsetTo(i11 - rectF.width(), this.f87517G.top);
                }
            }
            if (this.f87490q) {
                RectF rectF2 = this.f87517G;
                if (rectF2.top > 0.0f) {
                    rectF2.offsetTo(rectF2.left, 0.0f);
                    if (this.f87496w != -1) {
                        m94779D();
                        this.f87496w = -1;
                    }
                }
            }
            if (this.f87491r) {
                RectF rectF3 = this.f87517G;
                float f12 = rectF3.bottom;
                int i12 = this.f87478e;
                if (f12 < i12) {
                    rectF3.offsetTo(rectF3.left, i12 - rectF3.height());
                    if (this.f87496w != 1) {
                        m94780E();
                        this.f87496w = 1;
                    }
                }
            }
            C23508a c23508a3 = this.f87480g;
            RectF rectF4 = this.f87517G;
            try {
                m94821L(canvas, c23508a3, rectF4.left, rectF4.top, true);
                c23520m = this;
                try {
                    RectF rectF5 = c23520m.f87517G;
                    float f13 = rectF5.top;
                    float f14 = c23520m.f87494u;
                    if (f13 > f14) {
                        c23520m.m94821L(canvas, c23520m.f87481h, rectF5.left, (f13 - f14) - c23520m.f87518H.height(), false);
                    }
                    RectF rectF6 = c23520m.f87517G;
                    float f15 = rectF6.bottom;
                    float f16 = c23520m.f87494u;
                    if (f15 + f16 < c23520m.f87478e) {
                        c23520m.m94821L(canvas, c23520m.f87482i, rectF6.left, f15 + f16, false);
                    }
                    C23508a c23508a4 = c23520m.f87480g;
                    if (c23508a4 != null) {
                        c23508a4.m94596k(false);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    th2.printStackTrace();
                    c23508a = c23520m.f87480g;
                    if (c23508a == null) {
                        c23508a.m94596k(false);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                c23520m = this;
            }
        } catch (Throwable th6) {
            th = th6;
            c23520m = this;
        }
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e11) {
        return false;
    }

    /* renamed from: O */
    public void m94824O() {
        RectF rectF = this.f87517G;
        float f11 = rectF.top;
        float f12 = this.f87494u;
        float f13 = f11 - (f12 / 2.0f);
        int i11 = this.f87478e;
        if (f13 > i11 / 2) {
            if (this.f87490q || this.f87486m != 0) {
                return;
            }
            this.f87486m = -1;
            return;
        }
        if (rectF.bottom >= (i11 / 2) - (f12 / 2.0f) || this.f87491r || this.f87486m != 0) {
            return;
        }
        this.f87486m = 1;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: a */
    public void mo94781a() {
        if (this.f87483j.isFinished()) {
            this.f87470B = false;
            return;
        }
        this.f87483j.forceFinished(true);
        mo94764f();
        mo94791o();
        mo94763d();
        this.f87470B = true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        Scroller scroller = this.f87483j;
        RectF rectF = this.f87517G;
        int iWidth = (int) (this.f87477d - rectF.width());
        float f11 = this.f87517G.top;
        int i11 = this.f87478e;
        scroller.fling((int) rectF.left, (int) rectF.top, (int) velocityX, (int) velocityY, iWidth, 0, (int) (f11 - i11), (int) (f11 + i11));
        this.f87475b.postInvalidate();
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l
    /* renamed from: J */
    public void mo94770J() {
        super.mo94770J();
        if (this.f87526P) {
            RectF rectF = this.f87517G;
            if (rectF.left > 0.0f) {
                rectF.offsetTo(0.0f, rectF.top);
            } else {
                float f11 = rectF.right;
                int i11 = this.f87477d;
                if (f11 < i11) {
                    rectF.offsetTo(i11 - rectF.width(), this.f87517G.top);
                }
            }
            this.f87526P = false;
        }
    }

    /* renamed from: N */
    public int m94823N(MotionEvent e11) {
        float x11 = e11.getX();
        float y11 = e11.getY();
        int i11 = this.f87478e;
        if (y11 < i11 / 3) {
            int i12 = this.f87477d;
            if (x11 < i12 / 4) {
                return -1;
            }
            if (x11 > (i12 * 3) / 4) {
                return 1;
            }
            return -2;
        }
        if (y11 > (i11 * 2) / 3) {
            int i13 = this.f87477d;
            if (x11 < i13 / 4) {
                return -1;
            }
            if (x11 > (i13 * 3) / 4) {
                return 1;
            }
            return 2;
        }
        int i14 = this.f87477d;
        if (x11 < i14 / 3) {
            return -1;
        }
        if (x11 > (i14 * 2) / 3) {
            return 1;
        }
        return 0;
    }

    /* renamed from: P */
    public boolean m94825P(float targetX, float targetY) {
        if (targetX != Float.MAX_VALUE && targetY != Float.MAX_VALUE) {
            Scroller scroller = this.f87483j;
            RectF rectF = this.f87517G;
            float f11 = rectF.left;
            float f12 = rectF.top;
            scroller.startScroll((int) f11, (int) f12, (int) (targetX - f11), (int) (targetY - f12), 1000);
            this.f87475b.postInvalidate();
            return true;
        }
        return false;
    }

    /* renamed from: Q */
    public boolean m94826Q(float targetY) {
        float f11 = Float.MAX_VALUE;
        if (targetY != Float.MAX_VALUE) {
            if (this.f87486m == 1) {
                f11 = 0.0f;
            } else {
                f11 = this.f87517G.left;
            }
        }
        return m94825P(f11, targetY);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: d */
    public void mo94763d() {
        m94824O();
        int i11 = this.f87486m;
        if (i11 != 0) {
            super.mo94763d();
            m94792p();
            if (i11 == 1) {
                RectF rectF = this.f87517G;
                rectF.offset(0.0f, rectF.height() + this.f87494u);
                if (this.f87487n) {
                    this.f87516F.set(0.0f, this.f87517G.height() + this.f87494u);
                }
            } else {
                RectF rectF2 = this.f87517G;
                rectF2.offset(0.0f, (-rectF2.height()) - this.f87494u);
                if (this.f87487n) {
                    this.f87516F.set(0.0f, (-this.f87517G.height()) - this.f87494u);
                }
            }
            this.f87475b.postInvalidate();
        }
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: f */
    public void mo94764f() {
        super.mo94764f();
        mo94763d();
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: h */
    public boolean mo94765h(MotionEvent event) {
        if (!super.mo94765h(event) && event.getAction() == 1) {
            mo94763d();
        }
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        super.onScroll(e12, e22, distanceX, distanceY);
        mo94763d();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onSingleTapUp(MotionEvent e11) {
        float fHeight;
        float fMax;
        float f11;
        if (super.onSingleTapUp(e11)) {
            return true;
        }
        int iM94823N = m94823N(e11);
        int iM23592a = (int) C6514d.m23592a(this.f87476c, 10.0f);
        if (iM94823N == 2) {
            if (!this.f87491r) {
                fHeight = (this.f87517G.top - this.f87478e) + iM23592a;
            } else {
                fHeight = this.f87478e - this.f87517G.height();
                if (this.f87517G.top >= fHeight) {
                    m94780E();
                    return true;
                }
            }
        } else if (iM94823N == -2) {
            if (!this.f87490q) {
                fHeight = (this.f87517G.top + this.f87478e) - iM23592a;
            } else {
                if (this.f87517G.top <= 0.0f) {
                    m94779D();
                    return true;
                }
                fHeight = 0.0f;
            }
        } else {
            if (iM94823N == -1) {
                fMax = Math.min(0.0f, this.f87517G.left + this.f87477d);
            } else if (iM94823N == 1) {
                fMax = Math.max(this.f87477d - this.f87517G.width(), this.f87517G.left - this.f87477d);
            } else {
                fHeight = Float.MAX_VALUE;
            }
            f11 = fMax;
            fHeight = Float.MAX_VALUE;
            if (fHeight == Float.MAX_VALUE) {
                fHeight = this.f87517G.top;
            }
            if (f11 == Float.MAX_VALUE) {
                f11 = this.f87517G.left;
            }
            m94825P(f11, fHeight);
            return true;
        }
        f11 = Float.MAX_VALUE;
        if (fHeight == Float.MAX_VALUE) {
        }
        if (f11 == Float.MAX_VALUE) {
        }
        m94825P(f11, fHeight);
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: q */
    public void mo94776q(boolean isRunInMainThread) {
        super.mo94776q(isRunInMainThread);
        m94788k(this.f87480g, isRunInMainThread);
        m94788k(this.f87481h, isRunInMainThread);
        m94788k(this.f87482i, isRunInMainThread);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l
    /* renamed from: K */
    public void mo94771K() {
    }
}
