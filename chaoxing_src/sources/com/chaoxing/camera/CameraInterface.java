package com.chaoxing.camera;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.widget.ImageView;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6334c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.camera.listener.ErrorListener;
import com.chaoxing.camera.util.AngleUtil;
import com.chaoxing.camera.util.CameraParamUtil;
import com.chaoxing.camera.util.CheckPermission;
import com.chaoxing.camera.util.FileUtil;
import com.chaoxing.camera.util.LogUtil;
import com.chaoxing.camera.util.ScreenUtils;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraInterface implements Camera.PreviewCallback {
    public static int CAMERA_FRONT_POSITION = 1;
    public static int CAMERA_POST_POSITION = 0;
    public static final String TAG = "CX-CAMERA";
    public static final int TYPE_CAPTURE = 145;
    public static final int TYPE_RECORDER = 144;
    private static volatile CameraInterface mCameraInterface = null;
    private static final int zoomClass = 2;
    private int SELECTED_CAMERA;
    private int displayRotation;
    private ErrorListener errorLisenter;
    private byte[] firstFrame_data;
    private Camera mCamera;
    private Camera.Parameters mParams;
    private ImageView mSwitchView;
    private MediaRecorder mediaRecorder;
    private Size newRotatedPreviewSize;
    private int nowAngle;
    private Camera.Size pictureSize;
    private int previewHeight;
    private Camera.Size previewSize;
    private int previewWidth;
    private int preview_height;
    private int preview_width;
    private String saveVideoPath;
    private String videoFileAbsPath;
    private String videoFileName;
    private static final Size MIN_PICTURE_SIZE = new Size(1080, 1080);
    private static final Size MAX_PICTURE_SIZE = new Size(3840, 2160);
    private static final Size MIN_VIDEO_SIZE = new Size(720, 720);
    private static final Size MAX_VIDEO_SIZE = new Size(1920, 1080);
    private static final Size MAX_PREVIEW_SIZE = new Size(2560, 1440);
    private static final Size ASPECT_RATIO_16_9 = new Size(16, 9);
    private static final Size ASPECT_RATIO_4_3 = new Size(4, 3);
    private static final Size ASPECT_RATIO_5_4 = new Size(5, 4);
    private static final Size ASPECT_RATIO_1_1 = new Size(1, 1);
    private static final Size TYPICAL_PICTURE_SIZE_16_9 = new Size(1920, 1080);
    private static final Size TYPICAL_PICTURE_SIZE_4_3 = new Size(1440, 1080);
    private static final Size TYPICAL_PICTURE_SIZE_5_4 = new Size(1440, 1152);
    private static final Size TYPICAL_PICTURE_SIZE_1_1 = new Size(1080, 1080);
    private static final Size TYPICAL_VIDEO_SIZE_16_9 = new Size(1280, 720);
    private static final Size TYPICAL_VIDEO_SIZE_4_3 = new Size(ImageUtils.SCALE_IMAGE_HEIGHT, 720);
    private static final Size TYPICAL_VIDEO_SIZE_1_1 = new Size(720, 720);
    private boolean isPreviewing = false;
    private SurfaceHolder mHolder = null;
    private boolean isRecorder = false;
    private Bitmap videoFirstFrame = null;
    private int angle = 0;
    private int cameraAngle = 90;
    private int rotation = 0;
    private int nowScaleRate = 0;
    private int recordScleRate = 0;
    private int mediaQuality = JCameraView.MEDIA_QUALITY_MIDDLE;

    /* renamed from: sm */
    private SensorManager f20911sm = null;
    private SensorEventListener sensorEventListener = new SensorEventListener() { // from class: com.chaoxing.camera.CameraInterface.1
        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (1 != sensorEvent.sensor.getType()) {
                return;
            }
            float[] fArr = sensorEvent.values;
            CameraInterface.this.angle = AngleUtil.getSensorAngle(fArr[0], fArr[1]);
            CameraInterface.this.rotationAnimation();
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }
    };
    int handlerTime = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CameraOpenOverCallback {
        void cameraHasOpened();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CompareSizesByArea implements Comparator<Camera.Size> {
        @Override // java.util.Comparator
        public int compare(Camera.Size size, Camera.Size size2) {
            return Long.signum((size.width * size.height) - (size2.width * size2.height));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ErrorCallback {
        void onError();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface FocusCallback {
        void focusSuccess();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface StopRecordCallback {
        void recordResult(String str, Bitmap bitmap);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface TakePictureCallback {
        void captureError();

        void captureResult(Bitmap bitmap, boolean z11, int i11);
    }

    private Size calcPictureAspectRatio(int i11, int i12) {
        float f11 = i11 / i12;
        Size size = ASPECT_RATIO_16_9;
        float fAbs = Math.abs(f11 - (size.getWidth() / size.getHeight()));
        Size size2 = ASPECT_RATIO_4_3;
        float fAbs2 = Math.abs(f11 - (size2.getWidth() / size2.getHeight()));
        Size size3 = ASPECT_RATIO_5_4;
        float fAbs3 = Math.abs(f11 - (size3.getWidth() / size3.getHeight()));
        Size size4 = ASPECT_RATIO_1_1;
        float fAbs4 = Math.abs(f11 - (size4.getWidth() / size4.getHeight()));
        if (fAbs2 < fAbs) {
            size = size2;
            fAbs = fAbs2;
        }
        if (fAbs3 >= fAbs) {
            size3 = size;
            fAbs3 = fAbs;
        }
        return fAbs4 < fAbs3 ? size4 : size3;
    }

    private Size calcVideoAspectRatio(int i11, int i12) {
        float f11 = i11 / i12;
        Size size = ASPECT_RATIO_16_9;
        float fAbs = Math.abs(f11 - (size.getWidth() / size.getHeight()));
        Size size2 = ASPECT_RATIO_4_3;
        float fAbs2 = Math.abs(f11 - (size2.getWidth() / size2.getHeight()));
        Size size3 = ASPECT_RATIO_1_1;
        float fAbs3 = Math.abs(f11 - (size3.getWidth() / size3.getHeight()));
        if (fAbs2 < fAbs) {
            size = size2;
            fAbs = fAbs2;
        }
        return fAbs3 < fAbs ? ASPECT_RATIO_5_4 : size;
    }

    private synchronized void openCamera(int i11) {
        try {
            this.mCamera = Camera.open(i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            ErrorListener errorListener = this.errorLisenter;
            if (errorListener != null) {
                errorListener.onError();
            }
        }
        Camera camera = this.mCamera;
        if (camera != null) {
            try {
                camera.enableShutterSound(false);
            } catch (Exception e12) {
                e12.printStackTrace();
                Log.e("CJT", "enable shutter sound faild");
            }
        }
    }

    public void doDestroyCamera() {
        this.errorLisenter = null;
        Camera camera = this.mCamera;
        if (camera == null) {
            Log.i(TAG, "=== Camera  Null===");
            return;
        }
        try {
            camera.setPreviewCallback(null);
            this.mSwitchView = null;
            this.mCamera.stopPreview();
            this.mCamera.setPreviewDisplay(null);
            this.mHolder = null;
            this.isPreviewing = false;
            this.mCamera.release();
            this.mCamera = null;
            Log.i(TAG, "=== Destroy Camera ===");
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public void doOpenCamera(CameraOpenOverCallback cameraOpenOverCallback) {
        doOpenCamera(cameraOpenOverCallback, this.SELECTED_CAMERA);
    }

    public synchronized void switchCamera(SurfaceHolder surfaceHolder) {
        try {
            int i11 = this.SELECTED_CAMERA;
            int i12 = CAMERA_POST_POSITION;
            if (i11 == i12) {
                this.SELECTED_CAMERA = CAMERA_FRONT_POSITION;
            } else {
                this.SELECTED_CAMERA = i12;
            }
            doDestroyCamera();
            LogUtil.m24517i("open start");
            openCamera(this.SELECTED_CAMERA);
            Camera camera = this.mCamera;
            if (camera != null) {
                try {
                    camera.enableShutterSound(false);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            LogUtil.m24517i("open end");
            doStartPreview(surfaceHolder);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Size calcOutputSize(Size size, Size size2, Size size3, boolean z11) {
        int iCeil;
        int iCeil2;
        if (z11) {
            size = new Size(size.getHeight(), size.getWidth());
        }
        if (size3.getWidth() > size2.getWidth()) {
            iCeil = size.getHeight();
            iCeil2 = (int) Math.ceil((size.getWidth() * size2.getWidth()) / size3.getWidth());
        } else {
            int width = size.getWidth();
            iCeil = (int) Math.ceil((size.getHeight() * size2.getHeight()) / size3.getHeight());
            iCeil2 = width;
        }
        return z11 ? new Size(iCeil, iCeil2) : new Size(iCeil2, iCeil);
    }

    private static Rect calculateTapArea(float f11, float f12, float f13, Context context) {
        int screenHeight = (int) (((f11 / ScreenUtils.getScreenHeight(context)) * 2000.0f) - 1000.0f);
        int screenWidth = (int) (((f12 / ScreenUtils.getScreenWidth(context)) * 2000.0f) - 1000.0f);
        int iIntValue = Float.valueOf(f13 * 300.0f).intValue() / 2;
        RectF rectF = new RectF(clamp(screenHeight - iIntValue, -1000, 1000), clamp(screenWidth - iIntValue, -1000, 1000), r2 + r4, r3 + r4);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    private Camera.Size choosePictureSize(List<Camera.Size> list, int i11, int i12, Size size, Size size2) {
        C6335d.m22919d().m22986L().m23008u().mo22935D("choosePictureSize(): \nrotated preview size: " + i11 + "x" + i12 + "\nmin size: " + size.getWidth() + "x" + size.getHeight() + "\nmax size: " + size2.getWidth() + "x" + size2.getHeight());
        C6335d.m22919d().m22986L().m23008u().mo22944f("supportedPictureSizes: ", list, new C6334c<Camera.Size>() { // from class: com.chaoxing.camera.CameraInterface.4
            @Override // com.chaoxing.android.log.C6334c
            public String mapElement(Camera.Size size3) {
                return size3.width + "x" + size3.height;
            }
        });
        ArrayList<Camera.Size> arrayList = new ArrayList();
        for (Camera.Size size3 : list) {
            if (size3.width * size3.height >= size.getWidth() * size.getHeight() && size3.width * size3.height <= size2.getWidth() * size2.getHeight()) {
                arrayList.add(size3);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(list);
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.chaoxing.camera.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Camera.Size size4 = (Camera.Size) obj;
                Camera.Size size5 = (Camera.Size) obj2;
                return Long.signum((size5.width * size5.height) - (size4.width * size4.height));
            }
        });
        Size sizeCalcPictureAspectRatio = calcPictureAspectRatio(i11, i12);
        C6335d.m22919d().m22986L().m23008u().mo22935D("rotated preview size aspect ratio: (" + sizeCalcPictureAspectRatio.getWidth() + Constants.COLON_SEPARATOR + sizeCalcPictureAspectRatio.getHeight() + ")");
        Size size4 = TYPICAL_PICTURE_SIZE_16_9;
        int width = sizeCalcPictureAspectRatio.getWidth();
        Size size5 = ASPECT_RATIO_4_3;
        if (width == size5.getWidth() && sizeCalcPictureAspectRatio.getHeight() == size5.getHeight()) {
            size4 = TYPICAL_PICTURE_SIZE_4_3;
        } else {
            int width2 = sizeCalcPictureAspectRatio.getWidth();
            Size size6 = ASPECT_RATIO_5_4;
            if (width2 == size6.getWidth() && sizeCalcPictureAspectRatio.getHeight() == size6.getHeight()) {
                size4 = TYPICAL_PICTURE_SIZE_5_4;
            } else {
                int width3 = sizeCalcPictureAspectRatio.getWidth();
                Size size7 = ASPECT_RATIO_1_1;
                if (width3 == size7.getWidth() && sizeCalcPictureAspectRatio.getHeight() == size7.getHeight()) {
                    size4 = TYPICAL_PICTURE_SIZE_1_1;
                }
            }
        }
        ArrayList<Camera.Size> arrayList2 = new ArrayList();
        for (Camera.Size size8 : arrayList) {
            if (size8.width == (size8.height * sizeCalcPictureAspectRatio.getWidth()) / sizeCalcPictureAspectRatio.getHeight()) {
                arrayList2.add(size8);
            }
        }
        C6335d.m22919d().m22986L().m23008u().mo22944f("equal ratio supportedPictureSizes: ", arrayList2, new C6334c<Camera.Size>() { // from class: com.chaoxing.camera.CameraInterface.5
            @Override // com.chaoxing.android.log.C6334c
            public String mapElement(Camera.Size size9) {
                return size9.width + "x" + size9.height;
            }
        });
        Camera.Size size9 = null;
        if (!arrayList2.isEmpty()) {
            int i13 = Integer.MAX_VALUE;
            for (Camera.Size size10 : arrayList2) {
                int iAbs = Math.abs((size10.width * size10.height) - (size4.getWidth() * size4.getHeight()));
                if (iAbs < i13) {
                    size9 = size10;
                    i13 = iAbs;
                }
            }
        }
        if (size9 == null) {
            size9 = (Camera.Size) arrayList.get(0);
        }
        C6335d.m22919d().m22986L().m23008u().mo22935D("choosePictureSize size: " + size9.width + "x" + size9.height);
        return size9;
    }

    private Camera.Size choosePreviewSize(List<Camera.Size> list, int i11, int i12, int i13, int i14, Camera.Size size) {
        int i15;
        C6335d.m22919d().m22986L().m23008u().mo22935D("choosePreviewSize(): \nrotated preview size: " + i11 + "x" + i12 + "\nmax size: " + i13 + "x" + i14 + "\naspectRatioSize(picture size): " + size.width + "x" + size.height);
        C6335d.m22919d().m22986L().m23008u().mo22944f("supportedPreviewSizes: ", list, new C6334c<Camera.Size>() { // from class: com.chaoxing.camera.CameraInterface.6
            @Override // com.chaoxing.android.log.C6334c
            public String mapElement(Camera.Size size2) {
                return size2.width + "x" + size2.height;
            }
        });
        ArrayList<Camera.Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new Comparator() { // from class: com.chaoxing.camera.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Camera.Size size2 = (Camera.Size) obj;
                Camera.Size size3 = (Camera.Size) obj2;
                return Long.signum((size3.width * size3.height) - (size2.width * size2.height));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i16 = size.width;
        int i17 = size.height;
        for (Camera.Size size2 : arrayList) {
            int i18 = size2.width;
            if (i18 <= i13 && (i15 = size2.height) <= i14 && i15 == (i18 * i17) / i16) {
                if (i18 < i11 || i15 < i12) {
                    arrayList3.add(size2);
                } else {
                    arrayList2.add(size2);
                }
            }
        }
        Camera.Size size3 = arrayList2.size() > 0 ? (Camera.Size) Collections.min(arrayList2, new CompareSizesByArea()) : arrayList3.size() > 0 ? (Camera.Size) Collections.max(arrayList3, new CompareSizesByArea()) : (Camera.Size) arrayList.get(0);
        C6335d.m22919d().m22986L().m23008u().mo22935D("choosePreviewSize size: " + size3.width + "x" + size3.height);
        return size3;
    }

    private Camera.Size chooseVideoSize(List<Camera.Size> list, int i11, int i12, Size size, Size size2) {
        C6335d.m22919d().m22986L().m23008u().mo22935D("chooseVideoSize(): \nrotated preview size: " + i11 + "x" + i12 + "\nmin size: " + size.getWidth() + "x" + size.getHeight() + "\nmax size: " + size2.getWidth() + "x" + size2.getHeight());
        C6335d.m22919d().m22986L().m23008u().mo22944f("supportedVideoSizes: ", list, new C6334c<Camera.Size>() { // from class: com.chaoxing.camera.CameraInterface.7
            @Override // com.chaoxing.android.log.C6334c
            public String mapElement(Camera.Size size3) {
                return size3.width + "x" + size3.height;
            }
        });
        ArrayList<Camera.Size> arrayList = new ArrayList();
        for (Camera.Size size3 : list) {
            if (size3.width * size3.height >= size.getWidth() * size.getHeight() && size3.width * size3.height <= size2.getWidth() * size2.getHeight()) {
                arrayList.add(size3);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(list);
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.chaoxing.camera.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Camera.Size size4 = (Camera.Size) obj;
                Camera.Size size5 = (Camera.Size) obj2;
                return Long.signum((size5.width * size5.height) - (size4.width * size4.height));
            }
        });
        Size sizeCalcVideoAspectRatio = calcVideoAspectRatio(i11, i12);
        C6335d.m22919d().m22986L().m23008u().mo22935D("rotated preview size aspect ratio: (" + sizeCalcVideoAspectRatio.getWidth() + Constants.COLON_SEPARATOR + sizeCalcVideoAspectRatio.getHeight() + ")");
        Size size4 = TYPICAL_VIDEO_SIZE_16_9;
        int width = sizeCalcVideoAspectRatio.getWidth();
        Size size5 = ASPECT_RATIO_4_3;
        if (width == size5.getWidth() && sizeCalcVideoAspectRatio.getHeight() == size5.getHeight()) {
            size4 = TYPICAL_VIDEO_SIZE_4_3;
        } else {
            int width2 = sizeCalcVideoAspectRatio.getWidth();
            Size size6 = ASPECT_RATIO_1_1;
            if (width2 == size6.getWidth() && sizeCalcVideoAspectRatio.getHeight() == size6.getHeight()) {
                size4 = TYPICAL_VIDEO_SIZE_1_1;
            }
        }
        ArrayList<Camera.Size> arrayList2 = new ArrayList();
        for (Camera.Size size7 : arrayList) {
            if (size7.width == (size7.height * sizeCalcVideoAspectRatio.getWidth()) / sizeCalcVideoAspectRatio.getHeight()) {
                arrayList2.add(size7);
            }
        }
        C6335d.m22919d().m22986L().m23008u().mo22944f("equal ratio supportedVideoSizes: ", arrayList2, new C6334c<Camera.Size>() { // from class: com.chaoxing.camera.CameraInterface.8
            @Override // com.chaoxing.android.log.C6334c
            public String mapElement(Camera.Size size8) {
                return size8.width + "x" + size8.height;
            }
        });
        Camera.Size size8 = null;
        if (!arrayList2.isEmpty()) {
            int i13 = Integer.MAX_VALUE;
            for (Camera.Size size9 : arrayList2) {
                int iAbs = Math.abs((size9.width * size9.height) - (size4.getWidth() * size4.getHeight()));
                if (iAbs < i13) {
                    size8 = size9;
                    i13 = iAbs;
                }
            }
        }
        if (size8 == null) {
            size8 = (Camera.Size) arrayList.get(0);
        }
        C6335d.m22919d().m22986L().m23008u().mo22935D("chooseVideoSize size: " + size8.width + "x" + size8.height);
        return size8;
    }

    private static int clamp(int i11, int i12, int i13) {
        return i11 > i13 ? i13 : i11 < i12 ? i12 : i11;
    }

    public static void destroyCameraInterface() {
        if (mCameraInterface != null) {
            mCameraInterface = null;
        }
    }

    private void findAvailableCameras() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i11 = 0; i11 < numberOfCameras; i11++) {
            Camera.getCameraInfo(i11, cameraInfo);
            int i12 = cameraInfo.facing;
            if (i12 == 0) {
                CAMERA_POST_POSITION = i12;
            } else if (i12 == 1) {
                CAMERA_FRONT_POSITION = i12;
            }
        }
    }

    public static synchronized CameraInterface getInstance() {
        try {
            if (mCameraInterface == null) {
                synchronized (CameraInterface.class) {
                    try {
                        if (mCameraInterface == null) {
                            mCameraInterface = new CameraInterface();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mCameraInterface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRotation(int i11) {
        int i12 = i11 % 360;
        if (i12 == 90) {
            return 1;
        }
        if (i12 != 180) {
            return i12 != 270 ? 0 : 3;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotationAnimation() {
        int i11;
        int i12;
        int i13;
        ImageView imageView = this.mSwitchView;
        if (imageView == null || (i11 = this.rotation) == (i12 = this.angle)) {
            return;
        }
        if (i11 != 0) {
            i13 = 180;
            if (i11 == 90) {
                i13 = (i12 == 0 || i12 != 180) ? 0 : -180;
            } else if (i11 != 180) {
                if (i11 != 270) {
                    i = 0;
                } else if (i12 == 0 || i12 != 180) {
                    i = 90;
                } else {
                    i = 90;
                }
            } else {
                i13 = i12 != 90 ? i12 != 270 ? 0 : 90 : 270;
                i = 180;
            }
        } else {
            i13 = i12 != 90 ? i12 != 270 ? 0 : 90 : -90;
            i = 0;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", i, i13);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        this.rotation = this.angle;
    }

    public Size calcNewRotatedPreviewSize(int i11, int i12, Camera.Size size) {
        double d11;
        double d12;
        if (i12 > i11) {
            d12 = i12;
            d11 = (size.width * d12) / size.height;
        } else {
            d11 = i11;
            d12 = (size.height * d11) / size.width;
        }
        if (d11 < i11 || d12 < i12) {
            double dMax = Math.max(i11 / d11, i12 / d12);
            d11 *= dMax;
            d12 *= dMax;
        }
        return new Size((int) Math.ceil(d11), (int) Math.ceil(d12));
    }

    public void doOpenCamera(CameraOpenOverCallback cameraOpenOverCallback, int i11) {
        ErrorListener errorListener;
        this.SELECTED_CAMERA = i11;
        if (Build.VERSION.SDK_INT < 23 && !CheckPermission.isCameraUseable(i11) && (errorListener = this.errorLisenter) != null) {
            errorListener.onError();
            return;
        }
        if (this.mCamera == null) {
            openCamera(i11);
        }
        cameraOpenOverCallback.cameraHasOpened();
    }

    public void doStartPreview(SurfaceHolder surfaceHolder) {
        if (this.isPreviewing) {
            LogUtil.m24517i("doStartPreview isPreviewing");
        }
        if (surfaceHolder == null || this.previewWidth == 0 || this.previewHeight == 0) {
            return;
        }
        this.mHolder = surfaceHolder;
        if (this.mCamera != null) {
            try {
                Size rotatedPreviewSize = getRotatedPreviewSize();
                Camera.Size sizeChoosePictureSize = choosePictureSize(this.mCamera.getParameters().getSupportedPictureSizes(), rotatedPreviewSize.getWidth(), rotatedPreviewSize.getHeight(), MIN_PICTURE_SIZE, MAX_PICTURE_SIZE);
                List<Camera.Size> supportedPreviewSizes = this.mCamera.getParameters().getSupportedPreviewSizes();
                int width = rotatedPreviewSize.getWidth();
                int height = rotatedPreviewSize.getHeight();
                Size size = MAX_PREVIEW_SIZE;
                Camera.Size sizeChoosePreviewSize = choosePreviewSize(supportedPreviewSizes, width, height, size.getWidth(), size.getHeight(), sizeChoosePictureSize);
                this.pictureSize = sizeChoosePictureSize;
                this.previewSize = sizeChoosePreviewSize;
                Camera.Parameters parameters = this.mCamera.getParameters();
                this.mParams = parameters;
                parameters.setPreviewSize(sizeChoosePreviewSize.width, sizeChoosePreviewSize.height);
                this.preview_width = sizeChoosePreviewSize.width;
                this.preview_height = sizeChoosePreviewSize.height;
                this.mParams.setPictureSize(sizeChoosePictureSize.width, sizeChoosePictureSize.height);
                if (CameraParamUtil.getInstance().isSupportedFocusMode(this.mParams.getSupportedFocusModes(), "continuous-picture")) {
                    this.mParams.setFocusMode("continuous-picture");
                }
                if (CameraParamUtil.getInstance().isSupportedPictureFormats(this.mParams.getSupportedPictureFormats(), 256)) {
                    this.mParams.setPictureFormat(256);
                    this.mParams.setJpegQuality(100);
                }
                this.mCamera.setParameters(this.mParams);
                this.mParams = this.mCamera.getParameters();
                this.mCamera.setPreviewDisplay(surfaceHolder);
                this.mCamera.setDisplayOrientation(this.cameraAngle);
                this.mCamera.setPreviewCallback(this);
                this.mCamera.startPreview();
                this.isPreviewing = true;
                Log.i(TAG, "=== Start Preview ===");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void doStopPreview() {
        Camera camera = this.mCamera;
        if (camera != null) {
            try {
                camera.setPreviewCallback(null);
                this.mCamera.stopPreview();
                this.mCamera.setPreviewDisplay(null);
                this.isPreviewing = false;
                Log.i(TAG, "=== Stop Preview ===");
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    public int getCameraId() {
        return this.SELECTED_CAMERA;
    }

    public int getMaxZoom() {
        Camera camera = this.mCamera;
        if (camera == null) {
            return 0;
        }
        if (this.mParams == null) {
            this.mParams = camera.getParameters();
        }
        return this.mParams.getMaxZoom();
    }

    public Size getNewRotatedPreviewSize() {
        return this.newRotatedPreviewSize;
    }

    public Camera.Size getPictureSize() {
        return this.pictureSize;
    }

    public float getPreviewProp() {
        int i11 = this.preview_height;
        if (i11 == 0) {
            return 0.0f;
        }
        return this.preview_width / i11;
    }

    public Camera.Size getPreviewSize() {
        return this.previewSize;
    }

    public Size getRotatedPreviewSize() {
        int i11 = this.previewWidth;
        int i12 = this.previewHeight;
        if (hasSwappedDimensions(this.SELECTED_CAMERA, this.displayRotation)) {
            i11 = this.previewHeight;
            i12 = this.previewWidth;
        }
        return new Size(i11, i12);
    }

    public void handleFocus(final Context context, final float f11, final float f12, final FocusCallback focusCallback) {
        Camera camera = this.mCamera;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            Rect rectCalculateTapArea = calculateTapArea(f11, f12, 1.0f, context);
            this.mCamera.cancelAutoFocus();
            if (parameters.getMaxNumFocusAreas() <= 0) {
                Log.i(TAG, "focus areas not supported");
                focusCallback.focusSuccess();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(rectCalculateTapArea, 800));
            parameters.setFocusAreas(arrayList);
            parameters.setFocusMode("auto");
            parameters.getFocusMode();
            this.mCamera.setParameters(parameters);
            this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.chaoxing.camera.CameraInterface.3
                @Override // android.hardware.Camera.AutoFocusCallback
                public void onAutoFocus(boolean z11, Camera camera2) {
                    CameraInterface cameraInterface;
                    int i11;
                    if (!z11 && (i11 = (cameraInterface = CameraInterface.this).handlerTime) <= 10) {
                        cameraInterface.handlerTime = i11 + 1;
                        cameraInterface.handleFocus(context, f11, f12, focusCallback);
                        return;
                    }
                    Camera.Parameters parameters2 = camera2.getParameters();
                    parameters2.setFocusMode("continuous-picture");
                    camera2.setParameters(parameters2);
                    CameraInterface.this.handlerTime = 0;
                    focusCallback.focusSuccess();
                }
            });
        } catch (Exception unused) {
            Log.e(TAG, "autoFocus failer");
        }
    }

    public boolean hasSwappedDimensions(int i11, int i12) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i11, cameraInfo);
        int i13 = cameraInfo.orientation;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        return false;
                    }
                }
            }
            return i13 == 0 || i13 == 180;
        }
        return i13 == 90 || i13 == 270;
    }

    public boolean isCameraRelease() {
        return this.mCamera == null;
    }

    public void isPreview(boolean z11) {
        this.isPreviewing = z11;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.firstFrame_data = bArr;
    }

    public void registerSensorManager(Context context) {
        if (this.f20911sm == null) {
            this.f20911sm = (SensorManager) context.getSystemService(C30777bt.f117979ac);
        }
        SensorManager sensorManager = this.f20911sm;
        sensorManager.registerListener(this.sensorEventListener, sensorManager.getDefaultSensor(1), 3);
    }

    public void setDisplayRotation(int i11) {
        this.displayRotation = i11;
    }

    public void setErrorLinsenter(ErrorListener errorListener) {
        this.errorLisenter = errorListener;
    }

    public void setMediaQuality(int i11) {
        this.mediaQuality = i11;
    }

    public void setNewRotatedPreviewSize(Size size) {
        this.newRotatedPreviewSize = size;
    }

    public void setPreviewHeight(int i11) {
        this.previewHeight = i11;
    }

    public void setPreviewWidth(int i11) {
        this.previewWidth = i11;
    }

    public void setSaveVideoPath(String str) {
        this.saveVideoPath = str;
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void setSwitchView(ImageView imageView) {
        this.mSwitchView = imageView;
        if (imageView != null) {
            this.cameraAngle = CameraParamUtil.getInstance().getCameraDisplayOrientation(imageView.getContext(), this.SELECTED_CAMERA);
        }
    }

    public void setZoom(float f11, int i11) {
        Camera camera = this.mCamera;
        if (camera == null) {
            return;
        }
        if (this.mParams == null) {
            this.mParams = camera.getParameters();
        }
        if (this.mParams.isZoomSupported()) {
            if (i11 == 144) {
                if (this.isRecorder && f11 >= 0.0f) {
                    try {
                        int i12 = (int) ((f11 / JCameraView.ZOOM_GRADIENT) * 2.0f);
                        if (i12 > this.mParams.getMaxZoom() || i12 < this.nowScaleRate || this.recordScleRate == i12) {
                            return;
                        }
                        this.mParams.setZoom(i12);
                        this.mCamera.setParameters(this.mParams);
                        this.recordScleRate = i12;
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (i11 == 145 && !this.isRecorder) {
                try {
                    int i13 = (int) ((f11 / JCameraView.ZOOM_GRADIENT) * 2.0f);
                    if (i13 < this.mParams.getMaxZoom()) {
                        int i14 = this.nowScaleRate + i13;
                        this.nowScaleRate = i14;
                        if (i14 < 0) {
                            this.nowScaleRate = 0;
                        } else if (i14 > this.mParams.getMaxZoom()) {
                            this.nowScaleRate = this.mParams.getMaxZoom();
                        }
                        this.mParams.setZoom(this.nowScaleRate);
                        this.mCamera.setParameters(this.mParams);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                LogUtil.m24517i("setZoom = " + this.nowScaleRate);
            }
        }
    }

    public void startRecord(Surface surface, float f11, ErrorCallback errorCallback) {
        Throwable th2;
        try {
            this.mCamera.setPreviewCallback(null);
            int i11 = (this.angle + 90) % 360;
            Camera.Parameters parameters = this.mCamera.getParameters();
            int i12 = parameters.getPreviewSize().width;
            int i13 = parameters.getPreviewSize().height;
            if (this.firstFrame_data != null) {
                try {
                    YuvImage yuvImage = new YuvImage(this.firstFrame_data, parameters.getPreviewFormat(), i12, i13, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(new Rect(0, 0, i12, i13), 50, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.videoFirstFrame = NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length);
                    Matrix matrix = new Matrix();
                    int i14 = this.SELECTED_CAMERA;
                    if (i14 == CAMERA_POST_POSITION) {
                        matrix.setRotate(i11);
                    } else if (i14 == CAMERA_FRONT_POSITION) {
                        matrix.setRotate(270.0f);
                    }
                    Bitmap bitmap = this.videoFirstFrame;
                    this.videoFirstFrame = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.videoFirstFrame.getHeight(), matrix, true);
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                }
            }
            if (this.isRecorder) {
                return;
            }
            if (this.mCamera == null) {
                openCamera(this.SELECTED_CAMERA);
            }
            if (this.mediaRecorder == null) {
                this.mediaRecorder = new MediaRecorder();
            }
            if (this.mParams == null) {
                this.mParams = this.mCamera.getParameters();
            }
            if (this.mParams.getSupportedFocusModes().contains("continuous-video")) {
                this.mParams.setFocusMode("continuous-video");
            }
            this.mCamera.setParameters(this.mParams);
            this.mCamera.unlock();
            this.mediaRecorder.reset();
            this.mediaRecorder.setCamera(this.mCamera);
            this.mediaRecorder.setVideoSource(1);
            this.mediaRecorder.setAudioSource(1);
            this.mediaRecorder.setOutputFormat(2);
            this.mediaRecorder.setVideoEncoder(2);
            this.mediaRecorder.setAudioEncoder(3);
            Size rotatedPreviewSize = getRotatedPreviewSize();
            try {
                Camera.Size sizeChooseVideoSize = chooseVideoSize(this.mParams.getSupportedVideoSizes(), rotatedPreviewSize.getWidth(), rotatedPreviewSize.getHeight(), MIN_VIDEO_SIZE, MAX_VIDEO_SIZE);
                C6335d.m22919d().mo22935D("video size: " + sizeChooseVideoSize.width + "x" + sizeChooseVideoSize.height);
                int i15 = sizeChooseVideoSize.width;
                int i16 = sizeChooseVideoSize.height;
                if (i15 == i16) {
                    this.mediaRecorder.setVideoSize(this.preview_width, this.preview_height);
                } else {
                    this.mediaRecorder.setVideoSize(i15, i16);
                }
                if (this.SELECTED_CAMERA != CAMERA_FRONT_POSITION) {
                    this.mediaRecorder.setOrientationHint(i11);
                } else if (this.cameraAngle == 270) {
                    if (i11 == 0) {
                        this.mediaRecorder.setOrientationHint(180);
                    } else if (i11 == 270) {
                        this.mediaRecorder.setOrientationHint(270);
                    } else {
                        this.mediaRecorder.setOrientationHint(90);
                    }
                } else if (i11 == 90) {
                    this.mediaRecorder.setOrientationHint(270);
                } else if (i11 == 270) {
                    this.mediaRecorder.setOrientationHint(90);
                } else {
                    this.mediaRecorder.setOrientationHint(i11);
                }
                this.mediaRecorder.setVideoEncodingBitRate((int) (sizeChooseVideoSize.width * 3.0f * sizeChooseVideoSize.height));
                this.mediaRecorder.setPreviewDisplay(surface);
                this.videoFileName = "video_" + System.currentTimeMillis() + ".mp4";
                if (this.saveVideoPath.equals("")) {
                    this.saveVideoPath = Environment.getExternalStorageDirectory().getPath();
                }
                String str = this.saveVideoPath + File.separator + this.videoFileName;
                this.videoFileAbsPath = str;
                this.mediaRecorder.setOutputFile(str);
                try {
                    try {
                        try {
                            this.mediaRecorder.prepare();
                            this.mediaRecorder.start();
                            this.isRecorder = true;
                        } catch (IllegalStateException e11) {
                            e11.printStackTrace();
                            Log.i("CJT", "startRecord IllegalStateException");
                            ErrorListener errorListener = this.errorLisenter;
                            if (errorListener != null) {
                                errorListener.onError();
                            }
                        }
                    } catch (RuntimeException unused) {
                        Log.i("CJT", "startRecord RuntimeException");
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                    Log.i("CJT", "startRecord IOException");
                    ErrorListener errorListener2 = this.errorLisenter;
                    if (errorListener2 != null) {
                        errorListener2.onError();
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                th2.printStackTrace();
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public void stopRecord(boolean z11, StopRecordCallback stopRecordCallback) {
        MediaRecorder mediaRecorder;
        MediaRecorder mediaRecorder2;
        if (this.isRecorder && (mediaRecorder = this.mediaRecorder) != null) {
            mediaRecorder.setOnErrorListener(null);
            this.mediaRecorder.setOnInfoListener(null);
            this.mediaRecorder.setPreviewDisplay(null);
            try {
                try {
                    this.mediaRecorder.stop();
                    mediaRecorder2 = this.mediaRecorder;
                } catch (RuntimeException e11) {
                    e11.printStackTrace();
                    this.mediaRecorder = null;
                    mediaRecorder2 = new MediaRecorder();
                    this.mediaRecorder = mediaRecorder2;
                }
                if (mediaRecorder2 != null) {
                    mediaRecorder2.release();
                }
                this.mediaRecorder = null;
                this.isRecorder = false;
                if (z11) {
                    if (FileUtil.deleteFile(this.videoFileAbsPath)) {
                        stopRecordCallback.recordResult(null, null);
                    }
                } else {
                    doStopPreview();
                    stopRecordCallback.recordResult(this.saveVideoPath + File.separator + this.videoFileName, this.videoFirstFrame);
                }
            } catch (Throwable th2) {
                MediaRecorder mediaRecorder3 = this.mediaRecorder;
                if (mediaRecorder3 != null) {
                    mediaRecorder3.release();
                }
                this.mediaRecorder = null;
                this.isRecorder = false;
                throw th2;
            }
        }
    }

    public void takePicture(final TakePictureCallback takePictureCallback) {
        final int i11 = this.angle;
        if (this.mCamera == null) {
            return;
        }
        int i12 = this.cameraAngle;
        if (i12 == 90) {
            this.nowAngle = Math.abs(i12 + i11) % 360;
        } else if (i12 == 270) {
            this.nowAngle = Math.abs(i12 - i11);
        }
        Log.i("CJT", i11 + " = " + this.cameraAngle + " = " + this.nowAngle);
        C6335d.m22919d().mo22905d(TAG, "angle: " + i11 + " cameraAngle: " + this.cameraAngle + " nowAngle: " + this.nowAngle);
        try {
            this.mCamera.takePicture(null, null, new Camera.PictureCallback() { // from class: com.chaoxing.camera.CameraInterface.2
                @Override // android.hardware.Camera.PictureCallback
                public void onPictureTaken(byte[] bArr, Camera camera) {
                    int width;
                    int height;
                    C6335d.m22919d().mo22905d(CameraInterface.TAG, "angle: " + CameraInterface.this.angle + " cameraAngle: " + CameraInterface.this.cameraAngle + " nowAngle: " + CameraInterface.this.nowAngle);
                    AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("camera: ");
                    sb2.append(CameraInterface.this.SELECTED_CAMERA);
                    abstractC6346oM23008u.mo22905d(CameraInterface.TAG, sb2.toString());
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inMutable = true;
                    Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
                    C6335d.m22919d().m23008u().mo22905d(CameraInterface.TAG, "pictureBitmap size: " + bitmapDecodeByteArray.getWidth() + "x" + bitmapDecodeByteArray.getHeight());
                    Matrix matrix = new Matrix();
                    if (CameraInterface.this.SELECTED_CAMERA == CameraInterface.CAMERA_POST_POSITION) {
                        matrix.setRotate(CameraInterface.this.nowAngle);
                    } else if (CameraInterface.this.SELECTED_CAMERA == CameraInterface.CAMERA_FRONT_POSITION) {
                        matrix.setRotate(360 - CameraInterface.this.nowAngle);
                        matrix.postScale(-1.0f, 1.0f);
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                    C6335d.m22919d().m23008u().mo22905d(CameraInterface.TAG, "rotatePictureBitmap size: " + bitmapCreateBitmap.getWidth() + "x" + bitmapCreateBitmap.getHeight());
                    bitmapDecodeByteArray.recycle();
                    Size size = new Size(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                    CameraInterface cameraInterface = CameraInterface.this;
                    boolean zHasSwappedDimensions = cameraInterface.hasSwappedDimensions(cameraInterface.SELECTED_CAMERA, CameraInterface.this.getRotation(i11));
                    CameraInterface cameraInterface2 = CameraInterface.this;
                    Size sizeCalcOutputSize = cameraInterface2.calcOutputSize(size, cameraInterface2.getRotatedPreviewSize(), CameraInterface.this.newRotatedPreviewSize, zHasSwappedDimensions);
                    C6335d.m22919d().m23008u().mo22905d(CameraInterface.TAG, "swappedDimensions: " + zHasSwappedDimensions + "\nRotatedPreviewSize: " + CameraInterface.this.getRotatedPreviewSize().getWidth() + "x" + CameraInterface.this.getRotatedPreviewSize().getHeight() + "\nnewRotatedPreviewSize: " + CameraInterface.this.newRotatedPreviewSize.getWidth() + "x" + CameraInterface.this.newRotatedPreviewSize.getHeight() + "outputSize: " + sizeCalcOutputSize.getWidth() + "x" + sizeCalcOutputSize.getHeight());
                    if (size.getWidth() > sizeCalcOutputSize.getWidth() || size.getHeight() > sizeCalcOutputSize.getHeight()) {
                        int i13 = i11;
                        if (i13 == 180) {
                            width = bitmapCreateBitmap.getWidth() - sizeCalcOutputSize.getWidth();
                        } else if (i13 == 270) {
                            height = bitmapCreateBitmap.getHeight() - sizeCalcOutputSize.getHeight();
                            width = 0;
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, width, height, sizeCalcOutputSize.getWidth(), sizeCalcOutputSize.getHeight());
                            bitmapCreateBitmap.recycle();
                            bitmapCreateBitmap = bitmapCreateBitmap2;
                        } else {
                            width = 0;
                        }
                        height = 0;
                        Bitmap bitmapCreateBitmap22 = Bitmap.createBitmap(bitmapCreateBitmap, width, height, sizeCalcOutputSize.getWidth(), sizeCalcOutputSize.getHeight());
                        bitmapCreateBitmap.recycle();
                        bitmapCreateBitmap = bitmapCreateBitmap22;
                    }
                    C6335d.m22919d().m22986L().m23008u().mo22935D("output bitmap size: " + bitmapCreateBitmap.getWidth() + "x" + bitmapCreateBitmap.getHeight());
                    if (takePictureCallback != null) {
                        if (CameraInterface.this.nowAngle != 90 && CameraInterface.this.nowAngle != 270) {
                            takePictureCallback.captureResult(bitmapCreateBitmap, false, i11);
                        } else {
                            takePictureCallback.captureResult(bitmapCreateBitmap, true, i11);
                        }
                    }
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
            if (takePictureCallback != null) {
                takePictureCallback.captureError();
            }
        }
    }

    public void unregisterSensorManager(Context context) {
        if (this.f20911sm == null) {
            this.f20911sm = (SensorManager) context.getSystemService(C30777bt.f117979ac);
        }
        this.f20911sm.unregisterListener(this.sensorEventListener);
    }

    private CameraInterface() {
        this.SELECTED_CAMERA = CAMERA_POST_POSITION;
        findAvailableCameras();
        this.SELECTED_CAMERA = CAMERA_POST_POSITION;
        this.saveVideoPath = "";
    }
}
