package com.chaoxing.mobile.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.util.C22768g;
import com.chaoxing.mobile.widget.C23411l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23410k {

    /* renamed from: a */
    public static C23410k f86585a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.k$a */
    public class a implements C23411l.b {

        /* renamed from: j */
        public static final String f86586j = "CupcakeGestureDetector";

        /* renamed from: a */
        public C23411l.c f86587a;

        /* renamed from: b */
        public float f86588b;

        /* renamed from: c */
        public float f86589c;

        /* renamed from: d */
        public final float f86590d;

        /* renamed from: e */
        public final float f86591e;

        /* renamed from: f */
        public boolean f86592f = false;

        /* renamed from: g */
        public VelocityTracker f86593g;

        /* renamed from: h */
        public boolean f86594h;

        @Override // com.chaoxing.mobile.widget.C23411l.b
        /* renamed from: a */
        public boolean mo93943a() {
            return false;
        }

        public a(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f86591e = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f86590d = viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.chaoxing.mobile.widget.C23411l.b
        /* renamed from: b */
        public void mo93944b(C23411l.c listener) {
            this.f86587a = listener;
        }

        /* renamed from: c */
        public float mo93945c(MotionEvent ev2) {
            return ev2.getX();
        }

        /* renamed from: d */
        public float mo93946d(MotionEvent ev2) {
            return ev2.getY();
        }

        @Override // com.chaoxing.mobile.widget.C23411l.b
        public boolean onTouchEvent(MotionEvent ev2) {
            int action = ev2.getAction() & 255;
            boolean z11 = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            if (action == 6) {
                                this.f86592f = true;
                            }
                        } else {
                            VelocityTracker velocityTracker = this.f86593g;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.f86593g = null;
                            }
                        }
                    } else {
                        float fMo93945c = mo93945c(ev2);
                        float fMo93946d = mo93946d(ev2);
                        float f11 = fMo93945c - this.f86588b;
                        float f12 = fMo93946d - this.f86589c;
                        if (!this.f86594h) {
                            if (((float) Math.sqrt((f11 * f11) + (f12 * f12))) >= this.f86590d) {
                                z11 = true;
                            }
                            this.f86594h = z11;
                        }
                        if (this.f86594h) {
                            this.f86587a.mo93897a(f11, f12);
                            this.f86588b = fMo93945c;
                            this.f86589c = fMo93946d;
                            VelocityTracker velocityTracker2 = this.f86593g;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(ev2);
                            }
                        }
                    }
                } else {
                    if ((this.f86594h & (!this.f86592f)) && this.f86593g != null) {
                        this.f86588b = mo93945c(ev2);
                        this.f86589c = mo93946d(ev2);
                        this.f86593g.addMovement(ev2);
                        this.f86593g.computeCurrentVelocity(1000);
                        float xVelocity = this.f86593g.getXVelocity();
                        float yVelocity = this.f86593g.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f86591e) {
                            this.f86587a.mo93898b(this.f86588b, this.f86589c, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.f86593g;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.f86593g = null;
                    }
                    this.f86592f = false;
                }
            } else {
                this.f86592f = false;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f86593g = velocityTrackerObtain;
                if (velocityTrackerObtain != null) {
                    velocityTrackerObtain.addMovement(ev2);
                } else {
                    C6335d.m22919d().mo22909i("CupcakeGestureDetector", "Velocity tracker is null");
                }
                this.f86588b = mo93945c(ev2);
                this.f86589c = mo93946d(ev2);
                this.f86594h = false;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(5)
    /* renamed from: com.chaoxing.mobile.widget.k$b */
    public class b extends a {

        /* renamed from: n */
        public static final int f86596n = -1;

        /* renamed from: k */
        public int f86597k;

        /* renamed from: l */
        public int f86598l;

        public b(Context context) {
            super(context);
            this.f86597k = -1;
            this.f86598l = 0;
        }

        @Override // com.chaoxing.mobile.widget.C23410k.a
        /* renamed from: c */
        public float mo93945c(MotionEvent ev2) {
            try {
                return ev2.getX(this.f86598l);
            } catch (Exception unused) {
                return ev2.getX();
            }
        }

        @Override // com.chaoxing.mobile.widget.C23410k.a
        /* renamed from: d */
        public float mo93946d(MotionEvent ev2) {
            try {
                return ev2.getY(this.f86598l);
            } catch (Exception unused) {
                return ev2.getY();
            }
        }

        @Override // com.chaoxing.mobile.widget.C23410k.a, com.chaoxing.mobile.widget.C23411l.b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo93943a() {
            return super.mo93943a();
        }

        @Override // com.chaoxing.mobile.widget.C23410k.a, com.chaoxing.mobile.widget.C23411l.b
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo93944b(C23411l.c listener) {
            super.mo93944b(listener);
        }

        @Override // com.chaoxing.mobile.widget.C23410k.a, com.chaoxing.mobile.widget.C23411l.b
        public boolean onTouchEvent(MotionEvent ev2) {
            int action = ev2.getAction() & 255;
            int i11 = 0;
            try {
                if (action != 0) {
                    int i12 = 1;
                    if (action != 1 && action != 3) {
                        if (action == 6) {
                            int iM91340a = C22768g.m91340a(ev2.getAction());
                            if (ev2.getPointerId(iM91340a) == this.f86597k) {
                                if (iM91340a != 0) {
                                    i12 = 0;
                                }
                                this.f86597k = ev2.getPointerId(i12);
                                this.f86588b = ev2.getX(i12);
                                this.f86589c = ev2.getY(i12);
                            }
                        }
                    } else {
                        this.f86597k = -1;
                    }
                } else {
                    this.f86597k = ev2.getPointerId(0);
                }
                int i13 = this.f86597k;
                if (i13 != -1) {
                    i11 = i13;
                }
                this.f86598l = ev2.findPointerIndex(i11);
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
            return super.onTouchEvent(ev2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(8)
    /* renamed from: com.chaoxing.mobile.widget.k$c */
    public class c extends b {

        /* renamed from: o */
        public final ScaleGestureDetector f86600o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.widget.k$c$a */
        public class a implements ScaleGestureDetector.OnScaleGestureListener {

            /* renamed from: a */
            public final /* synthetic */ C23410k f86602a;

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector detector) {
                return true;
            }

            public a(final C23410k val$this$0) {
                this.f86602a = val$this$0;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                float scaleFactor = detector.getScaleFactor();
                if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
                    c.this.f86587a.mo93899c(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY());
                    return true;
                }
                return false;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector detector) {
            }
        }

        public c(Context context) {
            super(context);
            this.f86600o = new ScaleGestureDetector(context, new a(C23410k.this));
        }

        @Override // com.chaoxing.mobile.widget.C23410k.b, com.chaoxing.mobile.widget.C23410k.a, com.chaoxing.mobile.widget.C23411l.b
        /* renamed from: a */
        public boolean mo93943a() {
            return this.f86600o.isInProgress();
        }

        @Override // com.chaoxing.mobile.widget.C23410k.b, com.chaoxing.mobile.widget.C23410k.a, com.chaoxing.mobile.widget.C23411l.b
        public boolean onTouchEvent(MotionEvent ev2) {
            this.f86600o.onTouchEvent(ev2);
            return super.onTouchEvent(ev2);
        }
    }

    /* renamed from: b */
    public static C23410k m93941b() {
        C23410k c23410k;
        synchronized (C23410k.class) {
            try {
                if (f86585a == null) {
                    f86585a = new C23410k();
                }
                c23410k = f86585a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c23410k;
    }

    /* renamed from: a */
    public C23411l.b m93942a(Context context, C23411l.c listener) {
        c cVar = new c(context);
        cVar.mo93944b(listener);
        return cVar;
    }
}
