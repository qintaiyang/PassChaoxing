package com.github.chrisbanes.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.github.chrisbanes.photoview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26173c {

    /* renamed from: k */
    public static final int f100762k = -1;

    /* renamed from: a */
    public int f100763a = -1;

    /* renamed from: b */
    public int f100764b = 0;

    /* renamed from: c */
    public final ScaleGestureDetector f100765c;

    /* renamed from: d */
    public VelocityTracker f100766d;

    /* renamed from: e */
    public boolean f100767e;

    /* renamed from: f */
    public float f100768f;

    /* renamed from: g */
    public float f100769g;

    /* renamed from: h */
    public final float f100770h;

    /* renamed from: i */
    public final float f100771i;

    /* renamed from: j */
    public InterfaceC26174d f100772j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.github.chrisbanes.photoview.c$a */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
                if (scaleFactor >= 0.0f) {
                    C26173c.this.f100772j.mo107311c(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    return true;
                }
                return true;
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    /* renamed from: b */
    public final float m107303b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f100764b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    public final float m107304c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f100764b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: d */
    public boolean m107305d() {
        return this.f100767e;
    }

    /* renamed from: e */
    public boolean m107306e() {
        return this.f100765c.isInProgress();
    }

    /* renamed from: f */
    public boolean m107307f(MotionEvent motionEvent) {
        try {
            this.f100765c.onTouchEvent(motionEvent);
            return m107308g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public C26173c(Context context, InterfaceC26174d interfaceC26174d) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f100771i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f100770h = viewConfiguration.getScaledTouchSlop();
        this.f100772j = interfaceC26174d;
        this.f100765c = new ScaleGestureDetector(context, new a());
    }

    /* renamed from: g */
    public final boolean m107308g(MotionEvent motionEvent) {
        boolean z11;
        int i11;
        int action = motionEvent.getAction() & 255;
        int i12 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 6) {
                            int iM107394b = C26183m.m107394b(motionEvent.getAction());
                            if (motionEvent.getPointerId(iM107394b) == this.f100763a) {
                                if (iM107394b == 0) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                this.f100763a = motionEvent.getPointerId(i11);
                                this.f100768f = motionEvent.getX(i11);
                                this.f100769g = motionEvent.getY(i11);
                            }
                        }
                    } else {
                        this.f100763a = -1;
                        VelocityTracker velocityTracker = this.f100766d;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f100766d = null;
                        }
                    }
                } else {
                    float fM107303b = m107303b(motionEvent);
                    float fM107304c = m107304c(motionEvent);
                    float f11 = fM107303b - this.f100768f;
                    float f12 = fM107304c - this.f100769g;
                    if (!this.f100767e) {
                        if (Math.sqrt((f11 * f11) + (f12 * f12)) >= this.f100770h) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.f100767e = z11;
                    }
                    if (this.f100767e) {
                        this.f100772j.mo107309a(f11, f12);
                        this.f100768f = fM107303b;
                        this.f100769g = fM107304c;
                        VelocityTracker velocityTracker2 = this.f100766d;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                this.f100763a = -1;
                if (this.f100767e && this.f100766d != null) {
                    this.f100768f = m107303b(motionEvent);
                    this.f100769g = m107304c(motionEvent);
                    this.f100766d.addMovement(motionEvent);
                    this.f100766d.computeCurrentVelocity(1000);
                    float xVelocity = this.f100766d.getXVelocity();
                    float yVelocity = this.f100766d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f100771i) {
                        this.f100772j.mo107310b(this.f100768f, this.f100769g, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = this.f100766d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f100766d = null;
                }
            }
        } else {
            this.f100763a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f100766d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f100768f = m107303b(motionEvent);
            this.f100769g = m107304c(motionEvent);
            this.f100767e = false;
        }
        int i13 = this.f100763a;
        if (i13 != -1) {
            i12 = i13;
        }
        this.f100764b = motionEvent.findPointerIndex(i12);
        return true;
    }
}
