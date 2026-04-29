package com.huawei.hms.scankit.p319p;

import android.hardware.Camera;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27704n0 {

    /* renamed from: a */
    private Camera f104472a;

    /* renamed from: a */
    public synchronized void m111707a(Camera camera) {
        this.f104472a = camera;
    }

    /* renamed from: b */
    public synchronized boolean m111708b() {
        Camera camera = this.f104472a;
        if (camera == null) {
            return false;
        }
        return camera.getParameters().isZoomSupported();
    }

    /* renamed from: a */
    public synchronized C27694m0 m111705a() {
        return new C27694m0(this.f104472a.getParameters().getMaxZoom(), this.f104472a.getParameters().getZoom(), this.f104472a.getParameters().getZoomRatios());
    }

    /* renamed from: a */
    public synchronized void m111706a(int i11) {
        Camera camera = this.f104472a;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        parameters.setZoom(i11);
        try {
            this.f104472a.setParameters(parameters);
        } catch (RuntimeException e11) {
            Log.e("CameraManager", "CameraZoomManager::setCameraZoomIndex failed: " + e11.getMessage());
        }
    }
}
