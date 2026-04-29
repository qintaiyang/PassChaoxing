package io.agora.rtc2.video;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import io.agora.base.FaceDetectionInfo;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.video.EglBase;
import io.agora.rtc2.video.VideoCapture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class VideoCaptureCamera extends VideoCapture implements IVideoCaptureCamera {
    protected static final int CAMERA_TEMPLATE_PREVIEW = 0;
    protected static final int CAMERA_TEMPLATE_RECORD = 1;
    protected static final int CONTROL_VIDEO_FOCUS_MODE_AUTO = 1;
    protected static final int CONTROL_VIDEO_FOCUS_MODE_NONE = 0;
    protected static final int CONTROL_VIDEO_FOCUS_MODE_PICTURE = 3;
    protected static final int CONTROL_VIDEO_FOCUS_MODE_VIDEO = 2;
    protected static final int CONTROL_VIDEO_STABILIZATION_MODE_OFF = 0;
    protected static final int CONTROL_VIDEO_STABILIZATION_MODE_ON = 1;
    protected static final int MAX_CAMERA_TIME_MS = 2000;
    private static final String[] SIZE_HEIGHT_GT_720_BUGGY_DEVICE_LIST = {"Lenovo K520"};
    private static final String TAG = "VideoCaptureCamera";
    boolean isMirror;
    protected boolean mAutoFaceDetectFocusStarted;
    protected final boolean mCameraAutoFaceFocus;
    protected final boolean mCameraAutoWhiteBalance;

    @Nullable
    protected CameraManager.AvailabilityCallback mCameraAvailableListener;
    protected int mCameraExposureCompensation;
    protected boolean mCameraExtraSurface;
    protected final int mCameraFocusMode;
    protected float[] mCameraFocusPositions;
    protected final boolean mCameraFpsRangeEnable;
    protected int mCameraNoiseReduction;
    protected int mCameraNoiseReductionMode;
    protected final int mCameraTemplateType;
    protected float mCameraZoomFactor;
    protected final boolean mCaptureToTexture;
    protected boolean mEnableAutoFaceFocus;
    protected boolean mEnableFaceDetection;
    protected final boolean mEnableTextureCopy;
    protected final int mId;
    protected boolean mIsExposureCompensationStarted;
    protected boolean mIsFaceDetectionStarted;
    protected boolean mIsNoiseReducationStarted;
    protected boolean mIsmCameraFocusStarted;
    protected boolean mIsmCameraZoomStarted;
    protected LinkedBlockingQueue<List<FaceDetectionInfo>> mPerFrameFaceDetectionInfoQueue;
    int mRenderMode;
    CaptureViewWeakRef mRenderView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(21)
    public class CameraAvailabilityCallback extends CameraManager.AvailabilityCallback {
        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public synchronized void onCameraAvailable(String str) {
            super.onCameraAvailable(str);
            Logging.m137316d(VideoCaptureCamera.TAG, "onCameraAvailable: " + str);
            VideoCaptureCamera.this.onCameraAvailable(str);
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public synchronized void onCameraUnavailable(String str) {
            super.onCameraUnavailable(str);
            Logging.m137320w(VideoCaptureCamera.TAG, "onCameraUnavailable: " + str);
            VideoCaptureCamera.this.onCameraUnavailable(str);
        }

        public CameraAvailabilityCallback() {
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            super.onCameraAccessPrioritiesChanged();
            Logging.m137320w(VideoCaptureCamera.TAG, "Camera Access Priorities Changed");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CaptureViewWeakRef<V> extends WeakReference<View> {
        public CaptureViewWeakRef(View view) {
            super(view);
        }

        public int getHeight() {
            VideoCaptureFormat videoCaptureFormat = VideoCaptureCamera.this.mCaptureFormat;
            return get() == null ? videoCaptureFormat == null ? 0 : videoCaptureFormat.mHeight : get().getHeight();
        }

        public int getWidth() {
            VideoCaptureFormat videoCaptureFormat = VideoCaptureCamera.this.mCaptureFormat;
            return get() == null ? videoCaptureFormat == null ? 0 : videoCaptureFormat.mWidth : get().getWidth();
        }
    }

    public native void nativeNotifyCameraExposureAreaChanged(long j11, int i11, int i12, int i13, int i14);

    public native void nativeNotifyCameraFocusAreaChanged(long j11, int i11, int i12, int i13, int i14);

    public abstract void onCameraAvailable(String str);

    public abstract void onCameraUnavailable(String str);

    @Nullable
    private static VideoCapture.FramerateRange findBestFrameRateRangePreferFPS(@NonNull List<VideoCapture.FramerateRange> list, int i11) {
        Collections.sort(list, new Comparator<VideoCapture.FramerateRange>() { // from class: io.agora.rtc2.video.VideoCaptureCamera.2
            @Override // java.util.Comparator
            public int compare(VideoCapture.FramerateRange framerateRange, VideoCapture.FramerateRange framerateRange2) {
                int i12 = framerateRange.min - framerateRange2.min;
                return i12 == 0 ? framerateRange.max - framerateRange2.max : i12;
            }
        });
        Logging.m137316d(TAG, "sorted fps Ranges List order by min first:" + list.toString());
        for (VideoCapture.FramerateRange framerateRange : list) {
            if (framerateRange.min >= i11) {
                Logging.m137316d(TAG, "set fps : " + framerateRange.toString() + " to camera in fps first mode, request:" + i11);
                return framerateRange;
            }
        }
        return null;
    }

    @Nullable
    private static VideoCapture.FramerateRange findBestFrameRateRangePreferPQ(@NonNull List<VideoCapture.FramerateRange> list, int i11) {
        Collections.sort(list, new Comparator<VideoCapture.FramerateRange>() { // from class: io.agora.rtc2.video.VideoCaptureCamera.3
            @Override // java.util.Comparator
            public int compare(VideoCapture.FramerateRange framerateRange, VideoCapture.FramerateRange framerateRange2) {
                int i12 = framerateRange.max - framerateRange2.max;
                return i12 == 0 ? framerateRange.min - framerateRange2.min : i12;
            }
        });
        Logging.m137316d(TAG, "sorted fps Ranges List order by max first:" + list.toString());
        for (VideoCapture.FramerateRange framerateRange : list) {
            if (framerateRange.max >= i11) {
                Logging.m137316d(TAG, "set fps : " + framerateRange.toString() + " to camera in PQ first mode, request:" + i11);
                return framerateRange;
            }
        }
        return null;
    }

    public static VideoCapture.FramerateRange getClosestFramerateRange(List<VideoCapture.FramerateRange> list, final int i11) {
        return (VideoCapture.FramerateRange) Collections.min(list, new Comparator<VideoCapture.FramerateRange>() { // from class: io.agora.rtc2.video.VideoCaptureCamera.1
            private static final int MAX_FPS_DIFF_THRESHOLD = 5000;
            private static final int MAX_FPS_HIGH_DIFF_WEIGHT = 3;
            private static final int MAX_FPS_LOW_DIFF_WEIGHT = 1;
            private static final int MIN_FPS_HIGH_VALUE_WEIGHT = 4;
            private static final int MIN_FPS_LOW_VALUE_WEIGHT = 1;
            private static final int MIN_FPS_THRESHOLD = 8000;

            private int progressivePenalty(int i12, int i13, int i14, int i15) {
                return i12 < i13 ? i12 * i14 : (i14 * i13) + ((i12 - i13) * i15);
            }

            @Override // java.util.Comparator
            public int compare(VideoCapture.FramerateRange framerateRange, VideoCapture.FramerateRange framerateRange2) {
                return diff(framerateRange) - diff(framerateRange2);
            }

            public int diff(VideoCapture.FramerateRange framerateRange) {
                return progressivePenalty(framerateRange.min, 8000, 1, 4) + progressivePenalty(Math.abs(i11 - framerateRange.max), 5000, 1, 3);
            }
        });
    }

    public static boolean shouldExcludeSize(int i11, int i12) {
        if (i12 > 720) {
            for (String str : SIZE_HEIGHT_GT_720_BUGGY_DEVICE_LIST) {
                if (str.contentEquals(Build.MODEL)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void attachPerFrameMetaInfos(VideoFrame videoFrame) {
        ArrayList arrayList;
        if (this.mPerFrameFaceDetectionInfoQueue.isEmpty() || (arrayList = (ArrayList) this.mPerFrameFaceDetectionInfoQueue.poll()) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FaceDetectionInfo faceDetectionInfo = (FaceDetectionInfo) it.next();
            videoFrame.getMetaInfo().getCustomMetaInfo(FaceDetectionInfo.class.getSimpleName()).put(faceDetectionInfo.getId(), faceDetectionInfo);
        }
    }

    @VisibleForTesting
    public boolean isEnableAutoFaceFocus() {
        return this.mEnableAutoFaceFocus;
    }

    @VisibleForTesting
    public boolean isEnableFaceDetection() {
        return this.mEnableFaceDetection;
    }

    @VisibleForTesting
    public boolean isFaceDetectionStarted() {
        return this.mIsFaceDetectionStarted;
    }

    public void notifyCameraExposureAreaChanged(Rect rect) {
        long j11 = this.mNativeVideoCaptureAndroid;
        if (j11 != 0) {
            VideoCaptureFormat videoCaptureFormat = this.mCaptureFormat;
            nativeNotifyCameraExposureAreaChanged(j11, videoCaptureFormat.mWidth, videoCaptureFormat.mHeight, rect.left, rect.top);
        }
    }

    public void notifyCameraFocusAreaChanged(Rect rect) {
        long j11 = this.mNativeVideoCaptureAndroid;
        if (j11 != 0) {
            nativeNotifyCameraFocusAreaChanged(j11, rect.width(), rect.height(), rect.left, rect.top);
        }
    }

    @Override // io.agora.rtc2.video.IVideoCaptureCamera
    public void setPreviewInfo(View view, boolean z11, int i11) {
        this.mRenderView = new CaptureViewWeakRef(view);
        this.isMirror = z11;
        this.mRenderMode = i11;
    }

    public void unRegisterAvailabilityCallback() {
        if (this.mCameraAvailableListener == null || ContextUtils.getApplicationContext() == null) {
            return;
        }
        try {
            CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
            if (cameraManager == null) {
                cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
            }
            if (cameraManager == null) {
                return;
            }
            cameraManager.unregisterAvailabilityCallback(this.mCameraAvailableListener);
            this.mCameraAvailableListener = null;
            Logging.m137316d(TAG, "unregister Camera AvailabilityCallback done.");
        } catch (RuntimeException e11) {
            Logging.m137320w(TAG, "unregisterAvailabilityCallback error " + e11.getMessage());
        }
    }

    public VideoCaptureCamera(int i11, long j11, boolean z11, boolean z12, int i12, boolean z13, EglBase.Context context, int i13, int i14, int i15, boolean z14, boolean z15, boolean z16, boolean z17) {
        boolean z18;
        super(j11, context, i12);
        boolean z19 = false;
        this.mEnableAutoFaceFocus = false;
        this.mEnableFaceDetection = false;
        this.mIsFaceDetectionStarted = false;
        this.mCameraExposureCompensation = 0;
        this.mIsmCameraFocusStarted = false;
        this.mIsExposureCompensationStarted = false;
        this.mIsNoiseReducationStarted = false;
        this.mAutoFaceDetectFocusStarted = false;
        this.mCameraZoomFactor = -1.0f;
        this.mIsmCameraZoomStarted = false;
        this.mCameraFocusPositions = new float[]{-1.0f, -1.0f};
        this.mCameraNoiseReductionMode = 0;
        this.mPerFrameFaceDetectionInfoQueue = new LinkedBlockingQueue<>();
        this.mRenderView = new CaptureViewWeakRef(null);
        this.isMirror = false;
        this.mId = i11;
        this.mPQFirst = z13;
        this.mCameraTemplateType = i13;
        this.mCameraExtraSurface = z15;
        this.mCameraNoiseReduction = i14;
        this.mCameraFocusMode = i15;
        this.mCameraAutoFaceFocus = z14;
        this.mCameraAutoWhiteBalance = z16;
        this.mCameraFpsRangeEnable = z17;
        if (z11 && this.mSurfaceTextureHelper != null) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.mCaptureToTexture = z18;
        if (z18 && z12) {
            z19 = true;
        }
        this.mEnableTextureCopy = z19;
        Logging.m137316d(TAG, "VideoCaptureCamera info ,mId:" + i11 + ",mPQFirst:" + this.mPQFirst + ",mCaptureToTexture:" + z18 + ",mEnableTextureCopy:" + z19 + ",captureTextureBufferCount:" + i12 + " ,autoFaceDetect:" + z14);
    }

    @Nullable
    public static VideoCapture.FramerateRange findBestFrameRateRange(@NonNull List<VideoCapture.FramerateRange> list, int i11, boolean z11) {
        VideoCapture.FramerateRange framerateRangeFindBestFrameRateRangePreferFPS;
        String str;
        if (list.isEmpty()) {
            return null;
        }
        String str2 = TAG;
        Logging.m137316d(str2, "findBestFrameRateRange " + list.toString());
        if (z11) {
            framerateRangeFindBestFrameRateRangePreferFPS = findBestFrameRateRangePreferPQ(list, i11);
        } else {
            framerateRangeFindBestFrameRateRangePreferFPS = findBestFrameRateRangePreferFPS(list, i11);
        }
        if (framerateRangeFindBestFrameRateRangePreferFPS == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to find match fps in ");
            if (z11) {
                str = "PQ";
            } else {
                str = " FPS";
            }
            sb2.append(str);
            sb2.append(" first mode, try closest.");
            Logging.m137317e(str2, sb2.toString());
            return getClosestFramerateRange(list, i11);
        }
        return framerateRangeFindBestFrameRateRangePreferFPS;
    }

    public void notifyFaceDetection(int i11, int i12, ArrayList<RectF> arrayList, ArrayList<Double> arrayList2) {
        int size = arrayList.size();
        if (this.mNativeVideoCaptureAndroid != 0 && size > 0) {
            ArrayList arrayList3 = new ArrayList();
            for (int i13 = 0; i13 <= size - 1; i13++) {
                Rect rect = new Rect();
                arrayList.get(i13).round(rect);
                arrayList3.add(new FaceDetectionInfo(i13, rect, arrayList2.get(i13).doubleValue()));
            }
            this.mPerFrameFaceDetectionInfoQueue.offer(arrayList3);
        }
    }

    @RequiresApi(21)
    public void registerCameraAvailableCallback(CameraManager cameraManager) {
        if (ContextUtils.getApplicationContext() != null) {
            if (cameraManager == null) {
                cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
            }
            if (cameraManager == null || this.mCameraAvailableListener != null) {
                return;
            }
            try {
                this.mCameraAvailableListener = new CameraAvailabilityCallback();
                Logging.m137316d(TAG, "register CameraAvailablyCallback");
                cameraManager.registerAvailabilityCallback(this.mCameraAvailableListener, new Handler(Looper.getMainLooper()));
            } catch (RuntimeException e11) {
                Logging.m137320w(TAG, "registerAvailabilityCallback error " + e11.getMessage());
            }
        }
    }
}
