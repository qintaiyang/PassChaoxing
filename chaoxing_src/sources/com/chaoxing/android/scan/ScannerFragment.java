package com.chaoxing.android.scan;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Camera;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Size;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.PixelCopy;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import anet.channel.util.ErrorConstant;
import ba.C2934b;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.android.scan.ScannerFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzer;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.C37120q0;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScannerFragment extends Fragment {

    /* renamed from: f */
    public FrameLayout f19967f;

    /* renamed from: g */
    public ImageView f19968g;

    /* renamed from: h */
    public AutoFitSurfaceView f19969h;

    /* renamed from: i */
    public Camera f19970i;

    /* renamed from: j */
    public int f19971j;

    /* renamed from: l */
    public ActivityResultLauncher<Intent> f19973l;

    /* renamed from: m */
    public boolean f19974m;

    /* renamed from: q */
    public HmsScanAnalyzerOptions f19978q;

    /* renamed from: r */
    public HmsScanAnalyzer f19979r;

    /* renamed from: s */
    public int f19980s;

    /* renamed from: d */
    public final List<InterfaceC6473b> f19965d = new ArrayList();

    /* renamed from: e */
    public final List<InterfaceC6482h> f19966e = new ArrayList();

    /* renamed from: k */
    public final Handler f19972k = new Handler();

    /* renamed from: n */
    public final AtomicBoolean f19975n = new AtomicBoolean(false);

    /* renamed from: o */
    public final AtomicBoolean f19976o = new AtomicBoolean(false);

    /* renamed from: p */
    public final AtomicBoolean f19977p = new AtomicBoolean(false);

    /* renamed from: t */
    public final Camera.PreviewCallback f19981t = new C6469d();

    /* renamed from: u */
    public final Runnable f19982u = new RunnableC6470e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerFragment$a */
    public class SurfaceHolderCallbackC6466a implements SurfaceHolder.Callback {
        public SurfaceHolderCallbackC6466a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i11, int i12, int i13) throws IOException {
            ScannerFragment.this.f19969h.m23439a(i12, i13);
            Camera.Size previewSize = ScannerFragment.this.f19970i != null ? ScannerFragment.this.f19970i.getParameters().getPreviewSize() : null;
            if (previewSize == null || previewSize.width != i12 || previewSize.height != i13) {
                ScannerFragment.this.m23527U9();
                return;
            }
            try {
                ScannerFragment.this.f19970i.setPreviewDisplay(surfaceHolder);
            } catch (Exception e11) {
                e11.printStackTrace();
                C2934b.m4126j().m4162i(C6475c.f19994a).m4157d("预览失败", e11);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.scan.ScannerFragment$b */
    public class RunnableC6467b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6467b() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ScannerFragment.this.isAdded()) {
                ScannerFragment.this.m23527U9();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerFragment$c */
    public class PixelCopyOnPixelCopyFinishedListenerC6468c implements PixelCopy.OnPixelCopyFinishedListener {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f19984a;

        public PixelCopyOnPixelCopyFinishedListenerC6468c(Bitmap bitmap) {
            this.f19984a = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i11) {
            if (i11 == 0 && ScannerFragment.this.f19968g.getVisibility() == 0) {
                ScannerFragment.this.f19968g.setImageBitmap(this.f19984a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.scan.ScannerFragment$d */
    public class C6469d implements Camera.PreviewCallback {
        public C6469d() {
        }

        /* renamed from: b */
        public static /* synthetic */ void m23579b(C6469d c6469d, double d11) {
            if (ScannerFragment.this.f19974m || !ScannerFragment.this.isAdded()) {
                return;
            }
            ScannerFragment.this.m23577pa(d11);
            ScannerFragment.this.f19976o.set(false);
        }

        /* renamed from: c */
        public static /* synthetic */ void m23580c(C6469d c6469d) {
            if (ScannerFragment.this.isAdded()) {
                ScannerFragment.this.m23564ba();
                ScannerFragment.this.f19976o.set(false);
            }
        }

        /* renamed from: d */
        public static /* synthetic */ void m23581d(C6469d c6469d, ScanResult scanResult) {
            if (ScannerFragment.this.isAdded()) {
                ScannerFragment.this.f19976o.set(false);
                ScannerFragment.this.m23569ga();
                ScannerFragment.this.m23568fa(scanResult);
            }
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(final byte[] bArr, Camera camera) {
            if (!ScannerFragment.this.f19977p.get() && ScannerFragment.this.f19976o.compareAndSet(false, true)) {
                if (ScannerFragment.this.f19978q == null) {
                    ScannerFragment.this.f19978q = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(0, new int[0]).setPhotoMode(false).create();
                }
                if (ScannerFragment.this.f19979r == null) {
                    ScannerFragment scannerFragment = ScannerFragment.this;
                    scannerFragment.f19979r = new HmsScanAnalyzer(scannerFragment.f19978q);
                }
                final Context applicationContext = ScannerFragment.this.requireContext().getApplicationContext();
                Camera.Parameters parameters = camera.getParameters();
                final int previewFormat = parameters.getPreviewFormat();
                final Camera.Size previewSize = parameters.getPreviewSize();
                final Size size = new Size(ScannerFragment.this.f19969h.getWidth(), ScannerFragment.this.f19969h.getHeight());
                final Size size2 = new Size(((ViewGroup) ScannerFragment.this.f19969h.getParent()).getWidth(), ((ViewGroup) ScannerFragment.this.f19969h.getParent()).getHeight());
                new Thread(new Runnable() { // from class: com.chaoxing.android.scan.c0
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        ScannerFragment.C6469d.m23578a(this.f19997a, bArr, previewFormat, previewSize, applicationContext, size, size2);
                    }
                }).start();
            }
        }

        /* renamed from: a */
        public static /* synthetic */ void m23578a(final C6469d c6469d, byte[] bArr, int i11, Camera.Size size, Context context, Size size2, Size size3) throws Throwable {
            Throwable th2;
            Exception exc;
            HmsScan[] hmsScanArrDecodeWithBitmap;
            Handler handler;
            Runnable runnable;
            c6469d.getClass();
            boolean z11 = false;
            try {
                try {
                    YuvImage yuvImage = new YuvImage(bArr, i11, size.width, size.height, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(new Rect(0, 0, size.width, size.height), 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length);
                    SparseArray<HmsScan> sparseArrayAnalyseFrame = ScannerFragment.this.f19979r.analyseFrame(MLFrame.fromBitmap(bitmapDecodeByteArray));
                    if (sparseArrayAnalyseFrame != null && sparseArrayAnalyseFrame.size() > 0) {
                        hmsScanArrDecodeWithBitmap = new HmsScan[sparseArrayAnalyseFrame.size()];
                        for (int i12 = 0; i12 < sparseArrayAnalyseFrame.size(); i12++) {
                            hmsScanArrDecodeWithBitmap[i12] = sparseArrayAnalyseFrame.valueAt(i12);
                        }
                    } else {
                        hmsScanArrDecodeWithBitmap = null;
                    }
                    if (hmsScanArrDecodeWithBitmap == null && !ScannerFragment.this.f19974m) {
                        hmsScanArrDecodeWithBitmap = ScanUtil.decodeWithBitmap(context, bitmapDecodeByteArray, ScannerFragment.this.f19978q);
                    }
                } catch (Exception e11) {
                    exc = e11;
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                if (hmsScanArrDecodeWithBitmap != null && hmsScanArrDecodeWithBitmap.length > 0 && !TextUtils.isEmpty(hmsScanArrDecodeWithBitmap[0].getOriginalValue())) {
                    ScannerFragment.m23524G9(ScannerFragment.this);
                    if (ScannerFragment.this.f19980s < 3) {
                        handler = ScannerFragment.this.f19972k;
                        runnable = new Runnable() { // from class: com.chaoxing.android.scan.z
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScannerFragment.C6469d.m23580c(this.f20031a);
                            }
                        };
                    } else {
                        ScannerFragment.this.f19980s = 3;
                        final ScanResult scanResultM23559S9 = ScannerFragment.this.m23559S9(size, size2, size, hmsScanArrDecodeWithBitmap);
                        if (ScannerFragment.this.m23563Z9(scanResultM23559S9, size3)) {
                            handler = ScannerFragment.this.f19972k;
                            runnable = new Runnable() { // from class: com.chaoxing.android.scan.z
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ScannerFragment.C6469d.m23580c(this.f20031a);
                                }
                            };
                        } else {
                            ScannerFragment.this.f19972k.post(new Runnable() { // from class: com.chaoxing.android.scan.a0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ScannerFragment.C6469d.m23581d(this.f19990a, scanResultM23559S9);
                                }
                            });
                            return;
                        }
                    }
                } else if (hmsScanArrDecodeWithBitmap != null && hmsScanArrDecodeWithBitmap.length > 0 && TextUtils.isEmpty(hmsScanArrDecodeWithBitmap[0].getOriginalValue()) && hmsScanArrDecodeWithBitmap[0].getZoomValue() != 1.0d) {
                    ScannerFragment.this.f19980s = 0;
                    final double zoomValue = hmsScanArrDecodeWithBitmap[0].getZoomValue();
                    ScannerFragment.this.f19972k.post(new Runnable() { // from class: com.chaoxing.android.scan.b0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScannerFragment.C6469d.m23579b(this.f19992a, zoomValue);
                        }
                    });
                    return;
                } else {
                    ScannerFragment.m23525H9(ScannerFragment.this);
                    if (ScannerFragment.this.f19980s < 0) {
                        ScannerFragment.this.f19980s = 0;
                    }
                    handler = ScannerFragment.this.f19972k;
                    runnable = new Runnable() { // from class: com.chaoxing.android.scan.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScannerFragment.C6469d.m23580c(this.f20031a);
                        }
                    };
                }
                handler.postDelayed(runnable, 200L);
            } catch (Exception e12) {
                exc = e12;
                z11 = true;
                exc.printStackTrace();
                C2934b.m4126j().m4162i(C6475c.f19994a).m4157d("扫一扫识别异常", exc);
                if (!z11) {
                    ScannerFragment.this.f19972k.postDelayed(new Runnable() { // from class: com.chaoxing.android.scan.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScannerFragment.C6469d.m23580c(this.f20031a);
                        }
                    }, 200L);
                }
            } catch (Throwable th4) {
                th2 = th4;
                z11 = true;
                if (!z11) {
                    ScannerFragment.this.f19972k.postDelayed(new Runnable() { // from class: com.chaoxing.android.scan.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScannerFragment.C6469d.m23580c(this.f20031a);
                        }
                    }, 200L);
                    throw th2;
                }
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.scan.ScannerFragment$e */
    public class RunnableC6470e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6470e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ScannerFragment.this.f19968g.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: G9 */
    public static /* synthetic */ int m23524G9(ScannerFragment scannerFragment) {
        int i11 = scannerFragment.f19980s;
        scannerFragment.f19980s = i11 + 1;
        return i11;
    }

    /* renamed from: H9 */
    public static /* synthetic */ int m23525H9(ScannerFragment scannerFragment) {
        int i11 = scannerFragment.f19980s;
        scannerFragment.f19980s = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m23527U9() throws IOException {
        Camera camera;
        if (this.f19969h == null) {
            return;
        }
        int iM23556P9 = m23556P9();
        if (iM23556P9 == -1) {
            m23565ca();
            C2934b.m4126j().m4162i(C6475c.f19994a).m4165l("打开相机失败 cameraId=" + iM23556P9);
            return;
        }
        if (this.f19970i != null) {
            m23570ha();
        }
        try {
            int iM23558R9 = m23558R9();
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(iM23556P9, cameraInfo);
            Camera cameraOpen = Camera.open(iM23556P9);
            this.f19970i = cameraOpen;
            Camera.Parameters parameters = cameraOpen.getParameters();
            Camera.Size sizeM23585a = C6478d0.m23585a(parameters.getSupportedPictureSizes(), new Size(this.f19969h.getWidth(), this.f19969h.getHeight()));
            Camera.Size sizeM23586b = C6478d0.m23586b(parameters.getSupportedPreviewSizes(), new Size(sizeM23585a.width, sizeM23585a.height));
            parameters.setPreviewSize(sizeM23586b.width, sizeM23586b.height);
            parameters.setPictureSize(sizeM23585a.width, sizeM23585a.height);
            parameters.setRotation(m23551K9(cameraInfo, iM23558R9));
            if (parameters.getSupportedFocusModes().contains("continuous-picture")) {
                parameters.setFocusMode("continuous-picture");
            }
            if (parameters.getSupportedPreviewFormats().contains(17)) {
                parameters.setPreviewFormat(17);
            }
            if (parameters.getSupportedPictureFormats().contains(256)) {
                parameters.setPictureFormat(256);
                parameters.setJpegQuality(100);
            }
            this.f19970i.setParameters(parameters);
            this.f19969h.m23439a(sizeM23586b.width, sizeM23586b.height);
            int iM23552L9 = m23552L9(cameraInfo, iM23558R9);
            this.f19971j = iM23552L9;
            this.f19970i.setDisplayOrientation(iM23552L9);
            this.f19970i.setPreviewCallback(this.f19981t);
            this.f19970i.setPreviewDisplay(this.f19969h.getHolder());
            try {
                this.f19970i.startPreview();
                m23566da();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (!this.f19975n.compareAndSet(false, true) || (camera = this.f19970i) == null) {
                    return;
                }
                try {
                    camera.release();
                    this.f19970i = null;
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                new Handler().post(new RunnableC6467b());
            }
        } catch (Exception e13) {
            e13.printStackTrace();
            m23565ca();
            C2934b.m4126j().m4162i(C6475c.f19994a).m4157d("打开相机失败", e13);
        }
    }

    /* renamed from: aa */
    public static ScannerFragment m23529aa() {
        return new ScannerFragment();
    }

    /* renamed from: ma */
    private void m23535ma() {
        if (this.f19970i != null) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f19969h.getWidth(), this.f19969h.getHeight(), Bitmap.Config.ARGB_8888);
                        this.f19968g.setImageDrawable(new ColorDrawable(0));
                        this.f19972k.removeCallbacks(this.f19982u);
                        this.f19968g.setVisibility(0);
                        PixelCopy.request(this.f19969h, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC6468c(bitmapCreateBitmap), this.f19969h.getHandler());
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                m23567ea();
                this.f19970i.stopPreview();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: I9 */
    public void m23549I9(@NonNull InterfaceC6473b interfaceC6473b) {
        if (this.f19965d.contains(interfaceC6473b)) {
            return;
        }
        this.f19965d.add(interfaceC6473b);
    }

    /* renamed from: J9 */
    public void m23550J9(@NonNull InterfaceC6482h interfaceC6482h) {
        if (this.f19966e.contains(interfaceC6482h)) {
            return;
        }
        this.f19966e.add(interfaceC6482h);
    }

    /* renamed from: K9 */
    public final int m23551K9(Camera.CameraInfo cameraInfo, int i11) {
        if (cameraInfo.facing == 1) {
            return (cameraInfo.orientation + i11) % 360;
        }
        return ((cameraInfo.orientation + i11) + (m23562Y9(i11) ? 180 : 0)) % 360;
    }

    /* renamed from: L9 */
    public final int m23552L9(Camera.CameraInfo cameraInfo, int i11) {
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i11) % 360)) % 360 : ((cameraInfo.orientation - i11) + 360) % 360;
    }

    /* renamed from: M9 */
    public final void m23553M9() {
        Iterator<InterfaceC6482h> it = this.f19966e.iterator();
        while (it.hasNext()) {
            it.next().onCanceled();
        }
    }

    /* renamed from: O9 */
    public int m23555O9(double d11) {
        Camera camera = this.f19970i;
        if (camera == null) {
            return -1;
        }
        List<Integer> zoomRatios = camera.getParameters().getZoomRatios();
        if (d11 >= Math.round(zoomRatios.get(zoomRatios.size() - 1).intValue() / 100.0f)) {
            return zoomRatios.size() - 1;
        }
        for (int i11 = 1; i11 < zoomRatios.size(); i11++) {
            double d12 = 100.0d * d11;
            if (zoomRatios.get(i11).intValue() >= d12 && zoomRatios.get(i11 - 1).intValue() <= d12) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Q9 */
    public float m23557Q9() {
        Camera camera = this.f19970i;
        if (camera == null) {
            return 0.0f;
        }
        Camera.Parameters parameters = camera.getParameters();
        return parameters.getZoom() / parameters.getMaxZoom();
    }

    /* renamed from: S9 */
    public final ScanResult m23559S9(Camera.Size size, Size size2, Camera.Size size3, HmsScan[] hmsScanArr) {
        boolean z11;
        int i11;
        int iMax;
        float f11;
        Camera.Size size4 = size3;
        HmsScan[] hmsScanArr2 = hmsScanArr;
        boolean z12 = this.f19971j == 90;
        int i12 = z12 ? size4.height : size4.width;
        int i13 = z12 ? size4.width : size4.height;
        int i14 = z12 ? size.height : size.width;
        int i15 = z12 ? size.width : size.height;
        int width = size2.getWidth();
        int height = size2.getHeight();
        int length = hmsScanArr2.length;
        ScanResult.Scan[] scanArr = new ScanResult.Scan[length];
        int i16 = 0;
        while (i16 < hmsScanArr2.length) {
            HmsScan hmsScan = hmsScanArr2[i16];
            Point[] pointArr = new Point[4];
            if (z12) {
                int i17 = size4.height;
                Point point = hmsScan.cornerPoints[3];
                pointArr[0] = new Point(i17 - point.y, point.x);
                int i18 = size4.height;
                Point point2 = hmsScan.cornerPoints[0];
                pointArr[1] = new Point(i18 - point2.y, point2.x);
                int i19 = size4.height;
                Point point3 = hmsScan.cornerPoints[1];
                pointArr[2] = new Point(i19 - point3.y, point3.x);
                int i21 = size4.height;
                Point point4 = hmsScan.cornerPoints[2];
                pointArr[3] = new Point(i21 - point4.y, point4.x);
                Point point5 = pointArr[0];
                Point point6 = new Point(point5.x, point5.y);
                Point point7 = pointArr[1];
                pointArr[0] = new Point(point7.x, point7.y);
                pointArr[1] = new Point(point6.x, point6.y);
                Point point8 = pointArr[3];
                Point point9 = new Point(point8.x, point8.y);
                Point point10 = pointArr[2];
                pointArr[3] = new Point(point10.x, point10.y);
                pointArr[2] = new Point(point9.x, point9.y);
                Point point11 = pointArr[0];
                Point point12 = new Point(point11.x, point11.y);
                Point point13 = pointArr[3];
                pointArr[0] = new Point(point13.x, point13.y);
                pointArr[3] = new Point(point12.x, point12.y);
                Point point14 = pointArr[1];
                Point point15 = new Point(point14.x, point14.y);
                Point point16 = pointArr[2];
                pointArr[1] = new Point(point16.x, point16.y);
                pointArr[2] = new Point(point15.x, point15.y);
            } else {
                Point point17 = hmsScan.cornerPoints[0];
                pointArr[0] = new Point(point17.x, point17.y);
                Point point18 = hmsScan.cornerPoints[1];
                pointArr[1] = new Point(point18.x, point18.y);
                Point point19 = hmsScan.cornerPoints[2];
                pointArr[2] = new Point(point19.x, point19.y);
                Point point20 = hmsScan.cornerPoints[3];
                pointArr[3] = new Point(point20.x, point20.y);
            }
            scanArr[i16] = new ScanResult.Scan(hmsScan.getOriginalValue(), pointArr);
            i16++;
            size4 = size3;
            hmsScanArr2 = hmsScanArr;
        }
        int iMax2 = Math.max(height, i15);
        int iMax3 = (iMax2 * i14) / i15;
        if (iMax3 < width) {
            iMax3 = Math.max(width, i14);
            iMax2 = (i15 * iMax3) / i14;
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            iMax = Math.max(i13, iMax2);
            i11 = (i12 * iMax) / i13;
            f11 = iMax / i13;
        } else {
            int iMax4 = Math.max(i12, iMax3);
            int i22 = (i13 * iMax4) / i12;
            float f12 = iMax4 / i12;
            i11 = iMax4;
            iMax = i22;
            f11 = f12;
        }
        for (int i23 = 0; i23 < length; i23++) {
            Point[] pointArr2 = scanArr[i23].cornerPoints;
            Point point21 = pointArr2[0];
            point21.x = (int) (point21.x * f11);
            point21.y = (int) (point21.y * f11);
            Point point22 = pointArr2[1];
            point22.x = (int) (point22.x * f11);
            point22.y = (int) (point22.y * f11);
            Point point23 = pointArr2[2];
            point23.x = (int) (point23.x * f11);
            point23.y = (int) (point23.y * f11);
            Point point24 = pointArr2[3];
            point24.x = (int) (point24.x * f11);
            point24.y = (int) (point24.y * f11);
        }
        return new ScanResult(i11, iMax, scanArr);
    }

    /* renamed from: V9 */
    public final void m23560V9() {
        AutoFitSurfaceView autoFitSurfaceView = new AutoFitSurfaceView(requireContext());
        this.f19969h = autoFitSurfaceView;
        SurfaceHolder holder = autoFitSurfaceView.getHolder();
        holder.setType(3);
        holder.addCallback(new SurfaceHolderCallbackC6466a());
        this.f19967f.removeAllViews();
        this.f19967f.addView(this.f19969h);
    }

    /* renamed from: X9 */
    public boolean m23561X9() {
        Camera camera = this.f19970i;
        if (camera != null) {
            return Objects.equals(camera.getParameters().getFlashMode(), "torch");
        }
        return false;
    }

    /* renamed from: Y9 */
    public final boolean m23562Y9(int i11) {
        return i11 == 90 || i11 == 270;
    }

    /* renamed from: Z9 */
    public final boolean m23563Z9(ScanResult scanResult, Size size) {
        boolean z11 = true;
        for (ScanResult.Scan scan : scanResult.scans) {
            Point[] pointArr = scan.cornerPoints;
            int iMax = Math.max(pointArr[0].x, pointArr[3].x);
            int iMax2 = Math.max(pointArr[0].y, pointArr[1].y);
            int iMin = Math.min(pointArr[1].x, pointArr[2].x);
            int iMin2 = Math.min(pointArr[2].y, pointArr[3].y);
            RectF rectF = new RectF(Math.min(iMax, iMin), Math.min(iMax2, iMin2), Math.max(iMax, iMin), Math.max(iMax2, iMin2));
            if (rectF.left < size.getWidth() + ErrorConstant.ERROR_NO_NETWORK && rectF.bottom < size.getHeight() + ErrorConstant.ERROR_NO_NETWORK) {
                z11 = false;
            }
        }
        return z11;
    }

    /* renamed from: ba */
    public final void m23564ba() {
        Iterator<InterfaceC6482h> it = this.f19966e.iterator();
        while (it.hasNext()) {
            it.next().mo23516a();
        }
    }

    /* renamed from: da */
    public final void m23566da() {
        Iterator<InterfaceC6473b> it = this.f19965d.iterator();
        while (it.hasNext()) {
            it.next().mo23515b();
        }
    }

    /* renamed from: ea */
    public final void m23567ea() {
        Iterator<InterfaceC6473b> it = this.f19965d.iterator();
        while (it.hasNext()) {
            it.next().mo23514a();
        }
    }

    /* renamed from: fa */
    public final void m23568fa(ScanResult scanResult) {
        Iterator<InterfaceC6482h> it = this.f19966e.iterator();
        while (it.hasNext()) {
            it.next().mo23517b(scanResult);
        }
    }

    /* renamed from: ga */
    public void m23569ga() {
        this.f19977p.set(true);
        m23535ma();
    }

    /* renamed from: ha */
    public final void m23570ha() {
        Camera camera = this.f19970i;
        if (camera != null) {
            try {
                camera.release();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f19970i = null;
            m23567ea();
        }
    }

    /* renamed from: ia */
    public final void m23571ia() {
        new C38876c(this).m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.android.scan.u
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ScannerFragment.m23530i9(this.f20026a, (C38875b) obj);
            }
        });
    }

    /* renamed from: ja */
    public final void m23572ja() throws IOException {
        if (this.f19970i == null || this.f19977p.get()) {
            return;
        }
        try {
            this.f19972k.removeCallbacks(this.f19982u);
            this.f19972k.postDelayed(this.f19982u, 1000L);
            this.f19970i.startPreview();
            m23566da();
        } catch (Exception e11) {
            e11.printStackTrace();
            C2934b.m4126j().m4162i(C6475c.f19994a).m4157d("打开相机失败", e11);
            m23527U9();
        }
    }

    /* renamed from: ka */
    public void m23573ka() throws IOException {
        this.f19977p.set(false);
        m23572ja();
    }

    /* renamed from: la */
    public void m23574la(float f11) {
        Camera camera = this.f19970i;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.isZoomSupported()) {
                int zoom = parameters.getZoom();
                int maxZoom = parameters.getMaxZoom();
                int i11 = (int) (maxZoom * f11);
                if (i11 < 0) {
                    maxZoom = 0;
                } else if (i11 <= maxZoom) {
                    maxZoom = i11;
                }
                if (maxZoom != zoom) {
                    parameters.setZoom(maxZoom);
                    this.f19970i.setParameters(parameters);
                    this.f19974m = true;
                }
            }
        }
    }

    /* renamed from: na */
    public void m23575na() {
        Camera camera = this.f19970i;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                List<String> supportedFlashModes = parameters.getSupportedFlashModes();
                if (supportedFlashModes == null || !supportedFlashModes.contains(C37120q0.f137322e)) {
                    return;
                }
                parameters.setFlashMode(C37120q0.f137322e);
                this.f19970i.setParameters(parameters);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: oa */
    public void m23576oa() {
        Camera camera = this.f19970i;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                List<String> supportedFlashModes = parameters.getSupportedFlashModes();
                if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
                    return;
                }
                parameters.setFlashMode("torch");
                this.f19970i.setParameters(parameters);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: pa */
    public final void m23577pa(double d11) {
        int iM23555O9;
        Camera camera = this.f19970i;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (!parameters.isZoomSupported() || (iM23555O9 = m23555O9(d11)) < 0) {
                return;
            }
            parameters.setZoom(iM23555O9);
            this.f19970i.setParameters(parameters);
        }
    }

    /* renamed from: T9 */
    private void m23526T9() {
        if (m23554N9()) {
            m23560V9();
        } else {
            m23571ia();
        }
    }

    /* renamed from: W9 */
    private void m23528W9() {
        View view = getView();
        if (view == null) {
            return;
        }
        this.f19967f = (FrameLayout) view.findViewById(C6451R.id.previewLayout);
        ImageView imageView = (ImageView) view.findViewById(C6451R.id.ivLastFrame);
        this.f19968g = imageView;
        imageView.setVisibility(8);
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m23530i9(ScannerFragment scannerFragment, C38875b c38875b) {
        scannerFragment.getClass();
        if (c38875b.f141759b) {
            scannerFragment.m23560V9();
        } else if (c38875b.f141760c) {
            new MaterialAlertDialogBuilder(scannerFragment.requireContext()).setMessage(C6451R.string.cx_scan_request_permission_rationale_camera).setCancelable(false).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC6496w(scannerFragment)).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC6495v(scannerFragment)).show();
        } else {
            new MaterialAlertDialogBuilder(scannerFragment.requireContext()).setMessage(C6451R.string.cx_scan_request_permission_settings_camera).setCancelable(false).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC6498y(scannerFragment)).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC6497x(scannerFragment)).show();
        }
    }

    /* renamed from: N9 */
    public final boolean m23554N9() {
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.CAMERA") == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: P9 */
    public final int m23556P9() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i11 = 0; i11 < numberOfCameras; i11++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i11, cameraInfo);
            if (cameraInfo.facing == 0) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: R9 */
    public final int m23558R9() {
        int rotation = ((WindowManager) requireContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    return 0;
                }
                return 270;
            }
            return 180;
        }
        return 90;
    }

    /* renamed from: ca */
    public final void m23565ca() {
        m23553M9();
        Toast.makeText(requireContext(), C6451R.string.cx_scan_toast_scan_open_camera_failed, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f19973l = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.chaoxing.android.scan.t
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f20025a.m23571ia();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6451R.layout.cx_scan_fragment_scanner, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        m23570ha();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m23535ma();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws IOException {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m23572ja();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m23528W9();
        m23526T9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
