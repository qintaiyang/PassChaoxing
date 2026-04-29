package com.chaoxing.camera.state;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.chaoxing.camera.CameraInterface;
import com.chaoxing.camera.util.LogUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BorrowPictureState implements State {
    private final String TAG = "BorrowPictureState";
    private CameraMachine machine;

    @Override // com.chaoxing.camera.state.State
    public void confirm() {
        this.machine.getView().confirmState(1);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.chaoxing.camera.state.State
    public void onResume() {
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.chaoxing.camera.state.State
    public void zoom(float f11, int i11) {
        LogUtil.m24518i("BorrowPictureState", "zoom");
    }

    public BorrowPictureState(CameraMachine cameraMachine) {
        this.machine = cameraMachine;
    }

    @Override // com.chaoxing.camera.state.State
    public void cancle(SurfaceHolder surfaceHolder) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder);
        this.machine.getView().resetState(1);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.chaoxing.camera.state.State
    public void start(SurfaceHolder surfaceHolder) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.chaoxing.camera.state.State
    public void swtich(SurfaceHolder surfaceHolder) {
    }

    @Override // com.chaoxing.camera.state.State
    public void capture() {
    }

    @Override // com.chaoxing.camera.state.State
    public void restart() {
    }

    @Override // com.chaoxing.camera.state.State
    public void stop() {
    }

    @Override // com.chaoxing.camera.state.State
    public void record(Surface surface, float f11) {
    }

    @Override // com.chaoxing.camera.state.State
    public void stopRecord(boolean z11, long j11) {
    }

    @Override // com.chaoxing.camera.state.State
    public void foucs(float f11, float f12, CameraInterface.FocusCallback focusCallback) {
    }
}
