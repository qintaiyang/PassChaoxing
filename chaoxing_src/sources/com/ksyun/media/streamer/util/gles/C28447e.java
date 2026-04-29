package com.ksyun.media.streamer.util.gles;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(17)
/* renamed from: com.ksyun.media.streamer.util.gles.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28447e {

    /* renamed from: a */
    protected static final String f108216a = "EglSurfaceBase";

    /* renamed from: b */
    protected C28446d f108217b;

    /* renamed from: c */
    private EGLSurface f108218c = EGL14.EGL_NO_SURFACE;

    /* renamed from: d */
    private int f108219d = -1;

    /* renamed from: e */
    private int f108220e = -1;

    /* renamed from: a */
    public void m114642a(Object obj) {
        if (this.f108218c != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        EGLSurface eGLSurfaceM114628a = this.f108217b.m114628a(obj);
        this.f108218c = eGLSurfaceM114628a;
        this.f108219d = this.f108217b.m114626a(eGLSurfaceM114628a, 12375);
        this.f108220e = this.f108217b.m114626a(this.f108218c, 12374);
    }

    /* renamed from: b */
    public int m114643b() {
        return this.f108220e;
    }

    /* renamed from: c */
    public void m114644c() {
        this.f108217b.m114630a(this.f108218c);
        this.f108218c = EGL14.EGL_NO_SURFACE;
        this.f108220e = -1;
        this.f108219d = -1;
    }

    /* renamed from: d */
    public void m114645d() {
        this.f108217b.m114634b(this.f108218c);
    }

    /* renamed from: e */
    public boolean m114646e() {
        boolean zM114636c = this.f108217b.m114636c(this.f108218c);
        if (!zM114636c) {
            Log.d("EglSurfaceBase", "WARNING: swapBuffers() failed");
        }
        return zM114636c;
    }

    public C28447e(C28446d c28446d) {
        this.f108217b = c28446d;
    }

    /* renamed from: a */
    public void m114639a(int i11, int i12) {
        if (this.f108218c == EGL14.EGL_NO_SURFACE) {
            this.f108218c = this.f108217b.m114627a(i11, i12);
            this.f108219d = i11;
            this.f108220e = i12;
            return;
        }
        throw new IllegalStateException("surface already created");
    }

    /* renamed from: a */
    public int m114638a() {
        return this.f108219d;
    }

    /* renamed from: a */
    public void m114641a(C28447e c28447e) {
        this.f108217b.m114632a(this.f108218c, c28447e.f108218c);
    }

    /* renamed from: a */
    public void m114640a(long j11) {
        this.f108217b.m114631a(this.f108218c, j11);
    }
}
