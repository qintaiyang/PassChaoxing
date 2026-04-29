package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ba.C2934b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6212j {

    /* renamed from: t */
    public static final String f19115t = "CxCamera";

    /* renamed from: b */
    public final Context f19117b;

    /* renamed from: c */
    public final CameraOptions f19118c;

    /* renamed from: d */
    public final OrientationEventListener f19119d;

    /* renamed from: e */
    public int f19120e;

    /* renamed from: f */
    public Camera.CameraInfo f19121f;

    /* renamed from: g */
    public Camera f19122g;

    /* renamed from: h */
    public boolean f19123h;

    /* renamed from: i */
    public boolean f19124i;

    /* renamed from: j */
    public int f19125j;

    /* renamed from: l */
    public CameraState f19127l;

    /* renamed from: m */
    public int f19128m;

    /* renamed from: n */
    public int f19129n;

    /* renamed from: r */
    public InterfaceC6220s f19133r;

    /* renamed from: a */
    public final Handler f19116a = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    public boolean f19126k = true;

    /* renamed from: o */
    public boolean f19130o = true;

    /* renamed from: p */
    public final AtomicBoolean f19131p = new AtomicBoolean(false);

    /* renamed from: q */
    public final AtomicBoolean f19132q = new AtomicBoolean(false);

    /* renamed from: s */
    public final Camera.ErrorCallback f19134s = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.j$a */
    public class a extends OrientationEventListener {

        /* renamed from: a */
        public int f19135a;

        /* renamed from: b */
        public final /* synthetic */ Context f19136b;

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            int iM22399g;
            int iM22393a;
            if (i11 == -1) {
                return;
            }
            int i12 = (i11 < 45 || i11 >= 135) ? (i11 < 135 || i11 >= 225) ? (i11 < 225 || i11 >= 315) ? 0 : 90 : 180 : 270;
            if (this.f19135a == i12) {
                return;
            }
            this.f19135a = i12;
            C6212j.this.f19128m = i12;
            C2934b.m4126j().m4162i(C6212j.f19115t).m4159f("sensorScreenOrientation: " + i12);
            if (C6212j.this.f19126k && C6212j.this.f19122g != null && ((((iM22399g = C6202b.m22399g(this.f19136b)) == 90 && i12 == 270) || ((iM22399g == 90 && i12 == 90) || ((iM22399g == 270 && i12 == 90) || (iM22399g == 270 && i12 == 270)))) && (iM22393a = C6202b.m22393a(C6212j.this.f19121f, i12)) != C6212j.this.f19125j)) {
                C6212j.this.m22464b0(iM22393a);
            }
            if (C6212j.this.f19130o && C6212j.this.f19122g != null) {
                C6202b.m22394b(C6212j.this.f19121f, i12);
            }
            C6212j.this.f19129n = i12;
            if (C6212j.this.f19133r != null) {
                C6212j.this.f19133r.mo22317a(i12);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Context context2) {
            super(context);
            this.f19136b = context2;
            this.f19135a = -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.j$b */
    public class b implements Camera.ErrorCallback {
        public b() {
        }

        @Override // android.hardware.Camera.ErrorCallback
        public void onError(int i11, Camera camera) {
            String str = "Camera error(" + i11 + ").";
            if (i11 == 1) {
                str = str + " 未知错误。";
            } else if (i11 == 2) {
                str = str + " 相机被优先使用，已断开连接。";
            } else if (i11 == 100) {
                str = str + " Media server died.";
            }
            C2934b.m4126j().m4162i(C6212j.f19115t).m4160g(str, new RuntimeException(str));
        }
    }

    @NonNull
    /* renamed from: S */
    public static C6212j m22411S(@NonNull Context context, @NonNull CameraOptions cameraOptions) throws CameraException {
        return new C6212j(context, cameraOptions);
    }

    @NonNull
    /* renamed from: A */
    public Size m22420A() {
        Camera.Size previewSize = this.f19122g.getParameters().getPreviewSize();
        return new Size(previewSize.width, previewSize.height);
    }

    /* renamed from: A0 */
    public void m22421A0(int i11) {
        if (this.f19130o) {
            throw new RuntimeException("当前为自适应Rotation");
        }
        Camera.Parameters parameters = this.f19122g.getParameters();
        parameters.setRotation(i11);
        this.f19122g.setParameters(parameters);
    }

    /* renamed from: B0 */
    public void m22423B0(int i11) {
        if (this.f19130o) {
            throw new RuntimeException("当前为自适应Rotation");
        }
        Camera.Parameters parameters = this.f19122g.getParameters();
        m22425C0(parameters, i11);
        this.f19122g.setParameters(parameters);
    }

    @NonNull
    /* renamed from: C */
    public List<String> m22424C() {
        List<String> supportedFocusModes = this.f19122g.getParameters().getSupportedFocusModes();
        return supportedFocusModes == null ? new ArrayList() : supportedFocusModes;
    }

    /* renamed from: C0 */
    public void m22425C0(@NonNull Camera.Parameters parameters, int i11) {
        if (this.f19130o) {
            throw new RuntimeException("当前为自适应Rotation");
        }
        parameters.setRotation(C6202b.m22394b(this.f19121f, i11));
    }

    /* renamed from: D */
    public int m22426D() {
        Camera.Parameters parameters = this.f19122g.getParameters();
        if (parameters.isZoomSupported()) {
            return parameters.getZoom();
        }
        return 0;
    }

    /* renamed from: D0 */
    public void m22427D0() {
        this.f19131p.set(true);
    }

    /* renamed from: E */
    public boolean m22428E() {
        return this.f19126k;
    }

    /* renamed from: E0 */
    public void m22429E0() {
        this.f19131p.set(false);
    }

    /* renamed from: F */
    public boolean m22430F() {
        return this.f19130o;
    }

    /* renamed from: F0 */
    public void m22431F0() {
        this.f19132q.set(true);
    }

    /* renamed from: G */
    public boolean m22432G() {
        return this.f19122g.getParameters().isAutoExposureLockSupported();
    }

    /* renamed from: G0 */
    public void m22433G0() {
        this.f19132q.set(false);
    }

    /* renamed from: H */
    public boolean m22434H() {
        return this.f19122g.getParameters().isAutoWhiteBalanceLockSupported();
    }

    /* renamed from: H0 */
    public boolean m22435H0(int i11) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        parameters.setZoom(i11);
        this.f19122g.setParameters(parameters);
        return true;
    }

    /* renamed from: I */
    public boolean m22436I() {
        return this.f19123h;
    }

    /* renamed from: I0 */
    public void m22437I0(Camera.OnZoomChangeListener onZoomChangeListener) {
        this.f19122g.setZoomChangeListener(onZoomChangeListener);
    }

    /* renamed from: J */
    public boolean m22438J() {
        return this.f19127l == CameraState.OPENED;
    }

    /* renamed from: J0 */
    public void m22439J0() {
        this.f19122g.startFaceDetection();
    }

    /* renamed from: K */
    public boolean m22440K() {
        return this.f19124i;
    }

    /* renamed from: K0 */
    public void m22441K0() {
        this.f19122g.startPreview();
        this.f19123h = true;
        this.f19124i = false;
    }

    /* renamed from: L */
    public boolean m22442L() {
        return this.f19122g.getParameters().isSmoothZoomSupported();
    }

    /* renamed from: L0 */
    public boolean m22443L0(int i11) {
        if (!this.f19122g.getParameters().isSmoothZoomSupported()) {
            return false;
        }
        this.f19122g.startSmoothZoom(i11);
        return true;
    }

    /* renamed from: M */
    public boolean m22444M() {
        return this.f19131p.get() || this.f19132q.get();
    }

    /* renamed from: M0 */
    public void m22445M0() {
        this.f19122g.stopFaceDetection();
    }

    /* renamed from: N */
    public boolean m22446N() {
        return this.f19131p.get();
    }

    /* renamed from: N0 */
    public void m22447N0() {
        this.f19122g.stopPreview();
        this.f19123h = false;
    }

    /* renamed from: O */
    public boolean m22448O() {
        return this.f19132q.get();
    }

    /* renamed from: O0 */
    public void m22449O0() {
        if (this.f19122g.getParameters().isSmoothZoomSupported()) {
            this.f19122g.stopSmoothZoom();
        }
    }

    /* renamed from: P */
    public boolean m22450P() {
        return this.f19122g.getParameters().isVideoSnapshotSupported();
    }

    /* renamed from: P0 */
    public final void m22451P0(Camera.ShutterCallback shutterCallback, Camera.PictureCallback pictureCallback, Camera.PictureCallback pictureCallback2) {
        this.f19122g.takePicture(shutterCallback, pictureCallback, pictureCallback2);
    }

    /* renamed from: Q */
    public boolean m22452Q() {
        return this.f19122g.getParameters().isZoomSupported();
    }

    /* renamed from: Q0 */
    public final void m22453Q0(Camera.ShutterCallback shutterCallback, Camera.PictureCallback pictureCallback, Camera.PictureCallback pictureCallback2, Camera.PictureCallback pictureCallback3) {
        this.f19122g.takePicture(shutterCallback, pictureCallback, pictureCallback2, pictureCallback3);
    }

    /* renamed from: R */
    public void m22454R() {
        this.f19122g.lock();
    }

    /* renamed from: R0 */
    public void m22455R0() {
        this.f19122g.unlock();
    }

    /* renamed from: T */
    public void m22456T() {
        this.f19122g.stopPreview();
        this.f19123h = false;
        this.f19124i = true;
    }

    /* renamed from: U */
    public void m22457U() throws IOException {
        this.f19122g.reconnect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V */
    public void m22458V() throws IOException {
        Camera camera = this.f19122g;
        if (camera != null) {
            try {
                camera.setPreviewCallback(null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            try {
                this.f19122g.stopPreview();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            try {
                this.f19122g.setPreviewDisplay(null);
            } catch (Exception e13) {
                e13.printStackTrace();
            }
            try {
                try {
                    this.f19122g.release();
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            } finally {
                this.f19120e = -1;
                this.f19121f = null;
                this.f19122g = null;
                this.f19123h = false;
                this.f19127l = CameraState.CLOSED;
                this.f19131p.set(false);
                this.f19119d.disable();
            }
        }
    }

    /* renamed from: W */
    public void m22459W(boolean z11) {
        if (this.f19126k != z11) {
            this.f19126k = z11;
            m22465c0(z11 ? this.f19128m : C6202b.m22399g(this.f19117b));
        }
    }

    /* renamed from: X */
    public void m22460X(boolean z11) {
        this.f19130o = z11;
        int iM22394b = C6202b.m22394b(this.f19121f, z11 ? this.f19129n : C6202b.m22399g(this.f19117b));
        Camera.Parameters parametersM22503y = m22503y();
        parametersM22503y.setRotation(iM22394b);
        this.f19122g.setParameters(parametersM22503y);
    }

    /* renamed from: Y */
    public void m22461Y(boolean z11) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        if (parameters.isAutoExposureLockSupported()) {
            parameters.setAutoExposureLock(z11);
            this.f19122g.setParameters(parameters);
        }
    }

    /* renamed from: Z */
    public void m22462Z(Camera.AutoFocusMoveCallback autoFocusMoveCallback) {
        this.f19122g.setAutoFocusMoveCallback(autoFocusMoveCallback);
    }

    /* renamed from: a0 */
    public void m22463a0(boolean z11) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        if (parameters.isAutoWhiteBalanceLockSupported()) {
            parameters.setAutoWhiteBalanceLock(z11);
            this.f19122g.setParameters(parameters);
        }
    }

    /* renamed from: b0 */
    public void m22464b0(int i11) {
        this.f19122g.setDisplayOrientation(i11);
        this.f19125j = i11;
    }

    /* renamed from: c0 */
    public void m22465c0(int i11) {
        int iM22393a = C6202b.m22393a(this.f19121f, i11);
        this.f19122g.setDisplayOrientation(iM22393a);
        this.f19125j = iM22393a;
    }

    /* renamed from: d0 */
    public void m22466d0(Camera.ErrorCallback errorCallback) {
        this.f19122g.setErrorCallback(errorCallback);
    }

    /* renamed from: e0 */
    public void m22467e0(Camera.FaceDetectionListener faceDetectionListener) {
        this.f19122g.setFaceDetectionListener(faceDetectionListener);
    }

    /* renamed from: f0 */
    public boolean m22468f0(@NonNull Camera.Parameters parameters, @Nullable String str) {
        List<String> supportedFlashModes;
        if (str == null || (supportedFlashModes = parameters.getSupportedFlashModes()) == null || !supportedFlashModes.contains(str)) {
            return false;
        }
        parameters.setFlashMode(str);
        return true;
    }

    /* renamed from: g0 */
    public boolean m22469g0(@Nullable String str) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        boolean zM22468f0 = m22468f0(parameters, str);
        if (zM22468f0) {
            this.f19122g.setParameters(parameters);
        }
        return zM22468f0;
    }

    /* renamed from: h0 */
    public void m22470h0(@NonNull List<Camera.Area> list) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        int maxNumFocusAreas = parameters.getMaxNumFocusAreas();
        if (maxNumFocusAreas <= 0 || list.size() > maxNumFocusAreas) {
            return;
        }
        parameters.setFocusAreas(list);
        this.f19122g.setParameters(parameters);
    }

    /* renamed from: i */
    public void m22471i(byte[] bArr) {
        this.f19122g.addCallbackBuffer(bArr);
    }

    /* renamed from: i0 */
    public boolean m22472i0(@NonNull Camera.Parameters parameters, @Nullable String str) {
        List<String> supportedFocusModes;
        if (str == null || (supportedFocusModes = parameters.getSupportedFocusModes()) == null || !supportedFocusModes.contains(str)) {
            return false;
        }
        parameters.setFocusMode(str);
        return true;
    }

    /* renamed from: j */
    public void m22473j(Camera.AutoFocusCallback autoFocusCallback) {
        this.f19122g.autoFocus(autoFocusCallback);
    }

    /* renamed from: j0 */
    public boolean m22474j0(@Nullable String str) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        boolean zM22472i0 = m22472i0(parameters, str);
        if (zM22472i0) {
            this.f19122g.setParameters(parameters);
        }
        return zM22472i0;
    }

    /* renamed from: k */
    public void m22475k() {
        this.f19122g.cancelAutoFocus();
    }

    /* renamed from: k0 */
    public void m22476k0(boolean z11) {
        this.f19123h = z11;
    }

    /* renamed from: l */
    public void m22477l(boolean z11) {
        this.f19122g.enableShutterSound(z11);
    }

    /* renamed from: l0 */
    public void m22478l0(int i11) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        m22480m0(parameters, i11);
        this.f19122g.setParameters(parameters);
    }

    /* renamed from: m */
    public boolean m22479m() {
        return this.f19122g.getParameters().getAutoExposureLock();
    }

    /* renamed from: n */
    public boolean m22481n() {
        return this.f19122g.getParameters().getAutoWhiteBalanceLock();
    }

    /* renamed from: n0 */
    public void m22482n0(@NonNull MediaRecorder mediaRecorder) {
        mediaRecorder.setCamera(this.f19122g);
    }

    @NonNull
    /* renamed from: o */
    public Camera.CameraInfo m22483o() {
        if (this.f19127l == CameraState.OPENED) {
            return this.f19121f;
        }
        throw new RuntimeException("Camera尚未打开");
    }

    /* renamed from: o0 */
    public void m22484o0(@NonNull List<Camera.Area> list) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        int maxNumMeteringAreas = parameters.getMaxNumMeteringAreas();
        if (maxNumMeteringAreas == 0 || list.size() > maxNumMeteringAreas) {
            return;
        }
        parameters.setMeteringAreas(list);
        this.f19122g.setParameters(parameters);
    }

    /* renamed from: p */
    public int m22485p() {
        return this.f19129n;
    }

    /* renamed from: p0 */
    public void m22486p0(InterfaceC6220s interfaceC6220s) {
        this.f19133r = interfaceC6220s;
    }

    /* renamed from: q */
    public int m22487q() {
        return this.f19125j;
    }

    /* renamed from: q0 */
    public void m22488q0(Camera.PreviewCallback previewCallback) {
        this.f19122g.setOneShotPreviewCallback(previewCallback);
    }

    @Nullable
    /* renamed from: r */
    public String m22489r() {
        return this.f19122g.getParameters().getFlashMode();
    }

    /* renamed from: r0 */
    public void m22490r0(@NonNull Camera.Parameters parameters) {
        this.f19122g.setParameters(parameters);
    }

    @NonNull
    /* renamed from: s */
    public String m22491s() {
        return this.f19122g.getParameters().getFocusMode();
    }

    /* renamed from: s0 */
    public boolean m22492s0(int i11) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        boolean zM22494t0 = m22494t0(parameters, i11);
        if (zM22494t0) {
            this.f19122g.setParameters(parameters);
        }
        return zM22494t0;
    }

    /* renamed from: t */
    public int m22493t() {
        return this.f19122g.getParameters().getMaxNumFocusAreas();
    }

    /* renamed from: u */
    public int m22495u() {
        return this.f19122g.getParameters().getMaxNumMeteringAreas();
    }

    /* renamed from: u0 */
    public void m22496u0(Camera.PreviewCallback previewCallback) {
        this.f19122g.setPreviewCallback(previewCallback);
    }

    /* renamed from: v */
    public int m22497v() {
        Camera.Parameters parameters = this.f19122g.getParameters();
        if (parameters.isZoomSupported()) {
            return parameters.getMaxZoom();
        }
        return 0;
    }

    /* renamed from: v0 */
    public void m22498v0(Camera.PreviewCallback previewCallback) {
        this.f19122g.setPreviewCallbackWithBuffer(previewCallback);
    }

    /* renamed from: w */
    public InterfaceC6220s m22499w() {
        return this.f19133r;
    }

    /* renamed from: w0 */
    public void m22500w0(SurfaceHolder surfaceHolder) throws IOException {
        this.f19122g.setPreviewDisplay(surfaceHolder);
    }

    /* renamed from: x */
    public CameraOptions m22501x() {
        return this.f19118c;
    }

    /* renamed from: x0 */
    public boolean m22502x0(int i11) {
        Camera.Parameters parameters = this.f19122g.getParameters();
        boolean zM22504y0 = m22504y0(parameters, i11);
        if (zM22504y0) {
            this.f19122g.setParameters(parameters);
        }
        return zM22504y0;
    }

    @NonNull
    /* renamed from: y */
    public Camera.Parameters m22503y() {
        return this.f19122g.getParameters();
    }

    @NonNull
    /* renamed from: z */
    public Size m22505z() {
        Camera.Size pictureSize = this.f19122g.getParameters().getPictureSize();
        return new Size(pictureSize.width, pictureSize.height);
    }

    /* renamed from: z0 */
    public void m22506z0(SurfaceTexture surfaceTexture) throws IOException {
        this.f19122g.setPreviewTexture(surfaceTexture);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6212j(@NonNull Context context, @NonNull CameraOptions cameraOptions) throws CameraException {
        String str;
        Camera camera;
        this.f19120e = -1;
        this.f19127l = CameraState.CLOSED;
        this.f19117b = context.getApplicationContext();
        this.f19118c = cameraOptions;
        this.f19119d = new a(context, context);
        C2934b.f fVarM4162i = C2934b.m4126j().m4162i(f19115t);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("打开相机 facing: ");
        if (cameraOptions.getFacing() == 1) {
            str = "CAMERA_FACING_FRONT";
        } else {
            str = "CAMERA_FACING_BACK";
        }
        sb2.append(str);
        fVarM4162i.m4159f(sb2.toString());
        int numberOfCameras = Camera.getNumberOfCameras();
        int i11 = -1;
        for (int i12 = 0; i12 < numberOfCameras; i12++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i12, cameraInfo);
            if (cameraInfo.facing == cameraOptions.getFacing()) {
                i11 = i12;
            }
        }
        C2934b.m4126j().m4162i(f19115t).m4159f("cameraId: " + i11);
        if (i11 != -1) {
            try {
                this.f19122g = Camera.open(i11);
                this.f19120e = i11;
                Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                this.f19121f = cameraInfo2;
                Camera.getCameraInfo(i11, cameraInfo2);
                Camera.Parameters parameters = this.f19122g.getParameters();
                CaptureType captureType = cameraOptions.getCaptureType();
                if (captureType == CaptureType.VIDEO || captureType == CaptureType.MIXED) {
                    parameters.setRecordingHint(true);
                }
                m22472i0(parameters, "continuous-picture");
                m22468f0(parameters, cameraOptions.getFlashMode());
                m22504y0(parameters, 17);
                m22494t0(parameters, 256);
                m22480m0(parameters, 100);
                Size sizeChoosePreviewSize = cameraOptions.choosePreviewSize(parameters);
                parameters.setPreviewSize(sizeChoosePreviewSize.getWidth(), sizeChoosePreviewSize.getHeight());
                Size sizeChoosePictureSize = cameraOptions.choosePictureSize(parameters);
                parameters.setPictureSize(sizeChoosePictureSize.getWidth(), sizeChoosePictureSize.getHeight());
                int iM22399g = C6202b.m22399g(context);
                this.f19128m = iM22399g;
                parameters.setRotation(C6202b.m22394b(this.f19121f, iM22399g));
                this.f19129n = iM22399g;
                this.f19122g.setParameters(parameters);
                m22465c0(iM22399g);
                try {
                    this.f19122g.enableShutterSound(false);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    C2934b.m4126j().m4162i(f19115t).m4156c("enableShutterSound false failed");
                }
                this.f19122g.setErrorCallback(this.f19134s);
                CameraState cameraState = CameraState.OPENED;
                this.f19127l = cameraState;
                C2934b.m4126j().m4162i(f19115t).m4159f("打开相机成功");
                if (this.f19119d.canDetectOrientation()) {
                    this.f19119d.enable();
                }
                if (this.f19127l != cameraState && (camera = this.f19122g) != null) {
                    try {
                        try {
                            camera.release();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        return;
                    } finally {
                    }
                }
                return;
            } catch (Throwable th2) {
                if (this.f19127l != CameraState.OPENED) {
                    Camera camera2 = this.f19122g;
                    try {
                        if (camera2 != null) {
                            try {
                                camera2.release();
                            } catch (Exception e13) {
                                e13.printStackTrace();
                            }
                        }
                    } finally {
                    }
                }
                throw th2;
            }
        }
        C2934b.m4126j().m4162i(f19115t).m4156c("打开相机失败，未找到合适的摄像头");
        throw new CameraException("打开相机失败，未找到合适的摄像头");
    }

    /* renamed from: B */
    public int m22422B() {
        return m22503y().getInt("rotation");
    }

    /* renamed from: m0 */
    public void m22480m0(@NonNull Camera.Parameters parameters, int i11) {
        parameters.setJpegQuality(i11);
    }

    /* renamed from: t0 */
    public boolean m22494t0(@NonNull Camera.Parameters parameters, int i11) {
        List<Integer> supportedPictureFormats = parameters.getSupportedPictureFormats();
        if (supportedPictureFormats != null && supportedPictureFormats.contains(Integer.valueOf(i11))) {
            parameters.setPictureFormat(i11);
            return true;
        }
        return false;
    }

    /* renamed from: y0 */
    public boolean m22504y0(@NonNull Camera.Parameters parameters, int i11) {
        List<Integer> supportedPreviewFormats = parameters.getSupportedPreviewFormats();
        if (supportedPreviewFormats != null && supportedPreviewFormats.contains(Integer.valueOf(i11))) {
            parameters.setPreviewFormat(i11);
            return true;
        }
        return false;
    }
}
