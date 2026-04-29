package com.chaoxing.mobile.exam.face;

import android.app.Activity;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.exam.face.task.ExamFaceCaptureTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.UUID;
import p627hh.C33636a;
import p685jh.C35151a;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamFaceImageCapture implements ExamFaceCaptureTask.LifecycleCaptureHandler {

    /* renamed from: i */
    public static final String f41926i = "face_detect_temp";

    /* renamed from: j */
    public static final String f41927j = "face_exam_";

    /* renamed from: k */
    public static volatile ExamFaceImageCapture f41928k;

    /* renamed from: b */
    public C35151a f41930b;

    /* renamed from: c */
    public InterfaceC12188c f41931c;

    /* renamed from: d */
    public boolean f41932d;

    /* renamed from: e */
    public boolean f41933e;

    /* renamed from: a */
    public LifecycleRegistry f41929a = new LifecycleRegistry(this);

    /* renamed from: f */
    public Handler f41934f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    public final Runnable f41935g = new RunnableC12186a();

    /* renamed from: h */
    public C35151a.b f41936h = new C12187b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.face.ExamFaceImageCapture$a */
    public class RunnableC12186a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12186a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ExamFaceImageCapture.this.f41932d = true;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.face.ExamFaceImageCapture$b */
    public class C12187b implements C35151a.b {
        public C12187b() {
        }

        @Override // p685jh.C35151a.b
        /* renamed from: a */
        public void mo47031a() {
            ExamFaceImageCapture.this.f41934f.removeCallbacks(ExamFaceImageCapture.this.f41935g);
            ExamFaceImageCapture.this.f41932d = false;
        }

        @Override // p685jh.C35151a.b
        /* renamed from: b */
        public void mo47032b(byte[] data, boolean isFacing, Camera.Size previewSize, int format, int displayOrientation) {
            ExamFaceCaptureTask examFaceCaptureTaskM47054g;
            if (ExamFaceImageCapture.this.f41932d && ExamFaceCaptureTask.m47056k() && (examFaceCaptureTaskM47054g = ExamFaceCaptureTask.m47054g()) != null && examFaceCaptureTaskM47054g.m47058b(isFacing)) {
                C33636a c33636a = new C33636a();
                c33636a.f128512a = isFacing;
                c33636a.f128513b = data;
                c33636a.f128514c = previewSize;
                c33636a.f128515d = format;
                c33636a.f128516e = displayOrientation;
                examFaceCaptureTaskM47054g.m47061m(c33636a, ExamFaceImageCapture.m47020h(), ExamFaceImageCapture.m47021i());
            }
        }

        @Override // p685jh.C35151a.b
        /* renamed from: c */
        public void mo47033c(boolean isFacing, String error) {
            C12190b.m47048a("image capture error: isFacing:" + isFacing);
            if (isFacing) {
                ExamFaceImageCapture.this.f41933e = true;
            }
            ExamFaceImageCapture.this.f41934f.removeCallbacks(ExamFaceImageCapture.this.f41935g);
            ExamFaceImageCapture.this.f41932d = false;
            if (ExamFaceCaptureTask.m47056k()) {
                ExamFaceCaptureTask.m47055h();
            } else {
                ExamFaceImageCapture.this.m47024k();
            }
        }

        @Override // p685jh.C35151a.b
        /* renamed from: d */
        public void mo47034d(boolean isFacing) {
            if (isFacing) {
                ExamFaceImageCapture.this.f41933e = false;
            }
            ExamFaceImageCapture.this.f41934f.postDelayed(ExamFaceImageCapture.this.f41935g, 500L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.face.ExamFaceImageCapture$c */
    public interface InterfaceC12188c {
        /* renamed from: a */
        void mo46955a(C12189a result);

        /* renamed from: b */
        void mo46956b();
    }

    /* renamed from: g */
    public static ExamFaceImageCapture m47019g() {
        if (f41928k == null) {
            synchronized (ExamFaceImageCapture.class) {
                try {
                    if (f41928k == null) {
                        f41928k = new ExamFaceImageCapture();
                    }
                } finally {
                }
            }
        }
        return f41928k;
    }

    /* renamed from: i */
    public static String m47021i() {
        return f41927j + System.currentTimeMillis() + C19747o.f72588d;
    }

    @Override // com.chaoxing.mobile.exam.face.task.ExamFaceCaptureTask.LifecycleCaptureHandler
    /* renamed from: W7 */
    public void mo47022W7(C12189a result, boolean isComplete) {
        if (isComplete) {
            C35151a c35151a = this.f41930b;
            if (c35151a != null) {
                c35151a.m139499c(1);
            }
            m47025l(result);
            return;
        }
        C35151a c35151a2 = this.f41930b;
        if (c35151a2 != null) {
            c35151a2.m139499c(0);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f41929a;
    }

    /* renamed from: j */
    public void m47023j() {
        C35151a c35151a = this.f41930b;
        if (c35151a != null) {
            c35151a.m139500d();
        }
    }

    /* renamed from: k */
    public final void m47024k() {
        InterfaceC12188c interfaceC12188c = this.f41931c;
        if (interfaceC12188c != null) {
            interfaceC12188c.mo46956b();
        }
    }

    /* renamed from: l */
    public final void m47025l(C12189a result) {
        C12190b.m47048a("image capture complete:" + result.m47041g());
        InterfaceC12188c interfaceC12188c = this.f41931c;
        if (interfaceC12188c != null) {
            interfaceC12188c.mo46955a(result);
        }
    }

    /* renamed from: m */
    public void m47026m() {
        this.f41929a.markState(Lifecycle.State.DESTROYED);
        ExamFaceCaptureTask.m47057l();
        C35151a c35151a = this.f41930b;
        if (c35151a != null) {
            c35151a.m139501e();
            this.f41930b = null;
        }
        this.f41931c = null;
        f41928k = null;
    }

    /* renamed from: n */
    public void m47027n(InterfaceC12188c callback) {
        this.f41931c = callback;
    }

    /* renamed from: o */
    public void m47028o(Activity activity, int screenOrientation) {
        C35151a c35151a = this.f41930b;
        if (c35151a != null) {
            c35151a.m139502f(this.f41936h);
            this.f41930b.m139503g(activity, screenOrientation);
        }
    }

    private ExamFaceImageCapture() {
        this.f41929a.markState(Lifecycle.State.RESUMED);
        this.f41930b = new C35151a();
    }

    /* renamed from: h */
    public static String m47020h() {
        return C39258a.m159704f(C8104e.m30969l().m30979m()).getDirectory().getAbsolutePath() + File.separator + f41926i;
    }

    /* renamed from: p */
    public void m47029p(String uuid) {
        if (C33960f.m137127c(uuid)) {
            uuid = UUID.randomUUID().toString();
        }
        C12190b.m47048a("image capture start:" + uuid);
        if (!ExamFaceCaptureTask.m47056k() && this.f41933e) {
            m47025l(ExamFaceCaptureTask.m47051d(uuid));
        } else {
            ExamFaceCaptureTask.m47053f(uuid, this);
        }
    }

    /* renamed from: q */
    public void m47030q() {
        ExamFaceCaptureTask.m47050c();
    }
}
