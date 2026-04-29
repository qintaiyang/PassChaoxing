package com.huawei.hms.scankit.p319p;

import android.hardware.Camera;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27644h0 {

    /* renamed from: a */
    private Camera f104224a;

    /* renamed from: a */
    public synchronized void m111380a(Camera camera) {
        this.f104224a = camera;
    }

    /* renamed from: a */
    public synchronized C27634g0 m111378a() {
        return new C27634g0(this.f104224a.getParameters().getMaxExposureCompensation(), this.f104224a.getParameters().getMinExposureCompensation(), this.f104224a.getParameters().getExposureCompensation(), this.f104224a.getParameters().getExposureCompensationStep());
    }

    /* renamed from: a */
    public synchronized void m111379a(int i11) {
        Camera camera = this.f104224a;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setExposureCompensation(i11);
            Log.i("WWYYEHG", "setExpuseModeA: " + parameters.getAutoExposureLock());
            this.f104224a.setParameters(parameters);
            Log.i("WWYYEHG", "setExpuseModeB: " + parameters.getAutoExposureLock());
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "CameraExposureManager::setCompensation failed");
        }
    }
}
