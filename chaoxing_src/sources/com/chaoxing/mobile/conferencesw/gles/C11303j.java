package com.chaoxing.mobile.conferencesw.gles;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* renamed from: com.chaoxing.mobile.conferencesw.gles.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11303j extends C11296c {

    /* renamed from: f */
    public Surface f38266f;

    public C11303j(C11295b eglCore, int width, int height) {
        super(eglCore);
        m43234a(width, height);
    }

    /* renamed from: k */
    public void m43295k(C11295b newEglCore) {
        Surface surface = this.f38266f;
        if (surface == null) {
            throw new RuntimeException("not yet implemented for SurfaceTexture");
        }
        this.f38216a = newEglCore;
        m43235b(surface);
    }

    public C11303j(C11295b eglCore, Surface surface) {
        super(eglCore);
        m43235b(surface);
        this.f38266f = surface;
    }

    /* renamed from: l */
    public void m43296l() {
        m43240g();
        Surface surface = this.f38266f;
        if (surface != null) {
            surface.release();
            this.f38266f = null;
        }
    }

    public C11303j(C11295b eglCore, SurfaceTexture texture) {
        super(eglCore);
        m43235b(texture);
    }
}
