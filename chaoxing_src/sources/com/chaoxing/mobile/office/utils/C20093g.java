package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.office.InterfaceC20019i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20093g {

    /* renamed from: b */
    public static volatile C20093g f73771b;

    /* renamed from: a */
    public final FaceCaptureRecognitionLifeOwnerForWebPunch f73772a = new FaceCaptureRecognitionLifeOwnerForWebPunch();

    /* renamed from: a */
    public static C20093g m79319a() {
        if (C20086d1.m79258a(f73771b)) {
            synchronized (C20093g.class) {
                try {
                    if (C20086d1.m79258a(f73771b)) {
                        f73771b = new C20093g();
                    }
                } finally {
                }
            }
        }
        return f73771b;
    }

    /* renamed from: b */
    public void m79320b(Intent data, Context context) throws IllegalArgumentException {
        this.f73772a.m79146q(data, context);
    }

    /* renamed from: c */
    public void m79321c(C20090f faceCameraTools, InterfaceC20019i0 faceRecognitionProtocalCallBack) {
        this.f73772a.m79151v(faceCameraTools).m79152w(faceRecognitionProtocalCallBack);
    }

    /* renamed from: d */
    public void m79322d() {
        this.f73772a.m79145o();
    }

    /* renamed from: e */
    public void m79323e(Context context) {
        this.f73772a.m79142j(context);
    }
}
