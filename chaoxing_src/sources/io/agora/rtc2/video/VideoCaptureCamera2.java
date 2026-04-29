package io.agora.rtc2.video;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.alipay.sdk.widget.C4504d;
import com.baidu.platform.comapi.map.NodeType;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.ISurfaceTextureHelper;
import io.agora.base.internal.video.SurfaceTextureHelper;
import io.agora.rtc2.video.VideoCapture;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(23)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoCaptureCamera2 extends VideoCaptureCamera {
    private static final String[] AE_TARGET_FPS_RANGE_BUGGY_DEVICE_LIST = {"Pixel 3", "Pixel 3 XL"};
    static final int ANDROID_CAMERA_HARDWARE_LEVEL_3 = 5;
    static final int ANDROID_CAMERA_HARDWARE_LEVEL_EXTERNAL = 2;
    static final int ANDROID_CAMERA_HARDWARE_LEVEL_FULL = 4;
    static final int ANDROID_CAMERA_HARDWARE_LEVEL_LEGACY = 1;
    static final int ANDROID_CAMERA_HARDWARE_LEVEL_LIMITED = 3;
    static final SparseIntArray ANDROID_CAMERA_HARDWARE_LEVEL_MAP;
    static final int ANDROID_CAMERA_HARDWARE_NOT_SUPPORT = Integer.MIN_VALUE;
    private static final SparseIntArray COLOR_TEMPERATURES_MAP;
    private static final float DEFAULT_VALUE = -1.0f;
    private static int IMAGE_FORMAT = 35;
    private static final String TAG = "VideoCaptureCamera2";
    private static final float ZOOM_UNSUPPORTED_DEFAULT_VALUE = 1.0f;
    private static final long kNanosecondsPer100Microsecond = 100000;
    private static final double kNanosecondsPerSecond = 1.0E9d;
    private Range<Integer> mAeFpsRange;
    private CameraCaptureSession.CaptureCallback mAfCaptureCallback;
    private MeteringRectangle mAreaOfInterest;

    @Nullable
    private CameraDevice mCameraDevice;

    @Nullable
    private String mCameraId;
    private int mCameraState;
    private final Object mCameraStateLock;
    private Handler mCameraThreadHandler;
    private final CameraCaptureSession.CaptureCallback mCaptureCallback;
    private int mColorTemperature;
    private Rect mCropRect;
    private float mCurrentFocusDistance;
    private int mExposureMode;
    private int mFaceDetectMode;
    private boolean mFaceDetectSupported;
    private int mFillLightMode;
    private int mFocusMode;
    private ImageReader mImageReader;
    private final Object mImageReaderLock;
    private int mIso;
    private long mLastExposureTimeNs;
    private float mLastZoomRatio;
    private float mMaxZoom;
    private CaptureRequest.Builder mPreviewRequestBuilder;

    @Nullable
    private CameraCaptureSession mPreviewSession;
    private boolean mRedEyeReduction;
    private Rect mSensorRect;

    @Nullable
    private Surface mSurface;
    private final Object mSwitchLock;
    private ThreadUtils.ThreadChecker mThreadChecker;
    private boolean mTorch;
    private ConditionVariable mWaitForDeviceClosedConditionVariable;
    private ImageReader xiaomiReader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface CameraState {
        public static final int CONFIGURING = 1;
        public static final int EVICTED = 3;
        public static final int OPENING = 0;
        public static final int STARTED = 2;
        public static final int STOPPED = 4;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CrPreviewReaderListener implements ImageReader.OnImageAvailableListener {
        private CrPreviewReaderListener() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            String str;
            StringBuilder sb2;
            String str2;
            StringBuilder sb3;
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            synchronized (VideoCaptureCamera2.this.mImageReaderLock) {
                Image image = null;
                try {
                    try {
                    } catch (Throwable th2) {
                        if (0 == 0) {
                            throw th2;
                        }
                        try {
                            image.close();
                            throw th2;
                        } catch (IllegalArgumentException e11) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "Image Close():" + e11.getMessage());
                            throw th2;
                        } catch (IllegalStateException e12) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "Image Close():" + e12.getMessage());
                            throw th2;
                        }
                    }
                } catch (IllegalArgumentException e13) {
                    Logging.m137317e(VideoCaptureCamera2.TAG, "acquireLatestImage():" + e13.getMessage());
                    if (0 != 0) {
                        try {
                            image.close();
                        } catch (IllegalArgumentException e14) {
                            str2 = VideoCaptureCamera2.TAG;
                            sb3 = new StringBuilder();
                            sb3.append("Image Close():");
                            sb3.append(e14.getMessage());
                            Logging.m137317e(str2, sb3.toString());
                            return;
                        } catch (IllegalStateException e15) {
                            str = VideoCaptureCamera2.TAG;
                            sb2 = new StringBuilder();
                            sb2.append("Image Close():");
                            sb2.append(e15.getMessage());
                            Logging.m137317e(str, sb2.toString());
                            return;
                        }
                    }
                } catch (IllegalStateException e16) {
                    Logging.m137317e(VideoCaptureCamera2.TAG, "acquireLatestImage():" + e16.getMessage());
                    if (0 != 0) {
                        try {
                            image.close();
                        } catch (IllegalArgumentException e17) {
                            str2 = VideoCaptureCamera2.TAG;
                            sb3 = new StringBuilder();
                            sb3.append("Image Close():");
                            sb3.append(e17.getMessage());
                            Logging.m137317e(str2, sb3.toString());
                            return;
                        } catch (IllegalStateException e18) {
                            str = VideoCaptureCamera2.TAG;
                            sb2 = new StringBuilder();
                            sb2.append("Image Close():");
                            sb2.append(e18.getMessage());
                            Logging.m137317e(str, sb2.toString());
                            return;
                        }
                    }
                }
                if (VideoCaptureCamera2.this.mImageReader == null) {
                    return;
                }
                Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                if (imageAcquireLatestImage == null) {
                    VideoCaptureCamera2.this.onFrameDropped(9);
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (IllegalArgumentException e19) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "Image Close():" + e19.getMessage());
                        } catch (IllegalStateException e21) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "Image Close():" + e21.getMessage());
                        }
                    }
                    return;
                }
                if (imageAcquireLatestImage.getFormat() != 35 || imageAcquireLatestImage.getPlanes().length != 3) {
                    Logging.m137317e(VideoCaptureCamera2.TAG, "Unexpected image format: " + imageAcquireLatestImage.getFormat() + " or #planes: " + imageAcquireLatestImage.getPlanes().length);
                    throw new IllegalStateException();
                }
                if (imageReader.getWidth() != imageAcquireLatestImage.getWidth() || imageReader.getHeight() != imageAcquireLatestImage.getHeight()) {
                    Logging.m137317e(VideoCaptureCamera2.TAG, "ImageReader size (" + imageReader.getWidth() + "x" + imageReader.getHeight() + ") did not match Image size (" + imageAcquireLatestImage.getWidth() + "x" + imageAcquireLatestImage.getHeight() + ")");
                    throw new IllegalStateException();
                }
                VideoCaptureCamera2.this.onI420FrameAvailable(imageAcquireLatestImage.getPlanes()[0].getBuffer(), imageAcquireLatestImage.getPlanes()[0].getRowStride(), imageAcquireLatestImage.getPlanes()[1].getBuffer(), imageAcquireLatestImage.getPlanes()[2].getBuffer(), imageAcquireLatestImage.getPlanes()[1].getRowStride(), imageAcquireLatestImage.getPlanes()[1].getPixelStride(), imageAcquireLatestImage.getWidth(), imageAcquireLatestImage.getHeight(), VideoCaptureCamera2.this.getCameraRotation(), imageAcquireLatestImage.getTimestamp());
                try {
                    imageAcquireLatestImage.close();
                } catch (IllegalArgumentException e22) {
                    str2 = VideoCaptureCamera2.TAG;
                    sb3 = new StringBuilder();
                    sb3.append("Image Close():");
                    sb3.append(e22.getMessage());
                    Logging.m137317e(str2, sb3.toString());
                    return;
                } catch (IllegalStateException e23) {
                    str = VideoCaptureCamera2.TAG;
                    sb2 = new StringBuilder();
                    sb2.append("Image Close():");
                    sb2.append(e23.getMessage());
                    Logging.m137317e(str, sb2.toString());
                    return;
                }
                return;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CrPreviewSessionListener extends CameraCaptureSession.StateCallback {
        private CrPreviewSessionListener() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            Logging.m137316d(VideoCaptureCamera2.TAG, "CrPreviewSessionListener.onClosed");
            VideoCaptureCamera2.this.mPreviewSession = null;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            Logging.m137316d(VideoCaptureCamera2.TAG, "CrPreviewSessionListener.onConfigureFailed");
            VideoCaptureCamera2.this.changeCameraStateAndNotify(4);
            VideoCaptureCamera2.this.mPreviewSession = null;
            VideoCaptureCamera2.this.onError(101, "Camera session configuration error");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            boolean z11;
            int i11;
            int i12;
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            Logging.m137316d(VideoCaptureCamera2.TAG, "CrPreviewSessionListener.onConfigured");
            VideoCaptureCamera2.this.mPreviewSession = cameraCaptureSession;
            try {
                if (VideoCaptureCamera2.this.mPreviewRequestBuilder != null) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    videoCaptureCamera2.requestFaceDetection(videoCaptureCamera2.mPreviewRequestBuilder, VideoCaptureCamera2.this.mFaceDetectMode);
                    VideoCaptureCamera2.this.mPreviewSession.setRepeatingRequest(VideoCaptureCamera2.this.mPreviewRequestBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, VideoCaptureCamera2.this.mCameraThreadHandler);
                }
                VideoCaptureCamera2 videoCaptureCamera22 = VideoCaptureCamera2.this;
                if (!videoCaptureCamera22.mIsExposureCompensationStarted && (i12 = videoCaptureCamera22.mCameraExposureCompensation) != 0) {
                    videoCaptureCamera22.setExposureCompensation(i12);
                }
                VideoCaptureCamera2 videoCaptureCamera23 = VideoCaptureCamera2.this;
                if (!videoCaptureCamera23.mIsNoiseReducationStarted && (i11 = videoCaptureCamera23.mCameraNoiseReduction) != 0) {
                    videoCaptureCamera23.setNoiseReductionMode(i11);
                }
                VideoCaptureCamera2 videoCaptureCamera24 = VideoCaptureCamera2.this;
                if (!videoCaptureCamera24.mAutoFaceDetectFocusStarted && (z11 = videoCaptureCamera24.mCameraAutoFaceFocus)) {
                    videoCaptureCamera24.setAutoFaceFocusInternal(z11);
                }
                VideoCaptureCamera2 videoCaptureCamera25 = VideoCaptureCamera2.this;
                if (!videoCaptureCamera25.mIsmCameraFocusStarted) {
                    float[] fArr = videoCaptureCamera25.mCameraFocusPositions;
                    float f11 = fArr[0];
                    if (f11 > 0.0f) {
                        float f12 = fArr[1];
                        if (f12 > 0.0f) {
                            videoCaptureCamera25.setFocus(f11, f12);
                        }
                    }
                }
                VideoCaptureCamera2 videoCaptureCamera26 = VideoCaptureCamera2.this;
                if (!videoCaptureCamera26.mIsmCameraZoomStarted) {
                    float f13 = videoCaptureCamera26.mCameraZoomFactor;
                    if (f13 > 0.0f) {
                        videoCaptureCamera26.setZoom(f13);
                    }
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(2);
                VideoCaptureCamera2.this.onStarted();
            } catch (CameraAccessException e11) {
                Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest: " + e11.getMessage());
                VideoCaptureCamera2.this.onError(102, "Fail to setup capture session");
            } catch (IllegalArgumentException e12) {
                Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest: " + e12.getMessage());
                VideoCaptureCamera2.this.onError(102, "Fail to setup capture session");
            } catch (IllegalStateException e13) {
                Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest: " + e13.getMessage());
                VideoCaptureCamera2.this.onError(102, "Fail to setup capture session");
            } catch (NoClassDefFoundError e14) {
                Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest: " + e14.getMessage());
                VideoCaptureCamera2.this.onError(102, "Fail to setup capture session");
            } catch (SecurityException e15) {
                Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest: " + e15.getMessage());
                VideoCaptureCamera2.this.onError(102, "Fail to setup capture session");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CrStateListener extends CameraDevice.StateCallback {
        public CrStateListener() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            Logging.m137317e(VideoCaptureCamera2.TAG, "cameraDevice was closed unexpectedly");
            if (VideoCaptureCamera2.this.mCameraState == 4 || VideoCaptureCamera2.this.mCameraState == 3) {
                return;
            }
            if (VideoCaptureCamera2.this.mCameraDevice != null) {
                VideoCaptureCamera2.this.mCameraDevice.close();
                VideoCaptureCamera2.this.mCameraDevice = null;
            }
            VideoCaptureCamera2.this.onError(6, "Camera disconnected");
            VideoCaptureCamera2.this.changeCameraStateAndNotify(3);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) {
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            Logging.m137317e(VideoCaptureCamera2.TAG, "cameraDevice encountered an error, code: " + i11);
            int i12 = 4;
            if (VideoCaptureCamera2.this.mCameraState == 4 || VideoCaptureCamera2.this.mCameraState == 3) {
                return;
            }
            if (VideoCaptureCamera2.this.mCameraDevice != null) {
                VideoCaptureCamera2.this.mCameraDevice.close();
                VideoCaptureCamera2.this.mCameraDevice = null;
            }
            VideoCaptureCamera2.this.changeCameraStateAndNotify(3);
            String str = "Camera In Use";
            if (i11 == 1) {
                i12 = 1;
            } else if (i11 == 2) {
                i12 = 2;
            } else if (i11 == 3) {
                str = "Camera disabled";
                i12 = 3;
            } else if (i11 != 4) {
                i12 = 5;
                if (i11 != 5) {
                    i12 = 901;
                    str = "Camera runtime erro";
                } else {
                    str = "Camera service error";
                }
            } else {
                str = "Camera device error";
            }
            VideoCaptureCamera2.this.onError(i12, str);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            Logging.m137316d(VideoCaptureCamera2.TAG, "CameraDevice.StateCallback onOpened");
            VideoCaptureCamera2.this.mCameraDevice = cameraDevice;
            VideoCaptureCamera2.this.mWaitForDeviceClosedConditionVariable.close();
            VideoCaptureCamera2.this.changeCameraStateAndNotify(1);
            VideoCaptureCamera2.this.createPreviewObjectsAndStartPreviewOrFailWith(100);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Logging.m137316d(VideoCaptureCamera2.TAG, "cameraDevice closed");
            if (VideoCaptureCamera2.this.mPreviewSession != null) {
                VideoCaptureCamera2.this.mPreviewSession = null;
            }
            VideoCaptureCamera2.this.mWaitForDeviceClosedConditionVariable.open();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TextureVideoSinkListener implements SurfaceTextureHelper.IVideoCapture {
        private TextureVideoSinkListener() {
        }

        @Override // io.agora.base.internal.video.SurfaceTextureHelper.IVideoCapture
        public void onFrameDropped(int i11) {
            VideoCaptureCamera2.super.onFrameDropped(i11);
        }

        @Override // io.agora.base.internal.video.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            boolean z11;
            VideoFrame.Buffer buffer = videoFrame.getBuffer();
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            if (videoCaptureCamera2.mEnableTextureCopy) {
                buffer = ((SurfaceTextureHelper) videoCaptureCamera2.mSurfaceTextureHelper).textureCopy((VideoFrame.TextureBuffer) videoFrame.getBuffer());
            }
            if (buffer == null) {
                onFrameDropped(9);
                Logging.m137316d(VideoCaptureCamera2.TAG, "TextureVideoSinkListener copy frame error");
                return;
            }
            TextureBuffer textureBuffer = (TextureBuffer) buffer;
            VideoCaptureCamera2 videoCaptureCamera22 = VideoCaptureCamera2.this;
            if (videoCaptureCamera22.mMirrorMode) {
                z11 = videoCaptureCamera22.mInvertDeviceOrientationReadings;
            } else if (!videoCaptureCamera22.mInvertDeviceOrientationReadings) {
                z11 = true;
            } else {
                z11 = false;
            }
            VideoFrame videoFrame2 = new VideoFrame(VideoCapture.createTextureBufferWithModifiedTransformMatrix(textureBuffer, z11, -videoCaptureCamera22.mCameraNativeOrientation), VideoCaptureCamera2.this.getCameraRotation(), videoFrame.getTimestampNs());
            VideoCaptureCamera2.this.attachPerFrameMetaInfos(videoFrame2);
            VideoCaptureCamera2.this.onFrameCaptured(videoFrame2);
            if (VideoCaptureCamera2.this.mEnableTextureCopy) {
                buffer.release();
            }
            videoFrame2.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean createPreviewObjectsAndStartPreview(Surface surface) throws CameraAccessException {
        ImageReader imageReaderNewInstance;
        List<Surface> listAsList;
        boolean z11;
        int i11;
        int i12;
        try {
            int i13 = this.mCameraTemplateType == 0 ? 1 : 3;
            String str = TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("createCaptureRequest templateType: ");
            sb2.append(this.mCameraTemplateType == 0 ? "preview" : "record");
            Logging.m137316d(str, sb2.toString());
            CaptureRequest.Builder builderCreateCaptureRequest = this.mCameraDevice.createCaptureRequest(i13);
            this.mPreviewRequestBuilder = builderCreateCaptureRequest;
            if (builderCreateCaptureRequest == null) {
                Logging.m137317e(str, "mPreviewRequestBuilder error");
                return false;
            }
            builderCreateCaptureRequest.addTarget(surface);
            CaptureRequest.Builder builder = this.mPreviewRequestBuilder;
            CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
            builder.set(key, 1);
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            configureCommonCaptureSettings(this.mPreviewRequestBuilder);
            if (this.mEnableFaceDetection || this.mCameraAutoFaceFocus) {
                this.mPreviewRequestBuilder.set(key, 2);
                this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_SCENE_MODE, 1);
            }
            requestFaceDetection(this.mPreviewRequestBuilder, this.mFaceDetectMode);
            if (!this.mIsExposureCompensationStarted && (i12 = this.mCameraExposureCompensation) != 0) {
                setExposureCompensation(i12);
            }
            if (!this.mIsNoiseReducationStarted && (i11 = this.mCameraNoiseReduction) != 0) {
                setNoiseReductionMode(i11);
            }
            if (!this.mAutoFaceDetectFocusStarted && (z11 = this.mCameraAutoFaceFocus)) {
                setAutoFaceFocusInternal(z11);
            }
            if (!this.mIsmCameraFocusStarted) {
                float[] fArr = this.mCameraFocusPositions;
                float f11 = fArr[0];
                if (f11 > 0.0f) {
                    float f12 = fArr[1];
                    if (f12 > 0.0f) {
                        setFocus(f11, f12);
                    }
                }
            }
            if (!this.mIsmCameraZoomStarted) {
                float f13 = this.mCameraZoomFactor;
                if (f13 > 0.0f) {
                    setZoom(f13);
                }
            }
            if (!this.mCameraExtraSurface) {
                String str2 = Build.MODEL;
                if (str2.equalsIgnoreCase("redmi note 8") || str2.equalsIgnoreCase("redmi note 8 pro")) {
                    synchronized (this.mImageReaderLock) {
                        imageReaderNewInstance = ImageReader.newInstance(this.mCaptureFormat.getWidth(), this.mCaptureFormat.getHeight(), this.mCaptureFormat.getPixelFormat(), 2);
                        this.xiaomiReader = imageReaderNewInstance;
                    }
                    listAsList = Arrays.asList(surface, imageReaderNewInstance.getSurface());
                    Logging.m137317e(str, "createCaptureSession add extra surface.");
                } else {
                    listAsList = Collections.singletonList(surface);
                }
            }
            try {
                this.mCameraDevice.createCaptureSession(listAsList, new CrPreviewSessionListener(), null);
                return true;
            } catch (CameraAccessException e11) {
                Logging.m137317e(TAG, "createCaptureSession: " + e11.getMessage());
                return false;
            } catch (IllegalArgumentException e12) {
                Logging.m137317e(TAG, "createCaptureSession: " + e12.getMessage());
                return false;
            } catch (NoClassDefFoundError e13) {
                Logging.m137317e(TAG, "createCaptureSession: " + e13.getMessage());
                return false;
            } catch (SecurityException e14) {
                Logging.m137317e(TAG, "createCaptureSession: " + e14.getMessage());
                return false;
            }
        } catch (CameraAccessException e15) {
            Logging.m137317e(TAG, "createCaptureRequest: " + e15.getMessage());
            return false;
        } catch (IllegalArgumentException e16) {
            Logging.m137317e(TAG, "createCaptureRequest: " + e16.getMessage());
            return false;
        } catch (SecurityException e17) {
            Logging.m137317e(TAG, "createCaptureRequest: " + e17.getMessage());
            return false;
        }
    }

    private static int findInIntArray(int[] iArr, int i11) {
        for (int i12 = 0; i12 < iArr.length; i12++) {
            if (i11 == iArr[i12]) {
                return i12;
            }
        }
        return -1;
    }

    private static boolean isSupported(int i11, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i12 : iArr) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSupportedFocusMode(CameraCharacteristics cameraCharacteristics, int i11) {
        int[] iArr;
        if (cameraCharacteristics == null || (iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES)) == null) {
            return false;
        }
        for (int i12 : iArr) {
            Logging.m137316d(TAG, "availableFocusModes: " + i12);
            if (i12 == i11) {
                return true;
            }
        }
        Logging.m137316d(TAG, "Auto-focus is not available.");
        return false;
    }

    private boolean isSupportedStability(int i11, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i12 : iArr) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public float getMaxZoom() {
        if (this.mMaxZoom <= 1.0f) {
            this.mMaxZoom = getMaxZoom(getCameraCharacteristics(this.mId));
        }
        return this.mMaxZoom;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean needFallback() {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class StopCaptureTask implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private StopCaptureTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoCaptureCamera2.this.mThreadChecker.checkIsOnValidThread();
            if (VideoCaptureCamera2.this.mCameraDevice == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            VideoCaptureCamera2.this.mCameraDevice.close();
            VideoCaptureCamera2.this.changeCameraStateAndNotify(4);
            VideoCaptureCamera2.this.mCropRect = new Rect();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        COLOR_TEMPERATURES_MAP = sparseIntArray;
        sparseIntArray.append(2850, 2);
        sparseIntArray.append(2950, 4);
        sparseIntArray.append(InterfaceC40426f.f147464P0, 3);
        sparseIntArray.append(4600, 7);
        sparseIntArray.append(5000, 5);
        sparseIntArray.append(NodeType.E_OP_POI, 6);
        sparseIntArray.append(7000, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ANDROID_CAMERA_HARDWARE_LEVEL_MAP = sparseIntArray2;
        int i11 = Build.VERSION.SDK_INT;
        sparseIntArray2.append(2, 1);
        sparseIntArray2.append(0, 3);
        sparseIntArray2.append(1, 4);
        if (i11 >= 28) {
            sparseIntArray2.append(4, 2);
        }
        if (i11 >= 24) {
            sparseIntArray2.append(3, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeCameraStateAndNotify(int i11) {
        Logging.m137316d(TAG, "changeCameraStateAndNotify() " + i11);
        synchronized (this.mCameraStateLock) {
            this.mCameraState = i11;
            this.mCameraStateLock.notifyAll();
        }
    }

    private void configureCommonCaptureSettings(CaptureRequest.Builder builder) throws CameraAccessException {
        int i11;
        int i12;
        this.mThreadChecker.checkIsOnValidThread();
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        int i13 = this.mFocusMode;
        if (i13 == 4) {
            if (isSupportedFocusMode(cameraCharacteristics, 3) && ((i12 = this.mCameraFocusMode) == 2 || i12 == 1)) {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
            } else if (isSupportedFocusMode(cameraCharacteristics, 4) && ((i11 = this.mCameraFocusMode) == 3 || i11 == 1)) {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
            }
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        } else if (i13 == 2) {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 0);
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            builder.set(CaptureRequest.LENS_FOCUS_DISTANCE, Float.valueOf(1.0f / this.mCurrentFocusDistance));
        }
        int i14 = this.mExposureMode;
        if (i14 == 1 || i14 == 2) {
            builder.set(CaptureRequest.CONTROL_AE_MODE, 0);
            long j11 = this.mLastExposureTimeNs;
            if (j11 != 0) {
                builder.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j11 / kNanosecondsPer100Microsecond));
            } else if (cameraCharacteristics != null) {
                Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
                builder.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf((((Long) range.getLower()).longValue() + ((((Long) range.getUpper()).longValue() + ((Long) range.getLower()).longValue()) / 2)) / kNanosecondsPer100Microsecond));
            }
        } else {
            builder.set(CaptureRequest.CONTROL_MODE, 1);
            builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            if (!shouldSkipSettingAeTargetFpsRange()) {
                builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.mAeFpsRange);
            }
        }
        if (this.mTorch) {
            builder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.mExposureMode == 4 ? 1 : 0));
            builder.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            int i15 = this.mFillLightMode;
            if (i15 == 1) {
                builder.set(CaptureRequest.FLASH_MODE, 0);
            } else if (i15 == 2) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.mRedEyeReduction ? 4 : 2));
            } else if (i15 == 3) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 3);
                builder.set(CaptureRequest.FLASH_MODE, 1);
            }
            builder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
        }
        int i16 = this.mColorTemperature;
        if (i16 > 0) {
            int closestWhiteBalance = cameraCharacteristics != null ? getClosestWhiteBalance(i16, (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES)) : -1;
            Logging.m137316d(TAG, String.format(Locale.US, " Color temperature (%d ==> %d)", Integer.valueOf(this.mColorTemperature), Integer.valueOf(closestWhiteBalance)));
            if (closestWhiteBalance != -1) {
                builder.set(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(closestWhiteBalance));
            }
        }
        int[] iArr = cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES) : null;
        if (iArr == null || iArr.length <= 0) {
            Logging.m137316d(TAG, "Camera " + this.mCameraId + " does not support white balance");
        } else {
            Logging.m137316d(TAG, "Camera " + this.mCameraId + " supports white balance, " + Arrays.toString(iArr));
            if (this.mCameraAutoWhiteBalance && isSupported(1, iArr)) {
                builder.set(CaptureRequest.CONTROL_AWB_MODE, 1);
            }
        }
        MeteringRectangle meteringRectangle = this.mAreaOfInterest;
        if (meteringRectangle != null) {
            MeteringRectangle[] meteringRectangleArr = {meteringRectangle};
            Logging.m137316d(TAG, String.format(Locale.US, "Area of interest %s", meteringRectangle.toString()));
            builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
            builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
            builder.set(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr);
        }
        if (!this.mCropRect.isEmpty()) {
            builder.set(CaptureRequest.SCALER_CROP_REGION, this.mCropRect);
        }
        int i17 = this.mIso;
        if (i17 > 0) {
            builder.set(CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i17));
        }
    }

    @Deprecated
    private boolean createBufferPreviewObjectsAndStartPreview() {
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mCameraDevice == null) {
            return false;
        }
        synchronized (this.mImageReaderLock) {
            this.mImageReader = ImageReader.newInstance(this.mCaptureFormat.getWidth(), this.mCaptureFormat.getHeight(), this.mCaptureFormat.getPixelFormat(), 2);
            this.mImageReader.setOnImageAvailableListener(new CrPreviewReaderListener(), this.mCameraThreadHandler);
        }
        return createPreviewObjectsAndStartPreview(this.mImageReader.getSurface());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createPreviewObjectsAndStartPreviewOrFailWith(int i11) {
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mCaptureToTexture) {
            if (createTexturePreviewObjectsAndStartPreview()) {
                return;
            }
        } else if (createBufferPreviewObjectsAndStartPreview()) {
            return;
        }
        changeCameraStateAndNotify(4);
        onError(i11, "Error starting or restarting preview");
    }

    private boolean createTexturePreviewObjectsAndStartPreview() {
        ISurfaceTextureHelper iSurfaceTextureHelper;
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mCameraDevice == null || (iSurfaceTextureHelper = this.mSurfaceTextureHelper) == null) {
            return false;
        }
        iSurfaceTextureHelper.setTextureSize(this.mCaptureFormat.getWidth(), this.mCaptureFormat.getHeight());
        this.mSurface = new Surface(this.mSurfaceTextureHelper.getSurfaceTexture());
        this.mSurfaceTextureHelper.startListening(new TextureVideoSinkListener());
        return createPreviewObjectsAndStartPreview(this.mSurface);
    }

    private Rect cropRegionForZoom(float f11) {
        int iWidth = this.mSensorRect.width() / 2;
        int iHeight = this.mSensorRect.height() / 2;
        int iWidth2 = (int) ((this.mSensorRect.width() * 0.5f) / f11);
        int iHeight2 = (int) ((this.mSensorRect.height() * 0.5f) / f11);
        return new Rect(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static CameraCharacteristics getCameraCharacteristics(int i11) throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (i11 < cameraIdList.length) {
                return cameraManager.getCameraCharacteristics(cameraIdList[i11]);
            }
            Logging.m137317e(TAG, "Invalid camera Id: " + i11);
            return null;
        } catch (CameraAccessException e11) {
            Logging.m137317e(TAG, "getCameraCharacteristics: " + e11.getMessage());
            return null;
        } catch (AssertionError e12) {
            Logging.m137317e(TAG, "getCameraCharacteristics: " + e12.getMessage());
            return null;
        } catch (IllegalArgumentException e13) {
            Logging.m137317e(TAG, "getCameraCharacteristics: " + e13.getMessage());
            return null;
        } catch (Exception e14) {
            Logging.m137317e(TAG, "getCameraCharacteristics: " + e14.getMessage());
            return null;
        }
    }

    @Nullable
    public static List<VideoCaptureFormat> getDeviceSupportedFormats(int i11) throws CameraAccessException {
        Logging.m137316d(TAG, "getDeviceSupportedFormats() " + i11);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        if (cameraCharacteristics == null) {
            return null;
        }
        return getFormatsFromParemeters(cameraCharacteristics, IMAGE_FORMAT);
    }

    @NonNull
    private static List<VideoCaptureFormat> getFormatsFromParemeters(@NonNull CameraCharacteristics cameraCharacteristics, int i11) {
        boolean z11;
        Size[] outputSizes;
        double d11;
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                z11 = false;
                break;
            }
            z11 = true;
            if (iArr[i12] == 1) {
                break;
            }
            i12++;
        }
        ArrayList arrayList = new ArrayList();
        try {
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            for (int i13 : streamConfigurationMap.getOutputFormats()) {
                if (i13 == i11 && (outputSizes = streamConfigurationMap.getOutputSizes(i13)) != null) {
                    for (Size size : outputSizes) {
                        if (!VideoCaptureCamera.shouldExcludeSize(size.getWidth(), size.getHeight())) {
                            if (z11) {
                                long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(i13, size);
                                if (outputMinFrameDuration == 0) {
                                    d11 = 30;
                                    arrayList.add(new VideoCaptureFormat(size.getWidth(), size.getHeight(), (int) d11, i13));
                                } else {
                                    d11 = kNanosecondsPerSecond / outputMinFrameDuration;
                                    arrayList.add(new VideoCaptureFormat(size.getWidth(), size.getHeight(), (int) d11, i13));
                                }
                            } else {
                                d11 = 30;
                                arrayList.add(new VideoCaptureFormat(size.getWidth(), size.getHeight(), (int) d11, i13));
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e11) {
            Logging.m137318e(TAG, "Unable to catch device supported video formats: ", e11);
            return arrayList;
        }
    }

    public static int getNumberOfCameras() {
        try {
            CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
            if (cameraManager == null) {
                return 0;
            }
            try {
                return cameraManager.getCameraIdList().length;
            } catch (CameraAccessException e11) {
                Logging.m137317e(TAG, "getNumberOfCameras: getCameraIdList(): " + e11.getMessage());
                return 0;
            } catch (AssertionError e12) {
                Logging.m137317e(TAG, "getNumberOfCameras: getCameraIdList(): " + e12.getMessage());
                return 0;
            } catch (SecurityException e13) {
                Logging.m137317e(TAG, "getNumberOfCameras: getCameraIdList(): " + e13.getMessage());
                return 0;
            }
        } catch (IllegalArgumentException e14) {
            Logging.m137317e(TAG, "getSystemService(Context.CAMERA_SERVICE): " + e14.getMessage());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFaceDetection(CaptureRequest.Builder builder, int i11) {
        if (builder == null) {
            Logging.m137317e(TAG, "face detect requestBuilder error");
            return;
        }
        if (!this.mFaceDetectSupported) {
            Logging.m137320w(TAG, "face detect not supported");
            return;
        }
        if (this.mPreviewSession == null) {
            Logging.m137320w(TAG, "face detect not ready");
            return;
        }
        if (this.mEnableAutoFaceFocus || this.mEnableFaceDetection) {
            if (i11 == 0 || this.mIsFaceDetectionStarted) {
                if (i11 == 0) {
                    this.mIsFaceDetectionStarted = false;
                    Logging.m137316d(TAG, "requestFaceDetection = 0");
                    this.mPreviewRequestBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                    this.mPerFrameFaceDetectionInfoQueue.clear();
                    return;
                }
                return;
            }
            this.mIsFaceDetectionStarted = true;
            Logging.m137316d(TAG, "requestFaceDetection = " + i11);
            builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoFaceFocusInternal(boolean z11) throws CameraAccessException {
        CaptureRequest.Builder builder;
        synchronized (this.mSwitchLock) {
            try {
                if (this.mPreviewSession != null && (builder = this.mPreviewRequestBuilder) != null) {
                    if (this.mAutoFaceDetectFocusStarted && this.mEnableAutoFaceFocus == z11) {
                        return;
                    }
                    this.mEnableAutoFaceFocus = z11;
                    if (!this.mFaceDetectSupported) {
                        Logging.m137320w(TAG, "face detect not supported");
                        return;
                    }
                    if (this.mCameraThreadHandler != null) {
                        if (z11) {
                            if (!this.mIsFaceDetectionStarted) {
                                this.mIsFaceDetectionStarted = true;
                                builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                            }
                        } else if (this.mEnableFaceDetection) {
                            Logging.m137320w(TAG, "face detect did not turn off due to faceDistance on");
                            return;
                        } else {
                            this.mIsFaceDetectionStarted = false;
                            builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                            this.mPerFrameFaceDetectionInfoQueue.clear();
                        }
                        if (this.mPreviewSession != null) {
                            try {
                                Logging.m137316d(TAG, "setAutoFaceFocusInternal: " + z11 + " mode: " + this.mFaceDetectMode);
                                this.mAutoFaceDetectFocusStarted = true;
                                this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                                return;
                            } catch (CameraAccessException e11) {
                                ThrowableExtension.printStackTrace(e11);
                                return;
                            } catch (IllegalArgumentException e12) {
                                ThrowableExtension.printStackTrace(e12);
                                return;
                            } catch (IllegalStateException e13) {
                                ThrowableExtension.printStackTrace(e13);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                Logging.m137316d(TAG, "setAutoFaceFocusInternal mPreviewRequestBuilder return.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFaceDetectionInternal(boolean z11) throws CameraAccessException {
        CaptureRequest.Builder builder;
        if (this.mEnableFaceDetection == z11) {
            Logging.m137320w(TAG, "face detect no change");
            return;
        }
        this.mEnableFaceDetection = z11;
        if (!this.mFaceDetectSupported) {
            Logging.m137320w(TAG, "face detect not supported");
            return;
        }
        if (this.mPreviewSession == null) {
            Logging.m137320w(TAG, "face detect not ready");
            return;
        }
        if (this.mCameraThreadHandler == null || (builder = this.mPreviewRequestBuilder) == null) {
            return;
        }
        if (z11) {
            if (!this.mIsFaceDetectionStarted) {
                this.mIsFaceDetectionStarted = true;
                builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
            }
        } else if (this.mEnableAutoFaceFocus) {
            Logging.m137320w(TAG, "face detect did not turn off due to autoFocus on");
            return;
        } else {
            this.mIsFaceDetectionStarted = false;
            builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
            this.mPerFrameFaceDetectionInfoQueue.clear();
        }
        if (this.mPreviewSession != null) {
            try {
                Logging.m137316d(TAG, "setFaceDetectionInternal = " + z11 + " ,mode: " + this.mFaceDetectMode);
                this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
            } catch (CameraAccessException e11) {
                ThrowableExtension.printStackTrace(e11);
            } catch (IllegalArgumentException e12) {
                ThrowableExtension.printStackTrace(e12);
            } catch (IllegalStateException e13) {
                ThrowableExtension.printStackTrace(e13);
            } catch (NoClassDefFoundError e14) {
                ThrowableExtension.printStackTrace(e14);
            }
        }
    }

    private static boolean shouldSkipSettingAeTargetFpsRange() {
        for (String str : AE_TARGET_FPS_RANGE_BUGGY_DEVICE_LIST) {
            if (str.contentEquals(Build.MODEL)) {
                return true;
            }
        }
        return false;
    }

    private int toCamera2EdgeEnhanceMode(int i11) {
        if (i11 < 0 || i11 > 3) {
            return 0;
        }
        return i11;
    }

    private int toCamera2VideoStabilityMode(int i11) {
        if (i11 < 0 || i11 > 1) {
            return 0;
        }
        return i11;
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean allocate(@NonNull VideoCaptureFormat videoCaptureFormat) throws CameraAccessException {
        String str = TAG;
        Logging.m137316d(str, String.format(Locale.US, "allocate: requested (%d x %d) @%dfps", Integer.valueOf(videoCaptureFormat.getWidth()), Integer.valueOf(videoCaptureFormat.getHeight()), Integer.valueOf(videoCaptureFormat.getFramerate())));
        synchronized (this.mCameraStateLock) {
            int i11 = this.mCameraState;
            if (i11 != 0 && i11 != 1) {
                CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
                if (cameraCharacteristics == null) {
                    Logging.m137317e(str, "failed to getCameraCharacteristics.");
                    return false;
                }
                List<VideoCaptureFormat> formatsFromParemeters = getFormatsFromParemeters(cameraCharacteristics, IMAGE_FORMAT);
                Logging.m137316d(str, "format list: " + Arrays.toString(formatsFromParemeters.toArray()));
                VideoCaptureFormat videoCaptureFormatFindBestMatchedCapability = VideoCapture.FindBestMatchedCapability(formatsFromParemeters, videoCaptureFormat);
                this.mCaptureFormat = videoCaptureFormatFindBestMatchedCapability;
                if (videoCaptureFormatFindBestMatchedCapability == null) {
                    Logging.m137317e(str, "failed to match capability");
                    return false;
                }
                List<Range> listAsList = Arrays.asList((Object[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
                Logging.m137316d(str, "fpsRanges: " + Arrays.toString(listAsList.toArray()));
                if (listAsList.isEmpty()) {
                    Logging.m137317e(str, "No supported framerate ranges.");
                    return false;
                }
                ArrayList arrayList = new ArrayList(listAsList.size());
                int i12 = ((Integer) ((Range) listAsList.get(0)).getUpper()).intValue() > 1000 ? 1 : 1000;
                for (Range range : listAsList) {
                    arrayList.add(new VideoCapture.FramerateRange(((Integer) range.getLower()).intValue() * i12, ((Integer) range.getUpper()).intValue() * i12));
                }
                VideoCapture.FramerateRange framerateRangeFindBestFrameRateRange = VideoCaptureCamera.findBestFrameRateRange(arrayList, this.mCaptureFormat.getFramerate() * 1000, this.mPQFirst);
                if (framerateRangeFindBestFrameRateRange == null) {
                    Logging.m137317e(TAG, "No matched framerate ranges.");
                    return false;
                }
                this.mAeFpsRange = new Range<>(Integer.valueOf(framerateRangeFindBestFrameRateRange.min / i12), Integer.valueOf(framerateRangeFindBestFrameRateRange.max / i12));
                Logging.m137316d(TAG, String.format(Locale.US, "allocate: matched (%d x %d) @[%d - %d]", Integer.valueOf(this.mCaptureFormat.mWidth), Integer.valueOf(this.mCaptureFormat.mHeight), this.mAeFpsRange.getLower(), this.mAeFpsRange.getUpper()));
                this.mCameraNativeOrientation = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                this.mInvertDeviceOrientationReadings = ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 1;
                int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
                if (iArr != null && iArr.length > 1 && num != null && num.intValue() > 0) {
                    this.mFaceDetectSupported = true;
                    int i13 = 0;
                    for (int i14 : iArr) {
                        i13 += i14;
                    }
                    if (i13 % 2 != 0) {
                        this.mFaceDetectMode = 1;
                    } else {
                        this.mFaceDetectMode = 2;
                    }
                }
                Logging.m137316d(TAG, "allocate() face detection: " + this.mFaceDetectMode + " " + num + " " + this.mFaceDetectSupported);
                return true;
            }
            Logging.m137317e(str, "allocate() invoked while Camera is busy opening/configuring.");
            return false;
        }
    }

    public Rect clampFace(Rect rect) {
        int iClamp = CoordinatesTransform.clamp(rect.left, 0, rect.right);
        int iClamp2 = CoordinatesTransform.clamp(rect.top, 0, rect.bottom);
        int i11 = rect.right;
        int iClamp3 = CoordinatesTransform.clamp(i11, 0, i11);
        int i12 = rect.bottom;
        return new Rect(iClamp, iClamp2, iClamp3, CoordinatesTransform.clamp(i12, 0, i12));
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void deallocate() {
        Logging.m137316d(TAG, "deallocate()");
    }

    public void finalize() {
        Handler handler = this.mCameraThreadHandler;
        if (handler != null) {
            handler.getLooper().quitSafely();
            this.mCameraThreadHandler = null;
        }
    }

    @VisibleForTesting
    public Handler getCameraThreadHandler() {
        return this.mCameraThreadHandler;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isCameraExposureSupported() throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Rational rational = (Rational) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
        Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        if (range != null && rational != null) {
            int iIntValue = ((Integer) range.getUpper()).intValue();
            int iIntValue2 = ((Integer) range.getLower()).intValue();
            Logging.m137316d(TAG, "isCameraExposureSupported compensation min: " + iIntValue2 + " max: " + iIntValue);
            if (iIntValue2 < 0 && iIntValue > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isExposureSupported() throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i11 = 0; i11 < iArr.length; i11++) {
                Logging.m137316d(TAG, "isExposureSupported AE mode = " + iArr[i11]);
                if (1 == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isFaceDetectSupported() throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
        int iIntValue = num == null ? 0 : num.intValue();
        Logging.m137316d(TAG, "face dedect, numDetectedFaces: " + iIntValue);
        return iIntValue > 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isFocusSupported() throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (1 == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isTorchSupported() throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isZoomSupported() {
        if (this.mMaxZoom > 1.0f) {
            return true;
        }
        float maxZoom = getMaxZoom(getCameraCharacteristics(this.mId));
        this.mMaxZoom = maxZoom;
        return maxZoom > 1.0f;
    }

    @Override // io.agora.rtc2.video.VideoCaptureCamera
    public void onCameraAvailable(String str) {
        String str2 = TAG;
        Logging.m137316d(str2, "onCameraAvailable " + str + " mCameraId: " + this.mCameraId);
        if (str.equals(this.mCameraId)) {
            synchronized (this.mCameraStateLock) {
                try {
                    if (this.mCameraState == 3) {
                        onAvailable(0);
                        return;
                    }
                    Logging.m137316d(str2, "onCameraAvailable, Wrong state " + this.mCameraState);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // io.agora.rtc2.video.VideoCaptureCamera
    public void onCameraUnavailable(String str) {
        if (str.equals(this.mCameraId)) {
            synchronized (this.mCameraStateLock) {
                try {
                    if (this.mCameraState == 3) {
                        onAvailable(1);
                        return;
                    }
                    Logging.m137316d(TAG, "onCameraUnavailable, Wrong state " + this.mCameraState);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setAutoFaceFocus(final boolean z11) {
        this.mCameraThreadHandler.post(new Runnable() { // from class: io.agora.rtc2.video.VideoCaptureCamera2.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws CameraAccessException {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoCaptureCamera2.this.setAutoFaceFocusInternal(z11);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return 0;
    }

    @VisibleForTesting
    public void setCameraThreadHandler() {
        HandlerThread handlerThread = new HandlerThread("VideoCaptureCamera2_CameraThread");
        handlerThread.start();
        this.mCameraThreadHandler = new Handler(handlerThread.getLooper());
        this.mThreadChecker = new ThreadUtils.ThreadChecker(handlerThread);
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setExposure(float f11, float f12) throws CameraAccessException {
        String str = TAG;
        Logging.m137316d(str, "setExposure called camera api2");
        if (f11 < 0.0f || f11 > this.mRenderView.getWidth() || f12 < 0.0f || f12 > this.mRenderView.getHeight()) {
            Logging.m137317e(str, "set exposure unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewRequestBuilder;
        if (builder == null) {
            Logging.m137320w(str, "setExposure mPreviewBuilder is null");
            return -1;
        }
        Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            return -1;
        }
        RectF rectF = new RectF(f11, f12, f11, f12);
        int width = this.mRenderView.getWidth();
        int height = this.mRenderView.getHeight();
        VideoCaptureFormat videoCaptureFormat = this.mCaptureFormat;
        int i11 = videoCaptureFormat.mWidth;
        int i12 = videoCaptureFormat.mHeight;
        int i13 = this.mId;
        RectF rectFViewToNormalized = CoordinatesTransform.viewToNormalized(rectF, width, height, i11, i12, i13 == 1, (i13 == 1 ? 1 : -1) * getCameraRotation(), this.mRenderMode);
        if (rectFViewToNormalized == null) {
            Logging.m137316d(str, "setExposure coordinate " + f11 + " - " + f12 + " out of image bounds!!");
            return -1;
        }
        float f13 = rectFViewToNormalized.left;
        float f14 = rectFViewToNormalized.top;
        RectF rectF2 = new RectF();
        rectF2.left = CoordinatesTransform.clamp(f13 - 0.05f, 0.0f, 1.0f);
        rectF2.right = CoordinatesTransform.clamp(f13 + 0.05f, 0.0f, 1.0f);
        rectF2.top = CoordinatesTransform.clamp(f14 - 0.05f, 0.0f, 1.0f);
        rectF2.bottom = CoordinatesTransform.clamp(f14 + 0.05f, 0.0f, 1.0f);
        VideoCaptureFormat videoCaptureFormat2 = this.mCaptureFormat;
        RectF rectFNormalizedToSensor = CoordinatesTransform.normalizedToSensor(rectF2, videoCaptureFormat2.mWidth, videoCaptureFormat2.mHeight, rect.width(), rect.height(), (this.mId == 1 ? 1 : -1) * getCameraRotation(), true);
        if (rectFNormalizedToSensor == null) {
            Logging.m137320w(str, "Failed to translate input coordinate");
            return -1;
        }
        Rect rect2 = new Rect();
        if (rectFNormalizedToSensor.width() == 0.0f || rectFNormalizedToSensor.height() == 0.0f) {
            rect2 = new Rect(0, 0, 0, 0);
        } else {
            rectFNormalizedToSensor.round(rect2);
        }
        this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        CameraCaptureSession cameraCaptureSession = this.mPreviewSession;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), null, null);
            } catch (CameraAccessException e11) {
                ThrowableExtension.printStackTrace(e11);
                return -1;
            } catch (IllegalArgumentException e12) {
                ThrowableExtension.printStackTrace(e12);
                return -1;
            } catch (IllegalStateException e13) {
                ThrowableExtension.printStackTrace(e13);
                return -1;
            }
        }
        RectF rectF3 = new RectF(rect2.left, rect2.top, rect2.right, rect2.bottom);
        int iWidth = rect.width();
        int iHeight = rect.height();
        VideoCaptureFormat videoCaptureFormat3 = this.mCaptureFormat;
        RectF rectFSensorToNormalized = CoordinatesTransform.sensorToNormalized(rectF3, iWidth, iHeight, videoCaptureFormat3.mWidth, videoCaptureFormat3.mHeight, true);
        int width2 = this.mRenderView.getWidth();
        int height2 = this.mRenderView.getHeight();
        int width3 = this.mCaptureFormat.getWidth();
        int height3 = this.mCaptureFormat.getHeight();
        int i14 = this.mId;
        RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFSensorToNormalized, width2, height2, width3, height3, i14 == 1, (i14 == 1 ? 1 : -1) * getCameraRotation(), this.mRenderMode);
        if (rectFNormalizedToView == null) {
            Logging.m137320w(str, "Failed to translate coordinate from normalized to view!!");
            return -1;
        }
        rectFNormalizedToView.round(rect2);
        notifyCameraExposureAreaChanged(rect2);
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setExposureCompensation(int i11) throws CameraAccessException {
        CaptureRequest.Builder builder;
        synchronized (this.mSwitchLock) {
            try {
                CameraCaptureSession cameraCaptureSession = this.mPreviewSession;
                if (cameraCaptureSession != null && (builder = this.mPreviewRequestBuilder) != null) {
                    if (this.mIsExposureCompensationStarted && this.mCameraExposureCompensation == i11) {
                        return 0;
                    }
                    this.mCameraExposureCompensation = i11;
                    if (cameraCaptureSession == null || builder == null) {
                        this.mCameraExposureCompensation = i11;
                        return 0;
                    }
                    this.mCameraExposureCompensation = i11;
                    String str = TAG;
                    Logging.m137316d(str, "setExposureCompensation:" + i11);
                    CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
                    if (cameraCharacteristics == null) {
                        return -1;
                    }
                    Rational rational = (Rational) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
                    Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                    if (range != null && rational != null) {
                        int iIntValue = ((Integer) range.getUpper()).intValue();
                        int iIntValue2 = ((Integer) range.getLower()).intValue();
                        Logging.m137316d(str, "compensation step=" + rational + ", min=" + iIntValue2 + ", max=" + iIntValue);
                        if (i11 > iIntValue) {
                            i11 = iIntValue;
                        }
                        if (i11 >= iIntValue2) {
                            iIntValue2 = i11;
                        }
                        if (this.mPreviewSession != null) {
                            try {
                                this.mIsExposureCompensationStarted = true;
                                this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iIntValue2));
                                this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                                return 0;
                            } catch (CameraAccessException e11) {
                                ThrowableExtension.printStackTrace(e11);
                            } catch (IllegalArgumentException e12) {
                                ThrowableExtension.printStackTrace(e12);
                            } catch (IllegalStateException e13) {
                                ThrowableExtension.printStackTrace(e13);
                            } catch (NoClassDefFoundError e14) {
                                ThrowableExtension.printStackTrace(e14);
                            }
                        }
                    }
                    return -1;
                }
                this.mCameraExposureCompensation = i11;
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setFaceDetection(final boolean z11) {
        this.mCameraThreadHandler.post(new Runnable() { // from class: io.agora.rtc2.video.VideoCaptureCamera2.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws CameraAccessException {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoCaptureCamera2.this.setFaceDetectionInternal(z11);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return 0;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setFocus(float f11, float f12) throws CameraAccessException {
        synchronized (this.mSwitchLock) {
            try {
                if (this.mPreviewSession != null && this.mPreviewRequestBuilder != null && this.mRenderView.getWidth() != 0 && this.mRenderView.getHeight() != 0) {
                    if (this.mIsmCameraFocusStarted && Math.abs(this.mCameraFocusPositions[0] - f11) < 0.1d && Math.abs(this.mCameraFocusPositions[1] - f12) < 0.1d) {
                        return 0;
                    }
                    float[] fArr = this.mCameraFocusPositions;
                    fArr[0] = f11;
                    fArr[1] = f12;
                    String str = TAG;
                    Logging.m137316d(str, "setFocus " + f11 + " - " + f12);
                    if (f11 < 0.0f || f11 > this.mRenderView.getWidth() || f12 < 0.0f || f12 > this.mRenderView.getHeight()) {
                        Logging.m137317e(str, "set focus unreasonable inputs");
                        return -1;
                    }
                    CaptureRequest.Builder builder = this.mPreviewRequestBuilder;
                    if (builder == null) {
                        Logging.m137316d(str, "setFocus mPreviewRequestBuilder is null");
                        return -1;
                    }
                    Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
                    if (rect == null) {
                        return -1;
                    }
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    RectF rectF = new RectF(f11, f12, f11, f12);
                    int width = this.mRenderView.getWidth();
                    int height = this.mRenderView.getHeight();
                    VideoCaptureFormat videoCaptureFormat = this.mCaptureFormat;
                    int i11 = videoCaptureFormat.mWidth;
                    int i12 = videoCaptureFormat.mHeight;
                    int i13 = this.mId;
                    RectF rectFViewToNormalized = CoordinatesTransform.viewToNormalized(rectF, width, height, i11, i12, i13 == 1, (i13 == 1 ? 1 : -1) * getCameraRotation(), this.mRenderMode);
                    if (rectFViewToNormalized == null) {
                        Logging.m137316d(str, "setFocus coordinate " + f11 + " - " + f12 + " out of image bounds!!");
                        return -1;
                    }
                    float f13 = rectFViewToNormalized.left;
                    float f14 = rectFViewToNormalized.top;
                    RectF rectF2 = new RectF();
                    rectF2.left = CoordinatesTransform.clamp(f13 - 0.05f, 0.0f, 1.0f);
                    rectF2.right = CoordinatesTransform.clamp(f13 + 0.05f, 0.0f, 1.0f);
                    rectF2.top = CoordinatesTransform.clamp(f14 - 0.05f, 0.0f, 1.0f);
                    rectF2.bottom = CoordinatesTransform.clamp(f14 + 0.05f, 0.0f, 1.0f);
                    VideoCaptureFormat videoCaptureFormat2 = this.mCaptureFormat;
                    RectF rectFNormalizedToSensor = CoordinatesTransform.normalizedToSensor(rectF2, videoCaptureFormat2.mWidth, videoCaptureFormat2.mHeight, iWidth, iHeight, (this.mId == 1 ? 1 : -1) * getCameraRotation(), true);
                    if (rectFNormalizedToSensor == null) {
                        Logging.m137320w(str, "Failed to translate input coordinate");
                        return -1;
                    }
                    Rect rect2 = new Rect();
                    if (rectFNormalizedToSensor.width() == 0.0f || rectFNormalizedToSensor.height() == 0.0f) {
                        rect2 = new Rect(0, 0, 0, 0);
                    } else {
                        rectFNormalizedToSensor.round(rect2);
                    }
                    this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
                    this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
                    this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                    this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                    this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                    if (this.mCameraThreadHandler != null) {
                        CameraCaptureSession cameraCaptureSession = this.mPreviewSession;
                        if (cameraCaptureSession != null) {
                            try {
                                this.mIsmCameraFocusStarted = true;
                                cameraCaptureSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mAfCaptureCallback, this.mCameraThreadHandler);
                            } catch (CameraAccessException e11) {
                                ThrowableExtension.printStackTrace(e11);
                                return -1;
                            } catch (IllegalArgumentException e12) {
                                ThrowableExtension.printStackTrace(e12);
                                return -1;
                            } catch (IllegalStateException e13) {
                                ThrowableExtension.printStackTrace(e13);
                                return -1;
                            }
                        }
                        VideoCaptureFormat videoCaptureFormat3 = this.mCaptureFormat;
                        RectF rectFSensorToNormalized = CoordinatesTransform.sensorToNormalized(rectFNormalizedToSensor, iWidth, iHeight, videoCaptureFormat3.mWidth, videoCaptureFormat3.mHeight, true);
                        int width2 = this.mRenderView.getWidth();
                        int height2 = this.mRenderView.getHeight();
                        int width3 = this.mCaptureFormat.getWidth();
                        int height3 = this.mCaptureFormat.getHeight();
                        int i14 = this.mId;
                        RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFSensorToNormalized, width2, height2, width3, height3, i14 == 1, (i14 != 1 ? -1 : 1) * getCameraRotation(), this.mRenderMode);
                        if (rectFNormalizedToView == null) {
                            Logging.m137320w(str, "Failed to translate coordinate from normalized to view!!");
                            return -1;
                        }
                        rectFNormalizedToView.round(rect2);
                        notifyCameraFocusAreaChanged(rect2);
                    }
                    return 0;
                }
                float[] fArr2 = this.mCameraFocusPositions;
                fArr2[0] = f11;
                fArr2[1] = f12;
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setMirror(boolean z11) {
        this.mMirrorMode = z11;
        return 0;
    }

    public int setNoiseReductionMode(int i11) throws CameraAccessException {
        synchronized (this.mSwitchLock) {
            try {
                if (this.mPreviewSession != null && this.mPreviewRequestBuilder != null) {
                    if (this.mIsNoiseReducationStarted && this.mCameraNoiseReduction == i11) {
                        return -1;
                    }
                    this.mCameraNoiseReductionMode = i11;
                    this.mCameraNoiseReduction = i11;
                    CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
                    if (cameraCharacteristics == null) {
                        return -1;
                    }
                    if (i11 < 0 || i11 > 4) {
                        i11 = 0;
                    }
                    int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES);
                    if (isSupported(i11, iArr)) {
                        if (this.mPreviewSession != null) {
                            try {
                                Logging.m137316d(TAG, "setNoiseReductionMode = " + i11);
                                this.mIsNoiseReducationStarted = true;
                                this.mPreviewRequestBuilder.set(CaptureRequest.NOISE_REDUCTION_MODE, Integer.valueOf(i11));
                                this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                                return 0;
                            } catch (CameraAccessException e11) {
                                ThrowableExtension.printStackTrace(e11);
                            } catch (IllegalArgumentException e12) {
                                ThrowableExtension.printStackTrace(e12);
                            } catch (IllegalStateException e13) {
                                ThrowableExtension.printStackTrace(e13);
                            }
                        }
                    } else if (i11 == 2 && isSupported(1, iArr) && this.mPreviewSession != null) {
                        try {
                            this.mCameraNoiseReduction = 1;
                            Logging.m137316d(TAG, "setNoiseReductionMode = " + i11 + " ,by fallback.");
                            this.mIsNoiseReducationStarted = true;
                            this.mPreviewRequestBuilder.set(CaptureRequest.NOISE_REDUCTION_MODE, Integer.valueOf(this.mCameraNoiseReduction));
                            this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                            return 0;
                        } catch (CameraAccessException e14) {
                            ThrowableExtension.printStackTrace(e14);
                        } catch (IllegalArgumentException e15) {
                            ThrowableExtension.printStackTrace(e15);
                        } catch (IllegalStateException e16) {
                            ThrowableExtension.printStackTrace(e16);
                        }
                    }
                    return -1;
                }
                this.mCameraNoiseReductionMode = i11;
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setTorchMode(boolean z11) throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return -1;
        }
        if (this.mPreviewRequestBuilder == null) {
            Logging.m137320w(TAG, "warning mPreviewRequestBuilder is null");
            return -1;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null ? false : bool.booleanValue()) {
            if (z11) {
                this.mPreviewRequestBuilder.set(CaptureRequest.FLASH_MODE, 2);
            } else {
                this.mPreviewRequestBuilder.set(CaptureRequest.FLASH_MODE, 0);
            }
            CameraCaptureSession cameraCaptureSession = this.mPreviewSession;
            if (cameraCaptureSession != null) {
                try {
                    cameraCaptureSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), null, this.mCameraThreadHandler);
                    this.mTorch = z11;
                    return 0;
                } catch (CameraAccessException e11) {
                    ThrowableExtension.printStackTrace(e11);
                } catch (IllegalArgumentException e12) {
                    ThrowableExtension.printStackTrace(e12);
                } catch (IllegalStateException e13) {
                    ThrowableExtension.printStackTrace(e13);
                }
            }
        } else {
            Logging.m137320w(TAG, "flash is not supported");
        }
        return -1;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setVideoEdgeMode(int i11) throws CameraAccessException {
        if (this.mPreviewRequestBuilder == null) {
            Logging.m137316d(TAG, "setVideoEdgeMode mPreviewRequestBuilder return.");
            return -1;
        }
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (isSupported(toCamera2EdgeEnhanceMode(i11), (int[]) cameraCharacteristics.get(CameraCharacteristics.EDGE_AVAILABLE_EDGE_MODES)) && this.mPreviewSession != null) {
            try {
                Logging.m137316d(TAG, "setVideoEdgeMode = " + i11);
                this.mPreviewRequestBuilder.set(CaptureRequest.EDGE_MODE, Integer.valueOf(i11));
                this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                return 0;
            } catch (CameraAccessException e11) {
                ThrowableExtension.printStackTrace(e11);
            } catch (IllegalStateException e12) {
                ThrowableExtension.printStackTrace(e12);
            }
        }
        Logging.m137317e(TAG, "not supported VideoEdge Mode = " + i11);
        return -1;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setVideoStabilityMode(int i11) throws CameraAccessException {
        if (this.mPreviewRequestBuilder == null) {
            Logging.m137316d(TAG, "setVideoStabilityMode mPreviewRequestBuilder return.");
            return -1;
        }
        int camera2VideoStabilityMode = toCamera2VideoStabilityMode(i11);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (isSupportedStability(camera2VideoStabilityMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) && this.mPreviewSession != null) {
            try {
                Logging.m137316d(TAG, "setVideoStabilityMode = " + i11);
                this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(camera2VideoStabilityMode));
                this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                return 0;
            } catch (CameraAccessException e11) {
                ThrowableExtension.printStackTrace(e11);
            } catch (IllegalStateException e12) {
                ThrowableExtension.printStackTrace(e12);
            }
        }
        Logging.m137317e(TAG, "not supported VideoStability Mode = " + i11);
        return -1;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public int setZoom(float f11) throws CameraAccessException {
        synchronized (this.mSwitchLock) {
            try {
                if (this.mPreviewSession != null && this.mPreviewRequestBuilder != null) {
                    if (this.mIsmCameraZoomStarted && Math.abs(this.mCameraZoomFactor - f11) < 0.1d) {
                        return 0;
                    }
                    this.mCameraZoomFactor = f11;
                    String str = TAG;
                    Logging.m137316d(str, "setCameraZoom api2 called zoomValue =" + f11);
                    if (this.mPreviewRequestBuilder == null) {
                        Logging.m137316d(str, "setZoom mPreviewRequestBuilder is null");
                        return -1;
                    }
                    if (this.mSensorRect == null) {
                        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
                        if (cameraCharacteristics == null) {
                            Logging.m137320w(str, "warning cameraCharacteristics is null");
                            return -1;
                        }
                        this.mSensorRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                        this.mMaxZoom = getMaxZoom(cameraCharacteristics);
                    }
                    if (Math.abs(this.mMaxZoom - 1.0f) < 0.001f) {
                        Logging.m137320w(str, "Camera " + this.mId + " does not support camera zoom");
                        return -1;
                    }
                    if (f11 < 1.0f || f11 > this.mMaxZoom || f11 == this.mLastZoomRatio) {
                        return -2;
                    }
                    this.mPreviewRequestBuilder.set(CaptureRequest.SCALER_CROP_REGION, cropRegionForZoom(f11));
                    this.mLastZoomRatio = f11;
                    CameraCaptureSession cameraCaptureSession = this.mPreviewSession;
                    if (cameraCaptureSession != null) {
                        try {
                            this.mIsmCameraZoomStarted = true;
                            cameraCaptureSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, this.mCameraThreadHandler);
                        } catch (CameraAccessException e11) {
                            ThrowableExtension.printStackTrace(e11);
                            return -3;
                        } catch (IllegalArgumentException e12) {
                            ThrowableExtension.printStackTrace(e12);
                            return -4;
                        } catch (IllegalStateException e13) {
                            ThrowableExtension.printStackTrace(e13);
                            return -4;
                        }
                    }
                    return 0;
                }
                this.mCameraZoomFactor = f11;
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean startCaptureMaybeAsync() throws CameraAccessException {
        String str = TAG;
        Logging.m137316d(str, "startCaptureMaybeAsync() ");
        changeCameraStateAndNotify(0);
        CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
        CameraDevice.StateCallback crStateListener = new CrStateListener();
        notifyInjector(crStateListener);
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (this.mId >= cameraIdList.length) {
                Logging.m137317e(str, "Invalid camera Id: " + this.mId);
                return false;
            }
            Logging.m137316d(str, "allocate openCamera: " + this.mId + " camera name:" + cameraIdList[this.mId]);
            cameraManager.openCamera(cameraIdList[this.mId], crStateListener, this.mCameraThreadHandler);
            this.mCameraId = cameraIdList[this.mId];
            registerCameraAvailableCallback(cameraManager);
            return true;
        } catch (CameraAccessException e11) {
            Logging.m137317e(TAG, "allocate: manager.openCamera: " + e11.getMessage());
            return false;
        } catch (IllegalArgumentException e12) {
            Logging.m137317e(TAG, "allocate: manager.openCamera: " + e12.getMessage());
            return false;
        } catch (SecurityException e13) {
            Logging.m137317e(TAG, "allocate: manager.openCamera: " + e13.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0102 A[Catch: all -> 0x0078, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {, blocks: (B:28:0x006b, B:30:0x006f, B:40:0x00b6, B:41:0x00b8, B:43:0x00bc, B:51:0x0100, B:52:0x0102, B:49:0x00c9, B:50:0x00e5, B:38:0x007f, B:39:0x009b), top: B:67:0x006b, inners: #4, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.agora.rtc2.video.IVideoCapture
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void stopCaptureAndBlockUntilStopped() {
        int i11;
        ImageReader imageReader;
        Logging.m137316d(TAG, "stopCaptureAndBlockUntilStopped()");
        unRegisterAvailabilityCallback();
        synchronized (this.mCameraStateLock) {
            while (true) {
                i11 = this.mCameraState;
                if (i11 == 2 || i11 == 4 || i11 == 3) {
                    break;
                }
                try {
                    this.mCameraStateLock.wait();
                } catch (InterruptedException e11) {
                    Logging.m137317e(TAG, "CaptureStartedEvent: " + e11.getMessage());
                }
            }
            if (i11 == 4) {
                ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
                if (iSurfaceTextureHelper != null) {
                    iSurfaceTextureHelper.stopListening();
                }
                return;
            }
            requestFaceDetection(this.mPreviewRequestBuilder, 0);
            ISurfaceTextureHelper iSurfaceTextureHelper2 = this.mSurfaceTextureHelper;
            if (iSurfaceTextureHelper2 != null) {
                iSurfaceTextureHelper2.stopListening();
            }
            this.mCameraThreadHandler.post(new StopCaptureTask());
            this.mWaitForDeviceClosedConditionVariable.block();
            synchronized (this.mImageReaderLock) {
                ImageReader imageReader2 = this.mImageReader;
                if (imageReader2 != null) {
                    try {
                        try {
                            imageReader2.setOnImageAvailableListener(null, null);
                            this.mImageReader.close();
                        } catch (IllegalArgumentException e12) {
                            Logging.m137317e(TAG, "ImageReader Close():" + e12.getMessage());
                        }
                    } catch (IllegalStateException e13) {
                        Logging.m137317e(TAG, "ImageReader Close():" + e13.getMessage());
                    }
                    this.mImageReader = null;
                    imageReader = this.xiaomiReader;
                    if (imageReader == null) {
                        try {
                            imageReader.setOnImageAvailableListener(null, null);
                            this.xiaomiReader.close();
                        } catch (IllegalArgumentException e14) {
                            Logging.m137317e(TAG, "ImageReader Close():" + e14.getMessage());
                        } catch (IllegalStateException e15) {
                            Logging.m137317e(TAG, "ImageReader Close():" + e15.getMessage());
                        }
                        this.xiaomiReader = null;
                    }
                } else {
                    imageReader = this.xiaomiReader;
                    if (imageReader == null) {
                    }
                }
            }
            Handler handler = this.mCameraThreadHandler;
            if (handler != null) {
                handler.getLooper().quitSafely();
                this.mCameraThreadHandler = null;
            }
            Surface surface = this.mSurface;
            if (surface != null) {
                surface.release();
                this.mSurface = null;
            }
            this.mIsFaceDetectionStarted = false;
            this.mIsmCameraFocusStarted = false;
            this.mIsExposureCompensationStarted = false;
            this.mIsNoiseReducationStarted = false;
            this.mAutoFaceDetectFocusStarted = false;
            this.mPerFrameFaceDetectionInfoQueue.clear();
        }
    }

    public VideoCaptureCamera2(int i11, long j11, boolean z11, boolean z12, int i12, boolean z13, EglBase.Context context, int i13, int i14, int i15, boolean z14, boolean z15, boolean z16, boolean z17) {
        super(i11, j11, z11, z12, i12, z13, context, i13, i14, i15, z14, z15, z16, z17);
        this.mCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: io.agora.rtc2.video.VideoCaptureCamera2.1
            private long mLastFocusedTs;

            private void addRegionsToCaptureRequestBuilder(CaptureRequest.Builder builder, MeteringRectangle[] meteringRectangleArr) {
                CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
                builder.set(key, 2);
                builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
                builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
                builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                builder.set(key, 0);
                builder.set(key, 1);
            }

            private void notifyCameraFocusAreaChanged(Rect rect, Rect rect2) {
                RectF rectF = new RectF(rect2);
                int iWidth = rect.width();
                int iHeight = rect.height();
                VideoCaptureFormat videoCaptureFormat = VideoCaptureCamera2.this.mCaptureFormat;
                RectF rectFSensorToNormalized = CoordinatesTransform.sensorToNormalized(rectF, iWidth, iHeight, videoCaptureFormat.mWidth, videoCaptureFormat.mHeight, true);
                int width = VideoCaptureCamera2.this.mRenderView.getWidth();
                int height = VideoCaptureCamera2.this.mRenderView.getHeight();
                int width2 = VideoCaptureCamera2.this.mCaptureFormat.getWidth();
                int height2 = VideoCaptureCamera2.this.mCaptureFormat.getHeight();
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                int i16 = videoCaptureCamera2.mId;
                RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFSensorToNormalized, width, height, width2, height2, i16 == 1, (i16 != 1 ? -1 : 1) * videoCaptureCamera2.getCameraRotation(), VideoCaptureCamera2.this.mRenderMode);
                if (rectFNormalizedToView == null) {
                    Logging.m137320w(VideoCaptureCamera2.TAG, "Failed to translate coordinate from normalized to view!!");
                    return;
                }
                Rect rect3 = new Rect();
                rectFNormalizedToView.round(rect3);
                VideoCaptureCamera2.this.notifyCameraFocusAreaChanged(rect3);
            }

            private void notifyFaceDetection(Rect rect, Face[] faceArr) {
                double dPow;
                double d11;
                ArrayList<RectF> arrayList = new ArrayList<>();
                ArrayList<Double> arrayList2 = new ArrayList<>();
                for (Face face : faceArr) {
                    RectF rectF = new RectF(face.getBounds());
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    VideoCaptureFormat videoCaptureFormat = VideoCaptureCamera2.this.mCaptureFormat;
                    RectF rectFSensorToNormalized = CoordinatesTransform.sensorToNormalized(rectF, iWidth, iHeight, videoCaptureFormat.mWidth, videoCaptureFormat.mHeight, true);
                    if (rectFSensorToNormalized != null) {
                        if (VideoCaptureCamera2.this.mId == 1) {
                            dPow = Math.pow(rectFSensorToNormalized.width(), -0.958d);
                            d11 = 11.237d;
                        } else {
                            dPow = Math.pow(rectFSensorToNormalized.height(), -0.971d);
                            d11 = 14.719d;
                        }
                        arrayList2.add(Double.valueOf(dPow * d11));
                        int width = VideoCaptureCamera2.this.mRenderView.getWidth();
                        int height = VideoCaptureCamera2.this.mRenderView.getHeight();
                        VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                        VideoCaptureFormat videoCaptureFormat2 = videoCaptureCamera2.mCaptureFormat;
                        int i16 = videoCaptureFormat2.mWidth;
                        int i17 = videoCaptureFormat2.mHeight;
                        int i18 = videoCaptureCamera2.mId;
                        RectF rectFNormalizedToView = CoordinatesTransform.normalizedToView(rectFSensorToNormalized, width, height, i16, i17, i18 == 1, (i18 == 1 ? 1 : -1) * videoCaptureCamera2.getCameraRotation(), VideoCaptureCamera2.this.mRenderMode);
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
                VideoCaptureCamera2 videoCaptureCamera22 = VideoCaptureCamera2.this;
                VideoCaptureFormat videoCaptureFormat3 = videoCaptureCamera22.mCaptureFormat;
                videoCaptureCamera22.notifyFaceDetection(videoCaptureFormat3.mWidth, videoCaptureFormat3.mHeight, arrayList, arrayList2);
            }

            private void process(CaptureResult captureResult) throws CameraAccessException {
                Face[] faceArr = (Face[]) captureResult.get(CaptureResult.STATISTICS_FACES);
                if (faceArr == null || faceArr.length <= 0) {
                    return;
                }
                if (System.currentTimeMillis() - this.mLastFocusedTs < 3000) {
                    if (faceArr[0].getScore() > 20) {
                        notifyCameraFocusAreaChanged((Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION), faceArr[0].getBounds());
                        return;
                    }
                    return;
                }
                if (faceArr[0].getScore() <= 50) {
                    return;
                }
                Rect rectClampFace = VideoCaptureCamera2.this.clampFace(faceArr[0].getBounds());
                if (rectClampFace.width() <= 0 || rectClampFace.height() <= 0) {
                    return;
                }
                addRegionsToCaptureRequestBuilder(VideoCaptureCamera2.this.mPreviewRequestBuilder, new MeteringRectangle[]{new MeteringRectangle(rectClampFace, 1000)});
                if (VideoCaptureCamera2.this.mCameraState != 2) {
                    return;
                }
                try {
                    Rect rect = (Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION);
                    Logging.m137316d(VideoCaptureCamera2.TAG, "cropRegion = " + rect);
                    Logging.m137316d(VideoCaptureCamera2.TAG, "capture size wxh = " + VideoCaptureCamera2.this.mCaptureFormat.getWidth() + " x " + VideoCaptureCamera2.this.mCaptureFormat.getHeight());
                    notifyCameraFocusAreaChanged(rect, rectClampFace);
                    VideoCaptureCamera2.this.mPreviewSession.capture(VideoCaptureCamera2.this.mPreviewRequestBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, null);
                    VideoCaptureCamera2.this.createCaptureRequest();
                    this.mLastFocusedTs = System.currentTimeMillis();
                } catch (Exception e11) {
                    Logging.m137317e(VideoCaptureCamera2.TAG, "capture: " + e11);
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
                Long l11 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                if (l11 != null) {
                    VideoCaptureCamera2.this.mLastExposureTimeNs = l11.longValue();
                }
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                if (videoCaptureCamera2.mEnableAutoFaceFocus && videoCaptureCamera2.isAutoFaceFocusSupported()) {
                    process(totalCaptureResult);
                }
                if (VideoCaptureCamera2.this.mEnableFaceDetection) {
                    notifyFaceDetection((Rect) totalCaptureResult.get(CaptureResult.SCALER_CROP_REGION), (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES));
                }
            }
        };
        this.mAfCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: io.agora.rtc2.video.VideoCaptureCamera2.2
            private void process(CaptureResult captureResult) throws CameraAccessException {
                VideoCaptureCamera2 videoCaptureCamera2;
                int i16;
                VideoCaptureCamera2 videoCaptureCamera22;
                int i17;
                Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num != null) {
                    if (4 == num.intValue() || 5 == num.intValue()) {
                        VideoCaptureCamera2.this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                        VideoCaptureCamera2 videoCaptureCamera23 = VideoCaptureCamera2.this;
                        if (videoCaptureCamera23.isSupportedFocusMode(VideoCaptureCamera2.getCameraCharacteristics(videoCaptureCamera23.mId), 3) && ((i17 = (videoCaptureCamera22 = VideoCaptureCamera2.this).mCameraFocusMode) == 2 || i17 == 1)) {
                            videoCaptureCamera22.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                        } else {
                            VideoCaptureCamera2 videoCaptureCamera24 = VideoCaptureCamera2.this;
                            if (videoCaptureCamera24.isSupportedFocusMode(VideoCaptureCamera2.getCameraCharacteristics(videoCaptureCamera24.mId), 4) && ((i16 = (videoCaptureCamera2 = VideoCaptureCamera2.this).mCameraFocusMode) == 3 || i16 == 1)) {
                                videoCaptureCamera2.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 4);
                            }
                        }
                        VideoCaptureCamera2.this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                        try {
                            VideoCaptureCamera2.this.mPreviewSession.setRepeatingRequest(VideoCaptureCamera2.this.mPreviewRequestBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, VideoCaptureCamera2.this.mCameraThreadHandler);
                        } catch (CameraAccessException e11) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest failed, error message : " + e11.getMessage());
                        } catch (IllegalArgumentException e12) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest failed, error message : " + e12.getMessage());
                        } catch (IllegalStateException e13) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest failed, error message : " + e13.getMessage());
                        } catch (SecurityException e14) {
                            Logging.m137317e(VideoCaptureCamera2.TAG, "setRepeatingRequest failed, error message : " + e14.getMessage());
                        }
                    }
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
                process(totalCaptureResult);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) throws CameraAccessException {
                process(captureResult);
            }
        };
        this.mSwitchLock = new Object();
        this.mCameraStateLock = new Object();
        this.mImageReaderLock = new Object();
        this.mWaitForDeviceClosedConditionVariable = new ConditionVariable();
        this.mCameraState = 4;
        this.mMaxZoom = 1.0f;
        this.mCropRect = new Rect();
        this.mFocusMode = 4;
        this.mCurrentFocusDistance = 1.0f;
        this.mExposureMode = 4;
        this.mColorTemperature = -1;
        this.mFillLightMode = 1;
        this.mLastZoomRatio = -1.0f;
        this.mSensorRect = null;
        this.mFaceDetectSupported = false;
        HandlerThread handlerThread = new HandlerThread("VideoCaptureCamera2_CameraThread");
        handlerThread.start();
        this.mCameraThreadHandler = new Handler(handlerThread.getLooper());
        this.mThreadChecker = new ThreadUtils.ThreadChecker(handlerThread);
        this.mMaxZoom = getMaxZoom(getCameraCharacteristics(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int createCaptureRequest() throws CameraAccessException {
        try {
            this.mPreviewSession.setRepeatingRequest(this.mPreviewRequestBuilder.build(), this.mCaptureCallback, null);
            return 0;
        } catch (CameraAccessException e11) {
            Logging.m137318e(TAG, "setRepeatingRequest: ", e11);
            return -1;
        } catch (IllegalArgumentException e12) {
            Logging.m137318e(TAG, "setRepeatingRequest: ", e12);
            return -2;
        } catch (IllegalStateException e13) {
            Logging.m137317e(TAG, "capture:" + e13);
            return -4;
        } catch (SecurityException e14) {
            Logging.m137318e(TAG, "setRepeatingRequest: ", e14);
            return -3;
        }
    }

    public static boolean getCamera2SupportedAutoFocus(int i11) throws CameraAccessException {
        int[] iArr;
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        boolean z11 = false;
        if (cameraCharacteristics == null || (iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES)) == null) {
            return false;
        }
        for (int i12 : iArr) {
            Logging.m137316d(TAG, "Auto-focus mode: " + i12);
        }
        if (isSupported(3, iArr) || isSupported(4, iArr)) {
            z11 = true;
        }
        if (!z11) {
            Logging.m137316d(TAG, "Auto-focus is not available.");
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getCamera2SupportedFaceDetect(int i11) throws CameraAccessException {
        int i12;
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        boolean z11 = false;
        if (cameraCharacteristics == null) {
            return 0;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES);
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
        if (iArr != null) {
            i12 = 1;
            if (iArr.length > 1 && num != null && num.intValue() > 0) {
                int i13 = 0;
                for (int i14 : iArr) {
                    Logging.m137316d(TAG, "fdMode: " + i14);
                    i13 += i14;
                }
                if (i13 % 2 != 0) {
                    z11 = true;
                } else {
                    z11 = true;
                    i12 = 2;
                }
            } else {
                i12 = 0;
            }
        }
        Logging.m137316d(TAG, "faceDetectSupported: " + z11 + " ,faceDetectMode: " + i12);
        return i12;
    }

    public static int getCamera2SupportedLevel(int i11) throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        if (cameraCharacteristics == null) {
            return 2;
        }
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num == null) {
            Logging.m137320w(TAG, "get camera hardware level fail!");
            return 2;
        }
        return num.intValue();
    }

    public static boolean getCamera2SupportedNoise(int i11) throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        if (cameraCharacteristics == null) {
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES);
        String str = TAG;
        Logging.m137316d(str, "noise_reduction_mode_high_quality supported: " + isSupported(2, iArr));
        boolean zIsSupported = isSupported(1, iArr);
        Logging.m137316d(str, "noise_reduction_mode_fast supported: " + zIsSupported);
        return zIsSupported;
    }

    public static int getCaptureApiType(int i11) throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        if (cameraCharacteristics == null) {
            return 11;
        }
        int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
        if (iIntValue == 2) {
            return 7;
        }
        for (int i12 : (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES)) {
            if (i12 == 0) {
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        return 7;
                    }
                    return 8;
                }
                return 9;
            }
        }
        return 11;
    }

    private static int getClosestWhiteBalance(int i11, int[] iArr) {
        int iAbs;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int iValueAt = -1;
        while (true) {
            SparseIntArray sparseIntArray = COLOR_TEMPERATURES_MAP;
            if (i13 < sparseIntArray.size()) {
                if (findInIntArray(iArr, sparseIntArray.valueAt(i13)) != -1 && (iAbs = Math.abs(i11 - sparseIntArray.keyAt(i13))) < i12) {
                    iValueAt = sparseIntArray.valueAt(i13);
                    i12 = iAbs;
                }
                i13++;
            } else {
                return iValueAt;
            }
        }
    }

    @Nullable
    public static String getDeviceId(int i11) throws CameraAccessException {
        try {
            String[] cameraIdList = ((CameraManager) ContextUtils.getApplicationContext().getSystemService("camera")).getCameraIdList();
            if (i11 >= cameraIdList.length) {
                Logging.m137317e(TAG, "Invalid camera index: " + i11);
                return null;
            }
            return cameraIdList[i11];
        } catch (CameraAccessException e11) {
            Logging.m137317e(TAG, "manager.getCameraIdList: " + e11);
            return null;
        }
    }

    public static int getFacingMode(int i11) throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        if (cameraCharacteristics == null) {
            return 0;
        }
        int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue();
        if (iIntValue == 0) {
            return 1;
        }
        if (iIntValue != 1) {
            return 0;
        }
        return 2;
    }

    @Nullable
    public static String getName(int i11) throws CameraAccessException {
        String str;
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(i11);
        if (cameraCharacteristics == null) {
            Logging.m137317e(TAG, "getName: " + i11 + " , failed to getCameraCharacteristics.");
            return null;
        }
        int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("camera2 ");
        sb2.append(i11);
        sb2.append(", facing ");
        if (iIntValue == 0) {
            str = "front";
        } else {
            str = C4504d.f9767u;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static boolean isLegacyDevice(int i11) {
        if (getCameraCharacteristics(i11) != null && getCamera2SupportedLevel(i11) == 2) {
            return true;
        }
        return false;
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public boolean isAutoFaceFocusSupported() throws CameraAccessException {
        if (!isFocusSupported()) {
            return false;
        }
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mId);
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
        if (num == null || num.intValue() <= 0) {
            return false;
        }
        return true;
    }

    private static float getMaxZoom(CameraCharacteristics cameraCharacteristics) {
        if (cameraCharacteristics == null) {
            Logging.m137320w(TAG, "warning cameraCharacteristics is null");
            return -1.0f;
        }
        Float f11 = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f11 == null) {
            Logging.m137320w(TAG, "warning get max zoom return null");
            return -1.0f;
        }
        return f11.floatValue();
    }
}
