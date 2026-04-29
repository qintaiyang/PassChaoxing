package com.chaoxing.aivoiceui.image.camera;

import android.annotation.SuppressLint;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import androidx.collection.SparseArrayCompat;
import com.chaoxing.aivoiceui.image.camera.AbstractC5966c;
import com.chaoxing.aivoiceui.image.camera.AbstractC5969f;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5964a extends AbstractC5966c {

    /* renamed from: y */
    public static final int f17537y = -1;

    /* renamed from: z */
    public static final SparseArrayCompat<String> f17538z;

    /* renamed from: c */
    public int f17539c;

    /* renamed from: d */
    public final AtomicBoolean f17540d;

    /* renamed from: e */
    public Camera f17541e;

    /* renamed from: f */
    public Camera.Parameters f17542f;

    /* renamed from: g */
    public final Camera.CameraInfo f17543g;

    /* renamed from: h */
    public final C5971h f17544h;

    /* renamed from: i */
    public final C5971h f17545i;

    /* renamed from: j */
    public AspectRatio f17546j;

    /* renamed from: k */
    public boolean f17547k;

    /* renamed from: l */
    public boolean f17548l;

    /* renamed from: m */
    public int f17549m;

    /* renamed from: n */
    public int f17550n;

    /* renamed from: o */
    public int f17551o;

    /* renamed from: p */
    public int f17552p;

    /* renamed from: q */
    public int f17553q;

    /* renamed from: r */
    public C5970g f17554r;

    /* renamed from: s */
    public C5970g f17555s;

    /* renamed from: t */
    public boolean f17556t;

    /* renamed from: u */
    public boolean f17557u;

    /* renamed from: v */
    public byte[] f17558v;

    /* renamed from: w */
    public byte[] f17559w;

    /* renamed from: x */
    public Camera.PreviewCallback f17560x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.a$a */
    public class a implements AbstractC5969f.a {
        public a() {
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f.a
        /* renamed from: a */
        public void mo20406a() {
            AbstractC5966c.a aVar;
            C5964a c5964a = C5964a.this;
            if (c5964a.f17541e == null || (aVar = c5964a.f17566a) == null) {
                return;
            }
            aVar.mo20356a();
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f.a
        /* renamed from: b */
        public void mo20407b() throws IOException {
            Camera camera = C5964a.this.f17541e;
            if (camera != null) {
                camera.lock();
                C5964a.this.m20381M();
                C5964a.this.m20404y();
                AbstractC5966c.a aVar = C5964a.this.f17566a;
                if (aVar != null) {
                    aVar.mo20361f();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.a$b */
    public class b implements Camera.PreviewCallback {
        public b() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            try {
                C5964a c5964a = C5964a.this;
                if (c5964a.f17541e != null) {
                    Camera.Size previewSize = (c5964a.f17542f == null ? C5964a.this.f17541e.getParameters() : C5964a.this.f17542f).getPreviewSize();
                    int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(C5964a.this.f17541e.getParameters().getPreviewFormat())) / 8;
                    if (bArr == null || bArr.length == bitsPerPixel) {
                        C5964a.this.f17541e.addCallbackBuffer(bArr);
                    } else {
                        C5964a.this.m20380L();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                C5964a.this.f17566a.mo20359d(bArr);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.a$c */
    public class c implements Camera.PictureCallback {
        public c() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            C5964a.this.f17540d.set(false);
            C5964a.this.f17566a.mo20357b(bArr);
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
        f17538z = sparseArrayCompat;
        sparseArrayCompat.put(0, C37120q0.f137322e);
        sparseArrayCompat.put(1, C37120q0.f137321d);
        sparseArrayCompat.put(2, "torch");
        sparseArrayCompat.put(3, "auto");
        sparseArrayCompat.put(4, "red-eye");
    }

    /* renamed from: A */
    public final int m20369A(int i11) {
        Camera.CameraInfo cameraInfo = this.f17543g;
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i11) % 360)) % 360 : ((cameraInfo.orientation - i11) + 360) % 360;
    }

    /* renamed from: B */
    public final AspectRatio m20370B() {
        Iterator<AspectRatio> it = this.f17544h.m20440d().iterator();
        AspectRatio next = null;
        while (it.hasNext()) {
            next = it.next();
            if (next.equals(InterfaceC5967d.f17568a)) {
                break;
            }
        }
        return next;
    }

    /* renamed from: D */
    public final C5970g m20372D(SortedSet<C5970g> sortedSet) {
        C5970g next = null;
        if (this.f17554r != null) {
            for (C5970g c5970g : sortedSet) {
                if (c5970g.m20436c() > this.f17554r.m20436c() || c5970g.m20435b() > this.f17554r.m20435b()) {
                    return next == null ? c5970g : next;
                }
                next = c5970g;
            }
        }
        if (!this.f17567b.mo20429j()) {
            return sortedSet.last();
        }
        int iM20428i = this.f17567b.m20428i();
        int iM20422c = this.f17567b.m20422c();
        Iterator<C5970g> it = sortedSet.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (iM20422c <= next.m20436c() && iM20428i <= next.m20435b()) {
                break;
            }
        }
        return next;
    }

    /* renamed from: E */
    public final C5970g m20373E(C5970g c5970g) {
        if (c5970g != null) {
            SortedSet<C5970g> sortedSetM20442f = this.f17545i.m20442f(AspectRatio.m20333of(c5970g.m20436c(), c5970g.m20435b()));
            if (sortedSetM20442f == null) {
                sortedSetM20442f = this.f17545i.m20442f(this.f17546j);
            }
            if (sortedSetM20442f != null) {
                C5970g c5970g2 = null;
                for (C5970g c5970g3 : sortedSetM20442f) {
                    if (c5970g3.m20436c() > c5970g.m20436c() || c5970g3.m20435b() > c5970g.m20435b()) {
                        return c5970g2 == null ? c5970g3 : c5970g2;
                    }
                    c5970g2 = c5970g3;
                }
            }
        }
        return m20374F(c5970g);
    }

    /* renamed from: F */
    public final C5970g m20374F(C5970g c5970g) {
        List<Camera.Size> supportedPictureSizes = this.f17541e.getParameters().getSupportedPictureSizes();
        for (Camera.Size size : supportedPictureSizes) {
            if (size.width <= c5970g.m20436c() && size.height <= c5970g.m20435b()) {
                return new C5970g(size.width, size.height);
            }
        }
        if (supportedPictureSizes.size() <= 0) {
            return new C5970g(1280, 720);
        }
        Camera.Size size2 = supportedPictureSizes.get(supportedPictureSizes.size() - 1);
        return new C5970g(size2.width, size2.height);
    }

    /* renamed from: G */
    public final boolean m20375G(int i11) {
        return i11 == 90 || i11 == 270;
    }

    /* renamed from: H */
    public final boolean m20376H() {
        if (this.f17541e != null) {
            m20377I();
        }
        try {
            Camera cameraOpen = Camera.open(this.f17539c);
            this.f17541e = cameraOpen;
            Camera.Parameters parameters = cameraOpen.getParameters();
            this.f17542f = parameters;
            parameters.setPreviewFormat(17);
            this.f17544h.m20438b();
            for (Camera.Size size : this.f17542f.getSupportedPreviewSizes()) {
                this.f17544h.m20437a(new C5970g(size.width, size.height));
            }
            this.f17545i.m20438b();
            for (Camera.Size size2 : this.f17542f.getSupportedPictureSizes()) {
                this.f17545i.m20437a(new C5970g(size2.width, size2.height));
            }
            if (this.f17546j == null) {
                this.f17546j = InterfaceC5967d.f17568a;
            }
            m20404y();
            int iM20369A = m20369A(this.f17551o);
            this.f17541e.setDisplayOrientation(iM20369A);
            this.f17553q = iM20369A;
            this.f17566a.mo20358c();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC5966c.a aVar = this.f17566a;
            if (aVar == null) {
                return false;
            }
            aVar.mo20362g(e11);
            return false;
        }
    }

    /* renamed from: I */
    public final void m20377I() {
        Camera camera = this.f17541e;
        if (camera != null) {
            camera.release();
            this.f17541e = null;
            this.f17566a.onCameraClosed();
        }
    }

    /* renamed from: J */
    public final boolean m20378J(boolean z11) {
        this.f17548l = z11;
        if (!mo20391j()) {
            return false;
        }
        List<String> supportedFocusModes = this.f17542f.getSupportedFocusModes();
        if (z11 && supportedFocusModes.contains("continuous-picture")) {
            this.f17542f.setFocusMode("continuous-picture");
            return true;
        }
        if (supportedFocusModes.contains("fixed")) {
            this.f17542f.setFocusMode("fixed");
            return true;
        }
        if (supportedFocusModes.contains("infinity")) {
            this.f17542f.setFocusMode("infinity");
            return true;
        }
        this.f17542f.setFocusMode(supportedFocusModes.get(0));
        return true;
    }

    /* renamed from: L */
    public void m20380L() {
        if (!this.f17557u) {
            this.f17541e.setPreviewCallbackWithBuffer(null);
            return;
        }
        if (this.f17567b.mo20429j()) {
            Camera.Parameters parameters = this.f17542f;
            if (parameters == null) {
                parameters = this.f17541e.getParameters();
            }
            Camera.Size previewSize = parameters.getPreviewSize();
            int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(parameters.getPreviewFormat())) / 8;
            byte[] bArr = this.f17558v;
            if (bArr == null || bArr.length != bitsPerPixel) {
                this.f17558v = new byte[bitsPerPixel];
            }
            byte[] bArr2 = this.f17559w;
            if (bArr2 == null || bArr2.length != bitsPerPixel) {
                this.f17559w = new byte[bitsPerPixel];
            }
            this.f17541e.addCallbackBuffer(this.f17558v);
            this.f17541e.addCallbackBuffer(this.f17559w);
            this.f17541e.setPreviewCallbackWithBuffer(this.f17560x);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: M */
    public void m20381M() throws IOException {
        try {
            if (this.f17567b.mo20423d() == SurfaceHolder.class) {
                this.f17541e.setPreviewDisplay(this.f17567b.m20425f());
            } else {
                this.f17541e.setPreviewTexture((SurfaceTexture) this.f17567b.mo20426g());
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public void m20382N() {
        if (this.f17540d.getAndSet(true)) {
            return;
        }
        this.f17541e.takePicture(null, null, null, new c());
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: a */
    public AspectRatio mo20383a() {
        return this.f17546j;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: c */
    public Camera mo20385c() {
        return this.f17541e;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: d */
    public int mo20386d() {
        return this.f17553q;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: e */
    public int mo20387e() {
        return this.f17552p;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: f */
    public int mo20388f() {
        return this.f17549m;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: g */
    public int mo20389g() {
        return this.f17550n;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: h */
    public Set<AspectRatio> mo20390h() {
        C5971h c5971h = this.f17544h;
        for (AspectRatio aspectRatio : c5971h.m20440d()) {
            if (this.f17545i.m20442f(aspectRatio) == null) {
                c5971h.m20441e(aspectRatio);
            }
        }
        return c5971h.m20440d();
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: j */
    public boolean mo20391j() {
        return this.f17541e != null;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: k */
    public boolean mo20392k(AspectRatio aspectRatio) {
        if (this.f17546j == null || !mo20391j()) {
            this.f17546j = aspectRatio;
            return true;
        }
        if (this.f17546j.equals(aspectRatio)) {
            return false;
        }
        if (this.f17544h.m20442f(aspectRatio) != null) {
            this.f17546j = aspectRatio;
            m20404y();
            return true;
        }
        throw new UnsupportedOperationException(aspectRatio + " is not supported");
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: l */
    public void mo20393l(boolean z11) {
        if (this.f17548l != z11 && m20378J(z11)) {
            this.f17541e.setParameters(this.f17542f);
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: m */
    public void mo20394m(int i11) {
        if (this.f17551o == i11) {
            return;
        }
        this.f17551o = i11;
        if (mo20391j()) {
            if (this.f17556t) {
                int iM20405z = m20405z(i11);
                this.f17542f.setRotation(iM20405z);
                this.f17552p = iM20405z;
            }
            this.f17541e.setParameters(this.f17542f);
            int iM20369A = m20369A(i11);
            this.f17541e.setDisplayOrientation(iM20369A);
            this.f17553q = iM20369A;
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: n */
    public void mo20395n(boolean z11) {
        if (this.f17557u == z11) {
            return;
        }
        this.f17557u = z11;
        if (mo20391j()) {
            m20380L();
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: o */
    public void mo20396o(int i11) throws IOException {
        if (this.f17549m == i11) {
            return;
        }
        this.f17549m = i11;
        if (mo20391j()) {
            mo20402u();
            mo20401t();
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: p */
    public void mo20397p(int i11) {
        if (i11 != this.f17550n && m20379K(i11)) {
            this.f17541e.setParameters(this.f17542f);
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: q */
    public void mo20398q(boolean z11) {
        this.f17556t = z11;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: r */
    public void mo20399r(C5970g c5970g) {
        C5970g c5970g2 = this.f17555s;
        if (c5970g2 == null && c5970g == null) {
            return;
        }
        if (c5970g2 == null || !c5970g2.equals(c5970g)) {
            this.f17555s = c5970g;
            if (mo20391j()) {
                m20404y();
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: s */
    public void mo20400s(C5970g c5970g) {
        C5970g c5970g2 = this.f17554r;
        if (c5970g2 == null && c5970g == null) {
            return;
        }
        if (c5970g2 == null || !c5970g2.equals(c5970g)) {
            this.f17554r = c5970g;
            if (mo20391j()) {
                m20404y();
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: u */
    public void mo20402u() {
        AbstractC5966c.a aVar = this.f17566a;
        if (aVar != null) {
            aVar.mo20360e();
        }
        Camera camera = this.f17541e;
        if (camera != null) {
            try {
                camera.stopPreview();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f17547k = false;
        m20377I();
        this.f17558v = null;
        this.f17559w = null;
    }

    /* renamed from: y */
    public void m20404y() {
        SortedSet<C5970g> sortedSetM20442f = this.f17544h.m20442f(this.f17546j);
        if (sortedSetM20442f == null) {
            AspectRatio aspectRatioM20370B = m20370B();
            this.f17546j = aspectRatioM20370B;
            sortedSetM20442f = this.f17544h.m20442f(aspectRatioM20370B);
        }
        C5970g c5970gM20372D = m20372D(sortedSetM20442f);
        C5970g c5970g = this.f17555s;
        if (c5970g == null) {
            c5970g = c5970gM20372D;
        }
        C5970g c5970gM20373E = m20373E(c5970g);
        if (this.f17547k) {
            try {
                this.f17541e.stopPreview();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f17542f.setPreviewSize(c5970gM20372D.m20436c(), c5970gM20372D.m20435b());
        this.f17542f.setPictureSize(c5970gM20373E.m20436c(), c5970gM20373E.m20435b());
        if (this.f17556t) {
            int iM20405z = m20405z(this.f17551o);
            this.f17542f.setRotation(iM20405z);
            this.f17552p = iM20405z;
        }
        m20378J(this.f17548l);
        m20379K(this.f17550n);
        this.f17541e.setParameters(this.f17542f);
        m20380L();
        if (this.f17547k && this.f17567b.mo20429j()) {
            try {
                this.f17541e.startPreview();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: z */
    public final int m20405z(int i11) {
        Camera.CameraInfo cameraInfo = this.f17543g;
        return cameraInfo.facing == 1 ? ((cameraInfo.orientation - i11) + 360) % 360 : (cameraInfo.orientation + i11) % 360;
    }

    public C5964a(AbstractC5966c.a aVar, AbstractC5969f abstractC5969f) {
        super(aVar, abstractC5969f);
        this.f17540d = new AtomicBoolean(false);
        this.f17543g = new Camera.CameraInfo();
        this.f17544h = new C5971h();
        this.f17545i = new C5971h();
        this.f17556t = true;
        this.f17557u = true;
        this.f17560x = new b();
        abstractC5969f.m20431l(new a());
    }

    /* renamed from: C */
    public final void m20371C() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i11 = 0; i11 < numberOfCameras; i11++) {
            Camera.getCameraInfo(i11, this.f17543g);
            if (this.f17543g.facing == this.f17549m) {
                this.f17539c = i11;
                return;
            }
        }
        this.f17539c = 0;
    }

    /* renamed from: K */
    public final boolean m20379K(int i11) {
        if (mo20391j()) {
            List<String> supportedFlashModes = this.f17542f.getSupportedFlashModes();
            SparseArrayCompat<String> sparseArrayCompat = f17538z;
            String str = sparseArrayCompat.get(i11);
            if (supportedFlashModes != null && supportedFlashModes.contains(str)) {
                this.f17542f.setFlashMode(str);
                this.f17550n = i11;
                return true;
            }
            String str2 = sparseArrayCompat.get(this.f17550n);
            if (supportedFlashModes != null && supportedFlashModes.contains(str2)) {
                return false;
            }
            this.f17542f.setFlashMode(C37120q0.f137322e);
            this.f17550n = 0;
            return true;
        }
        this.f17550n = i11;
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: b */
    public boolean mo20384b() {
        if (!mo20391j()) {
            return this.f17548l;
        }
        String focusMode = this.f17542f.getFocusMode();
        if (focusMode != null && focusMode.contains("continuous")) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: t */
    public boolean mo20401t() throws IOException {
        m20371C();
        if (m20376H()) {
            this.f17547k = true;
            if (this.f17567b.mo20429j()) {
                m20381M();
                try {
                    this.f17541e.startPreview();
                    AbstractC5966c.a aVar = this.f17566a;
                    if (aVar != null) {
                        aVar.mo20361f();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c
    /* renamed from: v */
    public void mo20403v() {
        if (mo20391j()) {
            m20382N();
        }
    }
}
