package com.ksyun.media.streamer.util.gles;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.gles.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28448f extends C28447e {

    /* renamed from: c */
    private Surface f108221c;

    public C28448f(C28446d c28446d, int i11, int i12) {
        super(c28446d);
        m114639a(i11, i12);
    }

    /* renamed from: a */
    public void m114647a(C28446d c28446d) {
        Surface surface = this.f108221c;
        if (surface == null) {
            throw new RuntimeException("not yet implemented for SurfaceTexture");
        }
        this.f108217b = c28446d;
        m114642a(surface);
    }

    public C28448f(C28446d c28446d, Surface surface) {
        super(c28446d);
        m114642a(surface);
        this.f108221c = surface;
    }

    /* renamed from: f */
    public void m114648f() {
        m114644c();
        Surface surface = this.f108221c;
        if (surface != null) {
            surface.release();
            this.f108221c = null;
        }
    }

    public C28448f(C28446d c28446d, SurfaceTexture surfaceTexture) {
        super(c28446d);
        m114642a(surfaceTexture);
    }
}
