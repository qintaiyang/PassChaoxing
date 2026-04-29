package com.fanzhou.util;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class GestureDetectorOnGestureListenerC26105k implements GestureDetector.OnGestureListener {

    /* renamed from: b */
    public static final int f100218b = -70;

    /* renamed from: c */
    public static final int f100219c = 50;

    /* renamed from: d */
    public static final int f100220d = 50;

    /* renamed from: a */
    public Context f100221a;

    /* renamed from: b */
    public boolean mo65944b() {
        return false;
    }

    /* renamed from: d */
    public boolean mo106128d() {
        return false;
    }

    /* renamed from: f */
    public boolean mo44041f() {
        return false;
    }

    /* renamed from: h */
    public boolean m106663h() {
        return false;
    }

    /* renamed from: i */
    public boolean mo106664i() {
        return false;
    }

    /* renamed from: j */
    public boolean m106665j() {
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
                mo43977g();
                return mo44041f();
            }
            if (e12.getX() - e22.getX() > 50.0f && Math.abs(velocityX) > 50.0f && z12) {
                m106662e();
                return mo106128d();
            }
            if (e22.getY() - e12.getY() > 100.0f && Math.abs(velocityX) > 50.0f && z13) {
                m106661c();
                return mo65944b();
            }
            if (z14) {
                m106660a();
                return m106665j();
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        return false;
    }

    public GestureDetectorOnGestureListenerC26105k(Context context) {
        this.f100221a = context;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return m106663h();
    }

    @Deprecated
    /* renamed from: a */
    public void m106660a() {
    }

    @Deprecated
    /* renamed from: c */
    public void m106661c() {
    }

    @Deprecated
    /* renamed from: e */
    public void m106662e() {
    }

    @Deprecated
    /* renamed from: g */
    public void mo43977g() {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }
}
