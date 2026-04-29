package com.chaoxing.camera.state;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.chaoxing.camera.CameraInterface;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.camera.view.CameraView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraMachine implements State {
    private Context context;
    private CameraView view;
    private State previewState = new PreviewState(this);
    private State borrowPictureState = new BorrowPictureState(this);
    private State borrowVideoState = new BorrowVideoState(this);
    private State state = this.previewState;

    @Override // com.chaoxing.camera.state.State
    public void cancle(SurfaceHolder surfaceHolder) {
        this.state.cancle(surfaceHolder);
    }

    @Override // com.chaoxing.camera.state.State
    public void capture() {
        this.state.capture();
    }

    @Override // com.chaoxing.camera.state.State
    public void confirm() {
        this.state.confirm();
    }

    @Override // com.chaoxing.camera.state.State
    public void foucs(float f11, float f12, CameraInterface.FocusCallback focusCallback) {
        this.state.foucs(f11, f12, focusCallback);
    }

    public State getBorrowPictureState() {
        return this.borrowPictureState;
    }

    public State getBorrowVideoState() {
        return this.borrowVideoState;
    }

    public Context getContext() {
        return this.context;
    }

    public State getPreviewState() {
        return this.previewState;
    }

    public State getState() {
        return this.state;
    }

    public CameraView getView() {
        return this.view;
    }

    @Override // com.chaoxing.camera.state.State
    public void record(Surface surface, float f11) {
        this.state.record(surface, f11);
    }

    @Override // com.chaoxing.camera.state.State
    public void restart() {
        this.state.restart();
    }

    public void setState(State state) {
        this.state = state;
    }

    @Override // com.chaoxing.camera.state.State
    public void start(SurfaceHolder surfaceHolder) {
        this.state.start(surfaceHolder);
        CameraView cameraView = this.view;
        if (cameraView instanceof JCameraView) {
            ((JCameraView) cameraView).setSuitableParams();
        }
    }

    @Override // com.chaoxing.camera.state.State
    public void stop() {
        this.state.stop();
    }

    @Override // com.chaoxing.camera.state.State
    public void stopRecord(boolean z11, long j11) {
        this.state.stopRecord(z11, j11);
    }

    @Override // com.chaoxing.camera.state.State
    public void swtich(SurfaceHolder surfaceHolder) {
        this.state.swtich(surfaceHolder);
    }

    @Override // com.chaoxing.camera.state.State
    public void zoom(float f11, int i11) {
        this.state.zoom(f11, i11);
    }

    public CameraMachine(Context context, CameraView cameraView, CameraInterface.CameraOpenOverCallback cameraOpenOverCallback) {
        this.context = context;
        this.view = cameraView;
    }

    @Override // com.chaoxing.camera.state.State
    public void onResume() {
    }
}
