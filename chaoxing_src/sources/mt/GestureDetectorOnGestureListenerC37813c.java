package mt;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GestureDetectorOnGestureListenerC37813c implements GestureDetector.OnGestureListener {

    /* renamed from: b */
    public static final int f139598b = -70;

    /* renamed from: c */
    public static final int f139599c = 50;

    /* renamed from: d */
    public static final int f139600d = 50;

    /* renamed from: a */
    public Context f139601a;

    /* renamed from: b */
    public boolean m155555b() {
        return false;
    }

    /* renamed from: d */
    public boolean m155557d() {
        return false;
    }

    /* renamed from: f */
    public boolean m155559f() {
        return false;
    }

    /* renamed from: h */
    public boolean m155561h() {
        return false;
    }

    /* renamed from: i */
    public boolean m155562i() {
        return false;
    }

    /* renamed from: j */
    public boolean m155563j() {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        if (e12 != null && e22 != null) {
            boolean z11 = e22.getX() - e12.getX() > Math.abs(e22.getY() - e12.getY());
            boolean z12 = e12.getX() - e22.getX() > Math.abs(e22.getY() - e12.getY());
            boolean z13 = e22.getY() - e12.getY() > Math.abs(e22.getX() - e12.getX());
            boolean z14 = e22.getY() - e12.getY() > 0.0f;
            if (e22.getX() - e12.getX() > 50.0f && Math.abs(velocityX) > 50.0f && z11) {
                m155560g();
                return m155559f();
            }
            if (e12.getX() - e22.getX() > 50.0f && Math.abs(velocityX) > 50.0f && z12) {
                m155558e();
                return m155557d();
            }
            if (e22.getY() - e12.getY() > 100.0f && Math.abs(velocityX) > 50.0f && z13) {
                m155556c();
                return m155555b();
            }
            if (z14) {
                mo101877a();
                return m155563j();
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        return false;
    }

    public GestureDetectorOnGestureListenerC37813c(Context context) {
        this.f139601a = context;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return m155561h();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }

    @Deprecated
    /* renamed from: a */
    public void mo101877a() {
    }

    @Deprecated
    /* renamed from: c */
    public void m155556c() {
    }

    @Deprecated
    /* renamed from: e */
    public void m155558e() {
    }

    @Deprecated
    /* renamed from: g */
    public void m155560g() {
    }
}
