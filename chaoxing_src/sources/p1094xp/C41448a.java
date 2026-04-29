package p1094xp;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41448a implements InterfaceC41451d {

    /* renamed from: h */
    public static final String f150733h = "CupcakeGestureDetector";

    /* renamed from: a */
    public InterfaceC41452e f150734a;

    /* renamed from: b */
    public float f150735b;

    /* renamed from: c */
    public float f150736c;

    /* renamed from: d */
    public final float f150737d;

    /* renamed from: e */
    public final float f150738e;

    /* renamed from: f */
    public VelocityTracker f150739f;

    /* renamed from: g */
    public boolean f150740g;

    @Override // p1094xp.InterfaceC41451d
    /* renamed from: a */
    public boolean mo167788a() {
        return false;
    }

    @Override // p1094xp.InterfaceC41451d
    /* renamed from: b */
    public void mo167789b(InterfaceC41452e listener) {
        this.f150734a = listener;
    }

    public C41448a(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f150738e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f150737d = viewConfiguration.getScaledTouchSlop();
    }

    /* renamed from: c */
    public float mo167790c(MotionEvent ev2) {
        return ev2.getX();
    }

    /* renamed from: d */
    public float mo167791d(MotionEvent ev2) {
        return ev2.getY();
    }

    @Override // p1094xp.InterfaceC41451d
    public boolean onTouchEvent(MotionEvent ev2) {
        VelocityTracker velocityTracker;
        int action = ev2.getAction();
        boolean z11 = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (velocityTracker = this.f150739f) != null) {
                        velocityTracker.recycle();
                        this.f150739f = null;
                    }
                } else {
                    float fMo167790c = mo167790c(ev2);
                    float fMo167791d = mo167791d(ev2);
                    float f11 = fMo167790c - this.f150735b;
                    float f12 = fMo167791d - this.f150736c;
                    if (!this.f150740g) {
                        if (((float) Math.sqrt((f11 * f11) + (f12 * f12))) >= this.f150737d) {
                            z11 = true;
                        }
                        this.f150740g = z11;
                    }
                    if (this.f150740g) {
                        this.f150734a.mo93985a(f11, f12);
                        this.f150735b = fMo167790c;
                        this.f150736c = fMo167791d;
                        VelocityTracker velocityTracker2 = this.f150739f;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(ev2);
                        }
                    }
                }
            } else {
                if (this.f150740g && this.f150739f != null) {
                    this.f150735b = mo167790c(ev2);
                    this.f150736c = mo167791d(ev2);
                    this.f150739f.addMovement(ev2);
                    this.f150739f.computeCurrentVelocity(1000);
                    float xVelocity = this.f150739f.getXVelocity();
                    float yVelocity = this.f150739f.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f150738e) {
                        this.f150734a.mo93986b(this.f150735b, this.f150736c, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = this.f150739f;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f150739f = null;
                }
            }
        } else {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f150739f = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(ev2);
            } else {
                C6335d.m22919d().mo22909i("CupcakeGestureDetector", "Velocity tracker is null");
            }
            this.f150735b = mo167790c(ev2);
            this.f150736c = mo167791d(ev2);
            this.f150740g = false;
        }
        return true;
    }
}
