package com.chaoxing.facedetection.widget;

import android.annotation.SuppressLint;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import androidx.collection.SparseArrayCompat;
import com.chaoxing.facedetection.widget.AbstractC6917c;
import com.chaoxing.facedetection.widget.AbstractC6920f;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6915a extends AbstractC6917c {

    /* renamed from: y */
    public static final int f21747y = -1;

    /* renamed from: z */
    public static final SparseArrayCompat<String> f21748z;

    /* renamed from: c */
    public int f21749c;

    /* renamed from: d */
    public final AtomicBoolean f21750d;

    /* renamed from: e */
    public Camera f21751e;

    /* renamed from: f */
    public Camera.Parameters f21752f;

    /* renamed from: g */
    public final Camera.CameraInfo f21753g;

    /* renamed from: h */
    public final C6922h f21754h;

    /* renamed from: i */
    public final C6922h f21755i;

    /* renamed from: j */
    public AspectRatio f21756j;

    /* renamed from: k */
    public boolean f21757k;

    /* renamed from: l */
    public boolean f21758l;

    /* renamed from: m */
    public int f21759m;

    /* renamed from: n */
    public int f21760n;

    /* renamed from: o */
    public int f21761o;

    /* renamed from: p */
    public int f21762p;

    /* renamed from: q */
    public int f21763q;

    /* renamed from: r */
    public C6921g f21764r;

    /* renamed from: s */
    public C6921g f21765s;

    /* renamed from: t */
    public boolean f21766t;

    /* renamed from: u */
    public boolean f21767u;

    /* renamed from: v */
    public byte[] f21768v;

    /* renamed from: w */
    public byte[] f21769w;

    /* renamed from: x */
    public Camera.PreviewCallback f21770x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.a$a */
    public class a implements AbstractC6920f.a {
        public a() {
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6920f.a
        /* renamed from: a */
        public void mo25544a() {
            AbstractC6917c.a aVar;
            C6915a c6915a = C6915a.this;
            if (c6915a.f21751e == null || (aVar = c6915a.f21776a) == null) {
                return;
            }
            aVar.mo25495a();
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6920f.a
        /* renamed from: b */
        public void mo25545b() throws IOException {
            Camera camera = C6915a.this.f21751e;
            if (camera != null) {
                camera.lock();
                C6915a.this.m25519M();
                C6915a.this.m25542y();
                AbstractC6917c.a aVar = C6915a.this.f21776a;
                if (aVar != null) {
                    aVar.mo25500f();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.a$b */
    public class b implements Camera.PreviewCallback {
        public b() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            try {
                C6915a c6915a = C6915a.this;
                if (c6915a.f21751e != null) {
                    Camera.Size previewSize = (c6915a.f21752f == null ? C6915a.this.f21751e.getParameters() : C6915a.this.f21752f).getPreviewSize();
                    int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(C6915a.this.f21751e.getParameters().getPreviewFormat())) / 8;
                    if (bArr == null || bArr.length == bitsPerPixel) {
                        C6915a.this.f21751e.addCallbackBuffer(bArr);
                    } else {
                        C6915a.this.m25518L();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                C6915a.this.f21776a.mo25498d(bArr);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.a$c */
    public class c implements Camera.PictureCallback {
        public c() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            C6915a.this.f21750d.set(false);
            C6915a.this.f21776a.mo25496b(bArr);
            camera.cancelAutoFocus();
            try {
                camera.startPreview();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    static {
        SparseArrayCompat<String> sparseArrayCompat = new SparseArrayCompat<>();
        f21748z = sparseArrayCompat;
        sparseArrayCompat.put(0, C37120q0.f137322e);
        sparseArrayCompat.put(1, C37120q0.f137321d);
        sparseArrayCompat.put(2, "torch");
        sparseArrayCompat.put(3, "auto");
        sparseArrayCompat.put(4, "red-eye");
    }

    /* renamed from: A */
    public final int m25507A(int i11) {
        Camera.CameraInfo cameraInfo = this.f21753g;
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i11) % 360)) % 360 : ((cameraInfo.orientation - i11) + 360) % 360;
    }

    /* renamed from: B */
    public final AspectRatio m25508B() {
        Iterator<AspectRatio> it = this.f21754h.m25577d().iterator();
        AspectRatio next = null;
        while (it.hasNext()) {
            next = it.next();
            if (next.equals(InterfaceC6918d.f21778a)) {
                break;
            }
        }
        return next;
    }

    /* renamed from: D */
    public final C6921g m25510D(SortedSet<C6921g> sortedSet) {
        C6921g next = null;
        if (this.f21764r != null) {
            for (C6921g c6921g : sortedSet) {
                if (c6921g.m25573c() > this.f21764r.m25573c() || c6921g.m25572b() > this.f21764r.m25572b()) {
                    return next == null ? c6921g : next;
                }
                next = c6921g;
            }
        }
        if (!this.f21777b.mo25566j()) {
            return sortedSet.first();
        }
        int iM25565i = this.f21777b.m25565i();
        int iM25559c = this.f21777b.m25559c();
        Iterator<C6921g> it = sortedSet.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (iM25559c <= next.m25573c() && iM25565i <= next.m25572b()) {
                break;
            }
        }
        return next;
    }

    /* renamed from: E */
    public final C6921g m25511E(C6921g c6921g) {
        if (c6921g != null) {
            SortedSet<C6921g> sortedSetM25579f = this.f21755i.m25579f(AspectRatio.m25479of(c6921g.m25573c(), c6921g.m25572b()));
            if (sortedSetM25579f == null) {
                sortedSetM25579f = this.f21755i.m25579f(this.f21756j);
            }
            if (sortedSetM25579f != null) {
                C6921g c6921g2 = null;
                for (C6921g c6921g3 : sortedSetM25579f) {
                    if (c6921g3.m25573c() > c6921g.m25573c() || c6921g3.m25572b() > c6921g.m25572b()) {
                        return c6921g2 == null ? c6921g3 : c6921g2;
                    }
                    c6921g2 = c6921g3;
                }
            }
        }
        return m25512F(c6921g);
    }

    /* renamed from: F */
    public final C6921g m25512F(C6921g c6921g) {
        List<Camera.Size> supportedPictureSizes = this.f21751e.getParameters().getSupportedPictureSizes();
        for (Camera.Size size : supportedPictureSizes) {
            if (size.width <= c6921g.m25573c() && size.height <= c6921g.m25572b()) {
                return new C6921g(size.width, size.height);
            }
        }
        if (supportedPictureSizes.size() <= 0) {
            return new C6921g(1280, 720);
        }
        Camera.Size size2 = supportedPictureSizes.get(supportedPictureSizes.size() - 1);
        return new C6921g(size2.width, size2.height);
    }

    /* renamed from: G */
    public final boolean m25513G(int i11) {
        return i11 == 90 || i11 == 270;
    }

    /* renamed from: H */
    public final boolean m25514H() {
        if (this.f21751e != null) {
            m25515I();
        }
        try {
            Camera cameraOpen = Camera.open(this.f21749c);
            this.f21751e = cameraOpen;
            Camera.Parameters parameters = cameraOpen.getParameters();
            this.f21752f = parameters;
            parameters.setPreviewFormat(17);
            this.f21754h.m25575b();
            for (Camera.Size size : this.f21752f.getSupportedPreviewSizes()) {
                this.f21754h.m25574a(new C6921g(size.width, size.height));
            }
            this.f21755i.m25575b();
            for (Camera.Size size2 : this.f21752f.getSupportedPictureSizes()) {
                this.f21755i.m25574a(new C6921g(size2.width, size2.height));
            }
            if (this.f21756j == null) {
                this.f21756j = InterfaceC6918d.f21778a;
            }
            m25542y();
            int iM25507A = m25507A(this.f21761o);
            this.f21751e.setDisplayOrientation(iM25507A);
            this.f21763q = iM25507A;
            this.f21776a.mo25497c();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC6917c.a aVar = this.f21776a;
            if (aVar == null) {
                return false;
            }
            aVar.mo25501g(e11);
            return false;
        }
    }

    /* renamed from: I */
    public final void m25515I() {
        Camera camera = this.f21751e;
        if (camera != null) {
            camera.release();
            this.f21751e = null;
            this.f21776a.onCameraClosed();
        }
    }

    /* renamed from: J */
    public final boolean m25516J(boolean z11) {
        this.f21758l = z11;
        if (!mo25529j()) {
            return false;
        }
        List<String> supportedFocusModes = this.f21752f.getSupportedFocusModes();
        if (z11 && supportedFocusModes.contains("continuous-picture")) {
            this.f21752f.setFocusMode("continuous-picture");
            return true;
        }
        if (supportedFocusModes.contains("fixed")) {
            this.f21752f.setFocusMode("fixed");
            return true;
        }
        if (supportedFocusModes.contains("infinity")) {
            this.f21752f.setFocusMode("infinity");
            return true;
        }
        this.f21752f.setFocusMode(supportedFocusModes.get(0));
        return true;
    }

    /* renamed from: L */
    public void m25518L() {
        if (!this.f21767u) {
            this.f21751e.setPreviewCallbackWithBuffer(null);
            return;
        }
        if (this.f21777b.mo25566j()) {
            Camera.Parameters parameters = this.f21752f;
            if (parameters == null) {
                parameters = this.f21751e.getParameters();
            }
            Camera.Size previewSize = parameters.getPreviewSize();
            int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(parameters.getPreviewFormat())) / 8;
            byte[] bArr = this.f21768v;
            if (bArr == null || bArr.length != bitsPerPixel) {
                this.f21768v = new byte[bitsPerPixel];
            }
            byte[] bArr2 = this.f21769w;
            if (bArr2 == null || bArr2.length != bitsPerPixel) {
                this.f21769w = new byte[bitsPerPixel];
            }
            this.f21751e.addCallbackBuffer(this.f21768v);
            this.f21751e.addCallbackBuffer(this.f21769w);
            this.f21751e.setPreviewCallbackWithBuffer(this.f21770x);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: M */
    public void m25519M() throws IOException {
        try {
            if (this.f21777b.mo25560d() == SurfaceHolder.class) {
                this.f21751e.setPreviewDisplay(this.f21777b.m25562f());
            } else {
                this.f21751e.setPreviewTexture((SurfaceTexture) this.f21777b.mo25563g());
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public void m25520N() {
        if (this.f21750d.getAndSet(true)) {
            return;
        }
        this.f21751e.takePicture(null, null, null, new c());
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: a */
    public AspectRatio mo25521a() {
        return this.f21756j;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: c */
    public Camera mo25523c() {
        return this.f21751e;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: d */
    public int mo25524d() {
        return this.f21763q;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: e */
    public int mo25525e() {
        return this.f21762p;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: f */
    public int mo25526f() {
        return this.f21759m;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: g */
    public int mo25527g() {
        return this.f21760n;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: h */
    public Set<AspectRatio> mo25528h() {
        C6922h c6922h = this.f21754h;
        for (AspectRatio aspectRatio : c6922h.m25577d()) {
            if (this.f21755i.m25579f(aspectRatio) == null) {
                c6922h.m25578e(aspectRatio);
            }
        }
        return c6922h.m25577d();
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: j */
    public boolean mo25529j() {
        return this.f21751e != null;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: k */
    public boolean mo25530k(AspectRatio aspectRatio) {
        if (this.f21756j == null || !mo25529j()) {
            this.f21756j = aspectRatio;
            return true;
        }
        if (this.f21756j.equals(aspectRatio)) {
            return false;
        }
        if (this.f21754h.m25579f(aspectRatio) != null) {
            this.f21756j = aspectRatio;
            m25542y();
            return true;
        }
        throw new UnsupportedOperationException(aspectRatio + " is not supported");
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: l */
    public void mo25531l(boolean z11) {
        if (this.f21758l != z11 && m25516J(z11)) {
            this.f21751e.setParameters(this.f21752f);
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: m */
    public void mo25532m(int i11) {
        if (this.f21761o == i11) {
            return;
        }
        this.f21761o = i11;
        if (mo25529j()) {
            if (this.f21766t) {
                int iM25543z = m25543z(i11);
                this.f21752f.setRotation(iM25543z);
                this.f21762p = iM25543z;
            }
            this.f21751e.setParameters(this.f21752f);
            int iM25507A = m25507A(i11);
            this.f21751e.setDisplayOrientation(iM25507A);
            this.f21763q = iM25507A;
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: n */
    public void mo25533n(boolean z11) {
        if (this.f21767u == z11) {
            return;
        }
        this.f21767u = z11;
        if (mo25529j()) {
            m25518L();
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: o */
    public void mo25534o(int i11) throws IOException {
        if (this.f21759m == i11) {
            return;
        }
        this.f21759m = i11;
        if (mo25529j()) {
            mo25540u();
            mo25539t();
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: p */
    public void mo25535p(int i11) {
        if (i11 != this.f21760n && m25517K(i11)) {
            this.f21751e.setParameters(this.f21752f);
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: q */
    public void mo25536q(boolean z11) {
        this.f21766t = z11;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: r */
    public void mo25537r(C6921g c6921g) {
        C6921g c6921g2 = this.f21765s;
        if (c6921g2 == null && c6921g == null) {
            return;
        }
        if (c6921g2 == null || !c6921g2.equals(c6921g)) {
            this.f21765s = c6921g;
            if (mo25529j()) {
                m25542y();
            }
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: s */
    public void mo25538s(C6921g c6921g) {
        C6921g c6921g2 = this.f21764r;
        if (c6921g2 == null && c6921g == null) {
            return;
        }
        if (c6921g2 == null || !c6921g2.equals(c6921g)) {
            this.f21764r = c6921g;
            if (mo25529j()) {
                m25542y();
            }
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: u */
    public void mo25540u() {
        AbstractC6917c.a aVar = this.f21776a;
        if (aVar != null) {
            aVar.mo25499e();
        }
        Camera camera = this.f21751e;
        if (camera != null) {
            try {
                camera.stopPreview();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f21757k = false;
        m25515I();
        this.f21768v = null;
        this.f21769w = null;
    }

    /* renamed from: y */
    public void m25542y() {
        SortedSet<C6921g> sortedSetM25579f = this.f21754h.m25579f(this.f21756j);
        if (sortedSetM25579f == null) {
            AspectRatio aspectRatioM25508B = m25508B();
            this.f21756j = aspectRatioM25508B;
            sortedSetM25579f = this.f21754h.m25579f(aspectRatioM25508B);
        }
        C6921g c6921gM25510D = m25510D(sortedSetM25579f);
        C6921g c6921g = this.f21765s;
        if (c6921g == null) {
            c6921g = c6921gM25510D;
        }
        C6921g c6921gM25511E = m25511E(c6921g);
        if (this.f21757k) {
            try {
                this.f21751e.stopPreview();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f21752f.setPreviewSize(c6921gM25510D.m25573c(), c6921gM25510D.m25572b());
        this.f21752f.setPictureSize(c6921gM25511E.m25573c(), c6921gM25511E.m25572b());
        if (this.f21766t) {
            int iM25543z = m25543z(this.f21761o);
            this.f21752f.setRotation(iM25543z);
            this.f21762p = iM25543z;
        }
        m25516J(this.f21758l);
        m25517K(this.f21760n);
        this.f21751e.setParameters(this.f21752f);
        m25518L();
        if (this.f21757k && this.f21777b.mo25566j()) {
            try {
                this.f21751e.startPreview();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: z */
    public final int m25543z(int i11) {
        Camera.CameraInfo cameraInfo = this.f21753g;
        if (cameraInfo.facing == 1) {
            return (cameraInfo.orientation + i11) % 360;
        }
        return ((this.f21753g.orientation + i11) + (m25513G(i11) ? 180 : 0)) % 360;
    }

    public C6915a(AbstractC6917c.a aVar, AbstractC6920f abstractC6920f) {
        super(aVar, abstractC6920f);
        this.f21750d = new AtomicBoolean(false);
        this.f21753g = new Camera.CameraInfo();
        this.f21754h = new C6922h();
        this.f21755i = new C6922h();
        this.f21766t = true;
        this.f21767u = true;
        this.f21770x = new b();
        abstractC6920f.m25568l(new a());
    }

    /* renamed from: C */
    public final void m25509C() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i11 = 0; i11 < numberOfCameras; i11++) {
            Camera.getCameraInfo(i11, this.f21753g);
            if (this.f21753g.facing == this.f21759m) {
                this.f21749c = i11;
                return;
            }
        }
        this.f21749c = 0;
    }

    /* renamed from: K */
    public final boolean m25517K(int i11) {
        if (mo25529j()) {
            List<String> supportedFlashModes = this.f21752f.getSupportedFlashModes();
            SparseArrayCompat<String> sparseArrayCompat = f21748z;
            String str = sparseArrayCompat.get(i11);
            if (supportedFlashModes != null && supportedFlashModes.contains(str)) {
                this.f21752f.setFlashMode(str);
                this.f21760n = i11;
                return true;
            }
            String str2 = sparseArrayCompat.get(this.f21760n);
            if (supportedFlashModes != null && supportedFlashModes.contains(str2)) {
                return false;
            }
            this.f21752f.setFlashMode(C37120q0.f137322e);
            this.f21760n = 0;
            return true;
        }
        this.f21760n = i11;
        return false;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: b */
    public boolean mo25522b() {
        if (!mo25529j()) {
            return this.f21758l;
        }
        String focusMode = this.f21752f.getFocusMode();
        if (focusMode != null && focusMode.contains("continuous")) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: t */
    public boolean mo25539t() throws IOException {
        m25509C();
        if (m25514H()) {
            this.f21757k = true;
            if (this.f21777b.mo25566j()) {
                m25519M();
                try {
                    this.f21751e.startPreview();
                    AbstractC6917c.a aVar = this.f21776a;
                    if (aVar != null) {
                        aVar.mo25500f();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6917c
    /* renamed from: v */
    public void mo25541v() {
        if (mo25529j()) {
            m25520N();
        }
    }
}
