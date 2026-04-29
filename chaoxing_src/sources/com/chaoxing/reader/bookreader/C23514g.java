package com.chaoxing.reader.bookreader;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.Scroller;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23514g extends AbstractScaleGestureDetectorOnScaleGestureListenerC23519l {
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo94766m(Canvas canvas) {
        C23514g c23514g;
        Throwable th2;
        C23508a c23508a;
        try {
            C23508a c23508a2 = this.f87480g;
            if (c23508a2 != null) {
                try {
                    c23508a2.m94596k(true);
                } catch (Throwable th3) {
                    th2 = th3;
                    c23514g = this;
                    try {
                        th2.printStackTrace();
                        c23508a = c23514g.f87480g;
                        if (c23508a == null) {
                        }
                    } finally {
                    }
                }
            }
            super.mo94766m(canvas);
            RectF rectF = this.f87517G;
            if (rectF.top > 0.0f) {
                rectF.offsetTo(rectF.left, 0.0f);
            } else {
                float f11 = rectF.bottom;
                int i11 = this.f87478e;
                if (f11 < i11) {
                    rectF.offsetTo(rectF.left, i11 - rectF.height());
                }
            }
            if (this.f87490q && this.f87517G.left > 0.0f) {
                C6335d.m22919d().mo22905d(this.f87474a, "mCurRect.left:" + this.f87517G.left);
                RectF rectF2 = this.f87517G;
                rectF2.offsetTo(0.0f, rectF2.top);
                m94779D();
            }
            if (this.f87491r) {
                RectF rectF3 = this.f87517G;
                float f12 = rectF3.right;
                int i12 = this.f87477d;
                if (f12 < i12) {
                    rectF3.offsetTo(i12 - rectF3.width(), this.f87517G.top);
                    m94780E();
                }
            }
            C23508a c23508a3 = this.f87480g;
            RectF rectF4 = this.f87517G;
            try {
                m94821L(canvas, c23508a3, rectF4.left, rectF4.top, true);
                c23514g = this;
                try {
                    float f13 = c23514g.f87517G.left;
                    float f14 = c23514g.f87494u;
                    if (f13 > f14) {
                        c23514g.m94821L(canvas, c23514g.f87481h, (f13 - f14) - c23514g.f87518H.width(), c23514g.f87517G.top, false);
                    }
                    RectF rectF5 = c23514g.f87517G;
                    float f15 = rectF5.right;
                    float f16 = c23514g.f87494u;
                    if (f15 + f16 < c23514g.f87477d) {
                        c23514g.m94821L(canvas, c23514g.f87482i, f15 + f16, rectF5.top, false);
                    }
                    C23508a c23508a4 = c23514g.f87480g;
                    if (c23508a4 != null) {
                        c23508a4.m94596k(false);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    th2.printStackTrace();
                    c23508a = c23514g.f87480g;
                    if (c23508a == null) {
                        c23508a.m94596k(false);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                c23514g = this;
            }
        } catch (Throwable th6) {
            th = th6;
            c23514g = this;
        }
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l
    /* renamed from: K */
    public void mo94771K() {
        float f11;
        float fWidth;
        RectF rectF = this.f87517G;
        float f12 = rectF.left;
        float f13 = this.f87494u;
        float f14 = f12 - (f13 / 2.0f);
        int i11 = this.f87477d;
        float f15 = 0.0f;
        if (f14 <= i11 / 2) {
            float f16 = rectF.right;
            if (f16 < (i11 / 2) - (f13 / 2.0f)) {
                if (this.f87491r) {
                    f11 = i11;
                    fWidth = rectF.width();
                    f15 = f11 - fWidth;
                } else {
                    this.f87486m = 1;
                    f15 = (-rectF.width()) - this.f87494u;
                }
            } else if (f12 <= 0.0f) {
                if (f16 < i11) {
                    f11 = i11;
                    fWidth = rectF.width();
                    f15 = f11 - fWidth;
                } else {
                    f15 = Float.MAX_VALUE;
                }
            }
        } else if (!this.f87490q) {
            this.f87486m = -1;
            f15 = i11 + f13;
        }
        m94774P(f15);
    }

    /* renamed from: O */
    public void m94773O() {
        RectF rectF = this.f87517G;
        float f11 = rectF.left;
        float f12 = this.f87494u;
        float f13 = f11 - (f12 / 2.0f);
        int i11 = this.f87477d;
        if (f13 > i11 / 2) {
            if (this.f87490q || this.f87486m != 0) {
                return;
            }
            this.f87486m = -1;
            return;
        }
        if (rectF.right >= (i11 / 2) - (f12 / 2.0f) || this.f87491r || this.f87486m != 0) {
            return;
        }
        this.f87486m = 1;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        RectF rectF = this.f87517G;
        float fWidth = 0.0f;
        if (rectF.left <= 0.0f) {
            float f11 = rectF.right;
            int i11 = this.f87477d;
            fWidth = f11 < ((float) i11) ? (velocityX >= 0.0f || this.f87491r) ? i11 - rectF.width() : (-rectF.width()) - this.f87494u : Float.MAX_VALUE;
        } else if (velocityX > 0.0f && !this.f87490q) {
            fWidth = this.f87477d + this.f87494u;
        }
        if (m94774P(fWidth)) {
            return true;
        }
        return super.onFling(e12, e22, velocityX, velocityY);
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
            RectF rectF2 = this.f87517G;
            if (rectF2.top > 0.0f) {
                rectF2.offsetTo(rectF2.left, 0.0f);
            } else if (rectF2.bottom < this.f87477d) {
                rectF2.offsetTo(this.f87478e - rectF2.height(), 0.0f);
            }
            this.f87526P = false;
        }
    }

    /* renamed from: N */
    public int m94772N(MotionEvent e11) {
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
    public boolean m94774P(float targetX) {
        float f11 = Float.MAX_VALUE;
        if (targetX != Float.MAX_VALUE) {
            if (this.f87486m == 1) {
                f11 = 0.0f;
            } else {
                f11 = this.f87517G.top;
            }
        }
        return m94775Q(targetX, f11);
    }

    /* renamed from: Q */
    public boolean m94775Q(float targetX, float targetY) {
        if (targetX != Float.MAX_VALUE && targetY != Float.MAX_VALUE) {
            Scroller scroller = this.f87483j;
            RectF rectF = this.f87517G;
            float f11 = rectF.left;
            float f12 = rectF.top;
            scroller.startScroll((int) f11, (int) f12, (int) (targetX - f11), (int) (targetY - f12), 600);
            this.f87475b.postInvalidate();
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: d */
    public void mo94763d() {
        m94773O();
        int i11 = this.f87486m;
        if (i11 != 0) {
            super.mo94763d();
            m94792p();
            if (i11 == 1) {
                RectF rectF = this.f87517G;
                rectF.offset(rectF.width() + this.f87494u, 0.0f);
                if (this.f87487n) {
                    this.f87516F.set(this.f87517G.width() + this.f87494u, 0.0f);
                }
            } else {
                RectF rectF2 = this.f87517G;
                rectF2.offset((-rectF2.width()) - this.f87494u, 0.0f);
                if (this.f87487n) {
                    this.f87516F.set((-this.f87517G.width()) - this.f87494u, 0.0f);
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
            mo94771K();
        }
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractScaleGestureDetectorOnScaleGestureListenerC23519l, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        super.onScroll(e12, e22, distanceX, distanceY);
        m94773O();
        mo94763d();
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e11) {
        return super.onSingleTapConfirmed(e11);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        float fMin;
        if (super.onSingleTapUp(e11)) {
            return true;
        }
        int iM94772N = m94772N(e11);
        int iM23592a = (int) C6514d.m23592a(this.f87476c, 10.0f);
        float fMax = 0.0f;
        if (iM94772N == 1) {
            RectF rectF = this.f87517G;
            float f11 = rectF.right;
            int i11 = this.f87477d;
            if (f11 < iM23592a + i11) {
                if (!this.f87491r) {
                    fMin = (-rectF.width()) - this.f87494u;
                } else {
                    m94780E();
                    return true;
                }
            } else {
                fMin = Math.max(i11 - rectF.width(), this.f87517G.left - this.f87477d);
                fMax = Float.MAX_VALUE;
            }
        } else {
            if (iM94772N == -1) {
                float f12 = this.f87517G.left;
                if (f12 > (-iM23592a)) {
                    if (!this.f87490q) {
                        fMin = this.f87477d + this.f87494u;
                    } else {
                        m94779D();
                        return true;
                    }
                } else {
                    fMin = Math.min(0.0f, f12 + this.f87477d);
                }
            } else {
                if (iM94772N == -2) {
                    fMax = Math.min(0.0f, this.f87517G.top + this.f87478e);
                } else if (iM94772N == 2) {
                    fMax = Math.max(this.f87478e - this.f87517G.height(), this.f87517G.top - this.f87478e);
                } else {
                    fMin = Float.MAX_VALUE;
                }
                fMin = Float.MAX_VALUE;
            }
            fMax = Float.MAX_VALUE;
        }
        if (fMin == Float.MAX_VALUE) {
            fMin = this.f87517G.left;
        }
        if (fMax == Float.MAX_VALUE) {
            fMax = this.f87517G.top;
        }
        m94775Q(fMin, fMax);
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
}
