package com.chaoxing.aivoiceui.image.camera;

import android.annotation.SuppressLint;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import androidx.collection.SparseArrayCompat;
import anet.channel.entity.ConnType;
import com.chaoxing.aicommon.utils.AiImageUrlBuilder;
import com.chaoxing.aivoiceui.image.camera.AbstractC5440c;
import com.chaoxing.aivoiceui.image.camera.AbstractC5443f;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5438a extends AbstractC5440c {

    /* renamed from: y */
    public static final int f15810y = -1;

    /* renamed from: z */
    public static final SparseArrayCompat<String> f15811z;

    /* renamed from: c */
    public int f15812c;

    /* renamed from: d */
    public final AtomicBoolean f15813d;

    /* renamed from: e */
    public Camera f15814e;

    /* renamed from: f */
    public Camera.Parameters f15815f;

    /* renamed from: g */
    public final Camera.CameraInfo f15816g;

    /* renamed from: h */
    public final C5445h f15817h;

    /* renamed from: i */
    public final C5445h f15818i;

    /* renamed from: j */
    public AspectRatio f15819j;

    /* renamed from: k */
    public boolean f15820k;

    /* renamed from: l */
    public boolean f15821l;

    /* renamed from: m */
    public int f15822m;

    /* renamed from: n */
    public int f15823n;

    /* renamed from: o */
    public int f15824o;

    /* renamed from: p */
    public int f15825p;

    /* renamed from: q */
    public int f15826q;

    /* renamed from: r */
    public C5444g f15827r;

    /* renamed from: s */
    public C5444g f15828s;

    /* renamed from: t */
    public boolean f15829t;

    /* renamed from: u */
    public boolean f15830u;

    /* renamed from: v */
    public byte[] f15831v;

    /* renamed from: w */
    public byte[] f15832w;

    /* renamed from: x */
    public Camera.PreviewCallback f15833x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.a$a */
    public class a implements AbstractC5443f.a {
        public a() {
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f.a
        /* renamed from: a */
        public void mo17147a() {
            AbstractC5440c.a aVar;
            C5438a c5438a = C5438a.this;
            if (c5438a.f15814e == null || (aVar = c5438a.f15839a) == null) {
                return;
            }
            aVar.mo17097a();
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f.a
        /* renamed from: b */
        public void mo17148b() throws IOException {
            Camera camera = C5438a.this.f15814e;
            if (camera != null) {
                camera.lock();
                C5438a.this.m17122M();
                C5438a.this.m17145y();
                AbstractC5440c.a aVar = C5438a.this.f15839a;
                if (aVar != null) {
                    aVar.mo17102f();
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
                C5438a c5438a = C5438a.this;
                if (c5438a.f15814e != null) {
                    Camera.Size previewSize = (c5438a.f15815f == null ? C5438a.this.f15814e.getParameters() : C5438a.this.f15815f).getPreviewSize();
                    int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(C5438a.this.f15814e.getParameters().getPreviewFormat())) / 8;
                    if (bArr == null || bArr.length == bitsPerPixel) {
                        C5438a.this.f15814e.addCallbackBuffer(bArr);
                    } else {
                        C5438a.this.m17121L();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                C5438a.this.f15839a.mo17100d(bArr);
            } catch (Throwable th2) {
                th2.printStackTrace();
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
            C5438a.this.f15813d.set(false);
            C5438a.this.f15839a.mo17098b(bArr);
            camera.cancelAutoFocus();
            try {
                camera.startPreview();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    static {
        SparseArrayCompat<String> sparseArrayCompat = new SparseArrayCompat<>();
        f15811z = sparseArrayCompat;
        sparseArrayCompat.put(0, "off");
        sparseArrayCompat.put(1, "on");
        sparseArrayCompat.put(2, "torch");
        sparseArrayCompat.put(3, ConnType.PK_AUTO);
        sparseArrayCompat.put(4, "red-eye");
    }

    /* renamed from: A */
    public final int m17110A(int i9) {
        Camera.CameraInfo cameraInfo = this.f15816g;
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i9) % 360)) % 360 : ((cameraInfo.orientation - i9) + 360) % 360;
    }

    /* renamed from: B */
    public final AspectRatio m17111B() {
        Iterator<AspectRatio> it = this.f15817h.m17181d().iterator();
        AspectRatio next = null;
        while (it.hasNext()) {
            next = it.next();
            if (next.equals(InterfaceC5441d.f15841a)) {
                break;
            }
        }
        return next;
    }

    /* renamed from: D */
    public final C5444g m17113D(SortedSet<C5444g> sortedSet) {
        C5444g next = null;
        if (this.f15827r != null) {
            for (C5444g c5444g : sortedSet) {
                if (c5444g.m17177c() > this.f15827r.m17177c() || c5444g.m17176b() > this.f15827r.m17176b()) {
                    return next == null ? c5444g : next;
                }
                next = c5444g;
            }
        }
        if (!this.f15840b.mo17170j()) {
            return sortedSet.last();
        }
        int iM17169i = this.f15840b.m17169i();
        int iM17163c = this.f15840b.m17163c();
        Iterator<C5444g> it = sortedSet.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (iM17163c <= next.m17177c() && iM17169i <= next.m17176b()) {
                break;
            }
        }
        return next;
    }

    /* renamed from: E */
    public final C5444g m17114E(C5444g c5444g) {
        if (c5444g != null) {
            SortedSet<C5444g> sortedSetM17183f = this.f15818i.m17183f(AspectRatio.m17074of(c5444g.m17177c(), c5444g.m17176b()));
            if (sortedSetM17183f == null) {
                sortedSetM17183f = this.f15818i.m17183f(this.f15819j);
            }
            if (sortedSetM17183f != null) {
                C5444g c5444g2 = null;
                for (C5444g c5444g3 : sortedSetM17183f) {
                    if (c5444g3.m17177c() > c5444g.m17177c() || c5444g3.m17176b() > c5444g.m17176b()) {
                        return c5444g2 == null ? c5444g3 : c5444g2;
                    }
                    c5444g2 = c5444g3;
                }
            }
        }
        return m17115F(c5444g);
    }

    /* renamed from: F */
    public final C5444g m17115F(C5444g c5444g) {
        List<Camera.Size> supportedPictureSizes = this.f15814e.getParameters().getSupportedPictureSizes();
        for (Camera.Size size : supportedPictureSizes) {
            if (size.width <= c5444g.m17177c() && size.height <= c5444g.m17176b()) {
                return new C5444g(size.width, size.height);
            }
        }
        if (supportedPictureSizes.size() <= 0) {
            return new C5444g(1280, AiImageUrlBuilder.f15085i);
        }
        Camera.Size size2 = supportedPictureSizes.get(supportedPictureSizes.size() - 1);
        return new C5444g(size2.width, size2.height);
    }

    /* renamed from: G */
    public final boolean m17116G(int i9) {
        return i9 == 90 || i9 == 270;
    }

    /* renamed from: H */
    public final boolean m17117H() {
        if (this.f15814e != null) {
            m17118I();
        }
        try {
            Camera cameraOpen = Camera.open(this.f15812c);
            this.f15814e = cameraOpen;
            Camera.Parameters parameters = cameraOpen.getParameters();
            this.f15815f = parameters;
            parameters.setPreviewFormat(17);
            this.f15817h.m17179b();
            for (Camera.Size size : this.f15815f.getSupportedPreviewSizes()) {
                this.f15817h.m17178a(new C5444g(size.width, size.height));
            }
            this.f15818i.m17179b();
            for (Camera.Size size2 : this.f15815f.getSupportedPictureSizes()) {
                this.f15818i.m17178a(new C5444g(size2.width, size2.height));
            }
            if (this.f15819j == null) {
                this.f15819j = InterfaceC5441d.f15841a;
            }
            m17145y();
            int iM17110A = m17110A(this.f15824o);
            this.f15814e.setDisplayOrientation(iM17110A);
            this.f15826q = iM17110A;
            this.f15839a.mo17099c();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            AbstractC5440c.a aVar = this.f15839a;
            if (aVar == null) {
                return false;
            }
            aVar.mo17103g(e10);
            return false;
        }
    }

    /* renamed from: I */
    public final void m17118I() {
        Camera camera = this.f15814e;
        if (camera != null) {
            camera.release();
            this.f15814e = null;
            this.f15839a.onCameraClosed();
        }
    }

    /* renamed from: J */
    public final boolean m17119J(boolean z9) {
        this.f15821l = z9;
        if (!mo17132j()) {
            return false;
        }
        List<String> supportedFocusModes = this.f15815f.getSupportedFocusModes();
        if (z9 && supportedFocusModes.contains("continuous-picture")) {
            this.f15815f.setFocusMode("continuous-picture");
            return true;
        }
        if (supportedFocusModes.contains("fixed")) {
            this.f15815f.setFocusMode("fixed");
            return true;
        }
        if (supportedFocusModes.contains("infinity")) {
            this.f15815f.setFocusMode("infinity");
            return true;
        }
        this.f15815f.setFocusMode(supportedFocusModes.get(0));
        return true;
    }

    /* renamed from: L */
    public void m17121L() {
        if (!this.f15830u) {
            this.f15814e.setPreviewCallbackWithBuffer(null);
            return;
        }
        if (this.f15840b.mo17170j()) {
            Camera.Parameters parameters = this.f15815f;
            if (parameters == null) {
                parameters = this.f15814e.getParameters();
            }
            Camera.Size previewSize = parameters.getPreviewSize();
            int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(parameters.getPreviewFormat())) / 8;
            byte[] bArr = this.f15831v;
            if (bArr == null || bArr.length != bitsPerPixel) {
                this.f15831v = new byte[bitsPerPixel];
            }
            byte[] bArr2 = this.f15832w;
            if (bArr2 == null || bArr2.length != bitsPerPixel) {
                this.f15832w = new byte[bitsPerPixel];
            }
            this.f15814e.addCallbackBuffer(this.f15831v);
            this.f15814e.addCallbackBuffer(this.f15832w);
            this.f15814e.setPreviewCallbackWithBuffer(this.f15833x);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: M */
    public void m17122M() throws IOException {
        try {
            if (this.f15840b.mo17164d() == SurfaceHolder.class) {
                this.f15814e.setPreviewDisplay(this.f15840b.m17166f());
            } else {
                this.f15814e.setPreviewTexture((SurfaceTexture) this.f15840b.mo17167g());
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: N */
    public void m17123N() {
        if (this.f15813d.getAndSet(true)) {
            return;
        }
        this.f15814e.takePicture(null, null, null, new c());
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: a */
    public AspectRatio mo17124a() {
        return this.f15819j;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: c */
    public Camera mo17126c() {
        return this.f15814e;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: d */
    public int mo17127d() {
        return this.f15826q;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: e */
    public int mo17128e() {
        return this.f15825p;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: f */
    public int mo17129f() {
        return this.f15822m;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: g */
    public int mo17130g() {
        return this.f15823n;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: h */
    public Set<AspectRatio> mo17131h() {
        C5445h c5445h = this.f15817h;
        for (AspectRatio aspectRatio : c5445h.m17181d()) {
            if (this.f15818i.m17183f(aspectRatio) == null) {
                c5445h.m17182e(aspectRatio);
            }
        }
        return c5445h.m17181d();
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: j */
    public boolean mo17132j() {
        return this.f15814e != null;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: k */
    public boolean mo17133k(AspectRatio aspectRatio) {
        if (this.f15819j == null || !mo17132j()) {
            this.f15819j = aspectRatio;
            return true;
        }
        if (this.f15819j.equals(aspectRatio)) {
            return false;
        }
        if (this.f15817h.m17183f(aspectRatio) != null) {
            this.f15819j = aspectRatio;
            m17145y();
            return true;
        }
        throw new UnsupportedOperationException(aspectRatio + " is not supported");
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: l */
    public void mo17134l(boolean z9) {
        if (this.f15821l != z9 && m17119J(z9)) {
            this.f15814e.setParameters(this.f15815f);
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: m */
    public void mo17135m(int i9) {
        if (this.f15824o == i9) {
            return;
        }
        this.f15824o = i9;
        if (mo17132j()) {
            if (this.f15829t) {
                int iM17146z = m17146z(i9);
                this.f15815f.setRotation(iM17146z);
                this.f15825p = iM17146z;
            }
            this.f15814e.setParameters(this.f15815f);
            int iM17110A = m17110A(i9);
            this.f15814e.setDisplayOrientation(iM17110A);
            this.f15826q = iM17110A;
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: n */
    public void mo17136n(boolean z9) {
        if (this.f15830u == z9) {
            return;
        }
        this.f15830u = z9;
        if (mo17132j()) {
            m17121L();
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: o */
    public void mo17137o(int i9) throws IOException {
        if (this.f15822m == i9) {
            return;
        }
        this.f15822m = i9;
        if (mo17132j()) {
            mo17143u();
            mo17142t();
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: p */
    public void mo17138p(int i9) {
        if (i9 != this.f15823n && m17120K(i9)) {
            this.f15814e.setParameters(this.f15815f);
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: q */
    public void mo17139q(boolean z9) {
        this.f15829t = z9;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: r */
    public void mo17140r(C5444g c5444g) {
        C5444g c5444g2 = this.f15828s;
        if (c5444g2 == null && c5444g == null) {
            return;
        }
        if (c5444g2 == null || !c5444g2.equals(c5444g)) {
            this.f15828s = c5444g;
            if (mo17132j()) {
                m17145y();
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: s */
    public void mo17141s(C5444g c5444g) {
        C5444g c5444g2 = this.f15827r;
        if (c5444g2 == null && c5444g == null) {
            return;
        }
        if (c5444g2 == null || !c5444g2.equals(c5444g)) {
            this.f15827r = c5444g;
            if (mo17132j()) {
                m17145y();
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: u */
    public void mo17143u() {
        AbstractC5440c.a aVar = this.f15839a;
        if (aVar != null) {
            aVar.mo17101e();
        }
        Camera camera = this.f15814e;
        if (camera != null) {
            try {
                camera.stopPreview();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.f15820k = false;
        m17118I();
        this.f15831v = null;
        this.f15832w = null;
    }

    /* renamed from: y */
    public void m17145y() {
        SortedSet<C5444g> sortedSetM17183f = this.f15817h.m17183f(this.f15819j);
        if (sortedSetM17183f == null) {
            AspectRatio aspectRatioM17111B = m17111B();
            this.f15819j = aspectRatioM17111B;
            sortedSetM17183f = this.f15817h.m17183f(aspectRatioM17111B);
        }
        C5444g c5444gM17113D = m17113D(sortedSetM17183f);
        C5444g c5444g = this.f15828s;
        if (c5444g == null) {
            c5444g = c5444gM17113D;
        }
        C5444g c5444gM17114E = m17114E(c5444g);
        if (this.f15820k) {
            try {
                this.f15814e.stopPreview();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.f15815f.setPreviewSize(c5444gM17113D.m17177c(), c5444gM17113D.m17176b());
        this.f15815f.setPictureSize(c5444gM17114E.m17177c(), c5444gM17114E.m17176b());
        if (this.f15829t) {
            int iM17146z = m17146z(this.f15824o);
            this.f15815f.setRotation(iM17146z);
            this.f15825p = iM17146z;
        }
        m17119J(this.f15821l);
        m17120K(this.f15823n);
        this.f15814e.setParameters(this.f15815f);
        m17121L();
        if (this.f15820k && this.f15840b.mo17170j()) {
            try {
                this.f15814e.startPreview();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: z */
    public final int m17146z(int i9) {
        Camera.CameraInfo cameraInfo = this.f15816g;
        return cameraInfo.facing == 1 ? ((cameraInfo.orientation - i9) + 360) % 360 : (cameraInfo.orientation + i9) % 360;
    }

    public C5438a(AbstractC5440c.a aVar, AbstractC5443f abstractC5443f) {
        super(aVar, abstractC5443f);
        this.f15813d = new AtomicBoolean(false);
        this.f15816g = new Camera.CameraInfo();
        this.f15817h = new C5445h();
        this.f15818i = new C5445h();
        this.f15829t = true;
        this.f15830u = true;
        this.f15833x = new b();
        abstractC5443f.m17172l(new a());
    }

    /* renamed from: C */
    public final void m17112C() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i9 = 0; i9 < numberOfCameras; i9++) {
            Camera.getCameraInfo(i9, this.f15816g);
            if (this.f15816g.facing == this.f15822m) {
                this.f15812c = i9;
                return;
            }
        }
        this.f15812c = 0;
    }

    /* renamed from: K */
    public final boolean m17120K(int i9) {
        if (mo17132j()) {
            List<String> supportedFlashModes = this.f15815f.getSupportedFlashModes();
            SparseArrayCompat<String> sparseArrayCompat = f15811z;
            String str = sparseArrayCompat.get(i9);
            if (supportedFlashModes != null && supportedFlashModes.contains(str)) {
                this.f15815f.setFlashMode(str);
                this.f15823n = i9;
                return true;
            }
            String str2 = sparseArrayCompat.get(this.f15823n);
            if (supportedFlashModes != null && supportedFlashModes.contains(str2)) {
                return false;
            }
            this.f15815f.setFlashMode("off");
            this.f15823n = 0;
            return true;
        }
        this.f15823n = i9;
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: b */
    public boolean mo17125b() {
        if (!mo17132j()) {
            return this.f15821l;
        }
        String focusMode = this.f15815f.getFocusMode();
        if (focusMode != null && focusMode.contains("continuous")) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: t */
    public boolean mo17142t() throws IOException {
        m17112C();
        if (m17117H()) {
            this.f15820k = true;
            if (this.f15840b.mo17170j()) {
                m17122M();
                try {
                    this.f15814e.startPreview();
                    AbstractC5440c.a aVar = this.f15839a;
                    if (aVar != null) {
                        aVar.mo17102f();
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5440c
    /* renamed from: v */
    public void mo17144v() {
        if (mo17132j()) {
            m17123N();
        }
    }
}
