package com.chaoxing.camera.state;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.chaoxing.camera.CameraInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface State {
    void cancle(SurfaceHolder surfaceHolder);

    void capture();

    void confirm();

    void foucs(float f11, float f12, CameraInterface.FocusCallback focusCallback);

    void onResume();

    void record(Surface surface, float f11);

    void restart();

    void start(SurfaceHolder surfaceHolder);

    void stop();

    void stopRecord(boolean z11, long j11);

    void swtich(SurfaceHolder surfaceHolder);

    void zoom(float f11, int i11);
}
