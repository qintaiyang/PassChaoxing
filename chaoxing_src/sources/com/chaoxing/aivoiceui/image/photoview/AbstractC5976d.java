package com.chaoxing.aivoiceui.image.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5976d {

    /* renamed from: a */
    public d f17677a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(5)
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$b */
    public static class b extends a {

        /* renamed from: j */
        public static final int f17684j = -1;

        /* renamed from: h */
        public int f17685h;

        /* renamed from: i */
        public int f17686i;

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.a
        /* renamed from: d */
        public float mo20496d(MotionEvent motionEvent) {
            try {
                return motionEvent.getX(this.f17686i);
            } catch (Exception unused) {
                return motionEvent.getX();
            }
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.a
        /* renamed from: e */
        public float mo20497e(MotionEvent motionEvent) {
            try {
                return motionEvent.getY(this.f17686i);
            } catch (Exception unused) {
                return motionEvent.getY();
            }
        }

        public b(Context context) {
            super(context);
            this.f17685h = -1;
            this.f17686i = 0;
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.a, com.chaoxing.aivoiceui.image.photoview.AbstractC5976d
        /* renamed from: c */
        public boolean mo20495c(MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            int i11 = 0;
            if (action != 0) {
                int i12 = 1;
                if (action != 1 && action != 3) {
                    if (action == 6) {
                        int action2 = (motionEvent.getAction() & 65280) >> 8;
                        if (motionEvent.getPointerId(action2) == this.f17685h) {
                            if (action2 != 0) {
                                i12 = 0;
                            }
                            this.f17685h = motionEvent.getPointerId(i12);
                            this.f17678b = motionEvent.getX(i12);
                            this.f17679c = motionEvent.getY(i12);
                        }
                    }
                } else {
                    this.f17685h = -1;
                }
            } else {
                this.f17685h = motionEvent.getPointerId(0);
            }
            int i13 = this.f17685h;
            if (i13 != -1) {
                i11 = i13;
            }
            this.f17686i = motionEvent.findPointerIndex(i11);
            return super.mo20495c(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(8)
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$c */
    public static class c extends b {

        /* renamed from: k */
        public final ScaleGestureDetector f17687k;

        /* renamed from: l */
        public final ScaleGestureDetector.OnScaleGestureListener f17688l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$c$a */
        public class a implements ScaleGestureDetector.OnScaleGestureListener {
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            public a() {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                c.this.f17677a.mo20479c(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.a, com.chaoxing.aivoiceui.image.photoview.AbstractC5976d
        /* renamed from: a */
        public boolean mo20494a() {
            return this.f17687k.isInProgress();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.b, com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.a, com.chaoxing.aivoiceui.image.photoview.AbstractC5976d
        /* renamed from: c */
        public boolean mo20495c(MotionEvent motionEvent) {
            this.f17687k.onTouchEvent(motionEvent);
            return super.mo20495c(motionEvent);
        }

        public c(Context context) {
            super(context);
            a aVar = new a();
            this.f17688l = aVar;
            this.f17687k = new ScaleGestureDetector(context, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$d */
    public interface d {
        /* renamed from: a */
        void mo20477a(float f11, float f12);

        /* renamed from: b */
        void mo20478b(float f11, float f12, float f13, float f14);

        /* renamed from: c */
        void mo20479c(float f11, float f12, float f13);
    }

    /* renamed from: a */
    public abstract boolean mo20494a();

    /* renamed from: c */
    public abstract boolean mo20495c(MotionEvent motionEvent);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$a */
    public static class a extends AbstractC5976d {

        /* renamed from: b */
        public float f17678b;

        /* renamed from: c */
        public float f17679c;

        /* renamed from: d */
        public final float f17680d;

        /* renamed from: e */
        public final float f17681e;

        /* renamed from: f */
        public VelocityTracker f17682f;

        /* renamed from: g */
        public boolean f17683g;

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d
        /* renamed from: a */
        public boolean mo20494a() {
            return false;
        }

        public a(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f17681e = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f17680d = viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d
        /* renamed from: c */
        public boolean mo20495c(MotionEvent motionEvent) {
            VelocityTracker velocityTracker;
            int action = motionEvent.getAction();
            boolean z11 = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (velocityTracker = this.f17682f) != null) {
                            velocityTracker.recycle();
                            this.f17682f = null;
                        }
                    } else {
                        float fMo20496d = mo20496d(motionEvent);
                        float fMo20497e = mo20497e(motionEvent);
                        float f11 = fMo20496d - this.f17678b;
                        float f12 = fMo20497e - this.f17679c;
                        if (!this.f17683g) {
                            if (((float) Math.sqrt((f11 * f11) + (f12 * f12))) >= this.f17680d) {
                                z11 = true;
                            }
                            this.f17683g = z11;
                        }
                        if (this.f17683g) {
                            this.f17677a.mo20477a(f11, f12);
                            this.f17678b = fMo20496d;
                            this.f17679c = fMo20497e;
                            VelocityTracker velocityTracker2 = this.f17682f;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                        }
                    }
                } else {
                    if (this.f17683g && this.f17682f != null) {
                        this.f17678b = mo20496d(motionEvent);
                        this.f17679c = mo20497e(motionEvent);
                        this.f17682f.addMovement(motionEvent);
                        this.f17682f.computeCurrentVelocity(1000);
                        float xVelocity = this.f17682f.getXVelocity();
                        float yVelocity = this.f17682f.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f17681e) {
                            this.f17677a.mo20478b(this.f17678b, this.f17679c, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.f17682f;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.f17682f = null;
                    }
                }
            } else {
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f17682f = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(motionEvent);
                this.f17678b = mo20496d(motionEvent);
                this.f17679c = mo20497e(motionEvent);
                this.f17683g = false;
            }
            return true;
        }

        /* renamed from: d */
        public float mo20496d(MotionEvent motionEvent) {
            return motionEvent.getX();
        }

        /* renamed from: e */
        public float mo20497e(MotionEvent motionEvent) {
            return motionEvent.getY();
        }
    }

    /* renamed from: b */
    public static AbstractC5976d m20493b(Context context, d dVar) {
        c cVar = new c(context);
        cVar.f17677a = dVar;
        return cVar;
    }
}
