package com.chaoxing.mobile.office.utils;

import android.content.Context;
import com.chaoxing.mobile.office.InterfaceC20019i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20094g0 {

    /* renamed from: b */
    public static volatile C20094g0 f73773b;

    /* renamed from: a */
    public final FaceMatchClientRWWebPunchChecker f73774a = new FaceMatchClientRWWebPunchChecker();

    /* renamed from: a */
    public static C20094g0 m79324a() {
        if (C20086d1.m79258a(f73773b)) {
            synchronized (C20094g0.class) {
                try {
                    if (C20086d1.m79258a(f73773b)) {
                        f73773b = new C20094g0();
                    }
                } finally {
                }
            }
        }
        return f73773b;
    }

    /* renamed from: b */
    public void m79325b(InterfaceC20019i0 faceRecognitionCallBack) {
        this.f73774a.m79192t(faceRecognitionCallBack);
    }

    /* renamed from: c */
    public void m79326c(C20090f faceCameraTools, InterfaceC20019i0 faceRecognitionCallBack) {
        this.f73774a.m79193u(faceCameraTools).m79192t(faceRecognitionCallBack);
    }

    /* renamed from: d */
    public void m79327d() {
        this.f73774a.m79186k();
    }

    /* renamed from: e */
    public void m79328e(Context context, int faceMatchActionNum) {
        this.f73774a.m79191s(faceMatchActionNum).m79184h(context);
    }

    /* renamed from: f */
    public final void m79329f() {
        this.f73774a.m79192t(null);
        f73773b = null;
    }
}
