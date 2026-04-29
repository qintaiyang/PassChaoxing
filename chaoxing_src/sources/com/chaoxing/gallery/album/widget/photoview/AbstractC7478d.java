package com.chaoxing.gallery.album.widget.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.gallery.album.widget.photoview.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC7478d {

    /* renamed from: b */
    public static final String f23771b = "VersionedGestureDetector";

    /* renamed from: a */
    public d f23772a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(5)
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.d$b */
    public static class b extends a {

        /* renamed from: k */
        public static final int f23779k = -1;

        /* renamed from: i */
        public int f23780i;

        /* renamed from: j */
        public int f23781j;

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.a
        /* renamed from: d */
        public float mo27829d(MotionEvent motionEvent) {
            try {
                return motionEvent.getX(this.f23781j);
            } catch (Exception unused) {
                return motionEvent.getX();
            }
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.a
        /* renamed from: e */
        public float mo27830e(MotionEvent motionEvent) {
            try {
                return motionEvent.getY(this.f23781j);
            } catch (Exception unused) {
                return motionEvent.getY();
            }
        }

        public b(Context context) {
            super(context);
            this.f23780i = -1;
            this.f23781j = 0;
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.a, com.chaoxing.gallery.album.widget.photoview.AbstractC7478d
        /* renamed from: c */
        public boolean mo27828c(MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            int i11 = 0;
            if (action != 0) {
                int i12 = 1;
                if (action != 1 && action != 3) {
                    if (action == 6) {
                        int action2 = (motionEvent.getAction() & 65280) >> 8;
                        if (motionEvent.getPointerId(action2) == this.f23780i) {
                            if (action2 != 0) {
                                i12 = 0;
                            }
                            this.f23780i = motionEvent.getPointerId(i12);
                            this.f23773c = motionEvent.getX(i12);
                            this.f23774d = motionEvent.getY(i12);
                        }
                    }
                } else {
                    this.f23780i = -1;
                }
            } else {
                this.f23780i = motionEvent.getPointerId(0);
            }
            int i13 = this.f23780i;
            if (i13 != -1) {
                i11 = i13;
            }
            this.f23781j = motionEvent.findPointerIndex(i11);
            return super.mo27828c(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(8)
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.d$c */
    public static class c extends b {

        /* renamed from: l */
        public final ScaleGestureDetector f23782l;

        /* renamed from: m */
        public final ScaleGestureDetector.OnScaleGestureListener f23783m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.gallery.album.widget.photoview.d$c$a */
        public class a implements ScaleGestureDetector.OnScaleGestureListener {
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            public a() {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                c.this.f23772a.mo27806c(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.a, com.chaoxing.gallery.album.widget.photoview.AbstractC7478d
        /* renamed from: a */
        public boolean mo27827a() {
            return this.f23782l.isInProgress();
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.b, com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.a, com.chaoxing.gallery.album.widget.photoview.AbstractC7478d
        /* renamed from: c */
        public boolean mo27828c(MotionEvent motionEvent) {
            this.f23782l.onTouchEvent(motionEvent);
            return super.mo27828c(motionEvent);
        }

        public c(Context context) {
            super(context);
            a aVar = new a();
            this.f23783m = aVar;
            this.f23782l = new ScaleGestureDetector(context, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.d$d */
    public interface d {
        /* renamed from: a */
        void mo27804a(float f11, float f12);

        /* renamed from: b */
        void mo27805b(float f11, float f12, float f13, float f14);

        /* renamed from: c */
        void mo27806c(float f11, float f12, float f13);
    }

    /* renamed from: a */
    public abstract boolean mo27827a();

    /* renamed from: c */
    public abstract boolean mo27828c(MotionEvent motionEvent);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.d$a */
    public static class a extends AbstractC7478d {

        /* renamed from: c */
        public float f23773c;

        /* renamed from: d */
        public float f23774d;

        /* renamed from: e */
        public final float f23775e;

        /* renamed from: f */
        public final float f23776f;

        /* renamed from: g */
        public VelocityTracker f23777g;

        /* renamed from: h */
        public boolean f23778h;

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d
        /* renamed from: a */
        public boolean mo27827a() {
            return false;
        }

        public a(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f23776f = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f23775e = viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d
        /* renamed from: c */
        public boolean mo27828c(MotionEvent motionEvent) {
            VelocityTracker velocityTracker;
            int action = motionEvent.getAction();
            boolean z11 = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (velocityTracker = this.f23777g) != null) {
                            velocityTracker.recycle();
                            this.f23777g = null;
                        }
                    } else {
                        float fMo27829d = mo27829d(motionEvent);
                        float fMo27830e = mo27830e(motionEvent);
                        float f11 = fMo27829d - this.f23773c;
                        float f12 = fMo27830e - this.f23774d;
                        if (!this.f23778h) {
                            if (((float) Math.sqrt((f11 * f11) + (f12 * f12))) >= this.f23775e) {
                                z11 = true;
                            }
                            this.f23778h = z11;
                        }
                        if (this.f23778h) {
                            this.f23772a.mo27804a(f11, f12);
                            this.f23773c = fMo27829d;
                            this.f23774d = fMo27830e;
                            VelocityTracker velocityTracker2 = this.f23777g;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                        }
                    }
                } else {
                    if (this.f23778h && this.f23777g != null) {
                        this.f23773c = mo27829d(motionEvent);
                        this.f23774d = mo27830e(motionEvent);
                        this.f23777g.addMovement(motionEvent);
                        this.f23777g.computeCurrentVelocity(1000);
                        float xVelocity = this.f23777g.getXVelocity();
                        float yVelocity = this.f23777g.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f23776f) {
                            this.f23772a.mo27805b(this.f23773c, this.f23774d, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.f23777g;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.f23777g = null;
                    }
                }
            } else {
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f23777g = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(motionEvent);
                this.f23773c = mo27829d(motionEvent);
                this.f23774d = mo27830e(motionEvent);
                this.f23778h = false;
            }
            return true;
        }

        /* renamed from: d */
        public float mo27829d(MotionEvent motionEvent) {
            return motionEvent.getX();
        }

        /* renamed from: e */
        public float mo27830e(MotionEvent motionEvent) {
            return motionEvent.getY();
        }
    }

    /* renamed from: b */
    public static AbstractC7478d m27826b(Context context, d dVar) {
        c cVar = new c(context);
        cVar.f23772a = dVar;
        return cVar;
    }
}
