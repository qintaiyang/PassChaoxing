package com.chaoxing.mobile.conferencesw.gles;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.chaoxing.android.log.C6335d;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* renamed from: com.chaoxing.mobile.conferencesw.gles.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11296c {

    /* renamed from: e */
    public static final String f38215e = "EglSurfaceBase";

    /* renamed from: a */
    public C11295b f38216a;

    /* renamed from: b */
    public EGLSurface f38217b = EGL14.EGL_NO_SURFACE;

    /* renamed from: c */
    public int f38218c = -1;

    /* renamed from: d */
    public int f38219d = -1;

    /* renamed from: a */
    public void m43234a(int width, int height) {
        if (this.f38217b != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        this.f38217b = this.f38216a.m43221b(width, height);
        this.f38218c = width;
        this.f38219d = height;
    }

    /* renamed from: b */
    public void m43235b(Object surface) {
        if (this.f38217b != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        this.f38217b = this.f38216a.m43222c(surface);
    }

    /* renamed from: c */
    public int m43236c() {
        int i11 = this.f38219d;
        return i11 < 0 ? this.f38216a.m43229k(this.f38217b, 12374) : i11;
    }

    /* renamed from: d */
    public int m43237d() {
        int i11 = this.f38218c;
        return i11 < 0 ? this.f38216a.m43229k(this.f38217b, 12375) : i11;
    }

    /* renamed from: e */
    public void m43238e() {
        this.f38216a.m43226h(this.f38217b);
    }

    /* renamed from: f */
    public void m43239f(C11296c readSurface) {
        this.f38216a.m43227i(this.f38217b, readSurface.f38217b);
    }

    /* renamed from: g */
    public void m43240g() {
        this.f38216a.m43231m(this.f38217b);
        this.f38217b = EGL14.EGL_NO_SURFACE;
        this.f38219d = -1;
        this.f38218c = -1;
    }

    /* renamed from: h */
    public void m43241h(File file) throws Throwable {
        Throwable th2;
        if (!this.f38216a.m43225f(this.f38217b)) {
            throw new RuntimeException("Expected EGL context/surface is not current");
        }
        String string = file.toString();
        int iM43237d = m43237d();
        int iM43236c = m43236c();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iM43237d * iM43236c * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, iM43237d, iM43236c, 6408, 5121, byteBufferAllocateDirect);
        C11298e.m43281a("glReadPixels");
        byteBufferAllocateDirect.rewind();
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(string));
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM43237d, iM43236c, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 90, bufferedOutputStream2);
                bitmapCreateBitmap.recycle();
                bufferedOutputStream2.close();
                C6335d.m22919d().mo22905d(f38215e, "Saved " + iM43237d + "x" + iM43236c + " frame as '" + string + "'");
            } catch (Throwable th3) {
                th2 = th3;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream == null) {
                    throw th2;
                }
                bufferedOutputStream.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: i */
    public void m43242i(long nsecs) {
        this.f38216a.m43232n(this.f38217b, nsecs);
    }

    /* renamed from: j */
    public boolean m43243j() {
        boolean zM43233o = this.f38216a.m43233o(this.f38217b);
        if (!zM43233o) {
            C6335d.m22919d().mo22905d(f38215e, "WARNING: swapBuffers() failed");
        }
        return zM43233o;
    }

    public C11296c(C11295b eglCore) {
        this.f38216a = eglCore;
    }
}
