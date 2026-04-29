package com.chaoxing.camera.state;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.chaoxing.android.cxcamera.CameraViewActivity;
import com.chaoxing.camera.CameraInterface;
import com.chaoxing.camera.util.LogUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class PreviewState implements State {
    public static final String TAG = "PreviewState";
    private CameraMachine machine;

    @Override // com.chaoxing.camera.state.State
    public void cancle(SurfaceHolder surfaceHolder) {
        LogUtil.m24517i("浏览状态下,没有 cancle 事件");
    }

    @Override // com.chaoxing.camera.state.State
    public void confirm() {
        LogUtil.m24517i("浏览状态下,没有 confirm 事件");
    }

    @Override // com.chaoxing.camera.state.State
    public void foucs(float f11, float f12, CameraInterface.FocusCallback focusCallback) {
        LogUtil.m24517i("preview state foucs");
        if (this.machine.getView().handlerFoucs(f11, f12)) {
            CameraInterface.getInstance().handleFocus(this.machine.getContext(), f11, f12, focusCallback);
        }
    }

    @Override // com.chaoxing.camera.state.State
    public void zoom(float f11, int i11) {
        LogUtil.m24518i(TAG, "zoom");
        CameraInterface.getInstance().setZoom(f11, i11);
    }

    public PreviewState(CameraMachine cameraMachine) {
        this.machine = cameraMachine;
    }

    @Override // com.chaoxing.camera.state.State
    public void capture() {
        CameraInterface.getInstance().takePicture(new CameraInterface.TakePictureCallback() { // from class: com.chaoxing.camera.state.PreviewState.1
            @Override // com.chaoxing.camera.CameraInterface.TakePictureCallback
            public void captureError() {
                PreviewState.this.machine.getView().takePictureError();
                PreviewState.this.machine.getView().resetState(4);
                PreviewState.this.machine.setState(PreviewState.this.machine.getPreviewState());
            }

            @Override // com.chaoxing.camera.CameraInterface.TakePictureCallback
            public void captureResult(Bitmap bitmap, boolean z11, int i11) {
                PreviewState.this.machine.setState(PreviewState.this.machine.getBorrowPictureState());
                PreviewState.this.machine.getView().showPicture(bitmap, z11, i11);
                LogUtil.m24517i(CameraViewActivity.f18956J);
            }
        });
    }

    @Override // com.chaoxing.camera.state.State
    public void record(Surface surface, float f11) {
        CameraInterface.getInstance().startRecord(surface, f11, null);
    }

    @Override // com.chaoxing.camera.state.State
    public void start(SurfaceHolder surfaceHolder) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder);
    }

    @Override // com.chaoxing.camera.state.State
    public void stop() {
        CameraInterface.getInstance().doStopPreview();
    }

    @Override // com.chaoxing.camera.state.State
    public void stopRecord(final boolean z11, long j11) {
        CameraInterface.getInstance().stopRecord(z11, new CameraInterface.StopRecordCallback() { // from class: com.chaoxing.camera.state.PreviewState.2
            @Override // com.chaoxing.camera.CameraInterface.StopRecordCallback
            public void recordResult(String str, Bitmap bitmap) {
                if (z11) {
                    PreviewState.this.machine.getView().resetState(3);
                } else {
                    PreviewState.this.machine.getView().playVideo(bitmap, str);
                    PreviewState.this.machine.setState(PreviewState.this.machine.getBorrowVideoState());
                }
            }
        });
    }

    @Override // com.chaoxing.camera.state.State
    public void swtich(SurfaceHolder surfaceHolder) {
        CameraInterface.getInstance().switchCamera(surfaceHolder);
    }

    @Override // com.chaoxing.camera.state.State
    public void onResume() {
    }

    @Override // com.chaoxing.camera.state.State
    public void restart() {
    }
}
