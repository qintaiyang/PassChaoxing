package com.ksyun.media.streamer.util.gles;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.gles.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28445c extends C28444b {

    /* renamed from: c */
    private Surface f108207c;

    public C28445c(C28443a c28443a, int i11, int i12) {
        super(c28443a);
        m114614a(i11, i12);
    }

    /* renamed from: a */
    public void m114621a(C28443a c28443a) {
        Surface surface = this.f108207c;
        if (surface == null) {
            throw new RuntimeException("not yet implemented for SurfaceTexture");
        }
        this.f108203b = c28443a;
        m114616a(surface);
    }

    public C28445c(C28443a c28443a, Surface surface) {
        super(c28443a);
        m114616a(surface);
        this.f108207c = surface;
    }

    /* renamed from: f */
    public void m114622f() {
        m114618c();
        Surface surface = this.f108207c;
        if (surface != null) {
            surface.release();
            this.f108207c = null;
        }
    }

    public C28445c(C28443a c28443a, SurfaceTexture surfaceTexture) {
        super(c28443a);
        m114616a(surfaceTexture);
    }
}
