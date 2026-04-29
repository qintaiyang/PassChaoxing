package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.office.InterfaceC20015h0;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20150z {

    /* renamed from: b */
    public static volatile C20150z f73976b;

    /* renamed from: a */
    public final FaceCaptureRecognitionLifeOwner f73977a = new FaceCaptureRecognitionLifeOwner();

    /* renamed from: a */
    public static C20150z m79524a() {
        if (C20086d1.m79258a(f73976b)) {
            synchronized (C20150z.class) {
                try {
                    if (C20086d1.m79258a(f73976b)) {
                        f73976b = new C20150z();
                    }
                } finally {
                }
            }
        }
        return f73976b;
    }

    /* renamed from: b */
    public void m79525b(Intent data, Context context, PunchViewModel model) throws IllegalArgumentException {
        this.f73977a.m79117p(data, context, model);
    }

    /* renamed from: c */
    public void m79526c(C20090f faceCameraTools, InterfaceC20015h0 faceRecognitionCallBack) {
        this.f73977a.m79121t(faceCameraTools).m79122u(faceRecognitionCallBack);
    }

    /* renamed from: d */
    public void m79527d() {
        this.f73977a.m79116n();
    }

    /* renamed from: e */
    public void m79528e(Context context) {
        this.f73977a.m79123v(false).m79111i(context);
    }

    /* renamed from: f */
    public void m79529f(Context context, boolean isUpdatePunch) {
        this.f73977a.m79123v(isUpdatePunch).m79111i(context);
    }
}
