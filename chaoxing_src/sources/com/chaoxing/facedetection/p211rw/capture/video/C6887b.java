package com.chaoxing.facedetection.p211rw.capture.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.facedetection.FaceLog;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;
import com.chaoxing.facedetection.p211rw.util.C6893d;
import com.chaoxing.facedetection.p211rw.util.CameraYuvUtil;
import com.chaoxing.facedetection.widget.CameraView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.reconova.algorithm.LiveListener;
import com.reconova.processor.ImageHolder;
import gb.AbstractC33329a;
import gb.C33330b;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p542eb.C32796a;
import p542eb.C32797b;
import p542eb.C32799d;
import p621hb.C33618a;
import p782nb.C37901c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.capture.video.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6887b extends AbstractC33329a implements LiveListener {

    /* renamed from: v */
    public static final String f21617v = "b";

    /* renamed from: p */
    public C6888c f21618p;

    /* renamed from: q */
    public C6889d f21619q;

    /* renamed from: r */
    public volatile boolean f21620r;

    /* renamed from: s */
    public volatile boolean f21621s;

    /* renamed from: t */
    public CameraView.AbstractC6911b f21622t;

    /* renamed from: u */
    public Runnable f21623u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.rw.capture.video.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ MutableLiveData val$stopLiveData;

        public a(MutableLiveData mutableLiveData) {
            this.val$stopLiveData = mutableLiveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6887b.this.mo25300o();
            this.val$stopLiveData.postValue(Boolean.TRUE);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.capture.video.b$b */
    public class b extends CameraView.AbstractC6911b {
        public b() {
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: d */
        public void mo25335d(CameraView cameraView) {
            C6887b.this.mo25300o();
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: g */
        public void mo25336g(CameraView cameraView) {
            if (C6887b.this.f127830m || !cameraView.m25484c()) {
                return;
            }
            C6887b.this.mo25299n(false);
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: h */
        public void mo25337h(CameraView cameraView) {
            if (C6887b.this.f127830m || !cameraView.m25484c()) {
                return;
            }
            C6887b.this.mo25299n(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.rw.capture.video.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            float fM133346b;
            int width;
            ImageHolder imageHolderM25321D;
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmap = null;
            Bitmap bitmapM25372j = null;
            while (!C6887b.this.f127830m && !C6887b.this.f21621s) {
                try {
                    try {
                    } catch (Exception e11) {
                        e = e11;
                    }
                    if (C6887b.this.f127824g.m133339d() && C6887b.this.f127826i != null) {
                        bitmap = C6887b.this.f127826i.getTextureView().getBitmap();
                        if (bitmap != null) {
                            if (bitmap.getWidth() > bitmap.getHeight()) {
                                fM133346b = C6887b.this.f127823f.m133352h() * 1.0f;
                                width = bitmap.getWidth();
                            } else {
                                fM133346b = C6887b.this.f127823f.m133346b() * 1.0f;
                                width = bitmap.getWidth();
                            }
                            float f11 = fM133346b / width;
                            bitmapM25372j = C6893d.m25372j(bitmap, f11);
                            bitmap.recycle();
                            try {
                                imageHolderM25321D = C6887b.m25321D(bitmapM25372j);
                                bitmapM25372j.recycle();
                            } catch (Exception e12) {
                                e = e12;
                                bitmap = null;
                            } catch (Throwable th2) {
                                bitmap = null;
                                th = th2;
                            }
                            try {
                                C6887b.this.f127824g.m133337b(imageHolderM25321D, new C32796a(C6887b.this.m135103c(), 1.0f / f11));
                                bitmap = null;
                                bitmapM25372j = null;
                            } catch (Exception e13) {
                                e = e13;
                                bitmap = null;
                                bitmapM25372j = null;
                                e.printStackTrace();
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    bitmap = null;
                                }
                                if (bitmapM25372j != null) {
                                    bitmapM25372j.recycle();
                                    bitmapM25372j = null;
                                }
                            } catch (Throwable th3) {
                                bitmapM25372j = null;
                                th = th3;
                                bitmap = null;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                if (bitmapM25372j != null) {
                                    bitmapM25372j.recycle();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                            bitmap = null;
                        }
                        if (bitmapM25372j != null) {
                            bitmapM25372j.recycle();
                            bitmapM25372j = null;
                        }
                    } else {
                        if (bitmap != null) {
                            bitmap.recycle();
                            bitmap = null;
                        }
                        if (bitmapM25372j != null) {
                            bitmapM25372j.recycle();
                            bitmapM25372j = null;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
            if (bitmapM25372j != null) {
                bitmapM25372j.recycle();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: p */
    public static /* synthetic */ void m25322p(C6887b c6887b, boolean z11) {
        synchronized (c6887b) {
            try {
                if (!c6887b.f21620r) {
                    c6887b.m135109i(z11);
                    c6887b.f21619q.m25351g();
                    if (!c6887b.f21618p.m25342e()) {
                        c6887b.f21618p = new C6888c();
                    }
                    c6887b.f21618p.m25341d(c6887b.f21623u);
                    c6887b.f21620r = true;
                    c6887b.f21621s = false;
                    c6887b.f127824g.m133342g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // gb.AbstractC33329a
    /* renamed from: o */
    public synchronized void mo25300o() {
        if (this.f21620r) {
            this.f127824g.m133343h();
            this.f21618p.m25338a();
            this.f21619q.m25352h();
            this.f21620r = false;
        }
    }

    @Override // com.reconova.algorithm.LiveListener
    public void onCxLiveResult(int i11) throws IOException {
        if (i11 == 1) {
            m25320C();
        }
    }

    /* renamed from: B */
    private void m25319B(boolean z11) throws IOException {
        if (this.f21621s) {
            return;
        }
        this.f127818a.postValue(new C33330b(-1, this.f127822e.getString(C6878R.string.face_collecting)));
        this.f21621s = true;
        mo25300o();
        String strM25333A = m25333A();
        FaceLog faceLogRenew = AbstractC33329a.f127817o.renew();
        faceLogRenew.setPath(strM25333A);
        faceLogRenew.setLive(z11);
        this.f127820c.postValue(faceLogRenew);
    }

    /* renamed from: C */
    private void m25320C() throws IOException {
        this.f127829l.getAndIncrement();
        int i11 = this.f127829l.get();
        this.f127819b.postValue(Integer.valueOf(i11));
        if (i11 >= this.f127823f.m133354j()) {
            m25319B(true);
        }
    }

    /* renamed from: A */
    public final String m25333A() throws IOException {
        File file = new File(this.f21619q.m25347c());
        File file2 = new File(file.getParentFile(), System.currentTimeMillis() + ".mp4");
        long jM155890c = C37901c.m155890c(file.getAbsolutePath());
        if (jM155890c > 3000) {
            try {
                C37901c.m155888a(file.getAbsolutePath(), file2.getAbsolutePath(), jM155890c - 3000, jM155890c);
                return file2.getAbsolutePath();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return file.getAbsolutePath();
    }

    /* renamed from: E */
    public LiveData<Boolean> m25334E() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new a(mutableLiveData)).start();
        return mutableLiveData;
    }

    @Override // gb.AbstractC33329a
    /* renamed from: b */
    public void mo25297b() {
        C32797b c32797b = this.f127824g;
        if (c32797b != null) {
            c32797b.m133340e();
        }
        C6888c c6888c = this.f21618p;
        if (c6888c != null) {
            c6888c.m25340c();
        }
    }

    @Override // gb.AbstractC33329a
    /* renamed from: n */
    public void mo25299n(final boolean z11) {
        if (this.f21620r) {
            return;
        }
        new Thread(new Runnable() { // from class: com.chaoxing.facedetection.rw.capture.video.a
            @Override // java.lang.Runnable
            public final void run() {
                C6887b.m25322p(this.f21615a, z11);
            }
        }).start();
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

    public C6887b(Context context, C32799d c32799d) {
        super(context, c32799d);
        this.f21622t = new b();
        this.f21623u = new c();
        this.f21618p = new C6888c();
        this.f127824g.m133341f(this);
    }

    /* renamed from: D */
    public static ImageHolder m25321D(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        byte[] bArr = new byte[i11 * 4];
        bitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
        byte[] bArr2 = new byte[(i11 * 3) / 2];
        CameraYuvUtil.argbToNV21(bArr, width, height, bArr2);
        return new ImageHolder(bArr2, width, height, 0);
    }

    @Override // gb.AbstractC33329a
    /* renamed from: j */
    public void mo25298j(CameraView cameraView, RectF rectF) {
        super.mo25298j(cameraView, rectF);
        this.f127826i.mo25482a(this.f21622t);
        this.f21619q = new C6889d(this.f127826i);
    }

    @Override // com.reconova.algorithm.LiveListener
    public void onActionLive(int i11) {
    }

    @Override // com.reconova.algorithm.LiveListener
    public void onSilentLive(int i11) {
    }

    @Override // gb.AbstractC33329a
    /* renamed from: a */
    public void mo25296a() {
    }
}
