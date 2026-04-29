package com.chaoxing.aivoiceui.image.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5450d {

    /* renamed from: a */
    public d f15950a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(5)
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$b */
    public static class b extends a {

        /* renamed from: j */
        public static final int f15957j = -1;

        /* renamed from: h */
        public int f15958h;

        /* renamed from: i */
        public int f15959i;

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.a
        /* renamed from: d */
        public float mo17237d(MotionEvent motionEvent) {
            try {
                return motionEvent.getX(this.f15959i);
            } catch (Exception unused) {
                return motionEvent.getX();
            }
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.a
        /* renamed from: e */
        public float mo17238e(MotionEvent motionEvent) {
            try {
                return motionEvent.getY(this.f15959i);
            } catch (Exception unused) {
                return motionEvent.getY();
            }
        }

        public b(Context context) {
            super(context);
            this.f15958h = -1;
            this.f15959i = 0;
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.a, com.chaoxing.aivoiceui.image.photoview.AbstractC5450d
        /* renamed from: c */
        public boolean mo17236c(MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            int i9 = 0;
            if (action != 0) {
                int i10 = 1;
                if (action != 1 && action != 3) {
                    if (action == 6) {
                        int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                        if (motionEvent.getPointerId(action2) == this.f15958h) {
                            if (action2 != 0) {
                                i10 = 0;
                            }
                            this.f15958h = motionEvent.getPointerId(i10);
                            this.f15951b = motionEvent.getX(i10);
                            this.f15952c = motionEvent.getY(i10);
                        }
                    }
                } else {
                    this.f15958h = -1;
                }
            } else {
                this.f15958h = motionEvent.getPointerId(0);
            }
            int i11 = this.f15958h;
            if (i11 != -1) {
                i9 = i11;
            }
            this.f15959i = motionEvent.findPointerIndex(i9);
            return super.mo17236c(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(8)
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$c */
    public static class c extends b {

        /* renamed from: k */
        public final ScaleGestureDetector f15960k;

        /* renamed from: l */
        public final ScaleGestureDetector.OnScaleGestureListener f15961l;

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
                c.this.f15950a.mo17220c(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.a, com.chaoxing.aivoiceui.image.photoview.AbstractC5450d
        /* renamed from: a */
        public boolean mo17235a() {
            return this.f15960k.isInProgress();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.b, com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.a, com.chaoxing.aivoiceui.image.photoview.AbstractC5450d
        /* renamed from: c */
        public boolean mo17236c(MotionEvent motionEvent) {
            this.f15960k.onTouchEvent(motionEvent);
            return super.mo17236c(motionEvent);
        }

        public c(Context context) {
            super(context);
            a aVar = new a();
            this.f15961l = aVar;
            this.f15960k = new ScaleGestureDetector(context, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$d */
    public interface d {
        /* renamed from: a */
        void mo17218a(float f10, float f11);

        /* renamed from: b */
        void mo17219b(float f10, float f11, float f12, float f13);

        /* renamed from: c */
        void mo17220c(float f10, float f11, float f12);
    }

    /* renamed from: a */
    public abstract boolean mo17235a();

    /* renamed from: c */
    public abstract boolean mo17236c(MotionEvent motionEvent);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.d$a */
    public static class a extends AbstractC5450d {

        /* renamed from: b */
        public float f15951b;

        /* renamed from: c */
        public float f15952c;

        /* renamed from: d */
        public final float f15953d;

        /* renamed from: e */
        public final float f15954e;

        /* renamed from: f */
        public VelocityTracker f15955f;

        /* renamed from: g */
        public boolean f15956g;

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d
        /* renamed from: a */
        public boolean mo17235a() {
            return false;
        }

        public a(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f15954e = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f15953d = viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d
        /* renamed from: c */
        public boolean mo17236c(MotionEvent motionEvent) {
            VelocityTracker velocityTracker;
            int action = motionEvent.getAction();
            boolean z9 = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (velocityTracker = this.f15955f) != null) {
                            velocityTracker.recycle();
                            this.f15955f = null;
                        }
                    } else {
                        float fMo17237d = mo17237d(motionEvent);
                        float fMo17238e = mo17238e(motionEvent);
                        float f10 = fMo17237d - this.f15951b;
                        float f11 = fMo17238e - this.f15952c;
                        if (!this.f15956g) {
                            if (((float) Math.sqrt((f10 * f10) + (f11 * f11))) >= this.f15953d) {
                                z9 = true;
                            }
                            this.f15956g = z9;
                        }
                        if (this.f15956g) {
                            this.f15950a.mo17218a(f10, f11);
                            this.f15951b = fMo17237d;
                            this.f15952c = fMo17238e;
                            VelocityTracker velocityTracker2 = this.f15955f;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                        }
                    }
                } else {
                    if (this.f15956g && this.f15955f != null) {
                        this.f15951b = mo17237d(motionEvent);
                        this.f15952c = mo17238e(motionEvent);
                        this.f15955f.addMovement(motionEvent);
                        this.f15955f.computeCurrentVelocity(1000);
                        float xVelocity = this.f15955f.getXVelocity();
                        float yVelocity = this.f15955f.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f15954e) {
                            this.f15950a.mo17219b(this.f15951b, this.f15952c, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.f15955f;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.f15955f = null;
                    }
                }
            } else {
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f15955f = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(motionEvent);
                this.f15951b = mo17237d(motionEvent);
                this.f15952c = mo17238e(motionEvent);
                this.f15956g = false;
            }
            return true;
        }

        /* renamed from: d */
        public float mo17237d(MotionEvent motionEvent) {
            return motionEvent.getX();
        }

        /* renamed from: e */
        public float mo17238e(MotionEvent motionEvent) {
            return motionEvent.getY();
        }
    }

    /* renamed from: b */
    public static AbstractC5450d m17234b(Context context, d dVar) {
        c cVar = new c(context);
        cVar.f15950a = dVar;
        return cVar;
    }
}
