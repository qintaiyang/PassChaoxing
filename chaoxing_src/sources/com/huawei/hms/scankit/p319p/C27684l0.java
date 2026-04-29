package com.huawei.hms.scankit.p319p;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import com.huawei.hms.scankit.p319p.C27674k0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27684l0 {

    /* renamed from: a */
    private Camera f104397a;

    /* renamed from: a */
    public synchronized void m111616a(Camera camera) {
        this.f104397a = camera;
    }

    /* renamed from: a */
    public synchronized C27674k0 m111615a() {
        RuntimeException e11;
        int maxNumMeteringAreas;
        Rect rect;
        try {
            maxNumMeteringAreas = this.f104397a.getParameters().getMaxNumMeteringAreas();
            try {
                rect = this.f104397a.getParameters().getMeteringAreas().get(0).rect;
            } catch (RuntimeException e12) {
                e11 = e12;
                Log.w("CameraManager", "CameraMeteringManager::getCameraMeteringData failed: " + e11.getMessage());
                rect = null;
                return new C27674k0(maxNumMeteringAreas, rect);
            }
        } catch (RuntimeException e13) {
            e11 = e13;
            maxNumMeteringAreas = 0;
        }
        return new C27674k0(maxNumMeteringAreas, rect);
    }

    /* renamed from: a */
    public synchronized void m111617a(List<C27674k0.a> list) {
        try {
            Camera camera = this.f104397a;
            if (camera == null) {
                return;
            }
            Camera.Parameters parameters = camera.getParameters();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                arrayList.add(new Camera.Area(list.get(i11).f104374a, list.get(i11).f104375b));
            }
            parameters.setMeteringAreas(arrayList);
            try {
                this.f104397a.setParameters(parameters);
            } catch (RuntimeException e11) {
                Log.w("CameraManager", "CameraMeteringManager::setCameraMeteringArea failed: " + e11.getMessage());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
