package com.chaoxing.mobile.group.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC16016n {

    /* renamed from: b */
    public static final String f57210b = "VersionedGestureDetector";

    /* renamed from: a */
    public d f57211a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(5)
    /* renamed from: com.chaoxing.mobile.group.widget.n$b */
    public static class b extends a {

        /* renamed from: k */
        public static final int f57218k = -1;

        /* renamed from: i */
        public int f57219i;

        /* renamed from: j */
        public int f57220j;

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.a
        /* renamed from: d */
        public float mo62014d(MotionEvent ev2) {
            try {
                return ev2.getX(this.f57220j);
            } catch (Exception unused) {
                return ev2.getX();
            }
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.a
        /* renamed from: e */
        public float mo62015e(MotionEvent ev2) {
            try {
                return ev2.getY(this.f57220j);
            } catch (Exception unused) {
                return ev2.getY();
            }
        }

        public b(Context context) {
            super(context);
            this.f57219i = -1;
            this.f57220j = 0;
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.a, com.chaoxing.mobile.group.widget.AbstractC16016n
        /* renamed from: c */
        public boolean mo62013c(MotionEvent ev2) {
            int action = ev2.getAction() & 255;
            int i11 = 0;
            if (action != 0) {
                int i12 = 1;
                if (action != 1 && action != 3) {
                    if (action == 6) {
                        int action2 = (ev2.getAction() & 65280) >> 8;
                        if (ev2.getPointerId(action2) == this.f57219i) {
                            if (action2 != 0) {
                                i12 = 0;
                            }
                            this.f57219i = ev2.getPointerId(i12);
                            this.f57212c = ev2.getX(i12);
                            this.f57213d = ev2.getY(i12);
                        }
                    }
                } else {
                    this.f57219i = -1;
                }
            } else {
                this.f57219i = ev2.getPointerId(0);
            }
            int i13 = this.f57219i;
            if (i13 != -1) {
                i11 = i13;
            }
            this.f57220j = ev2.findPointerIndex(i11);
            return super.mo62013c(ev2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(8)
    /* renamed from: com.chaoxing.mobile.group.widget.n$c */
    public static class c extends b {

        /* renamed from: l */
        public final ScaleGestureDetector f57221l;

        /* renamed from: m */
        public final ScaleGestureDetector.OnScaleGestureListener f57222m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.widget.n$c$a */
        public class a implements ScaleGestureDetector.OnScaleGestureListener {
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector detector) {
                return true;
            }

            public a() {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                c.this.f57211a.mo61955c(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY());
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector detector) {
            }
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.a, com.chaoxing.mobile.group.widget.AbstractC16016n
        /* renamed from: a */
        public boolean mo62012a() {
            return this.f57221l.isInProgress();
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.b, com.chaoxing.mobile.group.widget.AbstractC16016n.a, com.chaoxing.mobile.group.widget.AbstractC16016n
        /* renamed from: c */
        public boolean mo62013c(MotionEvent ev2) {
            this.f57221l.onTouchEvent(ev2);
            return super.mo62013c(ev2);
        }

        public c(Context context) {
            super(context);
            a aVar = new a();
            this.f57222m = aVar;
            this.f57221l = new ScaleGestureDetector(context, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.n$d */
    public interface d {
        /* renamed from: a */
        void mo61953a(float dx2, float dy2);

        /* renamed from: b */
        void mo61954b(float startX, float startY, float velocityX, float velocityY);

        /* renamed from: c */
        void mo61955c(float scaleFactor, float focusX, float focusY);
    }

    /* renamed from: a */
    public abstract boolean mo62012a();

    /* renamed from: c */
    public abstract boolean mo62013c(MotionEvent ev2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.n$a */
    public static class a extends AbstractC16016n {

        /* renamed from: c */
        public float f57212c;

        /* renamed from: d */
        public float f57213d;

        /* renamed from: e */
        public final float f57214e;

        /* renamed from: f */
        public final float f57215f;

        /* renamed from: g */
        public VelocityTracker f57216g;

        /* renamed from: h */
        public boolean f57217h;

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n
        /* renamed from: a */
        public boolean mo62012a() {
            return false;
        }

        public a(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f57215f = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f57214e = viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16016n
        /* renamed from: c */
        public boolean mo62013c(MotionEvent ev2) {
            VelocityTracker velocityTracker;
            int action = ev2.getAction();
            boolean z11 = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (velocityTracker = this.f57216g) != null) {
                            velocityTracker.recycle();
                            this.f57216g = null;
                        }
                    } else {
                        float fMo62014d = mo62014d(ev2);
                        float fMo62015e = mo62015e(ev2);
                        float f11 = fMo62014d - this.f57212c;
                        float f12 = fMo62015e - this.f57213d;
                        if (!this.f57217h) {
                            if (((float) Math.sqrt((f11 * f11) + (f12 * f12))) >= this.f57214e) {
                                z11 = true;
                            }
                            this.f57217h = z11;
                        }
                        if (this.f57217h) {
                            this.f57211a.mo61953a(f11, f12);
                            this.f57212c = fMo62014d;
                            this.f57213d = fMo62015e;
                            VelocityTracker velocityTracker2 = this.f57216g;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(ev2);
                            }
                        }
                    }
                } else {
                    if (this.f57217h && this.f57216g != null) {
                        this.f57212c = mo62014d(ev2);
                        this.f57213d = mo62015e(ev2);
                        this.f57216g.addMovement(ev2);
                        this.f57216g.computeCurrentVelocity(1000);
                        float xVelocity = this.f57216g.getXVelocity();
                        float yVelocity = this.f57216g.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f57215f) {
                            this.f57211a.mo61954b(this.f57212c, this.f57213d, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.f57216g;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.f57216g = null;
                    }
                }
            } else {
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f57216g = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(ev2);
                this.f57212c = mo62014d(ev2);
                this.f57213d = mo62015e(ev2);
                this.f57217h = false;
            }
            return true;
        }

        /* renamed from: d */
        public float mo62014d(MotionEvent ev2) {
            return ev2.getX();
        }

        /* renamed from: e */
        public float mo62015e(MotionEvent ev2) {
            return ev2.getY();
        }
    }

    /* renamed from: b */
    public static AbstractC16016n m62011b(Context context, d listener) {
        c cVar = new c(context);
        cVar.f57211a = listener;
        return cVar;
    }
}
