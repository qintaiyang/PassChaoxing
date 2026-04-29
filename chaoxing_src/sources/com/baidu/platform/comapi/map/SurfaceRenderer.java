package com.baidu.platform.comapi.map;

import android.view.SurfaceHolder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface SurfaceRenderer {
    void onDrawFrame(Object obj);

    void onSurfaceChanged(int i11, int i12);

    void onSurfaceCreated(SurfaceHolder surfaceHolder, int i11, int i12, int i13);

    void onSurfaceDestroyed(SurfaceHolder surfaceHolder);
}
