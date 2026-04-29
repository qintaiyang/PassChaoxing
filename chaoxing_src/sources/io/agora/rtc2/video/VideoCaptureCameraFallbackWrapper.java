package io.agora.rtc2.video;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.agora.base.internal.Logging;
import io.agora.rtc2.video.IVideoCapture;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoCaptureCameraFallbackWrapper implements IVideoCaptureCamera {
    private static final String TAG = "VideoCaptureCameraFallbackWrapper";

    @NonNull
    private IVideoCaptureCamera captuer;

    @VisibleForTesting
    private IVideoCapture.Events events;

    @NonNull
    private OnCameraFallbackListener fallbackListener;
    private VideoCaptureFormat format;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnCameraFallbackListener {
        IVideoCaptureCamera createFallbackCamera();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean needFallback() {
        return false;
    }

    private boolean createFallbackCamera() {
        if (!this.captuer.needFallback()) {
            return false;
        }
        Logging.m137320w(TAG, "capture fallback to low level camera. ");
        IVideoCaptureCamera iVideoCaptureCameraCreateFallbackCamera = this.fallbackListener.createFallbackCamera();
        this.captuer = iVideoCaptureCameraCreateFallbackCamera;
        iVideoCaptureCameraCreateFallbackCamera.setEventsCallback(this.events);
        return true;
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean allocate(@NonNull VideoCaptureFormat videoCaptureFormat) {
        this.format = videoCaptureFormat;
        if (this.captuer.allocate(videoCaptureFormat)) {
            return true;
        }
        this.captuer.dispose();
        if (createFallbackCamera()) {
            return this.captuer.allocate(videoCaptureFormat);
        }
        return true;
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void deallocate() {
        this.captuer.deallocate();
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void dispose() {
        this.captuer.dispose();
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public VideoCaptureFormat getCaptureFormat() {
        return this.captuer.getCaptureFormat();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public float getMaxZoom() {
        return this.captuer.getMaxZoom();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isAutoFaceFocusSupported() {
        return this.captuer.isAutoFaceFocusSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isCameraExposureSupported() {
        return this.captuer.isExposureSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isExposureSupported() {
        return this.captuer.isExposureSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isFaceDetectSupported() {
        return this.captuer.isFaceDetectSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isFocusSupported() {
        return this.captuer.isFocusSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isTorchSupported() {
        return this.captuer.isTorchSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isZoomSupported() {
        return this.captuer.isZoomSupported();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setAutoFaceFocus(boolean z11) {
        return this.captuer.setAutoFaceFocus(z11);
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    @VisibleForTesting
    public void setEventsCallback(IVideoCapture.Events events) {
        this.events = events;
        this.captuer.setEventsCallback(events);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setExposure(float f11, float f12) {
        return this.captuer.setExposure(f11, f12);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setExposureCompensation(int i11) {
        return this.captuer.setExposureCompensation(i11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setFaceDetection(boolean z11) {
        return this.captuer.setFaceDetection(z11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setFocus(float f11, float f12) {
        return this.captuer.setFocus(f11, f12);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setMirror(boolean z11) {
        return this.captuer.setMirror(z11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public void setPreviewInfo(View view, boolean z11, int i11) {
        this.captuer.setPreviewInfo(view, z11, i11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setTorchMode(boolean z11) {
        return this.captuer.setTorchMode(z11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setVideoEdgeMode(int i11) {
        return this.captuer.setVideoEdgeMode(i11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setVideoStabilityMode(int i11) {
        return this.captuer.setVideoStabilityMode(i11);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setZoom(float f11) {
        return this.captuer.setZoom(f11);
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean startCaptureMaybeAsync() {
        if (!this.captuer.startCaptureMaybeAsync()) {
            this.captuer.deallocate();
            this.captuer.dispose();
            if (createFallbackCamera()) {
                return this.captuer.allocate(this.format) && this.captuer.startCaptureMaybeAsync();
            }
        }
        return true;
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void stopCaptureAndBlockUntilStopped() {
        this.captuer.stopCaptureAndBlockUntilStopped();
    }

    public VideoCaptureCameraFallbackWrapper(@NonNull IVideoCaptureCamera iVideoCaptureCamera, @NonNull OnCameraFallbackListener onCameraFallbackListener) {
        this.captuer = iVideoCaptureCamera;
        this.fallbackListener = onCameraFallbackListener;
    }
}
