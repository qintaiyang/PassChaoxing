package com.ksyun.media.streamer.capture.camera;

import android.hardware.Camera;
import android.util.Log;
import com.ksyun.media.streamer.capture.camera.C28336b;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.capture.camera.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28335a {

    /* renamed from: a */
    private static final String f107054a = "CameraHolder";

    /* renamed from: i */
    private static C28335a f107055i;

    /* renamed from: b */
    private C28336b.b f107056b;

    /* renamed from: c */
    private final int f107057c;

    /* renamed from: d */
    private int f107058d = -1;

    /* renamed from: e */
    private int f107059e;

    /* renamed from: f */
    private int f107060f;

    /* renamed from: g */
    private final Camera.CameraInfo[] f107061g;

    /* renamed from: h */
    private Camera.Parameters f107062h;

    /* renamed from: a */
    public static synchronized C28335a m113914a() {
        try {
            if (f107055i == null) {
                f107055i = new C28335a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f107055i;
    }

    /* renamed from: b */
    public synchronized void m113916b() {
        C28336b.b bVar = this.f107056b;
        if (bVar == null) {
            return;
        }
        bVar.m113933a();
        this.f107056b = null;
        this.f107062h = null;
        this.f107058d = -1;
    }

    /* renamed from: c */
    public int m113917c() {
        return this.f107059e;
    }

    /* renamed from: d */
    public int m113918d() {
        return this.f107060f;
    }

    private C28335a() {
        this.f107059e = -1;
        this.f107060f = -1;
        if (Camera.getNumberOfCameras() < 0) {
            this.f107057c = 0;
        } else {
            this.f107057c = Camera.getNumberOfCameras();
        }
        this.f107061g = new Camera.CameraInfo[this.f107057c];
        for (int i11 = 0; i11 < this.f107057c; i11++) {
            this.f107061g[i11] = new Camera.CameraInfo();
            try {
                Camera.getCameraInfo(i11, this.f107061g[i11]);
            } catch (Exception unused) {
                Log.w(f107054a, "Failed to getCameraInfo");
            }
        }
        for (int i12 = 0; i12 < this.f107057c; i12++) {
            if (this.f107059e == -1 && this.f107061g[i12].facing == 0) {
                this.f107059e = i12;
            } else if (this.f107060f == -1 && this.f107061g[i12].facing == 1) {
                this.f107060f = i12;
            }
        }
    }

    /* renamed from: a */
    public synchronized C28336b.b m113915a(int i11) {
        try {
            C28336b.b bVar = this.f107056b;
            if (bVar != null && this.f107058d != i11) {
                bVar.m113933a();
                this.f107056b = null;
                this.f107058d = -1;
            }
            C28336b.b bVar2 = this.f107056b;
            if (bVar2 == null) {
                try {
                    Log.v(f107054a, "open camera " + i11);
                    C28336b.b bVarM113931a = C28336b.m113923a().m113931a(i11);
                    this.f107056b = bVarM113931a;
                    this.f107058d = i11;
                    if (bVarM113931a != null) {
                        this.f107062h = bVarM113931a.m113955i();
                    }
                    if (this.f107062h == null) {
                        throw new CameraDisabledException();
                    }
                } catch (RuntimeException e11) {
                    Log.e(f107054a, "fail to connect Camera", e11);
                    throw new CameraHardwareException(e11);
                }
            } else {
                try {
                    bVar2.m113944b();
                    this.f107056b.m113939a(this.f107062h);
                } catch (IOException e12) {
                    Log.e(f107054a, "reconnect failed.");
                    throw new CameraHardwareException(e12);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f107056b;
    }
}
