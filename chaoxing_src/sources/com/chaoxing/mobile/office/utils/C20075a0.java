package com.chaoxing.mobile.office.utils;

import android.content.Context;
import com.chaoxing.mobile.office.InterfaceC20015h0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20075a0 {

    /* renamed from: b */
    public static volatile C20075a0 f73706b;

    /* renamed from: a */
    public final FaceMatchClientRWChecker f73707a = new FaceMatchClientRWChecker();

    /* renamed from: a */
    public static C20075a0 m79201a() {
        if (C20086d1.m79258a(f73706b)) {
            synchronized (C20075a0.class) {
                try {
                    if (C20086d1.m79258a(f73706b)) {
                        f73706b = new C20075a0();
                    }
                } finally {
                }
            }
        }
        return f73706b;
    }

    /* renamed from: b */
    public void m79202b(InterfaceC20015h0 faceRecognitionCallBack) {
        this.f73707a.m79169p(faceRecognitionCallBack);
    }

    /* renamed from: c */
    public void m79203c(C20090f faceCameraTools, InterfaceC20015h0 faceRecognitionCallBack) {
        this.f73707a.m79170q(faceCameraTools).m79169p(faceRecognitionCallBack);
    }

    /* renamed from: d */
    public void m79204d() {
        this.f73707a.m79163h();
    }

    /* renamed from: e */
    public void m79205e(Context context, boolean isUpdatePunch, int faceMatchActionNum) {
        this.f73707a.m79171r(isUpdatePunch).m79168o(faceMatchActionNum).m79162f(context);
    }

    /* renamed from: f */
    public final void m79206f() {
        this.f73707a.m79169p(null);
        f73706b = null;
    }
}
