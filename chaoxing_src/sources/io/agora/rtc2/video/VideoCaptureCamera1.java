package io.agora.rtc2.video;

import android.annotation.TargetApi;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.widget.C4504d;
import com.baidu.platform.comapi.map.NodeType;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.NV21Buffer;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.ISurfaceTextureHelper;
import io.agora.base.internal.video.SurfaceTextureHelper;
import io.agora.rtc2.video.VideoCapture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.C37120q0;
import me.C37737b;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(15)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoCaptureCamera1 extends VideoCaptureCamera {
    private static final int CAMERA_ERROR_DISABLED = 3;
    private static final SparseArray<String> COLOR_TEMPERATURES_MAP;
    private static final boolean DEBUG = false;
    private static final int GL_TEXTURE_EXTERNAL_OES = 36197;
    private static int IMAGE_FORMAT = 0;
    private static final int NUM_CAPTURE_BUFFERS = 3;
    private static final String TAG = "VideoCaptureCamera1";
    private Camera.Area mAreaOfInterest;

    @Nullable
    private Camera mCamera;
    private volatile boolean mCameraErrorTrigger;
    private int mExpectedFrameSize;
    private boolean mIsRunning;
    private final Object mLock;
    private final Object mObjectLock;
    private ReentrantLock mPreviewBufferLock;
    private Camera.Parameters mPreviewParameters;

    @Nullable
    private VideoCaptureFormat mVideoCaptureFormat;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BuggyDeviceHack {
        private static final String[] COLORSPACE_BUGGY_DEVICE_LIST = {"SAMSUNG-SGH-I747", "ODROID-U2", "XT1092", "XT1095", "XT1096", "XT1097"};

        public static boolean isBuggyDevice() {
            for (String str : COLORSPACE_BUGGY_DEVICE_LIST) {
                if (str.contentEquals(Build.MODEL)) {
                    return true;
                }
            }
            return false;
        }

        private BuggyDeviceHack() {
        }

        public static int getImageFormat() {
            if (isBuggyDevice()) {
                return 17;
            }
            return 842094169;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class CameraLengthTask implements Runnable {
        static int length;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch countDown = new CountDownLatch(1);

        public int getCameraIdLength() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.countDown, C23470c.f86893b)) {
                Logging.m137317e(VideoCaptureCamera1.TAG, "getNumberOfCameras timeout");
            }
            return length;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                try {
                    length = Camera.getNumberOfCameras();
                } catch (Exception e11) {
                    length = 0;
                    Logging.m137317e(VideoCaptureCamera1.TAG, "getNumberOfCameras: " + e11.toString());
                }
                this.countDown.countDown();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                this.countDown.countDown();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CrErrorCallback implements Camera.ErrorCallback {
        public CrErrorCallback() {
        }

        @Override // android.hardware.Camera.ErrorCallback
        public void onError(int i11, Camera camera) {
            Logging.m137317e(VideoCaptureCamera1.TAG, "Camera ErrorCallback id: " + i11);
            int i12 = 3;
            if (i11 != 2 && i11 != 100 && i11 != 1 && i11 != 3) {
                return;
            }
            if (i11 == 2) {
                VideoCaptureCamera1.this.mCameraErrorTrigger = true;
                i12 = 6;
            } else if (i11 == 100) {
                VideoCaptureCamera1.this.deallocate();
                i12 = 5;
            } else if (i11 == 3) {
                VideoCaptureCamera1.this.mCameraErrorTrigger = true;
            } else {
                VideoCaptureCamera1.this.deallocate();
                i12 = 901;
            }
            VideoCaptureCamera1.this.onError(i12, "Camera ErrorCallback id: " + i11);
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isZoomSupported() {
        if (this.mCamera != null) {
            return isZoomSupported(getCameraParameters());
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean needFallback() {
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setVideoEdgeMode(int i11) {
        return -1;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setZoom(float f11) {
        if (f11 >= 0.0f && this.mCamera != null) {
            int i11 = (int) ((f11 * 100.0f) + 0.5f);
            List<Integer> zoomRatios = getZoomRatios();
            if (zoomRatios == null) {
                return -1;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= zoomRatios.size()) {
                    i12 = 0;
                    break;
                }
                if (i11 <= zoomRatios.get(i12).intValue()) {
                    break;
                }
                i12++;
            }
            Camera.Parameters cameraParameters = getCameraParameters();
            if (!isZoomSupported(cameraParameters)) {
                return -1;
            }
            if (i12 > cameraParameters.getMaxZoom()) {
                Logging.m137320w(TAG, "zoom value is larger than maxZoom value");
                return -1;
            }
            cameraParameters.setZoom(i12);
            try {
                this.mCamera.setParameters(cameraParameters);
                return 0;
            } catch (Exception e11) {
                Logging.m137320w(TAG, "setParameters failed, zoomLevel: " + i12 + ", " + e11);
            }
        }
        return -1;
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        COLOR_TEMPERATURES_MAP = sparseArray;
        sparseArray.append(2850, "incandescent");
        sparseArray.append(2950, "warm-fluorescent");
        sparseArray.append(InterfaceC40426f.f147464P0, "fluorescent");
        sparseArray.append(4600, "twilight");
        sparseArray.append(5500, "daylight");
        sparseArray.append(NodeType.E_OP_POI, "cloudy-daylight");
        sparseArray.append(7000, "shade");
        IMAGE_FORMAT = 17;
    }

    @Nullable
    private static Camera.CameraInfo getCameraInfo(int i11) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i11, cameraInfo);
            return cameraInfo;
        } catch (RuntimeException e11) {
            Logging.m137317e(TAG, "getCameraInfo: Camera.getCameraInfo: " + e11.getMessage());
            return null;
        }
    }

    @Nullable
    public static List<VideoCaptureFormat> getDeviceSupportedFormats(int i11) {
        Logging.m137316d(TAG, "getDeviceSupportedFormats() " + i11);
        Camera.Parameters parameters = null;
        try {
            Camera cameraOpen = Camera.open(i11);
            if (cameraOpen == null) {
                return null;
            }
            try {
                parameters = cameraOpen.getParameters();
            } catch (RuntimeException e11) {
                Logging.m137318e(TAG, "Failed to get camera parameters " + i11, e11);
            }
            List<VideoCaptureFormat> formatsFromParemeters = getFormatsFromParemeters(parameters, IMAGE_FORMAT);
            try {
                cameraOpen.release();
            } catch (Exception e12) {
                Logging.m137318e(TAG, "Failed to release camera: " + i11, e12);
            }
            return formatsFromParemeters;
        } catch (RuntimeException e13) {
            Logging.m137317e(TAG, "Camera.open: " + e13.getMessage());
            return null;
        }
    }

    @NonNull
    private static List<VideoCaptureFormat> getFormatsFromParemeters(@Nullable Camera.Parameters parameters, int i11) {
        List<int[]> arrayList;
        String str = TAG;
        Logging.m137316d(str, "getFormatsFromParemeters() ");
        ArrayList arrayList2 = new ArrayList();
        if (parameters != null) {
            List<Integer> supportedPreviewFormats = parameters.getSupportedPreviewFormats();
            if (supportedPreviewFormats == null || supportedPreviewFormats.isEmpty()) {
                Logging.m137316d(str, "failed to getFormatsFromParemeters, preview formats null or empty");
                return arrayList2;
            }
            Iterator<Integer> it = supportedPreviewFormats.iterator();
            while (it.hasNext()) {
                if (it.next().intValue() == i11) {
                    try {
                        arrayList = parameters.getSupportedPreviewFpsRange();
                    } catch (StringIndexOutOfBoundsException e11) {
                        Logging.m137317e(TAG, "Camera.Parameters.getSupportedPreviewFpsRange: " + e11.getMessage());
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    int i12 = 0;
                    if (arrayList.size() == 0) {
                        arrayList.add(new int[]{0, 0});
                    }
                    Iterator<int[]> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        int i13 = (it2.next()[1] + 999) / 1000;
                        if (i12 < i13) {
                            i12 = i13;
                        }
                    }
                    List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                    if (supportedPreviewSizes != null && !supportedPreviewSizes.isEmpty()) {
                        for (Camera.Size size : supportedPreviewSizes) {
                            if (!VideoCaptureCamera.shouldExcludeSize(size.width, size.height)) {
                                arrayList2.add(new VideoCaptureFormat(size.width, size.height, i12, 17));
                            }
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public static int getNumberOfCameras() {
        return new CameraLengthTask().getCameraIdLength();
    }

    private List<Integer> getZoomRatios() {
        if (this.mCamera == null) {
            return null;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        if (isZoomSupported(cameraParameters)) {
            return cameraParameters.getZoomRatios();
        }
        return null;
    }

    private static boolean isSupported(String str, List<String> list) {
        return list != null && list.indexOf(str) >= 0;
    }

    private void listenForBytebufferFrames() {
        this.mCamera.setPreviewCallbackWithBuffer(new Camera.PreviewCallback() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.5
            @Override // android.hardware.Camera.PreviewCallback
            public void onPreviewFrame(final byte[] bArr, final Camera camera) {
                VideoCaptureCamera1.this.mPreviewBufferLock.lock();
                if (!VideoCaptureCamera1.this.mIsRunning) {
                    VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
                    return;
                }
                if (bArr.length != VideoCaptureCamera1.this.mExpectedFrameSize) {
                    VideoCaptureCamera1.this.onFrameDropped(8);
                    VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
                    if (camera != null) {
                        camera.addCallbackBuffer(bArr);
                        return;
                    }
                    return;
                }
                VideoFrame videoFrame = new VideoFrame(new NV21Buffer(bArr, VideoCaptureCamera1.this.mCaptureFormat.getWidth(), VideoCaptureCamera1.this.mCaptureFormat.getHeight(), new Runnable() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.5.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        VideoCaptureCamera1.this.mPreviewBufferLock.lock();
                        if (!VideoCaptureCamera1.this.mIsRunning) {
                            VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } else {
                            VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
                            if (camera != null) {
                                VideoCaptureCamera1.this.mCamera.addCallbackBuffer(bArr);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }), VideoCaptureCamera1.this.getCameraRotation(), TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime()));
                VideoCaptureCamera1.this.attachPerFrameMetaInfos(videoFrame);
                VideoCaptureCamera1.this.onFrameCaptured(videoFrame);
                videoFrame.release();
                VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
            }
        });
    }

    private void listenForTextureFrames() {
        ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
        if (iSurfaceTextureHelper == null) {
            return;
        }
        iSurfaceTextureHelper.startListening(new SurfaceTextureHelper.IVideoCapture() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.4
            @Override // io.agora.base.internal.video.VideoSink
            public void onFrame(VideoFrame videoFrame) {
                VideoCaptureCamera1.this.mPreviewBufferLock.lock();
                try {
                    if (VideoCaptureCamera1.this.mIsRunning) {
                        VideoFrame.Buffer buffer = videoFrame.getBuffer();
                        VideoCaptureCamera1 videoCaptureCamera1 = VideoCaptureCamera1.this;
                        if (videoCaptureCamera1.mEnableTextureCopy) {
                            buffer = ((SurfaceTextureHelper) videoCaptureCamera1.mSurfaceTextureHelper).textureCopy((VideoFrame.TextureBuffer) videoFrame.getBuffer());
                        }
                        if (buffer == null) {
                            onFrameDropped(9);
                            Logging.m137316d(VideoCaptureCamera1.TAG, "TextureVideoSinkListener copy frame error");
                        } else {
                            VideoFrame videoFrame2 = new VideoFrame(VideoCapture.createTextureBufferWithModifiedTransformMatrix((TextureBuffer) buffer, VideoCaptureCamera1.this.mMirrorMode, 0), VideoCaptureCamera1.this.getCameraRotation(), videoFrame.getTimestampNs());
                            VideoCaptureCamera1.this.attachPerFrameMetaInfos(videoFrame2);
                            VideoCaptureCamera1.this.onFrameCaptured(videoFrame2);
                            if (VideoCaptureCamera1.this.mEnableTextureCopy) {
                                buffer.release();
                            }
                            videoFrame2.release();
                        }
                    }
                    VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
                } catch (Throwable th2) {
                    VideoCaptureCamera1.this.mPreviewBufferLock.unlock();
                    throw th2;
                }
            }

            @Override // io.agora.base.internal.video.SurfaceTextureHelper.IVideoCapture
            public void onFrameDropped(int i11) {
                VideoCaptureCamera1.super.onFrameDropped(i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFaceDetection(Camera.Face[] faceArr) {
        double dPow;
        double d11;
        ArrayList<RectF> arrayList = new ArrayList<>();
        ArrayList<Double> arrayList2 = new ArrayList<>();
        Camera.Parameters cameraParameters = getCameraParameters();
        this.mPreviewParameters = cameraParameters;
        if (cameraParameters == null || cameraParameters.getPreviewSize() == null) {
            return;
        }
        for (Camera.Face face : faceArr) {
            RectF rectFCameraToNormalized = CoordinatesTransform.cameraToNormalized(new RectF(face.rect));
            if (rectFCameraToNormalized != null) {
                if (this.mId == 1) {
                    dPow = Math.pow(rectFCameraToNormalized.width(), -0.958d);
                    d11 = 11.237d;
                } else {
                    dPow = Math.pow(rectFCameraToNormalized.height(), -0.971d);
                    d11 = 14.719d;
                }
                arrayList2.add(Double.valueOf(dPow * d11));
                int width = this.mRenderView.getWidth();
                int height = this.mRenderView.getHeight();
                int i11 = this.mPreviewParameters.getPreviewSize().width;
                int i12 = this.mPreviewParameters.getPreviewSize().height;
                int i13 = this.mId;
                RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFCameraToNormalized, width, height, i11, i12, i13 == 1, getCameraRotation() * (i13 == 1 ? 1 : -1), this.mRenderMode);
                if (rectFNormalizedToView == null) {
                    arrayList2.remove(arrayList2.size() - 1);
                } else {
                    arrayList.add(rectFNormalizedToView);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        notifyFaceDetection(this.mCaptureFormat.getWidth(), this.mCaptureFormat.getHeight(), arrayList, arrayList2);
    }

    private void onFaceDetectionRequestChanged() {
        if (this.mEnableAutoFaceFocus) {
            Logging.m137316d(TAG, "startFaceDetection for auto focus enabled");
            Camera.FaceDetectionListener faceDetectionListener = new Camera.FaceDetectionListener() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.1
                private long mLastFocusedTs;

                @Override // android.hardware.Camera.FaceDetectionListener
                public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                    VideoCaptureCamera1 videoCaptureCamera1 = VideoCaptureCamera1.this;
                    if (videoCaptureCamera1.mEnableFaceDetection) {
                        videoCaptureCamera1.notifyFaceDetection(faceArr);
                    }
                    if (faceArr == null || faceArr.length == 0 || camera == null || !VideoCaptureCamera1.this.mEnableAutoFaceFocus) {
                        return;
                    }
                    if (System.currentTimeMillis() - this.mLastFocusedTs < 3000) {
                        Camera.Face face = faceArr[0];
                        if (face.score > 20) {
                            VideoCaptureCamera1.this.notifyCameraFocusAreaChanged(face.rect);
                            return;
                        }
                        return;
                    }
                    if (faceArr[0].score <= 50) {
                        Logging.m137316d(VideoCaptureCamera1.TAG, "face score = " + faceArr[0].score);
                        this.mLastFocusedTs = System.currentTimeMillis();
                        return;
                    }
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new Camera.Area(faceArr[0].rect, 1000));
                        if (camera.getParameters().getMaxNumFocusAreas() > 0) {
                            camera.getParameters().setFocusAreas(arrayList);
                        }
                        if (camera.getParameters().getMaxNumMeteringAreas() > 0) {
                            camera.getParameters().setMeteringAreas(arrayList);
                        }
                        VideoCaptureCamera1.this.notifyCameraFocusAreaChanged(faceArr[0].rect);
                        if (VideoCaptureCamera1.this.isAutoFaceFocusSupported()) {
                            camera.autoFocus(new Camera.AutoFocusCallback() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.1.1
                                @Override // android.hardware.Camera.AutoFocusCallback
                                public void onAutoFocus(boolean z11, Camera camera2) {
                                    Logging.m137316d(VideoCaptureCamera1.TAG, "auto face focus called api1 every 3 seconds");
                                    if (camera2 != null) {
                                        try {
                                            camera2.cancelAutoFocus();
                                        } catch (RuntimeException e11) {
                                            Logging.m137320w(VideoCaptureCamera1.TAG, "Exception in cancelAutoFocus: " + Log.getStackTraceString(e11));
                                        }
                                    }
                                }
                            });
                        }
                        this.mLastFocusedTs = System.currentTimeMillis();
                    } catch (RuntimeException e11) {
                        Logging.m137320w(VideoCaptureCamera1.TAG, "Exception in onFaceDetection callback: " + Log.getStackTraceString(e11));
                    }
                }
            };
            if (isFaceDetectSupported()) {
                safetyStarFaceDetection(faceDetectionListener);
                return;
            }
            return;
        }
        if (!this.mEnableFaceDetection || !isFaceDetectSupported()) {
            safetyStopFaceDetection();
            return;
        }
        Camera.FaceDetectionListener faceDetectionListener2 = new Camera.FaceDetectionListener() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.2
            @Override // android.hardware.Camera.FaceDetectionListener
            public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                VideoCaptureCamera1 videoCaptureCamera1 = VideoCaptureCamera1.this;
                if (videoCaptureCamera1.mEnableFaceDetection) {
                    videoCaptureCamera1.notifyFaceDetection(faceArr);
                }
            }
        };
        Logging.m137316d(TAG, "startFaceDetection for face dectect enabled");
        safetyStarFaceDetection(faceDetectionListener2);
    }

    private void releaseCamera() {
        Camera camera;
        synchronized (this.mLock) {
            try {
                camera = this.mCamera;
            } catch (Exception e11) {
                Logging.m137317e(TAG, "releaseCamera: failed to release camera, " + e11.getMessage());
            }
            if (camera != null) {
                camera.release();
                this.mCamera = null;
            }
        }
    }

    private void safetyStarFaceDetection(Camera.FaceDetectionListener faceDetectionListener) {
        Logging.m137316d(TAG, "facedetect: " + this.mEnableFaceDetection);
        try {
            Camera camera = this.mCamera;
            if (camera != null) {
                if (this.mIsFaceDetectionStarted) {
                    camera.stopFaceDetection();
                }
                this.mCamera.setFaceDetectionListener(faceDetectionListener);
                this.mCamera.startFaceDetection();
                this.mIsFaceDetectionStarted = true;
            }
        } catch (RuntimeException e11) {
            Logging.m137318e(TAG, "Failed to stop face detection", e11);
            Camera camera2 = this.mCamera;
            if (camera2 != null) {
                camera2.setFaceDetectionListener(null);
            }
        }
    }

    private void safetyStopFaceDetection() {
        Logging.m137316d(TAG, "stopFaceDetection()");
        try {
            try {
                if (this.mIsFaceDetectionStarted) {
                    Camera camera = this.mCamera;
                    if (camera != null) {
                        camera.stopFaceDetection();
                    }
                    this.mIsFaceDetectionStarted = false;
                    this.mPerFrameFaceDetectionInfoQueue.clear();
                }
                Camera camera2 = this.mCamera;
                if (camera2 != null) {
                    camera2.setFaceDetectionListener(null);
                }
            } catch (RuntimeException e11) {
                Logging.m137318e(TAG, "Failed to stop face detection", e11);
                Camera camera3 = this.mCamera;
                if (camera3 != null) {
                    camera3.setFaceDetectionListener(null);
                }
            }
        } catch (Throwable th2) {
            Camera camera4 = this.mCamera;
            if (camera4 != null) {
                camera4.setFaceDetectionListener(null);
            }
            throw th2;
        }
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean allocate(@NonNull VideoCaptureFormat videoCaptureFormat) throws IOException {
        Camera.Parameters parameters;
        int i11;
        int i12;
        String str = TAG;
        Locale locale = Locale.US;
        Logging.m137316d(str, String.format(locale, "allocate: requested (%d x %d) @%dfps", Integer.valueOf(videoCaptureFormat.getWidth()), Integer.valueOf(videoCaptureFormat.getHeight()), Integer.valueOf(videoCaptureFormat.getFramerate())));
        if (this.mSurfaceTextureHelper == null) {
            Logging.m137317e(str, "surfaceTextureHelper null");
            return false;
        }
        try {
            this.mCamera = Camera.open(this.mId);
            Camera.CameraInfo cameraInfo = getCameraInfo(this.mId);
            if (cameraInfo == null) {
                Logging.m137317e(str, "failed to get camera info for " + this.mId);
                releaseCamera();
                return false;
            }
            this.mCameraNativeOrientation = cameraInfo.orientation;
            boolean z11 = cameraInfo.facing == 0;
            this.mInvertDeviceOrientationReadings = z11;
            this.mMirrorMode = !z11;
            Logging.m137316d(str, String.format(locale, "allocate: Rotation dev=%d, cam=%d, facing back? %s", Integer.valueOf(getDeviceRotation()), Integer.valueOf(this.mCameraNativeOrientation), Boolean.valueOf(this.mInvertDeviceOrientationReadings)));
            try {
                parameters = this.mCamera.getParameters();
            } catch (RuntimeException e11) {
                Logging.m137318e(TAG, "failed to get camera parameters for " + this.mId, e11);
                parameters = null;
            }
            if (parameters == null) {
                Logging.m137317e(TAG, "failed to get camera parameters");
                releaseCamera();
                return false;
            }
            this.mVideoCaptureFormat = videoCaptureFormat;
            List<VideoCaptureFormat> formatsFromParemeters = getFormatsFromParemeters(parameters, IMAGE_FORMAT);
            if (formatsFromParemeters == null) {
                return false;
            }
            String str2 = TAG;
            Logging.m137316d(str2, "format list: " + Arrays.toString(formatsFromParemeters.toArray()));
            VideoCaptureFormat videoCaptureFormatFindBestMatchedCapability = VideoCapture.FindBestMatchedCapability(formatsFromParemeters, videoCaptureFormat);
            this.mCaptureFormat = videoCaptureFormatFindBestMatchedCapability;
            if (videoCaptureFormatFindBestMatchedCapability == null) {
                Logging.m137317e(str2, "failed to match capability");
                releaseCamera();
                return false;
            }
            int i13 = videoCaptureFormatFindBestMatchedCapability.mFramerate;
            if (this.mCameraFpsRangeEnable || !this.mPQFirst) {
                setPreviewFrameRateMode(parameters, i13, this.mPQFirst);
            } else {
                setPreviewFrameRateModePQ(parameters, i13);
            }
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            if (supportedFocusModes != null && this.mCameraFocusMode != 0) {
                Logging.m137316d(str2, "supported focusModes: " + Arrays.toString(supportedFocusModes.toArray()));
                if (supportedFocusModes.contains("continuous-video") && ((i12 = this.mCameraFocusMode) == 2 || i12 == 1)) {
                    parameters.setFocusMode("continuous-video");
                    Logging.m137316d(str2, "Continuous focus mode continuous video.");
                } else if (supportedFocusModes.contains("continuous-picture") && ((i11 = this.mCameraFocusMode) == 3 || i11 == 1)) {
                    parameters.setFocusMode("continuous-picture");
                    Logging.m137316d(str2, "Continuous focus mode continuous picture.");
                } else if (supportedFocusModes.contains("auto") && this.mCameraFocusMode == 1) {
                    parameters.setFocusMode("auto");
                    Logging.m137316d(str2, "Continuous focus mode auto.");
                } else {
                    Logging.m137316d(str2, "Continuous focus mode not supported.");
                }
            }
            List<String> supportedWhiteBalance = parameters.getSupportedWhiteBalance();
            if (supportedWhiteBalance != null) {
                Logging.m137316d(str2, "Camera " + this.mId + "supports white balance: " + Arrays.toString(supportedWhiteBalance.toArray()));
                if (this.mCameraAutoWhiteBalance && supportedWhiteBalance.contains("auto")) {
                    parameters.setWhiteBalance("auto");
                }
            }
            VideoCaptureFormat videoCaptureFormat2 = this.mCaptureFormat;
            parameters.setPreviewSize(videoCaptureFormat2.mWidth, videoCaptureFormat2.mHeight);
            parameters.setPreviewFormat(this.mCaptureFormat.mPixelFormat);
            try {
                this.mCamera.setParameters(parameters);
                ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
                VideoCaptureFormat videoCaptureFormat3 = this.mCaptureFormat;
                iSurfaceTextureHelper.setTextureSize(videoCaptureFormat3.mWidth, videoCaptureFormat3.mHeight);
                try {
                    this.mCamera.setPreviewTexture(this.mSurfaceTextureHelper.getSurfaceTexture());
                    CrErrorCallback crErrorCallback = new CrErrorCallback();
                    notifyInjector(crErrorCallback);
                    this.mCamera.setErrorCallback(crErrorCallback);
                    if (!this.mCaptureToTexture) {
                        VideoCaptureFormat videoCaptureFormat4 = this.mCaptureFormat;
                        this.mExpectedFrameSize = ((videoCaptureFormat4.mWidth * videoCaptureFormat4.mHeight) * ImageFormat.getBitsPerPixel(videoCaptureFormat4.mPixelFormat)) / 8;
                        for (int i14 = 0; i14 < 3; i14++) {
                            this.mCamera.addCallbackBuffer(new byte[this.mExpectedFrameSize]);
                        }
                    }
                    this.mCamera.setDisplayOrientation(0);
                    return true;
                } catch (IOException e12) {
                    Logging.m137317e(TAG, "allocate: " + e12.getMessage());
                    releaseCamera();
                    return false;
                }
            } catch (RuntimeException e13) {
                Logging.m137317e(TAG, "setParameters: " + e13.getMessage());
                releaseCamera();
                return false;
            }
        } catch (RuntimeException e14) {
            Logging.m137317e(TAG, "allocate: Camera.open: " + e14.getMessage());
            return false;
        }
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void deallocate() {
        synchronized (this.mLock) {
            try {
                Logging.m137316d(TAG, "deallocate()");
                if (this.mCamera == null) {
                    return;
                }
                stopCaptureAndBlockUntilStopped();
                try {
                    Camera camera = this.mCamera;
                    if (camera != null) {
                        camera.setPreviewTexture(null);
                    }
                } catch (Exception e11) {
                    Logging.m137317e(TAG, "deallocate: failed to setPreviewTexture " + e11.getMessage());
                }
                this.mCaptureFormat = null;
                releaseCamera();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Camera.Parameters getCameraParameters() {
        try {
            return this.mCamera.getParameters();
        } catch (RuntimeException e11) {
            Logging.m137318e(TAG, "getCameraParameters: Camera.getParameters: ", e11);
            if (this.mCamera == null) {
                return null;
            }
            safetyStopFaceDetection();
            releaseCamera();
            return null;
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public float getMaxZoom() {
        if (this.mCamera == null) {
            return -1.0f;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        int maxZoom = isZoomSupported(cameraParameters) ? cameraParameters.getMaxZoom() : 0;
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null || zoomRatios.size() <= maxZoom) {
            return -1.0f;
        }
        return zoomRatios.get(maxZoom).intValue() / 100.0f;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isAutoFaceFocusSupported() {
        Camera.Parameters cameraParameters;
        return this.mCamera != null && (cameraParameters = getCameraParameters()) != null && cameraParameters.getMaxNumDetectedFaces() > 0 && cameraParameters.getMaxNumFocusAreas() > 0 && isSupported("auto", cameraParameters.getSupportedFocusModes());
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isCameraExposureSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera != null && (cameraParameters = getCameraParameters()) != null) {
            int minExposureCompensation = cameraParameters.getMinExposureCompensation();
            int maxExposureCompensation = cameraParameters.getMaxExposureCompensation();
            Logging.m137316d(TAG, "isCameraExposureSupported compensation min: " + minExposureCompensation + " max: " + maxExposureCompensation);
            if (minExposureCompensation < 0 && maxExposureCompensation > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isExposureSupported() {
        Camera.Parameters cameraParameters;
        return (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumMeteringAreas() <= 0) ? false : true;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isFaceDetectSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera != null && (cameraParameters = getCameraParameters()) != null) {
            Logging.m137316d(TAG, "face dedect, numDetectedFaces: " + cameraParameters.getMaxNumDetectedFaces());
            if (cameraParameters.getMaxNumDetectedFaces() > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isFocusSupported() {
        Camera.Parameters cameraParameters;
        return this.mCamera != null && (cameraParameters = getCameraParameters()) != null && cameraParameters.getMaxNumFocusAreas() > 0 && isSupported("auto", cameraParameters.getSupportedFocusModes());
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isTorchSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return false;
        }
        return isSupported("torch", cameraParameters.getSupportedFlashModes());
    }

    @Override // io.agora.rtc2.video.VideoCaptureCamera
    public void onCameraAvailable(String str) {
        if (str.equals(Integer.toString(this.mId))) {
            if (getCameraInfo(this.mId) == null) {
                Logging.m137317e(TAG, "failed to get camera info for " + this.mId);
                return;
            }
            this.mPreviewBufferLock.lock();
            try {
                if (this.mIsRunning && this.mCameraErrorTrigger) {
                    this.mPreviewBufferLock.unlock();
                    onAvailable(0);
                    return;
                }
                Logging.m137316d(TAG, "onCameraAvailable, Wrong state, mIsRunning: " + this.mIsRunning + " cameraError: " + this.mCameraErrorTrigger);
            } finally {
                this.mPreviewBufferLock.unlock();
            }
        }
    }

    @Override // io.agora.rtc2.video.VideoCaptureCamera
    public void onCameraUnavailable(String str) {
        if (str.equals(Integer.toString(this.mId))) {
            if (getCameraInfo(this.mId) == null) {
                Logging.m137317e(TAG, "failed to get camera info for " + this.mId);
                return;
            }
            this.mPreviewBufferLock.lock();
            try {
                if (this.mIsRunning && this.mCameraErrorTrigger) {
                    this.mPreviewBufferLock.unlock();
                    onAvailable(1);
                    return;
                }
                Logging.m137316d(TAG, "onCameraUnavailable, Wrong state, mIsRunning: " + this.mIsRunning + " cameraError: " + this.mCameraErrorTrigger);
            } finally {
                this.mPreviewBufferLock.unlock();
            }
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setAutoFaceFocus(boolean z11) {
        if (this.mEnableAutoFaceFocus == z11) {
            return 0;
        }
        this.mEnableAutoFaceFocus = z11;
        onFaceDetectionRequestChanged();
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setExposure(float f11, float f12) {
        String str = TAG;
        Logging.m137319v(str, "setExposure called camera api1 x = " + f11 + " y = " + f12);
        if (this.mCamera == null) {
            Logging.m137316d(str, "setExposure fucking null mCamera");
            return -1;
        }
        if (f11 < 0.0f || f11 > this.mRenderView.getWidth() || f12 < 0.0f || f12 > this.mRenderView.getHeight()) {
            Logging.m137316d(str, "setExposure unreasonable inputs!");
            return -1;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        this.mPreviewParameters = cameraParameters;
        if (cameraParameters == null || cameraParameters.getPreviewSize() == null) {
            return -1;
        }
        RectF rectF = new RectF(f11, f12, f11, f12);
        int width = this.mRenderView.getWidth();
        int height = this.mRenderView.getHeight();
        int i11 = this.mPreviewParameters.getPreviewSize().width;
        int i12 = this.mPreviewParameters.getPreviewSize().height;
        int i13 = this.mId;
        RectF rectFViewToNormalized = CoordinatesTransform.viewToNormalized(rectF, width, height, i11, i12, i13 == 1, getCameraRotation() * (i13 == 1 ? 1 : -1), this.mRenderMode);
        if (rectFViewToNormalized == null) {
            Logging.m137320w(str, "Failed to translate input coordinate");
            return -1;
        }
        Rect rectCalculateFocusArea = CoordinatesTransform.calculateFocusArea(rectFViewToNormalized.left, rectFViewToNormalized.top, 1.5f);
        RectF rectFCameraToNormalized = CoordinatesTransform.cameraToNormalized(new RectF(rectCalculateFocusArea));
        VideoCaptureFormat videoCaptureFormat = this.mCaptureFormat;
        int i14 = videoCaptureFormat.mWidth;
        int i15 = videoCaptureFormat.mHeight;
        RectF rectFNormalizedToSensor = CoordinatesTransform.normalizedToSensor(rectFCameraToNormalized, i14, i15, i14, i15, 0, false);
        if (rectFNormalizedToSensor == null) {
            Logging.m137317e(str, "Failed to translate input coordinate");
            return -1;
        }
        rectFNormalizedToSensor.round(rectCalculateFocusArea);
        if (this.mCamera != null) {
            Camera.Parameters cameraParameters2 = getCameraParameters();
            if (cameraParameters2 == null) {
                Logging.m137316d(str, "getCameraParameters null");
                return -1;
            }
            if (cameraParameters2.getMaxNumMeteringAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(rectCalculateFocusArea, 800));
                cameraParameters2.setMeteringAreas(arrayList);
            } else {
                Logging.m137316d(str, "metering areas not supported");
            }
            try {
                this.mCamera.setParameters(cameraParameters2);
                this.mCamera.startPreview();
            } catch (Exception e11) {
                Logging.m137316d(TAG, "setExposure failed, " + e11);
                return -1;
            }
        }
        Rect rect = new Rect();
        RectF rectF2 = new RectF(rectCalculateFocusArea);
        int width2 = this.mCaptureFormat.getWidth();
        int height2 = this.mCaptureFormat.getHeight();
        VideoCaptureFormat videoCaptureFormat2 = this.mCaptureFormat;
        RectF rectFSensorToNormalized = CoordinatesTransform.sensorToNormalized(rectF2, width2, height2, videoCaptureFormat2.mWidth, videoCaptureFormat2.mHeight, false);
        int width3 = this.mRenderView.getWidth();
        int height3 = this.mRenderView.getHeight();
        int width4 = this.mCaptureFormat.getWidth();
        int height4 = this.mCaptureFormat.getHeight();
        int i16 = this.mId;
        RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFSensorToNormalized, width3, height3, width4, height4, i16 == 1, (i16 != 1 ? -1 : 1) * getCameraRotation(), this.mRenderMode);
        if (rectFNormalizedToView == null) {
            Logging.m137320w(str, "failed to translate coordinate from normalized to view!");
            return -1;
        }
        rectFNormalizedToView.round(rect);
        notifyCameraExposureAreaChanged(rect);
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setExposureCompensation(int i11) {
        if (this.mCamera == null) {
            this.mCameraExposureCompensation = i11;
            return 0;
        }
        if (this.mIsExposureCompensationStarted && this.mCameraExposureCompensation == i11) {
            return 0;
        }
        this.mCameraExposureCompensation = i11;
        String str = TAG;
        Logging.m137316d(str, "setExposureCompensation:" + i11);
        Camera.Parameters parameters = this.mCamera.getParameters();
        if (parameters == null) {
            return -1;
        }
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        Logging.m137316d(str, "compensation step=" + exposureCompensationStep + ", min=" + minExposureCompensation + ", max=" + maxExposureCompensation + ", cur index=" + parameters.getExposureCompensation());
        if (i11 <= maxExposureCompensation) {
            maxExposureCompensation = i11;
        }
        if (i11 >= minExposureCompensation) {
            minExposureCompensation = maxExposureCompensation;
        }
        parameters.setExposureCompensation(minExposureCompensation);
        try {
            this.mIsExposureCompensationStarted = true;
            this.mCamera.setParameters(parameters);
            int exposureCompensation = parameters.getExposureCompensation();
            Logging.m137316d(str, "cur index=" + exposureCompensation + ", ev=" + (exposureCompensationStep * exposureCompensation));
            return 0;
        } catch (Exception e11) {
            Logging.m137317e(TAG, "exposure compensation got exception:" + e11);
            return -1;
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setFaceDetection(boolean z11) {
        if (this.mEnableFaceDetection == z11) {
            return 0;
        }
        this.mEnableFaceDetection = z11;
        onFaceDetectionRequestChanged();
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setFocus(float f11, float f12) {
        String str = TAG;
        Logging.m137316d(str, "setFocus called camera api1");
        if (this.mCamera == null) {
            return -1;
        }
        if (f11 < 0.0f || f11 > this.mRenderView.getWidth() || f12 < 0.0f || f12 > this.mRenderView.getHeight()) {
            Logging.m137317e(str, "set focus unreasonable inputs");
            return -1;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        this.mPreviewParameters = cameraParameters;
        if (cameraParameters != null && cameraParameters.getPreviewSize() != null) {
            RectF rectF = new RectF(f11, f12, f11, f12);
            int width = this.mRenderView.getWidth();
            int height = this.mRenderView.getHeight();
            int i11 = this.mPreviewParameters.getPreviewSize().width;
            int i12 = this.mPreviewParameters.getPreviewSize().height;
            int i13 = this.mId;
            RectF rectFViewToNormalized = CoordinatesTransform.viewToNormalized(rectF, width, height, i11, i12, i13 == 1, getCameraRotation() * (i13 == 1 ? 1 : -1), this.mRenderMode);
            if (rectFViewToNormalized == null) {
                Logging.m137317e(str, "Failed to translate input coordinate");
                return -1;
            }
            float f13 = rectFViewToNormalized.left;
            float f14 = rectFViewToNormalized.top;
            Rect rectCalculateFocusArea = CoordinatesTransform.calculateFocusArea(f13, f14, 1.0f);
            Rect rectCalculateFocusArea2 = CoordinatesTransform.calculateFocusArea(f13, f14, 1.5f);
            RectF rectFNormalizedToSensor = CoordinatesTransform.normalizedToSensor(CoordinatesTransform.cameraToNormalized(new RectF(rectCalculateFocusArea2)), this.mPreviewParameters.getPreviewSize().width, this.mPreviewParameters.getPreviewSize().height, this.mPreviewParameters.getPreviewSize().width, this.mPreviewParameters.getPreviewSize().height, 0, false);
            if (rectFNormalizedToSensor == null) {
                Logging.m137317e(str, "Failed to translate input coordinate");
                return -1;
            }
            rectFNormalizedToSensor.round(rectCalculateFocusArea2);
            Log.w(str, "mCamera.autoFocus focusRect: " + rectCalculateFocusArea + ", meteringRect: " + rectCalculateFocusArea2);
            try {
                this.mCamera.cancelAutoFocus();
            } catch (RuntimeException e11) {
                Logging.m137320w(TAG, "Failed to cancle AutoFocus" + e11);
            }
            Camera.Parameters cameraParameters2 = getCameraParameters();
            if (cameraParameters2 == null) {
                return -1;
            }
            if (cameraParameters2.getMaxNumFocusAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(rectCalculateFocusArea, 800));
                cameraParameters2.setFocusAreas(arrayList);
            } else {
                Logging.m137320w(TAG, "focus areas not supported");
            }
            if (cameraParameters2.getMaxNumMeteringAreas() > 0) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new Camera.Area(rectCalculateFocusArea2, 800));
                cameraParameters2.setMeteringAreas(arrayList2);
            } else {
                Logging.m137320w(TAG, "metering areas not supported");
            }
            final String focusMode = cameraParameters2.getFocusMode();
            if (isSupported("macro", cameraParameters2.getSupportedFocusModes())) {
                cameraParameters2.setFocusMode("macro");
                synchronized (this.mObjectLock) {
                    try {
                        this.mCamera.setParameters(cameraParameters2);
                    } catch (Exception e12) {
                        Logging.m137320w(TAG, "mCamera.setParameters Exception: " + e12);
                    }
                }
            } else {
                Logging.m137320w(C37737b.f139182p, "FOCUS_MODE_MACRO is not supported");
            }
            try {
                this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: io.agora.rtc2.video.VideoCaptureCamera1.3
                    @Override // android.hardware.Camera.AutoFocusCallback
                    public void onAutoFocus(boolean z11, Camera camera) {
                        if (VideoCaptureCamera1.this.mCamera == null) {
                            return;
                        }
                        Camera.Parameters parameters = camera.getParameters();
                        parameters.setFocusMode(focusMode);
                        synchronized (VideoCaptureCamera1.this.mObjectLock) {
                            try {
                                camera.setParameters(parameters);
                            } catch (Exception e13) {
                                Logging.m137320w(VideoCaptureCamera1.TAG, "mCamera setParameters Exception: " + e13);
                            }
                        }
                    }
                });
                Rect rect = new Rect();
                RectF rectF2 = new RectF(rectCalculateFocusArea2);
                int width2 = this.mCaptureFormat.getWidth();
                int height2 = this.mCaptureFormat.getHeight();
                VideoCaptureFormat videoCaptureFormat = this.mCaptureFormat;
                RectF rectFSensorToNormalized = CoordinatesTransform.sensorToNormalized(rectF2, width2, height2, videoCaptureFormat.mWidth, videoCaptureFormat.mHeight, false);
                int width3 = this.mRenderView.getWidth();
                int height3 = this.mRenderView.getHeight();
                int width4 = this.mCaptureFormat.getWidth();
                int height4 = this.mCaptureFormat.getHeight();
                int i14 = this.mId;
                RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFSensorToNormalized, width3, height3, width4, height4, i14 == 1, (i14 == 1 ? 1 : -1) * getCameraRotation(), this.mRenderMode);
                if (rectFNormalizedToView == null) {
                    Logging.m137320w(TAG, "failed to translate coordinate from normalized to view!");
                    return -1;
                }
                rectFNormalizedToView.round(rect);
                notifyCameraExposureAreaChanged(rect);
                RectF rectFCameraToNormalized = CoordinatesTransform.cameraToNormalized(new RectF(rectCalculateFocusArea));
                int width5 = this.mRenderView.getWidth();
                int height5 = this.mRenderView.getHeight();
                int width6 = this.mCaptureFormat.getWidth();
                int height6 = this.mCaptureFormat.getHeight();
                int i15 = this.mId;
                RectF rectFNormalizedToView2 = CoordinatesTransform.normalizedToView(rectFCameraToNormalized, width5, height5, width6, height6, i15 == 1, (i15 != 1 ? -1 : 1) * getCameraRotation(), this.mRenderMode);
                if (rectFNormalizedToView2 == null) {
                    Logging.m137320w(TAG, "failed to translate coordinate from normalized to view!");
                    return -1;
                }
                rectFNormalizedToView2.round(rect);
                notifyCameraFocusAreaChanged(rect);
                return 0;
            } catch (Exception e13) {
                Logging.m137320w(TAG, "mCamera.autoFocus Exception: " + e13);
            }
        }
        return -1;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setMirror(boolean z11) {
        if (z11) {
            this.mMirrorMode = this.mInvertDeviceOrientationReadings;
            return 0;
        }
        this.mMirrorMode = !this.mInvertDeviceOrientationReadings;
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setTorchMode(boolean z11) {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return -2;
        }
        List<String> supportedFlashModes = cameraParameters.getSupportedFlashModes();
        if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
            return -1;
        }
        if (z11) {
            cameraParameters.setFlashMode("torch");
        } else {
            cameraParameters.setFlashMode(C37120q0.f137322e);
        }
        this.mCamera.setParameters(cameraParameters);
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setVideoStabilityMode(int i11) {
        String str = TAG;
        Logging.m137320w(str, "setVideoStabilityMode: " + i11);
        if (this.mCamera == null) {
            return -1;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        if (!cameraParameters.isVideoStabilizationSupported()) {
            Logging.m137317e(str, "not supported VideoStability Mode = " + i11);
            return -1;
        }
        if (i11 == 1) {
            cameraParameters.setVideoStabilization(true);
        } else if (i11 == 0) {
            cameraParameters.setVideoStabilization(false);
        }
        try {
            this.mCamera.setParameters(cameraParameters);
            return 0;
        } catch (Exception e11) {
            Logging.m137320w(TAG, "setVideoStabilityMode failed, mode: " + i11 + ", " + e11);
            return -1;
        }
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean startCaptureMaybeAsync() {
        int i11;
        String str = TAG;
        Logging.m137316d(str, "startCaptureMaybeAsync()");
        if (this.mCamera == null) {
            Logging.m137317e(str, "startCaptureAsync: mCamera is null");
            return false;
        }
        this.mPreviewBufferLock.lock();
        try {
            if (this.mIsRunning) {
                return true;
            }
            this.mPreviewBufferLock.unlock();
            if (this.mCaptureToTexture) {
                listenForTextureFrames();
            } else {
                listenForBytebufferFrames();
            }
            try {
                this.mCamera.startPreview();
                if (!this.mIsExposureCompensationStarted && (i11 = this.mCameraExposureCompensation) != 0) {
                    setExposureCompensation(i11);
                }
                boolean z11 = this.mCameraAutoFaceFocus;
                if (z11) {
                    setAutoFaceFocus(z11);
                }
                onFaceDetectionRequestChanged();
                this.mPreviewBufferLock.lock();
                try {
                    onStarted();
                    this.mIsRunning = true;
                    this.mPreviewBufferLock.unlock();
                    if (ContextUtils.getApplicationContext() == null) {
                        Logging.m137320w(str, "context unavailable");
                        return true;
                    }
                    CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
                    if (cameraManager != null) {
                        registerCameraAvailableCallback(cameraManager);
                    }
                    return true;
                } finally {
                }
            } catch (RuntimeException e11) {
                Logging.m137317e(TAG, "startCaptureAsync: Camera.startPreview: " + e11.getMessage());
                return false;
            }
        } finally {
        }
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void stopCaptureAndBlockUntilStopped() {
        String str = TAG;
        Logging.m137316d(str, "stopCaptureAndBlockUntilStopped()");
        unRegisterAvailabilityCallback();
        if (this.mCamera == null) {
            Logging.m137317e(str, "stopCaptureAndBlockUntilStopped: mCamera is null");
            return;
        }
        this.mPreviewBufferLock.lock();
        try {
            if (this.mIsRunning) {
                this.mIsRunning = false;
                this.mPreviewBufferLock.unlock();
                this.mIsExposureCompensationStarted = false;
                safetyStopFaceDetection();
                if (this.mCaptureToTexture) {
                    ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
                    if (iSurfaceTextureHelper != null) {
                        iSurfaceTextureHelper.stopListening();
                    }
                } else {
                    this.mCamera.setPreviewCallbackWithBuffer(null);
                }
                try {
                    this.mCamera.stopPreview();
                } catch (Exception e11) {
                    Logging.m137317e(TAG, "stopPreview got exception:" + e11.toString());
                }
            }
        } finally {
            this.mPreviewBufferLock.unlock();
        }
    }

    public VideoCaptureCamera1(int i11, long j11, boolean z11, boolean z12, int i12, boolean z13, EglBase.Context context, int i13, int i14, int i15, boolean z14, boolean z15, boolean z16, boolean z17) {
        super(i11, j11, z11, z12, i12, z13, context, i13, i14, i15, z14, z15, z16, z17);
        this.mPreviewBufferLock = new ReentrantLock();
        this.mLock = new Object();
        this.mCameraErrorTrigger = false;
        this.mObjectLock = new Object();
    }

    public static int getCaptureApiType(int i11) {
        if (getCameraInfo(i11) == null) {
            return 11;
        }
        return 6;
    }

    @Nullable
    private String getClosestWhiteBalance(int i11, List<String> list) {
        int iAbs;
        int i12 = Integer.MAX_VALUE;
        String strValueAt = null;
        int i13 = 0;
        while (true) {
            SparseArray<String> sparseArray = COLOR_TEMPERATURES_MAP;
            if (i13 < sparseArray.size()) {
                if (list.contains(sparseArray.valueAt(i13)) && (iAbs = Math.abs(i11 - sparseArray.keyAt(i13))) < i12) {
                    strValueAt = sparseArray.valueAt(i13);
                    i12 = iAbs;
                }
                i13++;
            } else {
                return strValueAt;
            }
        }
    }

    @Nullable
    public static String getDeviceId(int i11) {
        return Integer.toString(i11);
    }

    public static int getFacingMode(int i11) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i11);
        if (cameraInfo == null) {
            return 0;
        }
        int i12 = cameraInfo.facing;
        if (i12 != 0) {
            if (i12 != 1) {
                return 0;
            }
            return 1;
        }
        return 2;
    }

    @Nullable
    public static String getName(int i11) {
        String str;
        Camera.CameraInfo cameraInfo = getCameraInfo(i11);
        if (cameraInfo == null) {
            Logging.m137317e(TAG, "getName: " + i11 + " , failed to getCameraInfo.");
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("camera ");
        sb2.append(i11);
        sb2.append(", facing ");
        if (cameraInfo.facing == 1) {
            str = "front";
        } else {
            str = C4504d.f9767u;
        }
        sb2.append(str);
        return sb2.toString();
    }

    private void setPreviewFrameRateMode(Camera.Parameters parameters, int i11, boolean z11) {
        int i12;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        if (supportedPreviewFpsRange != null && supportedPreviewFpsRange.size() != 0) {
            if (supportedPreviewFpsRange.get(0)[0] > 1000) {
                i12 = 1;
            } else {
                i12 = 1000;
            }
            ArrayList arrayList = new ArrayList(supportedPreviewFpsRange.size());
            for (int[] iArr : supportedPreviewFpsRange) {
                arrayList.add(new VideoCapture.FramerateRange(iArr[0] * i12, iArr[1] * i12));
            }
            VideoCapture.FramerateRange framerateRangeFindBestFrameRateRange = VideoCaptureCamera.findBestFrameRateRange(arrayList, i11 * 1000, z11);
            if (framerateRangeFindBestFrameRateRange != null) {
                parameters.setPreviewFpsRange(framerateRangeFindBestFrameRateRange.min / i12, framerateRangeFindBestFrameRateRange.max / i12);
                return;
            }
            return;
        }
        Logging.m137320w(TAG, "allocate: camera don't supported fps first.");
        parameters.setPreviewFrameRate(i11);
    }

    private void setPreviewFrameRateModePQ(Camera.Parameters parameters, int i11) {
        List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
        if (supportedPreviewFrameRates != null && supportedPreviewFrameRates.size() != 0) {
            int iAbs = Math.abs(supportedPreviewFrameRates.get(0).intValue() - i11);
            int iIntValue = supportedPreviewFrameRates.get(0).intValue();
            for (Integer num : supportedPreviewFrameRates) {
                int iAbs2 = Math.abs(num.intValue() - i11);
                if (iAbs2 < iAbs) {
                    iIntValue = num.intValue();
                    iAbs = iAbs2;
                }
            }
            parameters.setPreviewFrameRate(iIntValue);
            Logging.m137316d(TAG, String.format(Locale.US, "allocate: matched (%d x %d) @%d -set- @%d, PQ first", Integer.valueOf(this.mCaptureFormat.mWidth), Integer.valueOf(this.mCaptureFormat.mHeight), Integer.valueOf(i11), Integer.valueOf(iIntValue)));
            return;
        }
        Logging.m137320w(TAG, "allocate: camera don't supported PQ first.");
        setPreviewFrameRateMode(parameters, i11, false);
    }

    private boolean isZoomSupported(Camera.Parameters parameters) {
        if (parameters != null) {
            if (parameters.isZoomSupported()) {
                return true;
            }
            Logging.m137320w(TAG, "camera zoom is not supported!");
        }
        return false;
    }
}
