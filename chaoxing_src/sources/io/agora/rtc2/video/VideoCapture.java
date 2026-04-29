package io.agora.rtc2.video;

import android.graphics.Matrix;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.VideoFrameMetaInfo;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.ISurfaceTextureHelper;
import io.agora.base.internal.video.SurfaceTextureHelper;
import io.agora.rtc2.video.IVideoCapture;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Observable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class VideoCapture implements IVideoCapture {
    public static final boolean DEBUG_MODE = false;
    public static final int ERR_FAILED = 1;
    public static final int ERR_INVALID_ARGUMENT = 2;
    public static final int ERR_NOT_READY = 3;
    public static final int ERR_NOT_SUPPORTED = 4;
    public static final int ERR_OK = 0;
    private static final String VIDEO_CAPTURER_THREAD_NAME = "VideoCapturerThread";
    protected int mCameraNativeOrientation;
    protected VideoCaptureFormat mCaptureFormat;

    @VisibleForTesting
    private IVideoCapture.Events mEventsCallback;

    @VisibleForTesting
    private Observable mInjector;
    protected boolean mInvertDeviceOrientationReadings;
    protected boolean mMirrorMode;
    protected final long mNativeVideoCaptureAndroid;
    protected boolean mPQFirst;

    @Nullable
    protected ISurfaceTextureHelper mSurfaceTextureHelper;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface AndroidFillLightMode {
        public static final int AUTO = 2;
        public static final int FLASH = 3;
        public static final int NOT_SET = 0;
        public static final int OFF = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface AndroidImageFormat {
        public static final int NV21 = 17;
        public static final int UNKNOWN = 0;
        public static final int YUV_420_888 = 35;
        public static final int YUY2 = 20;
        public static final int YV12 = 842094169;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface AndroidMeteringMode {
        public static final int CONTINUOUS = 4;
        public static final int FIXED = 2;
        public static final int NONE = 1;
        public static final int NOT_SET = 0;
        public static final int SINGLE_SHOT = 3;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface AndroidVideoCaptureError {
        public static final int kCameraErrorCameraDevice = 4;
        public static final int kCameraErrorCameraDisabled = 3;
        public static final int kCameraErrorCameraInUse = 1;
        public static final int kCameraErrorCameraService = 5;
        public static final int kCameraErrorConfigureInitiation = 100;
        public static final int kCameraErrorConfigureRequest = 102;
        public static final int kCameraErrorConfigureSession = 101;
        public static final int kCameraErrorDeviceNotFound = 7;
        public static final int kCameraErrorDisconnected = 6;
        public static final int kCameraErrorMaxCamerasInUse = 2;
        public static final int kCameraErrorNoPermission = 8;
        public static final int kCameraErrorRuntimeUnknown = 901;
        public static final int kVideoCaptureEventNone = 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface AndroidVideoCaptureFrameDropReason {
        public static final int ANDROID_API_1_UNEXPECTED_DATA_LENGTH = 8;
        public static final int ANDROID_API_2_ACQUIRED_IMAGE_IS_NULL = 9;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FramerateRange {
        public int max;
        public int min;

        public String toString() {
            return "{\"min\":" + this.min + ",\"max\":" + this.max + '}';
        }

        public FramerateRange(int i11, int i12) {
            this.min = i11;
            this.max = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface VideoCaptureApi {
        public static final int ANDROID_API1 = 6;
        public static final int ANDROID_API2_FULL = 8;
        public static final int ANDROID_API2_LEGACY = 7;
        public static final int ANDROID_API2_LIMITED = 9;
        public static final int LINUX_V4L2_SINGLE_PLANE = 0;
        public static final int MACOSX_AVFOUNDATION = 4;
        public static final int MACOSX_DECKLINK = 5;
        public static final int UNKNOWN = 11;
        public static final int VIRTUAL_DEVICE = 10;
        public static final int WIN_DIRECT_SHOW = 3;
        public static final int WIN_MEDIA_FOUNDATION = 1;
        public static final int WIN_MEDIA_FOUNDATION_SENSOR = 2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface VideoCaptureTransportType {
        public static final int MACOSX_USB_OR_BUILT_IN = 0;
        public static final int OTHER_TRANSPORT = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface VideoFacingMode {
        public static final int MEDIA_VIDEO_FACING_ENVIRONMENT = 2;
        public static final int MEDIA_VIDEO_FACING_NONE = 0;
        public static final int MEDIA_VIDEO_FACING_USER = 1;
        public static final int NUM_MEDIA_VIDEO_FACING_MODES = 3;
    }

    public VideoCapture(long j11, EglBase.Context context, int i11) {
        this(j11, SurfaceTextureHelper.create(VIDEO_CAPTURER_THREAD_NAME, context, i11));
    }

    public static native VideoCaptureFormat nativeFindBestMatchedCapability(List<VideoCaptureFormat> list, VideoCaptureFormat videoCaptureFormat);

    private native void nativeOnAvailable(long j11, int i11);

    private native void nativeOnError(long j11, int i11, String str);

    private native void nativeOnFrameCaptured(long j11, int i11, int i12, int i13, long j12, VideoFrame.Buffer buffer, VideoFrameMetaInfo videoFrameMetaInfo);

    private native void nativeOnFrameDropped(long j11, int i11);

    private native void nativeOnI420FrameAvailable(long j11, ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, long j12);

    private native void nativeOnStarted(long j11);

    public VideoCapture(long j11, @Nullable ISurfaceTextureHelper iSurfaceTextureHelper) {
        this.mPQFirst = false;
        this.mNativeVideoCaptureAndroid = j11;
        this.mSurfaceTextureHelper = iSurfaceTextureHelper;
    }

    public static VideoCaptureFormat FindBestMatchedCapability(List<VideoCaptureFormat> list, VideoCaptureFormat videoCaptureFormat) {
        if (list == null || videoCaptureFormat == null) {
            return null;
        }
        return nativeFindBestMatchedCapability(list, videoCaptureFormat);
    }

    public static VideoFrame.TextureBuffer createTextureBufferWithModifiedTransformMatrix(TextureBuffer textureBuffer, boolean z11, int i11) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        if (z11) {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preRotate(i11);
        matrix.preTranslate(-0.5f, -0.5f);
        return textureBuffer.applyTransformMatrix(matrix, textureBuffer.getWidth(), textureBuffer.getHeight());
    }

    public boolean allocate(int i11, int i12, int i13) {
        return allocate(new VideoCaptureFormat(i11, i12, i13, 0));
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void dispose() {
        ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
        if (iSurfaceTextureHelper != null) {
            iSurfaceTextureHelper.dispose();
            this.mSurfaceTextureHelper = null;
        }
    }

    public final int getCameraRotation() {
        return (this.mCameraNativeOrientation + (this.mInvertDeviceOrientationReadings ? 360 - getDeviceRotation() : getDeviceRotation())) % 360;
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public VideoCaptureFormat getCaptureFormat() {
        return this.mCaptureFormat;
    }

    public void notifyInjector(Object obj) {
        Observable observable = this.mInjector;
        if (observable != null) {
            observable.notifyObservers(obj);
        }
    }

    public void onAvailable(int i11) {
        IVideoCapture.Events events = this.mEventsCallback;
        if (events != null) {
            events.onAvailable(i11);
            return;
        }
        long j11 = this.mNativeVideoCaptureAndroid;
        if (j11 != 0) {
            nativeOnAvailable(j11, i11);
        }
    }

    public void onError(int i11, String str) {
        IVideoCapture.Events events = this.mEventsCallback;
        if (events != null) {
            events.onError(i11, str);
            return;
        }
        long j11 = this.mNativeVideoCaptureAndroid;
        if (j11 != 0) {
            nativeOnError(j11, i11, str);
        }
    }

    public void onFrameCaptured(VideoFrame videoFrame) {
        IVideoCapture.Events events = this.mEventsCallback;
        if (events != null) {
            events.onFrameCaptured(videoFrame);
        } else {
            nativeOnFrameCaptured(this.mNativeVideoCaptureAndroid, videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation(), videoFrame.getTimestampNs(), videoFrame.getBuffer(), videoFrame.getMetaInfo());
        }
    }

    public void onFrameDropped(int i11) {
        IVideoCapture.Events events = this.mEventsCallback;
        if (events != null) {
            events.onFrameDropped(i11);
        } else {
            nativeOnFrameDropped(this.mNativeVideoCaptureAndroid, i11);
        }
    }

    public void onI420FrameAvailable(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, long j11) {
        IVideoCapture.Events events = this.mEventsCallback;
        if (events != null) {
            events.onI420FrameAvailable(byteBuffer, i11, byteBuffer2, byteBuffer3, i12, i13, i14, i15, i16, j11);
        } else {
            nativeOnI420FrameAvailable(this.mNativeVideoCaptureAndroid, byteBuffer, i11, byteBuffer2, byteBuffer3, i12, i13, i14, i15, i16, j11);
        }
    }

    public void onStarted() {
        IVideoCapture.Events events = this.mEventsCallback;
        if (events != null) {
            events.onStarted();
        } else {
            nativeOnStarted(this.mNativeVideoCaptureAndroid);
        }
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    @VisibleForTesting
    public void setEventsCallback(IVideoCapture.Events events) {
        this.mEventsCallback = events;
    }

    @VisibleForTesting
    public void setInjector(Observable observable) {
        this.mInjector = observable;
    }

    private int getRotationByDM() {
        Display display;
        DisplayManager displayManager = (DisplayManager) ContextUtils.getApplicationContext().getSystemService("display");
        if (displayManager != null && (display = displayManager.getDisplay(0)) != null) {
            return display.getRotation();
        }
        return -1;
    }

    private int getRotationByWM() {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) ContextUtils.getApplicationContext().getSystemService("window");
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            return defaultDisplay.getRotation();
        }
        return 0;
    }

    public final int getDeviceRotation() {
        int rotationByDM = getRotationByDM();
        if (rotationByDM < 0) {
            rotationByDM = getRotationByWM();
        }
        if (rotationByDM != 1) {
            if (rotationByDM != 2) {
                if (rotationByDM != 3) {
                    return 0;
                }
                return 270;
            }
            return 180;
        }
        return 90;
    }
}
