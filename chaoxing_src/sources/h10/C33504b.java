package h10;

import a10.C0052a;
import a10.C0053b;
import android.content.Context;
import android.graphics.Point;
import android.hardware.camera2.CameraAccessException;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.widget.C4504d;
import com.rkcloud.data.CameraCaptureConfig;
import com.rkcloud.data.VideoResolution;
import com.rkcloud.rtcengine.device.media.video.AbstractC29970v;
import com.rkcloud.rtcengine.device.media.video.C29945c;
import com.rkcloud.rtcengine.device.media.video.C29947d;
import com.rkcloud.rtcengine.device.media.video.C29969u;
import e10.C32689e;
import e10.C32694j;
import e10.InterfaceC32686b;
import e10.InterfaceC32687c;
import e10.InterfaceC32690f;
import e10.InterfaceC32693i;
import f10.C32942b;
import f10.C32945e;
import f10.InterfaceC32946f;
import g10.C33211f;
import g10.InterfaceC33208c;
import i10.C33774g0;
import i10.C33792p0;
import i10.InterfaceC33773g;
import i10.InterfaceC33776h0;
import j10.InterfaceC35026a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import org.webrtc.Camera1Enumerator;
import org.webrtc.Camera2Enumerator;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.CapturerObserver;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFrame;
import org.webrtc.audio.BufferCallback;
import r00.AbstractC39374d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33504b implements InterfaceC32690f, InterfaceC33773g {

    /* renamed from: A */
    public static final a f128261A = new a(null);

    /* renamed from: a */
    public CameraVideoCapturer f128262a;

    /* renamed from: b */
    public SurfaceTextureHelper f128263b;

    /* renamed from: c */
    public boolean f128264c;

    /* renamed from: e */
    public C29969u f128266e;

    /* renamed from: f */
    public C33792p0 f128267f;

    /* renamed from: g */
    public SurfaceTextureHelper f128268g;

    /* renamed from: h */
    public C33774g0 f128269h;

    /* renamed from: i */
    public volatile boolean f128270i;

    /* renamed from: o */
    public volatile boolean f128276o;

    /* renamed from: q */
    public volatile boolean f128278q;

    /* renamed from: r */
    public volatile int f128279r;

    /* renamed from: s */
    public volatile int f128280s;

    /* renamed from: u */
    public Handler f128282u;

    /* renamed from: z */
    public int f128287z;

    /* renamed from: d */
    public List f128265d = C35381h0.m142535J();

    /* renamed from: j */
    public final ConcurrentHashMap f128271j = new ConcurrentHashMap();

    /* renamed from: k */
    public final ConcurrentHashMap f128272k = new ConcurrentHashMap();

    /* renamed from: l */
    public final ConcurrentHashMap f128273l = new ConcurrentHashMap();

    /* renamed from: m */
    public CameraCaptureConfig f128274m = new CameraCaptureConfig();

    /* renamed from: n */
    public String f128275n = "-1";

    /* renamed from: p */
    public final Object f128277p = new Object();

    /* renamed from: t */
    public final ConcurrentHashMap f128281t = new ConcurrentHashMap();

    /* renamed from: v */
    public final c f128283v = new c();

    /* renamed from: w */
    public final d f128284w = new d();

    /* renamed from: x */
    public final f f128285x = new f();

    /* renamed from: y */
    public final e f128286y = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$c */
    public static final class c implements CapturerObserver {
        public c() {
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStarted(boolean z11) {
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128271j;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128271j.entrySet().iterator();
                    while (it.hasNext()) {
                        ((CapturerObserver) ((Map.Entry) it.next()).getValue()).onCapturerStarted(z11);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStopped() {
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128271j;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128271j.entrySet().iterator();
                    while (it.hasNext()) {
                        ((CapturerObserver) ((Map.Entry) it.next()).getValue()).onCapturerStopped();
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.webrtc.CapturerObserver
        public void onFrameCaptured(VideoFrame frame) {
            C35645f0.m144276p(frame, "frame");
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128271j;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128271j.entrySet().iterator();
                    while (it.hasNext()) {
                        ((CapturerObserver) ((Map.Entry) it.next()).getValue()).onFrameCaptured(frame);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$d */
    public static final class d implements CameraVideoCapturer.CameraEventsHandler {
        public d() {
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
        public void onCameraClosed() {
            C33504b.this.m135675E("onCameraClosed");
            C33504b.this.f128278q = false;
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
        public void onCameraDisconnected() {
            C33504b.this.m135675E("onCameraDisconnected");
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
        public void onCameraError(String str) {
            C33504b.this.m135674C("onCameraError errorDescription: " + str);
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
        public void onCameraFreezed(String str) {
            C33504b.this.m135675E("onCameraFreezed errorDescription: " + str);
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
        public void onCameraOpening(String str) {
            C33504b.this.m135682z("onCameraOpening cameraName: " + str);
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
        public void onFirstFrameAvailable() {
            C33504b.this.m135682z("onFirstFrameAvailable");
            C33504b.this.f128278q = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$e */
    public static final class e implements CapturerObserver {
        public e() {
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStarted(boolean z11) {
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128272k;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128272k.entrySet().iterator();
                    while (it.hasNext()) {
                        ((CapturerObserver) ((Map.Entry) it.next()).getValue()).onCapturerStarted(z11);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStopped() {
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128272k;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128272k.entrySet().iterator();
                    while (it.hasNext()) {
                        ((CapturerObserver) ((Map.Entry) it.next()).getValue()).onCapturerStopped();
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.webrtc.CapturerObserver
        public void onFrameCaptured(VideoFrame frame) {
            C35645f0.m144276p(frame, "frame");
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128272k;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128272k.entrySet().iterator();
                    while (it.hasNext()) {
                        ((CapturerObserver) ((Map.Entry) it.next()).getValue()).onFrameCaptured(frame);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$f */
    public static final class f implements InterfaceC32693i {
        public f() {
        }

        @Override // e10.InterfaceC32693i
        /* renamed from: a */
        public void mo132942a(boolean z11) {
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128273l;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128273l.entrySet().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC32693i) ((Map.Entry) it.next()).getValue()).mo132942a(z11);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // e10.InterfaceC32693i
        /* renamed from: b */
        public void mo132943b() {
            ConcurrentHashMap concurrentHashMap = C33504b.this.f128273l;
            C33504b c33504b = C33504b.this;
            synchronized (concurrentHashMap) {
                try {
                    Iterator it = c33504b.f128273l.entrySet().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC32693i) ((Map.Entry) it.next()).getValue()).mo132943b();
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$g */
    public static final class g implements CameraVideoCapturer.CameraSwitchHandler {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC32687c f128294b;

        /* renamed from: c */
        public final /* synthetic */ CameraCaptureConfig f128295c;

        /* renamed from: d */
        public final /* synthetic */ String f128296d;

        public g(InterfaceC32687c interfaceC32687c, CameraCaptureConfig cameraCaptureConfig, String str) {
            this.f128294b = interfaceC32687c;
            this.f128295c = cameraCaptureConfig;
            this.f128296d = str;
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraSwitchHandler
        public void onCameraSwitchDone(boolean z11) {
            C33504b.this.m135682z("switchCamera : isFrontCamera " + z11);
            this.f128294b.mo132904a(true, "current is " + (z11 ? "front" : C4504d.f9767u));
            C33504b.this.f128274m = this.f128295c;
            C33504b.this.f128275n = this.f128296d;
        }

        @Override // org.webrtc.CameraVideoCapturer.CameraSwitchHandler
        public void onCameraSwitchError(String errorDescription) {
            C35645f0.m144276p(errorDescription, "errorDescription");
            C33504b.this.m135674C("switchCamera onCameraSwitchError: " + errorDescription);
            this.f128294b.mo132904a(false, errorDescription);
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: a */
    public void mo132910a(boolean z11) {
        this.f128264c = z11;
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: b */
    public void mo132911b(Context context) {
        C35645f0.m144276p(context, "context");
        synchronized (this.f128277p) {
            try {
                m135682z("init--enter");
                if (this.f128276o) {
                    m135682z("init --  AudioRecord  is already crated ");
                } else {
                    this.f128276o = true;
                    this.f128269h = new C33774g0(context, this, this);
                    Looper looperM132947d = C32694j.f126211a.m132947d();
                    this.f128282u = looperM132947d != null ? new Handler(looperM132947d) : null;
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: c */
    public boolean mo132915c() {
        synchronized (this.f128277p) {
            m135675E("stopCameraCapture: start");
            this.f128280s--;
            if (this.f128280s > 0) {
                m135675E("stopCameraCapture:  videoRef--");
                return true;
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            this.f128278q = false;
            CameraVideoCapturer cameraVideoCapturer = this.f128262a;
            if (cameraVideoCapturer != null) {
                cameraVideoCapturer.dispose();
            }
            SurfaceTextureHelper surfaceTextureHelper = this.f128263b;
            if (surfaceTextureHelper != null) {
                surfaceTextureHelper.dispose();
            }
            this.f128262a = null;
            this.f128263b = null;
            m135675E("stopCameraCapture: end");
            return true;
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: d */
    public void mo132916d(Context context) {
        SurfaceTextureHelper surfaceTextureHelper;
        C35645f0.m144276p(context, "context");
        synchronized (this.f128277p) {
            try {
                boolean z11 = this.f128278q;
                SurfaceTextureHelper surfaceTextureHelper2 = this.f128263b;
                m135682z("resumeCamera: cameraOpened " + z11 + "  videoTextureHelper@" + (surfaceTextureHelper2 != null ? surfaceTextureHelper2.hashCode() : 0));
                if (!this.f128278q && (surfaceTextureHelper = this.f128263b) != null) {
                    CameraVideoCapturer cameraVideoCapturer = this.f128262a;
                    if (cameraVideoCapturer != null) {
                        cameraVideoCapturer.initialize(surfaceTextureHelper, context, this.f128283v);
                    }
                    C0053b size = this.f128274m.f113633a.getSize();
                    CameraVideoCapturer cameraVideoCapturer2 = this.f128262a;
                    if (cameraVideoCapturer2 != null) {
                        cameraVideoCapturer2.startCapture(size.m150f(), size.m149e(), 30);
                    }
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: f */
    public List mo132920f() {
        return this.f128265d;
    }

    @Override // i10.InterfaceC33773g
    /* renamed from: g */
    public void mo135680g() {
        m135682z("onAudioRecordStart");
        this.f128287z = 0;
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: i */
    public int mo132921i() {
        synchronized (this.f128277p) {
            m135675E("stopAudioCapture: start");
            this.f128279r--;
            if (this.f128279r > 0) {
                m135675E("stopAudioCapture: audioRef--");
                return 0;
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C33774g0 c33774g0 = this.f128269h;
            if (c33774g0 != null) {
                c33774g0.m136750p();
            }
            this.f128270i = false;
            m135675E("stopAudioCapture: end");
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.b$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f128288a;

        static {
            int[] iArr = new int[CameraCaptureConfig.CameraDirection.values().length];
            try {
                iArr[CameraCaptureConfig.CameraDirection.BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraCaptureConfig.CameraDirection.FRONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f128288a = iArr;
        }
    }

    /* renamed from: C */
    public final void m135674C(String str) {
        C37291c.m153265g("RkCaptureHandlerImpl", str);
    }

    /* renamed from: E */
    public final void m135675E(String str) {
        C37291c.m153268j("RkCaptureHandlerImpl", str);
    }

    /* renamed from: F */
    public boolean m135676F() {
        return this.f128264c;
    }

    /* renamed from: G */
    public void m135677G() {
        synchronized (this.f128271j) {
            this.f128271j.clear();
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
        synchronized (this.f128272k) {
            this.f128272k.clear();
        }
        this.f128273l.clear();
    }

    /* renamed from: H */
    public int m135678H() {
        m135675E("restartAudioCapture");
        C33774g0 c33774g0 = this.f128269h;
        if (c33774g0 != null) {
            c33774g0.m136750p();
        }
        C33774g0 c33774g02 = this.f128269h;
        if (c33774g02 != null) {
            return c33774g02.m136752r();
        }
        return -1;
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: a */
    public void mo132908a(int i11, int i12, int i13) {
        if (this.f128266e != null) {
            m135682z("changeCaptureFormat: width =" + i11 + " height=" + i12 + " orientation=" + i13);
            C29969u c29969u = this.f128266e;
            if (c29969u != null) {
                c29969u.changeCaptureFormat(i11, i12, 30);
            }
        }
    }

    @Override // org.webrtc.audio.CaptureCallback
    public void addRecordCallback(BufferCallback callback) {
        C35645f0.m144276p(callback, "callback");
        m135682z("addRecordCallBack: " + callback.hashCode());
        C33774g0 c33774g0 = this.f128269h;
        if (c33774g0 != null) {
            c33774g0.m136740e(callback.hashCode(), callback);
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: e */
    public boolean mo132918e(Context context, CameraCaptureConfig config) throws CameraAccessException {
        String strM121330c;
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(config, "config");
        synchronized (this.f128277p) {
            m135682z("startCameraCapture--enter " + config);
            this.f128280s = this.f128280s + 1;
            if (this.f128262a != null) {
                m135682z("startCameraCapture--  CameraCapture is done videoRef++ ");
                return true;
            }
            if (this.f128278q) {
                m135675E("startCameraCapture camera is capturing");
                return true;
            }
            this.f128278q = true;
            C35487h2 c35487h2 = C35487h2.f133515a;
            this.f128274m = config;
            C29945c c29945cM121332c = C29947d.m121332c(context);
            CameraCaptureConfig.CameraDirection cameraDirection = config.f113634b;
            int i11 = cameraDirection == null ? -1 : b.f128288a[cameraDirection.ordinal()];
            if (i11 == 1) {
                strM121330c = c29945cM121332c.m121330c();
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                strM121330c = c29945cM121332c.m121331d();
            }
            if (C35645f0.m144267g("-1", strM121330c)) {
                m135675E("startCameraCapture NO_CAMERA_ID , return");
                return false;
            }
            this.f128275n = strM121330c;
            boolean zIsSupported = Camera2Enumerator.isSupported(context);
            if (m135676F() && zIsSupported) {
                C0053b size = this.f128274m.f113633a.getSize();
                C29947d c29947d = C29947d.f113720a;
                C35645f0.m144273m(size);
                C0053b c0053bM121333a = c29947d.m121333a(context, strM121330c, size);
                if (c0053bM121333a == null) {
                    m135675E("startCameraCapture NO simulcastSize  , return");
                    return false;
                }
                if (!C35645f0.m144267g(size, c0053bM121333a)) {
                    this.f128274m.f113633a = VideoResolution.getSimCastResolution(c0053bM121333a);
                }
                if (m135676F() && this.f128274m.f113633a.compareTo(VideoResolution.R360P) >= 0) {
                    m135681w(AbstractC29970v.m121447a(c0053bM121333a));
                }
                m135682z("startCameraCapture: findCaptureFormat inputSize= " + size + " , final Resolution = " + this.f128274m.f113633a);
            }
            m135682z("startCameraCapture: cameraDevice = " + strM121330c);
            this.f128262a = (zIsSupported ? new Camera2Enumerator(context) : new Camera1Enumerator()).createCapturer(strM121330c, this.f128284w);
            SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("VideoCapture", C32689e.m132907a());
            this.f128263b = surfaceTextureHelperCreate;
            if (surfaceTextureHelperCreate == null) {
                m135674C("startCameraCapture: VideoCapture  thread create fail , return ");
                return false;
            }
            C0053b size2 = this.f128274m.f113633a.getSize();
            CameraVideoCapturer cameraVideoCapturer = this.f128262a;
            if (cameraVideoCapturer != null) {
                cameraVideoCapturer.initialize(this.f128263b, context, this.f128283v);
            }
            CameraVideoCapturer cameraVideoCapturer2 = this.f128262a;
            if (cameraVideoCapturer2 != null) {
                cameraVideoCapturer2.startCapture(size2.m150f(), size2.m149e(), 30);
            }
            return true;
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: f */
    public int mo132919f(String filePath, InterfaceC35026a callback, Handler handler) {
        C35645f0.m144276p(filePath, "filePath");
        C35645f0.m144276p(callback, "callback");
        C35645f0.m144276p(handler, "handler");
        m135682z("takeScreenshot: ");
        C29969u c29969u = this.f128266e;
        if (c29969u != null) {
            C35645f0.m144273m(c29969u);
            c29969u.m121442a(filePath, callback, handler);
            return 0;
        }
        m135682z("takeScreenshot--: shareScreenCapture is null");
        callback.mo139049a(0, 0, -3);
        return -3;
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: j */
    public void mo132923j(InterfaceC33776h0 callback) {
        C35645f0.m144276p(callback, "callback");
        m135682z("removeScreenAudioCallback: " + callback.hashCode());
        C33792p0 c33792p0 = this.f128267f;
        if (c33792p0 != null) {
            c33792p0.m136772f(callback.hashCode());
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: o */
    public void mo132924o(Context context, CameraCaptureConfig config, InterfaceC32687c callback) {
        String strM121330c;
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(config, "config");
        C35645f0.m144276p(callback, "callback");
        synchronized (this.f128277p) {
            try {
                m135682z("switchCamera:  " + config);
                C29945c c29945cM121332c = C29947d.m121332c(context);
                CameraCaptureConfig.CameraDirection cameraDirection = config.f113634b;
                int i11 = cameraDirection == null ? -1 : b.f128288a[cameraDirection.ordinal()];
                if (i11 == 1) {
                    strM121330c = c29945cM121332c.m121330c();
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strM121330c = c29945cM121332c.m121331d();
                }
                if (C35645f0.m144267g("-1", strM121330c)) {
                    m135675E("switchCamera NO_CAMERA_ID , return");
                    return;
                }
                if (!C35645f0.m144267g(this.f128275n, strM121330c)) {
                    CameraVideoCapturer cameraVideoCapturer = this.f128262a;
                    if (cameraVideoCapturer != null) {
                        cameraVideoCapturer.switchCamera(new g(callback, config, strM121330c), strM121330c);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                    }
                    return;
                }
                m135675E("switchCamera: current cameraId is  " + strM121330c + " already, return");
            } finally {
            }
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: p */
    public boolean mo132925p(InterfaceC32693i callback) {
        C35645f0.m144276p(callback, "callback");
        synchronized (this.f128277p) {
            m135675E("stopScreenCapture: start " + this.f128273l.size());
        }
        if (!this.f128273l.isEmpty()) {
            m135675E("stopScreenCapture: end " + this.f128273l.size() + " shareRef-- ");
            return true;
        }
        C29969u c29969u = this.f128266e;
        if (c29969u != null) {
            c29969u.stopCapture();
        }
        this.f128266e = null;
        SurfaceTextureHelper surfaceTextureHelper = this.f128268g;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        this.f128268g = null;
        if (Build.VERSION.SDK_INT >= 29) {
            C33792p0 c33792p0 = this.f128267f;
            if (c33792p0 != null) {
                c33792p0.m136773g();
            }
            this.f128267f = null;
        }
        m135682z("stopScreenCapture: end");
        return true;
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: r */
    public void mo132926r(String id2, CapturerObserver observer, InterfaceC32946f type) {
        C35645f0.m144276p(id2, "id");
        C35645f0.m144276p(observer, "observer");
        C35645f0.m144276p(type, "type");
        synchronized (this.f128271j) {
            try {
                if (type instanceof C32942b) {
                    this.f128271j.put(id2, observer);
                } else if (type instanceof C32945e) {
                    this.f128272k.put(id2, observer);
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // e10.InterfaceC32690f
    public void release() {
        m135682z("release");
        this.f128276o = false;
        C33774g0 c33774g0 = this.f128269h;
        if (c33774g0 != null) {
            c33774g0.m136750p();
        }
        this.f128269h = null;
        this.f128282u = null;
        m135677G();
    }

    @Override // org.webrtc.audio.CaptureCallback
    public void removeRecordCallback(BufferCallback callback) {
        C35645f0.m144276p(callback, "callback");
        m135682z("removeRecordCallBack: " + callback.hashCode());
        C33774g0 c33774g0 = this.f128269h;
        if (c33774g0 != null) {
            c33774g0.m136749o(callback.hashCode());
        }
    }

    /* renamed from: w */
    public void m135681w(List list) {
        C35645f0.m144276p(list, "<set-?>");
        this.f128265d = list;
    }

    /* renamed from: z */
    public final void m135682z(String str) {
        C37291c.m153262d("RkCaptureHandlerImpl", str);
    }

    /* renamed from: t */
    public static final void m135669t(C33504b c33504b, InterfaceC33208c interfaceC33208c) {
        c33504b.m135675E("onAudioRecordError " + interfaceC33208c.getMessage());
        if (!c33504b.f128276o) {
            c33504b.m135675E("onAudioRecordError recordCreated == false");
            return;
        }
        if ((interfaceC33208c instanceof C33211f) && c33504b.f128267f != null) {
            c33504b.m135675E("onAudioRecordError null != screenAudioCapture");
            return;
        }
        int i11 = c33504b.f128287z + 1;
        c33504b.f128287z = i11;
        if (i11 > 5) {
            c33504b.m135675E("onAudioRecordError audioRecordErrorCount =" + i11 + " ,report");
            synchronized (c33504b.f128281t) {
                try {
                    Iterator it = c33504b.f128281t.entrySet().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC32686b) ((Map.Entry) it.next()).getKey()).mo4913c(interfaceC33208c.getMessage());
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        c33504b.m135675E("onAudioRecordError audioRecordErrorCount =" + i11 + " , restartAudioCapture");
        c33504b.m135678H();
    }

    @Override // g10.InterfaceC33209d
    /* renamed from: g */
    public void mo134905g(final InterfaceC33208c error) {
        C35645f0.m144276p(error, "error");
        Handler handler = this.f128282u;
        if (handler != null) {
            handler.post(new Runnable() { // from class: h10.a
                @Override // java.lang.Runnable
                public final void run() {
                    C33504b.m135669t(this.f128259a, error);
                }
            });
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: a */
    public void mo132909a(String id2) {
        C35645f0.m144276p(id2, "id");
        synchronized (this.f128271j) {
        }
        synchronized (this.f128272k) {
        }
    }

    @Override // i10.InterfaceC33773g
    /* renamed from: d */
    public void mo135679d() {
        m135682z("onAudioRecordStop");
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: b */
    public void mo132912b(InterfaceC32686b callback) {
        C35645f0.m144276p(callback, "callback");
        synchronized (this.f128281t) {
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: d */
    public boolean mo132917d(Context context, C0052a config, InterfaceC32693i callback) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(config, "config");
        C35645f0.m144276p(callback, "callback");
        synchronized (this.f128277p) {
            this.f128273l.put(Integer.valueOf(callback.hashCode()), callback);
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
        m135682z("startScreenCapture--enter " + this.f128273l.size());
        if (this.f128273l.size() > 1) {
            m135682z("startScreenCapture--  ScreenCapture is done   " + this.f128273l.size());
            return true;
        }
        Point pointM160156j = AbstractC39374d.m160156j(context);
        m135682z("startScreenCapture-- Size  " + pointM160156j);
        Object systemService = ContextCompat.getSystemService(context, MediaProjectionManager.class);
        C35645f0.m144273m(systemService);
        MediaProjection mediaProjection = ((MediaProjectionManager) systemService).getMediaProjection(-1, config.f119d);
        if (mediaProjection == null) {
            mo132925p(callback);
            m135674C("startScreenCapture--   error manager.getMediaProjection ==null");
            return false;
        }
        if (config.f117b) {
            this.f128266e = new C29969u(mediaProjection, this.f128285x);
            SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("ScreenCapture", C32689e.m132907a());
            this.f128268g = surfaceTextureHelperCreate;
            if (surfaceTextureHelperCreate == null) {
                m135674C("startScreenCapture: ScreenCapture  thread create fail , return ");
                return false;
            }
            C29969u c29969u = this.f128266e;
            if (c29969u != null) {
                C35645f0.m144273m(surfaceTextureHelperCreate);
                c29969u.initialize(surfaceTextureHelperCreate, context, this.f128286y);
            }
            try {
                C29969u c29969u2 = this.f128266e;
                if (c29969u2 != null) {
                    c29969u2.startCapture(pointM160156j.x, pointM160156j.y, 30);
                }
            } catch (Exception e11) {
                C37291c.m153263e("RkCaptureHandlerImpl", "startScreenCapture: start fail catch Exception ", e11);
                mo132925p(callback);
                return false;
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && config.f116a) {
            C33792p0 c33792p0 = new C33792p0(mediaProjection);
            this.f128267f = c33792p0;
            c33792p0.m136771e();
        }
        return true;
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: i */
    public void mo132922i(InterfaceC33776h0 callback) {
        C35645f0.m144276p(callback, "callback");
        m135682z("addScreenAudioCallback: " + callback.hashCode());
        C33792p0 c33792p0 = this.f128267f;
        if (c33792p0 != null) {
            c33792p0.m136770d(callback.hashCode(), callback);
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: c */
    public void mo132914c(InterfaceC32686b callback) {
        C35645f0.m144276p(callback, "callback");
        synchronized (this.f128281t) {
            this.f128281t.put(callback, Integer.valueOf(callback.hashCode()));
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    @Override // e10.InterfaceC32690f
    /* renamed from: c */
    public int mo132913c(Context context) {
        int iM136752r;
        C35645f0.m144276p(context, "context");
        synchronized (this.f128277p) {
            try {
                this.f128279r++;
                iM136752r = -1;
                if (!this.f128270i) {
                    m135682z("startAudioCapture: ");
                    this.f128270i = true;
                    if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0) {
                        C33774g0 c33774g0 = this.f128269h;
                        if (c33774g0 != null) {
                            iM136752r = c33774g0.m136752r();
                        }
                    } else {
                        this.f128279r--;
                        m135675E("startAudioRecord: not has Manifest.permission.RECORD_AUDIO");
                    }
                } else {
                    m135675E("startAudioCapture already done audioRef++");
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM136752r;
    }
}
