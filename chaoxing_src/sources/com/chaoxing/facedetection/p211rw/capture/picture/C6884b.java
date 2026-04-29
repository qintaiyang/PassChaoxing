package com.chaoxing.facedetection.p211rw.capture.picture;

import android.content.Context;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.chaoxing.facedetection.FaceLog;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;
import com.chaoxing.facedetection.p211rw.util.C6890a;
import com.chaoxing.facedetection.p211rw.util.CameraYuvUtil;
import com.chaoxing.facedetection.widget.CameraView;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.reconova.algorithm.LiveListener;
import com.reconova.java.FaceInitializer;
import com.reconova.processor.ImageHolder;
import gb.AbstractC33329a;
import gb.C33330b;
import java.io.File;
import p542eb.C32796a;
import p542eb.C32797b;
import p542eb.C32799d;
import p542eb.C32801f;
import p621hb.C33618a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.capture.picture.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6884b extends AbstractC33329a implements LiveListener {

    /* renamed from: y */
    public static final int f21597y = 4;

    /* renamed from: p */
    public HandlerThread f21598p;

    /* renamed from: q */
    public Handler f21599q;

    /* renamed from: r */
    public b f21600r;

    /* renamed from: s */
    public File f21601s;

    /* renamed from: t */
    public volatile boolean f21602t;

    /* renamed from: u */
    public volatile boolean f21603u;

    /* renamed from: v */
    public CameraView.AbstractC6911b f21604v;

    /* renamed from: w */
    public C6885c f21605w;

    /* renamed from: x */
    public ImageHolder f21606x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.capture.picture.b$a */
    public class a extends CameraView.AbstractC6911b {
        public a() {
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: a */
        public void mo25255a(CameraView cameraView) {
            C6884b.this.mo25300o();
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: c */
        public void mo25301c(CameraView cameraView) {
            if (C6884b.this.f127830m) {
                return;
            }
            C6884b.this.mo25299n(false);
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: f */
        public void mo25302f(CameraView cameraView, byte[] bArr) {
            try {
                if (C6884b.this.f21602t || C6884b.this.f127830m || C6884b.this.f21603u || !cameraView.m25484c() || cameraView.getCamera() == null) {
                    return;
                }
                Camera.Size previewSize = cameraView.getCamera().getParameters().getPreviewSize();
                C6885c c6885c = C6884b.this.f21605w;
                boolean z11 = true;
                if (cameraView.getFacing() != 1) {
                    z11 = false;
                }
                c6885c.m25314l(z11);
                C6884b.this.f21605w.m25312j(bArr);
                C6884b.this.f21605w.m25317o(previewSize.width);
                C6884b.this.f21605w.m25316n(previewSize.height);
                C6884b.this.f21605w.m25315m(cameraView.getCamera().getParameters().getPreviewFormat());
                C6884b.this.f21605w.m25313k(cameraView.getCameraDisplayOrientation());
                if (cameraView.getMeasuredWidth() > cameraView.getMeasuredHeight()) {
                    C6884b.this.f21605w.m25318p(Math.min((cameraView.getMeasuredWidth() * 1.0f) / C6884b.this.f127823f.m133352h(), (cameraView.getMeasuredHeight() * 1.0f) / C6884b.this.f127823f.m133346b()) * (((previewSize.width * cameraView.getMeasuredHeight()) * 1.0f) / (previewSize.height * cameraView.getMeasuredWidth())));
                } else {
                    C6884b.this.f21605w.m25318p(Math.min((cameraView.getMeasuredHeight() * 1.0f) / C6884b.this.f127823f.m133352h(), (cameraView.getMeasuredWidth() * 1.0f) / C6884b.this.f127823f.m133346b()) * (((previewSize.width * cameraView.getMeasuredWidth()) * 1.0f) / (previewSize.height * cameraView.getMeasuredHeight())));
                }
                C6884b.this.f21599q.removeCallbacksAndMessages(null);
                C6884b.this.f21599q.post(C6884b.this.f21600r);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.rw.capture.picture.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        public /* synthetic */ b(C6884b c6884b, a aVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C6884b.this.f127824g.m133339d() && !C6884b.this.f21602t && !C6884b.this.f127830m && !C6884b.this.f21603u) {
                C6884b.this.f21602t = true;
                try {
                    int iM25305c = (360 - C6884b.this.f21605w.m25305c()) % 360;
                    if (C6884b.this.f21606x.getImageData() == null || C6884b.this.f21606x.getImageData().length != ((C6884b.this.f127823f.m133352h() * C6884b.this.f127823f.m133346b()) * 3) / 2) {
                        C6884b.this.f21606x.setImageData(new byte[((C6884b.this.f127823f.m133352h() * C6884b.this.f127823f.m133346b()) * 3) / 2]);
                    }
                    CameraYuvUtil.compressNV21(C6884b.this.f21605w.m25304b(), C6884b.this.f21605w.m25308f(), C6884b.this.f21605w.m25307e(), C6884b.this.f21606x.getImageData(), C6884b.this.f127823f.m133352h(), C6884b.this.f127823f.m133346b(), iM25305c, C6884b.this.f21605w.m25310h());
                    if (iM25305c != 90 && iM25305c != 270) {
                        C6884b.this.f21606x.setSize(C6884b.this.f127823f.m133352h(), C6884b.this.f127823f.m133346b());
                    } else {
                        C6884b.this.f21606x.setSize(C6884b.this.f127823f.m133346b(), C6884b.this.f127823f.m133352h());
                    }
                    C6884b.this.f21606x.setRatio(1);
                    C6884b.this.f127824g.m133337b(C6884b.this.f21606x, new C32796a(C6884b.this.m135103c(), C6884b.this.f21605w.m25309g()));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                C6884b.this.f21602t = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: V */
    public final synchronized void m25292V() {
        try {
            if (this.f21603u) {
                return;
            }
            C32801f c32801fM133338c = this.f127824g.m133338c();
            FaceLog faceLog = AbstractC33329a.f127817o;
            faceLog.setActionStartState(c32801fM133338c.f126441e);
            faceLog.setA_eye(c32801fM133338c.f126440d);
            if (c32801fM133338c.f126441e == 2) {
                int i11 = c32801fM133338c.f126440d;
                if (i11 == 0) {
                    faceLog.setRet(2);
                    if (TextUtils.isEmpty(faceLog.getA_img())) {
                        faceLog.setA_img(m25295Y());
                    }
                } else if (i11 == 1) {
                    faceLog.setRet(3);
                    faceLog.setA_img("");
                }
            }
            boolean zIsInitSuccess = FaceInitializer.get().isInitSuccess();
            faceLog.setStates(c32801fM133338c.f126439c + "_-1_" + (zIsInitSuccess ? 1 : 0) + "_" + FaceInitializer.get().getErrorCode() + "_4");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: W */
    public final synchronized void m25293W() {
        try {
            C32801f c32801fM133338c = this.f127824g.m133338c();
            FaceLog faceLog = AbstractC33329a.f127817o;
            faceLog.setRet(4);
            if (!TextUtils.isEmpty(c32801fM133338c.f126438b)) {
                faceLog.setS_score(c32801fM133338c.f126437a);
                faceLog.setS_img(c32801fM133338c.f126438b);
            }
            faceLog.setActionStartState(c32801fM133338c.f126441e);
            faceLog.setA_eye(c32801fM133338c.f126440d);
            if (TextUtils.isEmpty(faceLog.getS_img())) {
                String strM25295Y = m25295Y();
                faceLog.setS_score(c32801fM133338c.f126437a);
                faceLog.setS_img(strM25295Y);
            }
            if (faceLog.getActionStartState() >= 1 && TextUtils.isEmpty(faceLog.getA_img())) {
                faceLog.setA_img(m25295Y());
            }
            boolean zIsInitSuccess = FaceInitializer.get().isInitSuccess();
            faceLog.setStates(c32801fM133338c.f126439c + "_-1_" + (zIsInitSuccess ? 1 : 0) + "_" + FaceInitializer.get().getErrorCode() + "_4");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: X */
    public final synchronized void m25294X() {
        try {
            if (this.f21603u) {
                return;
            }
            C32801f c32801fM133338c = this.f127824g.m133338c();
            FaceLog faceLog = AbstractC33329a.f127817o;
            faceLog.setActionStartState(c32801fM133338c.f126441e);
            if (!TextUtils.isEmpty(c32801fM133338c.f126438b)) {
                faceLog.setS_score(c32801fM133338c.f126437a);
                faceLog.setS_img(c32801fM133338c.f126438b);
            }
            if (TextUtils.isEmpty(faceLog.getS_img())) {
                faceLog.setS_score(c32801fM133338c.f126437a);
            }
            faceLog.setA_eye(c32801fM133338c.f126440d);
            if (c32801fM133338c.f126439c == 0) {
                faceLog.setRet(0);
                if (TextUtils.isEmpty(faceLog.getS_img())) {
                    faceLog.setS_img(m25295Y());
                }
            }
            if (c32801fM133338c.f126439c == 1) {
                faceLog.setRet(1);
                faceLog.setS_img("");
            }
            boolean zIsInitSuccess = FaceInitializer.get().isInitSuccess();
            faceLog.setStates(c32801fM133338c.f126439c + "_-1_" + (zIsInitSuccess ? 1 : 0) + "_" + FaceInitializer.get().getErrorCode() + "_4");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // gb.AbstractC33329a
    /* renamed from: n */
    public void mo25299n(boolean z11) {
        this.f21603u = false;
        FaceLog faceLog = AbstractC33329a.f127817o;
        faceLog.reset();
        faceLog.setStart_time(System.currentTimeMillis());
        if (this.f21602t) {
            mo25300o();
        }
        m135109i(z11);
        this.f127824g.m133342g();
    }

    @Override // com.reconova.algorithm.LiveListener
    public void onCxLiveResult(int i11) {
        if (i11 == 1) {
            m25290R();
        }
    }

    /* renamed from: T */
    public static File m25276T(Context context) {
        return new File(m25277U(context), "attack");
    }

    /* renamed from: Q */
    public final void m25289Q(boolean z11) {
        if (this.f21603u) {
            return;
        }
        this.f21603u = true;
        this.f127818a.postValue(new C33330b(-1, this.f127822e.getString(C6878R.string.face_collecting)));
        String strM25356d = C6890a.m25356d(this.f21605w.m25303a(), this.f21601s.getAbsolutePath(), System.currentTimeMillis() + C19747o.f72588d, true);
        FaceLog faceLog = AbstractC33329a.f127817o;
        faceLog.setEnd_time(System.currentTimeMillis());
        faceLog.setF_extra((faceLog.getEnd_time() - faceLog.getStart_time()) + "_" + faceLog.getStates());
        FaceLog faceLogRenew = faceLog.renew();
        faceLogRenew.setPath(strM25356d);
        faceLogRenew.setLive(z11);
        this.f127820c.postValue(faceLogRenew);
    }

    /* renamed from: R */
    public final void m25290R() {
        this.f127829l.getAndIncrement();
        int i11 = this.f127829l.get();
        this.f127819b.postValue(Integer.valueOf(i11));
        if (i11 >= this.f127823f.m133354j()) {
            m25289Q(true);
        }
    }

    /* renamed from: S */
    public void m25291S() {
        new Thread(new Runnable() { // from class: com.chaoxing.facedetection.rw.capture.picture.a
            @Override // java.lang.Runnable
            public final void run() {
                C6884b.m25278p(this.f21596a);
            }
        }).start();
    }

    /* renamed from: Y */
    public final String m25295Y() {
        return C6890a.m25356d(this.f21605w.m25303a(), this.f21601s.getAbsolutePath(), System.currentTimeMillis() + C19747o.f72588d, true);
    }

    @Override // gb.AbstractC33329a
    /* renamed from: a */
    public void mo25296a() {
        File[] fileArrListFiles;
        try {
            File fileM25276T = m25276T(this.f127822e);
            if (!fileM25276T.exists() || (fileArrListFiles = fileM25276T.listFiles()) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // gb.AbstractC33329a
    /* renamed from: b */
    public void mo25297b() {
        C32797b c32797b = this.f127824g;
        if (c32797b != null) {
            c32797b.m133340e();
        }
        Handler handler = this.f21599q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f21598p;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        ImageHolder imageHolder = this.f21606x;
        if (imageHolder != null) {
            imageHolder.release();
            this.f21606x = null;
        }
        C6885c c6885c = this.f21605w;
        if (c6885c != null) {
            c6885c.m25311i();
            this.f21605w = null;
        }
        mo25296a();
    }

    @Override // gb.AbstractC33329a
    /* renamed from: o */
    public void mo25300o() {
        this.f127824g.m133343h();
        this.f21599q.removeCallbacksAndMessages(null);
        this.f21602t = false;
    }

    @Override // com.reconova.algorithm.LiveListener
    public boolean onFace(RectF[] rectFArr, int i11, FaceDetectAction faceDetectAction, int i12) {
        this.f127821d.postValue(rectFArr);
        int iM133344a = this.f127825h.m133344a(rectFArr, i11, this.f127827j);
        int i13 = (faceDetectAction == null || i12 <= 0) ? 0 : 1;
        if (iM133344a != 1000) {
            this.f127818a.postValue(new C33330b(i13, C33618a.m135935a(iM133344a)));
            return false;
        }
        if (i13 == 1) {
            this.f127818a.postValue(new C33330b(i13, this.f127822e.getString(faceDetectAction.getDesc())));
        } else {
            this.f127818a.postValue(new C33330b(i13, this.f127822e.getString(C6878R.string.face_keep_facing_the_screen)));
        }
        return true;
    }

    public C6884b(Context context, C32799d c32799d) {
        super(context, c32799d);
        this.f21604v = new a();
        this.f21605w = new C6885c();
        this.f21606x = new ImageHolder(null, 0, 0, 0);
        HandlerThread handlerThread = new HandlerThread("FaceDetectThread");
        this.f21598p = handlerThread;
        handlerThread.start();
        this.f21599q = new Handler(this.f21598p.getLooper());
        this.f21600r = new b(this, null);
        this.f21601s = m25277U(this.f127822e);
        this.f127824g.m133341f(this);
    }

    /* renamed from: U */
    public static File m25277U(Context context) {
        if (context.getExternalCacheDir() != null) {
            return new File(context.getExternalCacheDir(), "face_detect_picture");
        }
        return new File(context.getCacheDir(), "face_detect_picture");
    }

    /* renamed from: p */
    public static /* synthetic */ void m25278p(C6884b c6884b) {
        c6884b.m25293W();
        c6884b.m25289Q(false);
    }

    @Override // gb.AbstractC33329a
    /* renamed from: j */
    public void mo25298j(CameraView cameraView, RectF rectF) {
        super.mo25298j(cameraView, rectF);
        this.f127826i.mo25482a(this.f21604v);
    }

    @Override // com.reconova.algorithm.LiveListener
    public void onActionLive(int i11) {
        m25292V();
    }

    @Override // com.reconova.algorithm.LiveListener
    public void onSilentLive(int i11) {
        m25294X();
    }
}
