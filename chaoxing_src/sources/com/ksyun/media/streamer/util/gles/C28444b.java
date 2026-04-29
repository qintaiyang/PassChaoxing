package com.ksyun.media.streamer.util.gles;

import android.util.Log;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.gles.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28444b {

    /* renamed from: a */
    protected static final String f108202a = "Egl10SurfaceBase";

    /* renamed from: b */
    protected C28443a f108203b;

    /* renamed from: c */
    private EGLSurface f108204c = EGL10.EGL_NO_SURFACE;

    /* renamed from: d */
    private int f108205d = -1;

    /* renamed from: e */
    private int f108206e = -1;

    /* renamed from: a */
    public void m114616a(Object obj) {
        if (this.f108204c != EGL10.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        EGLSurface eGLSurfaceM114604a = this.f108203b.m114604a(obj);
        this.f108204c = eGLSurfaceM114604a;
        this.f108205d = this.f108203b.m114602a(eGLSurfaceM114604a, 12375);
        this.f108206e = this.f108203b.m114602a(this.f108204c, 12374);
    }

    /* renamed from: b */
    public int m114617b() {
        return this.f108206e;
    }

    /* renamed from: c */
    public void m114618c() {
        this.f108203b.m114606a(this.f108204c);
        this.f108204c = EGL10.EGL_NO_SURFACE;
        this.f108206e = -1;
        this.f108205d = -1;
    }

    /* renamed from: d */
    public void m114619d() {
        this.f108203b.m114609b(this.f108204c);
    }

    /* renamed from: e */
    public boolean m114620e() {
        boolean zM114611c = this.f108203b.m114611c(this.f108204c);
        if (!zM114611c) {
            Log.d(f108202a, "WARNING: swapBuffers() failed");
        }
        return zM114611c;
    }

    public C28444b(C28443a c28443a) {
        this.f108203b = c28443a;
    }

    /* renamed from: a */
    public void m114614a(int i11, int i12) {
        if (this.f108204c == EGL10.EGL_NO_SURFACE) {
            this.f108204c = this.f108203b.m114603a(i11, i12);
            this.f108205d = i11;
            this.f108206e = i12;
            return;
        }
        throw new IllegalStateException("surface already created");
    }

    /* renamed from: a */
    public int m114613a() {
        return this.f108205d;
    }

    /* renamed from: a */
    public void m114615a(C28444b c28444b) {
        this.f108203b.m114607a(this.f108204c, c28444b.f108204c);
    }
}
