package com.chaoxing.ocr.p261ui.camera;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.chaoxing.ocr.p261ui.camera.CameraView;
import com.chaoxing.ocr.p261ui.camera.InterfaceC23471d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.ocr.ui.camera.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23468a implements InterfaceC23471d {

    /* renamed from: f */
    public int f86822f;

    /* renamed from: i */
    public Context f86825i;

    /* renamed from: j */
    public Camera f86826j;

    /* renamed from: k */
    public Camera.Parameters f86827k;

    /* renamed from: l */
    public InterfaceC23472e f86828l;

    /* renamed from: n */
    public f f86830n;

    /* renamed from: o */
    public View f86831o;

    /* renamed from: q */
    public InterfaceC23471d.b f86833q;

    /* renamed from: s */
    public Camera.Size f86835s;

    /* renamed from: w */
    public SurfaceTexture f86839w;

    /* renamed from: d */
    public int f86820d = 0;

    /* renamed from: e */
    public int f86821e = 0;

    /* renamed from: g */
    public AtomicBoolean f86823g = new AtomicBoolean(false);

    /* renamed from: h */
    public AtomicBoolean f86824h = new AtomicBoolean(false);

    /* renamed from: m */
    public Rect f86829m = new Rect();

    /* renamed from: p */
    public int f86832p = 0;

    /* renamed from: r */
    public int f86834r = 0;

    /* renamed from: t */
    public final int f86836t = 0;

    /* renamed from: u */
    public final int f86837u = 1;

    /* renamed from: v */
    public int f86838v = 0;

    /* renamed from: x */
    public byte[] f86840x = null;

    /* renamed from: y */
    public Camera.PreviewCallback f86841y = new b();

    /* renamed from: z */
    public TextureView.SurfaceTextureListener f86842z = new c();

    /* renamed from: A */
    public Comparator<Camera.Size> f86819A = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ InterfaceC23471d.c val$onTakePictureCallback;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.ocr.ui.camera.a$a$a, reason: collision with other inner class name */
        public class C42169a implements Camera.PictureCallback {
            public C42169a() {
            }

            @Override // android.hardware.Camera.PictureCallback
            public void onPictureTaken(byte[] bArr, Camera camera) throws IOException {
                C23468a.this.m94170I(false);
                C23468a.this.f86823g.set(false);
                InterfaceC23471d.c cVar = a.this.val$onTakePictureCallback;
                if (cVar != null) {
                    cVar.mo94142b(bArr);
                }
            }
        }

        public a(InterfaceC23471d.c cVar) {
            this.val$onTakePictureCallback = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23468a.this.f86826j.takePicture(null, null, new C42169a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.a$b */
    public class b implements Camera.PreviewCallback {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.ocr.ui.camera.a$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ byte[] val$data;

            public a(byte[] bArr) {
                this.val$data = bArr;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23468a.this.m94164C(this.val$data);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            if (!C23468a.this.f86824h.get() && C23468a.m94157r(C23468a.this) % 5 == 0 && bArr.length == C23468a.this.f86827k.getPreviewSize().width * C23468a.this.f86827k.getPreviewSize().height * 1.5d) {
                camera.addCallbackBuffer(C23468a.this.f86840x);
                C23470c.m94230c(new a(bArr));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.a$c */
    public class c implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) throws IOException {
            C23468a.this.f86839w = surfaceTexture;
            C23468a.this.m94163B();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) throws IOException {
            C23468a c23468a = C23468a.this;
            c23468a.m94165D(c23468a.f86830n.getWidth(), C23468a.this.f86830n.getHeight());
            C23468a.this.m94170I(false);
            C23468a.this.m94167F();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            C23468a.this.m94167F();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.a$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.ocr.ui.camera.a$d$a */
        public class a implements Camera.AutoFocusCallback {
            public a() {
            }

            @Override // android.hardware.Camera.AutoFocusCallback
            public void onAutoFocus(boolean z11, Camera camera) {
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (C23468a.this) {
                try {
                    if (C23468a.this.f86826j != null && !C23468a.this.f86823g.get()) {
                        try {
                            C23468a.this.f86826j.autoFocus(new a());
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.a$e */
    public class e implements Comparator<Camera.Size> {
        public e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            return Long.signum((size.width * size.height) - (size2.width * size2.height));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.a$f */
    public class f extends FrameLayout {

        /* renamed from: a */
        public TextureView f86848a;

        /* renamed from: b */
        public float f86849b;

        public f(Context context) {
            super(context);
            this.f86849b = 0.75f;
        }

        /* renamed from: c */
        public final void m94188c(int i11, int i12) {
            if (i11 < i12) {
                i12 = (int) (i11 * this.f86849b);
            } else {
                i11 = (int) (i12 * this.f86849b);
            }
            int width = (getWidth() - i11) / 2;
            int height = (getHeight() - i12) / 2;
            C23468a.this.f86829m.left = width;
            C23468a.this.f86829m.top = height;
            C23468a.this.f86829m.right = width + i11;
            C23468a.this.f86829m.bottom = height + i12;
        }

        /* renamed from: d */
        public void m94189d(float f11) {
            this.f86849b = f11;
            requestLayout();
            m94188c(getWidth(), getHeight());
        }

        /* renamed from: e */
        public void m94190e(TextureView textureView) {
            this.f86848a = textureView;
            removeAllViews();
            addView(textureView);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            super.onLayout(z11, i11, i12, i13, i14);
            this.f86848a.layout(C23468a.this.f86829m.left, C23468a.this.f86829m.top, C23468a.this.f86829m.right, C23468a.this.f86829m.bottom);
        }

        @Override // android.view.View
        public void onSizeChanged(int i11, int i12, int i13, int i14) {
            super.onSizeChanged(i11, i12, i13, i14);
            m94188c(i11, i12);
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: d */
    public void mo94176d() throws IOException {
        m94170I(true);
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: h */
    public void mo94180h(InterfaceC23471d.b bVar) {
        this.f86838v = 1;
        this.f86833q = bVar;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void start() throws IOException {
        m94170I(false);
    }

    /* renamed from: r */
    public static /* synthetic */ int m94157r(C23468a c23468a) {
        int i11 = c23468a.f86834r;
        c23468a.f86834r = i11 + 1;
        return i11;
    }

    /* renamed from: A */
    public final int m94162A() {
        int i11 = this.f86820d;
        if (i11 != 90) {
            return i11 != 270 ? 90 : 180;
        }
        return 0;
    }

    /* renamed from: B */
    public final void m94163B() throws IOException {
        try {
            if (this.f86826j == null) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                for (int i11 = 0; i11 < Camera.getNumberOfCameras(); i11++) {
                    Camera.getCameraInfo(i11, cameraInfo);
                    if (cameraInfo.facing == 0) {
                        this.f86821e = i11;
                    }
                }
                try {
                    this.f86826j = Camera.open(this.f86821e);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    m94170I(true);
                    return;
                }
            }
            if (this.f86827k == null) {
                Camera.Parameters parameters = this.f86826j.getParameters();
                this.f86827k = parameters;
                parameters.setPreviewFormat(17);
            }
            m94165D(this.f86830n.getWidth(), this.f86830n.getHeight());
            this.f86826j.setPreviewTexture(this.f86839w);
            m94167F();
            m94170I(false);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0050 -> B:33:0x0064). Please report as a decompilation issue!!! */
    /* renamed from: C */
    public final void m94164C(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (this.f86826j == null || bArr == null || this.f86835s == null) {
            return;
        }
        Camera.Size size = this.f86835s;
        YuvImage yuvImage = new YuvImage(bArr, 17, size.width, size.height, null);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                Camera.Size size2 = this.f86835s;
                yuvImage.compressToJpeg(new Rect(0, 0, size2.width, size2.height), 80, byteArrayOutputStream);
                if (this.f86833q.mo94137a(byteArrayOutputStream.toByteArray(), m94183y()) == 0) {
                    m94182x();
                }
                byteArrayOutputStream.close();
            } catch (OutOfMemoryError unused) {
                byteArrayOutputStream2 = byteArrayOutputStream;
                byteArrayOutputStream2.close();
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                try {
                    byteArrayOutputStream.close();
                    throw th4;
                } catch (Throwable th5) {
                    th5.printStackTrace();
                    throw th4;
                }
            }
        } catch (OutOfMemoryError unused2) {
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: D */
    public final void m94165D(int i11, int i12) {
        Camera camera;
        if (this.f86827k == null || (camera = this.f86826j) == null || i11 <= 0) {
            return;
        }
        Camera.Size sizeM94184z = m94184z(camera.getParameters().getSupportedPreviewSizes());
        this.f86835s = sizeM94184z;
        this.f86827k.setPreviewSize(sizeM94184z.width, sizeM94184z.height);
        f fVar = this.f86830n;
        Camera.Size size = this.f86835s;
        fVar.m94189d((size.width * 1.0f) / size.height);
        this.f86826j.setDisplayOrientation(m94162A());
        m94171J();
        try {
            this.f86826j.setParameters(this.f86827k);
        } catch (RuntimeException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F */
    public final void m94167F() {
        if (this.f86840x == null) {
            this.f86840x = new byte[((this.f86831o.getWidth() * this.f86831o.getHeight()) * ImageFormat.getBitsPerPixel(17)) / 8];
        }
        Camera camera = this.f86826j;
        if (camera == null || this.f86838v != 1) {
            return;
        }
        camera.addCallbackBuffer(this.f86840x);
        this.f86826j.setPreviewCallback(this.f86841y);
    }

    /* renamed from: G */
    public final void m94168G() {
        TextureView textureView = new TextureView(this.f86825i);
        this.f86830n.f86848a = textureView;
        this.f86830n.m94190e(textureView);
        this.f86831o = this.f86830n;
        textureView.setSurfaceTextureListener(this.f86842z);
    }

    /* renamed from: H */
    public final void m94169H() {
        C23470c.m94229b(new d());
    }

    /* renamed from: I */
    public final void m94170I(boolean z11) throws IOException {
        InterfaceC23472e interfaceC23472e;
        if (ContextCompat.checkSelfPermission(this.f86825i, "android.permission.CAMERA") != 0) {
            if (!z11 || (interfaceC23472e = this.f86828l) == null) {
                return;
            }
            interfaceC23472e.mo94120a();
            return;
        }
        Camera camera = this.f86826j;
        if (camera == null) {
            m94163B();
        } else {
            camera.startPreview();
            m94169H();
        }
    }

    /* renamed from: J */
    public final void m94171J() {
        Camera camera = this.f86826j;
        if (camera != null) {
            camera.stopPreview();
        }
    }

    /* renamed from: K */
    public final void m94172K(int i11) {
        if (i11 == 0) {
            this.f86827k.setFlashMode(C37120q0.f137322e);
        } else if (i11 == 1) {
            this.f86827k.setFlashMode("torch");
        } else if (i11 != 2) {
            this.f86827k.setFlashMode("auto");
        } else {
            this.f86827k.setFlashMode("auto");
        }
        this.f86826j.setParameters(this.f86827k);
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: a */
    public View mo94173a() {
        return this.f86831o;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: b */
    public void mo94174b(@CameraView.InterfaceC23467f int i11) {
        this.f86820d = i11;
        if (i11 == 0) {
            this.f86832p = 90;
        } else if (i11 == 90 || i11 != 270) {
            this.f86832p = 0;
        } else {
            this.f86832p = 180;
        }
        this.f86830n.requestLayout();
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: c */
    public Rect mo94175c() {
        return this.f86829m;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: e */
    public void mo94177e(InterfaceC23472e interfaceC23472e) {
        this.f86828l = interfaceC23472e;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: f */
    public void mo94178f(InterfaceC23471d.c cVar) throws IOException {
        if (this.f86823g.get()) {
            return;
        }
        int i11 = this.f86820d;
        if (i11 == 0) {
            this.f86827k.setRotation(90);
        } else if (i11 == 90) {
            this.f86827k.setRotation(0);
        } else if (i11 == 270) {
            this.f86827k.setRotation(180);
        }
        try {
            Camera.Size sizeM94184z = m94184z(this.f86826j.getParameters().getSupportedPictureSizes());
            this.f86827k.setPictureSize(sizeM94184z.width, sizeM94184z.height);
            this.f86826j.setParameters(this.f86827k);
            this.f86823g.set(true);
            m94181w();
            C23470c.m94230c(new a(cVar));
        } catch (RuntimeException e11) {
            e11.printStackTrace();
            m94170I(false);
            this.f86823g.set(false);
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    /* renamed from: g */
    public AtomicBoolean mo94179g() {
        return this.f86824h;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public int getFlashMode() {
        return this.f86822f;
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void pause() {
        if (this.f86826j != null) {
            m94171J();
        }
        setFlashMode(0);
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void resume() throws IOException {
        this.f86823g.set(false);
        if (this.f86826j == null) {
            m94166E();
            return;
        }
        this.f86830n.f86848a.setSurfaceTextureListener(this.f86842z);
        if (this.f86830n.f86848a.isAvailable()) {
            m94170I(false);
        }
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void setFlashMode(@InterfaceC23471d.a int i11) {
        if (this.f86822f == i11) {
            return;
        }
        this.f86822f = i11;
        m94172K(i11);
    }

    @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d
    public void stop() {
        Camera camera = this.f86826j;
        if (camera != null) {
            camera.setPreviewCallback(null);
            m94171J();
            Camera camera2 = this.f86826j;
            this.f86826j = null;
            camera2.release();
            this.f86826j = null;
            this.f86840x = null;
        }
    }

    /* renamed from: w */
    public final void m94181w() {
        this.f86826j.cancelAutoFocus();
        C23470c.m94228a();
    }

    /* renamed from: x */
    public final void m94182x() {
        Camera camera = this.f86826j;
        if (camera == null || this.f86838v != 1) {
            return;
        }
        camera.setPreviewCallback(null);
        m94171J();
    }

    /* renamed from: y */
    public int m94183y() {
        return this.f86832p;
    }

    /* renamed from: z */
    public final Camera.Size m94184z(List<Camera.Size> list) {
        int i11;
        int width = this.f86830n.f86848a.getWidth();
        int height = this.f86830n.f86848a.getHeight();
        Camera.Size size = list.get(0);
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size2 : list) {
            int i12 = size2.width;
            if (i12 < width || (i11 = size2.height) < height || i12 * height != i11 * width) {
                int i13 = size2.height;
                if (i13 >= width && i12 >= height && i12 * width == i13 * height) {
                    arrayList.add(size2);
                }
            } else {
                arrayList.add(size2);
            }
        }
        if (!arrayList.isEmpty()) {
            return (Camera.Size) Collections.min(arrayList, this.f86819A);
        }
        for (Camera.Size size3 : list) {
            if (size3.width > width && size3.height > height) {
                return size3;
            }
        }
        return size;
    }

    public C23468a(Context context) {
        this.f86825i = context;
        this.f86830n = new f(context);
        m94166E();
    }

    /* renamed from: E */
    public final void m94166E() {
        m94168G();
    }
}
