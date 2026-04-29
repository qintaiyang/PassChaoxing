package com.chaoxing.ocr.p261ui.camera;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.chaoxing.ocr.p261ui.camera.CameraView;
import com.chaoxing.ocr.p261ui.camera.InterfaceC23471d;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(21)
/* renamed from: com.chaoxing.ocr.ui.camera.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23469b implements InterfaceC23471d {

    /* renamed from: B */
    public static final SparseIntArray f86851B;

    /* renamed from: C */
    public static final int f86852C = 2048;

    /* renamed from: D */
    public static final int f86853D = 0;

    /* renamed from: E */
    public static final int f86854E = 1;

    /* renamed from: F */
    public static final int f86855F = 2;

    /* renamed from: G */
    public static final int f86856G = 3;

    /* renamed from: H */
    public static final int f86857H = 4;

    /* renamed from: I */
    public static final int f86858I = 1920;

    /* renamed from: J */
    public static final int f86859J = 1080;

    /* renamed from: K */
    public static final /* synthetic */ boolean f86860K = false;

    /* renamed from: d */
    public int f86862d;

    /* renamed from: g */
    public Context f86865g;

    /* renamed from: h */
    public InterfaceC23471d.c f86866h;

    /* renamed from: i */
    public InterfaceC23472e f86867i;

    /* renamed from: j */
    public String f86868j;

    /* renamed from: k */
    public TextureView f86869k;

    /* renamed from: l */
    public Size f86870l;

    /* renamed from: n */
    public HandlerThread f86872n;

    /* renamed from: o */
    public Handler f86873o;

    /* renamed from: p */
    public ImageReader f86874p;

    /* renamed from: q */
    public CameraCaptureSession f86875q;

    /* renamed from: r */
    public CameraDevice f86876r;

    /* renamed from: s */
    public CaptureRequest.Builder f86877s;

    /* renamed from: t */
    public CaptureRequest f86878t;

    /* renamed from: v */
    public int f86880v;

    /* renamed from: e */
    public int f86863e = 0;

    /* renamed from: f */
    public int f86864f = 0;

    /* renamed from: m */
    public Rect f86871m = new Rect();

    /* renamed from: u */
    public Semaphore f86879u = new Semaphore(1);

    /* renamed from: w */
    public final TextureView.SurfaceTextureListener f86881w = new a();

    /* renamed from: x */
    public final CameraDevice.StateCallback f86882x = new b();

    /* renamed from: y */
    public final ImageReader.OnImageAvailableListener f86883y = new d();

    /* renamed from: z */
    public CameraCaptureSession.CaptureCallback f86884z = new e();

    /* renamed from: A */
    public Comparator<Size> f86861A = new f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$a */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) throws CameraAccessException {
            C23469b.this.m94218J(i11, i12);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C23469b.this.stop();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            C23469b.this.m94213E(i11, i12);
            C23469b.this.f86871m.left = 0;
            C23469b.this.f86871m.top = 0;
            C23469b.this.f86871m.right = i11;
            C23469b.this.f86871m.bottom = i12;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$b */
    public class b extends CameraDevice.StateCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            C23469b.this.f86879u.release();
            cameraDevice.close();
            C23469b.this.f86876r = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(@NonNull CameraDevice cameraDevice, int i11) {
            C23469b.this.f86879u.release();
            cameraDevice.close();
            C23469b.this.f86876r = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(@NonNull CameraDevice cameraDevice) throws CameraAccessException {
            C23469b.this.f86879u.release();
            C23469b.this.f86876r = cameraDevice;
            C23469b.this.m94214F();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$c */
    public class c extends CameraCaptureSession.StateCallback {
        public c() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            if (C23469b.this.f86876r == null) {
                return;
            }
            C23469b.this.f86875q = cameraCaptureSession;
            try {
                C23469b.this.f86877s.set(CaptureRequest.CONTROL_AF_MODE, 4);
                C23469b c23469b = C23469b.this;
                c23469b.f86878t = c23469b.f86877s.build();
                C23469b.this.f86875q.setRepeatingRequest(C23469b.this.f86878t, C23469b.this.f86884z, C23469b.this.f86873o);
            } catch (CameraAccessException e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$d */
    public class d implements ImageReader.OnImageAvailableListener {
        public d() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            if (C23469b.this.f86866h != null) {
                Image imageAcquireNextImage = imageReader.acquireNextImage();
                ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                byte[] bArr = new byte[buffer.remaining()];
                buffer.get(bArr);
                imageAcquireNextImage.close();
                C23469b.this.f86866h.mo94142b(bArr);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$e */
    public class e extends CameraCaptureSession.CaptureCallback {
        public e() {
        }

        /* renamed from: a */
        public final void m94226a(CaptureResult captureResult) throws CameraAccessException {
            int i11 = C23469b.this.f86864f;
            if (i11 == 1) {
                Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num == null) {
                    C23469b.this.m94211C();
                    return;
                }
                int iIntValue = num.intValue();
                if (iIntValue != 2 && iIntValue != 4 && iIntValue != 5) {
                    C23469b.this.m94211C();
                    return;
                }
                Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num2 == null || num2.intValue() == 2) {
                    C23469b.this.m94211C();
                    return;
                } else {
                    C23469b.this.m94220L();
                    return;
                }
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num3 == null || num3.intValue() != 5) {
                    C23469b.this.m94211C();
                    return;
                }
                return;
            }
            Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
            if (num4 == null || num4.intValue() == 5 || num4.intValue() == 4) {
                C23469b.this.f86864f = 3;
            } else if (num4.intValue() == 2) {
                C23469b.this.m94211C();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            m94226a(totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) throws CameraAccessException {
            m94226a(captureResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$f */
    public class f implements Comparator<Size> {
        public f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.b$g */
    public class g extends CameraCaptureSession.CaptureCallback {
        public g() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            C23469b.this.m94224P();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
            super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: g */
    public AtomicBoolean mo94179g() {
        return null;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void pause() throws CameraAccessException {
        setFlashMode(0);
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void resume() {
        this.f86864f = 0;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f86851B = sparseIntArray;
        sparseIntArray.append(0, 90);
        sparseIntArray.append(1, 0);
        sparseIntArray.append(2, 270);
        sparseIntArray.append(3, 180);
    }

    /* renamed from: C */
    public final void m94211C() throws CameraAccessException {
        CameraDevice cameraDevice;
        try {
            if (this.f86865g != null && (cameraDevice = this.f86876r) != null) {
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
                builderCreateCaptureRequest.addTarget(this.f86874p.getSurface());
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
                builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(m94216H(this.f86863e)));
                m94225Q(this.f86862d, builderCreateCaptureRequest);
                g gVar = new g();
                this.f86875q.stopRepeating();
                this.f86875q.capture(builderCreateCaptureRequest.build(), gVar, this.f86873o);
                this.f86864f = 4;
            }
        } catch (CameraAccessException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: D */
    public final void m94212D() {
        try {
            try {
                this.f86879u.acquire();
                CameraCaptureSession cameraCaptureSession = this.f86875q;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                    this.f86875q = null;
                }
                CameraDevice cameraDevice = this.f86876r;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    this.f86876r = null;
                }
                ImageReader imageReader = this.f86874p;
                if (imageReader != null) {
                    imageReader.close();
                    this.f86874p = null;
                }
                this.f86879u.release();
            } catch (InterruptedException e11) {
                throw new RuntimeException("Interrupted while trying to lock camera closing.", e11);
            }
        } catch (Throwable th2) {
            this.f86879u.release();
            throw th2;
        }
    }

    /* renamed from: E */
    public final void m94213E(int i11, int i12) {
        if (this.f86869k == null || this.f86870l == null || this.f86865g == null) {
            return;
        }
        int i13 = this.f86863e;
        Matrix matrix = new Matrix();
        float f11 = i11;
        float f12 = i12;
        RectF rectF = new RectF(0.0f, 0.0f, f11, f12);
        RectF rectF2 = new RectF(0.0f, 0.0f, this.f86870l.getHeight(), this.f86870l.getWidth());
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (1 == i13 || 3 == i13) {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMax = Math.max(f12 / this.f86870l.getHeight(), f11 / this.f86870l.getWidth());
            matrix.postScale(fMax, fMax, fCenterX, fCenterY);
            matrix.postRotate((i13 - 2) * 90, fCenterX, fCenterY);
        } else if (2 == i13) {
            matrix.postRotate(180.0f, fCenterX, fCenterY);
        }
        this.f86869k.setTransform(matrix);
    }

    /* renamed from: F */
    public final void m94214F() throws CameraAccessException {
        try {
            SurfaceTexture surfaceTexture = this.f86869k.getSurfaceTexture();
            surfaceTexture.setDefaultBufferSize(this.f86870l.getWidth(), this.f86870l.getHeight());
            Surface surface = new Surface(surfaceTexture);
            CaptureRequest.Builder builderCreateCaptureRequest = this.f86876r.createCaptureRequest(1);
            this.f86877s = builderCreateCaptureRequest;
            builderCreateCaptureRequest.addTarget(surface);
            m94225Q(this.f86862d, this.f86877s);
            this.f86876r.createCaptureSession(Arrays.asList(surface, this.f86874p.getSurface()), new c(), null);
        } catch (CameraAccessException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: G */
    public final Size m94215G(Size[] sizeArr, int i11, int i12, int i13, int i14, Size size) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int width = size.getWidth();
        int height = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getWidth() <= i13 && size2.getHeight() <= i14 && size2.getHeight() == (size2.getWidth() * height) / width) {
                if (size2.getWidth() < i11 || size2.getHeight() < i12) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, this.f86861A);
        }
        for (Size size3 : sizeArr) {
            if (size3.getWidth() >= i13 && size3.getHeight() >= i14) {
                return size3;
            }
        }
        return arrayList2.size() > 0 ? (Size) Collections.max(arrayList2, this.f86861A) : sizeArr[0];
    }

    /* renamed from: H */
    public final int m94216H(int i11) {
        return ((f86851B.get(i11) + this.f86880v) + 270) % 360;
    }

    /* renamed from: I */
    public final void m94217I() throws CameraAccessException {
        if (this.f86875q == null || this.f86864f != 0) {
            return;
        }
        try {
            this.f86877s.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.f86864f = 1;
            this.f86875q.capture(this.f86877s.build(), this.f86884z, this.f86873o);
        } catch (CameraAccessException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J */
    public final void m94218J(int i11, int i12) throws CameraAccessException {
        if (ContextCompat.checkSelfPermission(this.f86865g, "android.permission.CAMERA") != 0) {
            m94219K();
            return;
        }
        m94221M(i11, i12);
        m94213E(i11, i12);
        CameraManager cameraManager = (CameraManager) this.f86865g.getSystemService("camera");
        try {
            if (!this.f86879u.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                throw new RuntimeException("Time out waiting to lock camera opening.");
            }
            cameraManager.openCamera(this.f86868j, this.f86882x, this.f86873o);
        } catch (CameraAccessException e11) {
            e11.printStackTrace();
        } catch (InterruptedException e12) {
            throw new RuntimeException("Interrupted while trying to lock camera opening.", e12);
        }
    }

    /* renamed from: K */
    public final void m94219K() {
        InterfaceC23472e interfaceC23472e = this.f86867i;
        if (interfaceC23472e != null) {
            interfaceC23472e.mo94120a();
        }
    }

    /* renamed from: L */
    public final void m94220L() throws CameraAccessException {
        try {
            this.f86877s.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            this.f86864f = 2;
            this.f86875q.capture(this.f86877s.build(), this.f86884z, this.f86873o);
        } catch (CameraAccessException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m94221M(int i11, int i12) throws CameraAccessException {
        StreamConfigurationMap streamConfigurationMap;
        int i13;
        int i14;
        CameraManager cameraManager = (CameraManager) this.f86865g.getSystemService("camera");
        try {
            boolean z11 = false;
            for (String str : cameraManager.getCameraIdList()) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if ((num == null || num.intValue() != 0) && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null) {
                    WindowManager windowManager = (WindowManager) this.f86865g.getSystemService("window");
                    Point point = new Point();
                    windowManager.getDefaultDisplay().getSize(point);
                    int iMax = Math.max(2048, (point.y * 3) / 2);
                    Size sizeM94215G = m94215G(streamConfigurationMap.getOutputSizes(256), this.f86869k.getWidth(), this.f86869k.getHeight(), iMax, iMax, new Size(4, 3));
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(sizeM94215G.getWidth(), sizeM94215G.getHeight(), 256, 1);
                    this.f86874p = imageReaderNewInstance;
                    imageReaderNewInstance.setOnImageAvailableListener(this.f86883y, this.f86873o);
                    int i15 = this.f86863e;
                    int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                    this.f86880v = iIntValue;
                    if (i15 == 0) {
                        if (iIntValue == 90 || iIntValue == 270) {
                            z11 = true;
                        }
                    } else if (i15 == 1) {
                        if (iIntValue == 0 || iIntValue == 180) {
                        }
                    } else if (i15 != 2) {
                        if (i15 != 3) {
                        }
                    }
                    int i16 = point.x;
                    int i17 = point.y;
                    if (z11) {
                        i17 = i16;
                        i16 = i17;
                        i14 = i11;
                        i13 = i12;
                    } else {
                        i13 = i11;
                        i14 = i12;
                    }
                    this.f86870l = m94215G(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i13, i14, Math.min(i16, 1920), Math.min(i17, 1080), sizeM94215G);
                    this.f86868j = str;
                    return;
                }
            }
        } catch (CameraAccessException e11) {
            e = e11;
            e.printStackTrace();
        } catch (NullPointerException e12) {
            e = e12;
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m94222N() {
        HandlerThread handlerThread = new HandlerThread("ocr_camera");
        this.f86872n = handlerThread;
        handlerThread.start();
        this.f86873o = new Handler(this.f86872n.getLooper());
    }

    /* renamed from: O */
    public final void m94223O() {
        HandlerThread handlerThread = this.f86872n;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f86872n = null;
            this.f86873o = null;
        }
    }

    /* renamed from: P */
    public final void m94224P() throws CameraAccessException {
        try {
            this.f86877s.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            this.f86875q.capture(this.f86877s.build(), this.f86884z, this.f86873o);
            this.f86864f = 0;
            this.f86875q.setRepeatingRequest(this.f86878t, this.f86884z, this.f86873o);
            this.f86869k.setSurfaceTextureListener(this.f86881w);
        } catch (CameraAccessException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m94225Q(@InterfaceC23471d.a int i11, CaptureRequest.Builder builder) {
        if (i11 == 0) {
            builder.set(CaptureRequest.FLASH_MODE, 0);
        } else if (i11 != 1) {
            builder.set(CaptureRequest.FLASH_MODE, 1);
        } else {
            builder.set(CaptureRequest.FLASH_MODE, 2);
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: a */
    public View mo94173a() {
        return this.f86869k;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: b */
    public void mo94174b(@CameraView.InterfaceC23467f int i11) {
        this.f86863e = i11 / 90;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: c */
    public Rect mo94175c() {
        return this.f86871m;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: d */
    public void mo94176d() throws CameraAccessException {
        m94218J(this.f86869k.getWidth(), this.f86869k.getHeight());
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: e */
    public void mo94177e(InterfaceC23472e interfaceC23472e) {
        this.f86867i = interfaceC23472e;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: f */
    public void mo94178f(InterfaceC23471d.c cVar) throws CameraAccessException {
        this.f86866h = cVar;
        m94217I();
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public int getFlashMode() {
        return this.f86862d;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void setFlashMode(@InterfaceC23471d.a int i11) throws CameraAccessException {
        if (this.f86862d == i11) {
            return;
        }
        this.f86862d = i11;
        try {
            this.f86877s.set(CaptureRequest.CONTROL_AF_MODE, 4);
            m94225Q(i11, this.f86877s);
            CaptureRequest captureRequestBuild = this.f86877s.build();
            this.f86878t = captureRequestBuild;
            this.f86875q.setRepeatingRequest(captureRequestBuild, this.f86884z, this.f86873o);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void stop() {
        this.f86869k.setSurfaceTextureListener(null);
        m94212D();
        m94223O();
    }

    public C23469b(Context context) {
        this.f86865g = context;
        this.f86869k = new TextureView(context);
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void start() throws CameraAccessException {
        m94222N();
        if (this.f86869k.isAvailable()) {
            m94218J(this.f86869k.getWidth(), this.f86869k.getHeight());
            this.f86869k.setSurfaceTextureListener(this.f86881w);
        } else {
            this.f86869k.setSurfaceTextureListener(this.f86881w);
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: h */
    public void mo94180h(InterfaceC23471d.b bVar) {
    }
}
