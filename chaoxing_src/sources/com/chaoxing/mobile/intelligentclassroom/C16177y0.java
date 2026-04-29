package com.chaoxing.mobile.intelligentclassroom;

import android.content.Context;
import android.os.Handler;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.EventBus;
import p656ii.C33977d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16177y0 {

    /* renamed from: b */
    public static final ExecutorService f57807b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    public static final ExecutorService f57808c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    public static final Handler f57809d = new Handler();

    /* renamed from: e */
    public static final AtomicInteger f57810e = new AtomicInteger(-1);

    /* renamed from: f */
    public static final AtomicBoolean f57811f = new AtomicBoolean();

    /* renamed from: g */
    public static final int f57812g = 3000;

    /* renamed from: h */
    public static final int f57813h = 1700;

    /* renamed from: i */
    public static final int f57814i = 257;

    /* renamed from: j */
    public static final int f57815j = 258;

    /* renamed from: a */
    public c f57816a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.y0$b */
    public static class b {

        /* renamed from: a */
        public static final C16177y0 f57817a = new C16177y0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.y0$c */
    public interface c {
        /* renamed from: a */
        void mo62446a();

        void onSuccess();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071 A[Catch: IOException -> 0x0049, TRY_ENTER, TryCatch #0 {IOException -> 0x0049, blocks: (B:13:0x003e, B:14:0x0044, B:39:0x007f, B:41:0x0084, B:43:0x0089, B:44:0x008c, B:32:0x0071, B:34:0x0076), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076 A[Catch: IOException -> 0x0049, TryCatch #0 {IOException -> 0x0049, blocks: (B:13:0x003e, B:14:0x0044, B:39:0x007f, B:41:0x0084, B:43:0x0089, B:44:0x008c, B:32:0x0071, B:34:0x0076), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f A[Catch: IOException -> 0x0049, TryCatch #0 {IOException -> 0x0049, blocks: (B:13:0x003e, B:14:0x0044, B:39:0x007f, B:41:0x0084, B:43:0x0089, B:44:0x008c, B:32:0x0071, B:34:0x0076), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0084 A[Catch: IOException -> 0x0049, TryCatch #0 {IOException -> 0x0049, blocks: (B:13:0x003e, B:14:0x0044, B:39:0x007f, B:41:0x0084, B:43:0x0089, B:44:0x008c, B:32:0x0071, B:34:0x0076), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[Catch: IOException -> 0x0049, TryCatch #0 {IOException -> 0x0049, blocks: (B:13:0x003e, B:14:0x0044, B:39:0x007f, B:41:0x0084, B:43:0x0089, B:44:0x008c, B:32:0x0071, B:34:0x0076), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m62522p(final Context context, String ip2, int port, byte[] data) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Socket socket;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                socket = new Socket();
                try {
                    socket.connect(new InetSocketAddress(ip2, port), 3000);
                    socket.setSoTimeout(1700);
                    bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
                    if (data != null) {
                        try {
                            bufferedOutputStream.write(data);
                            bufferedOutputStream.flush();
                        } catch (IOException e11) {
                            e = e11;
                            bufferedOutputStream2 = bufferedOutputStream;
                            bufferedInputStream = null;
                            try {
                                e.printStackTrace();
                                f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.u0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C16177y0.m62508b(context);
                                    }
                                });
                                if (bufferedOutputStream2 != null) {
                                    bufferedOutputStream2.close();
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (socket == null) {
                                    socket.close();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                if (bufferedOutputStream2 != null) {
                                    bufferedOutputStream2.close();
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (socket != null) {
                                    socket.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream2 = bufferedOutputStream;
                            bufferedInputStream = null;
                            if (bufferedOutputStream2 != null) {
                            }
                            if (bufferedInputStream != null) {
                            }
                            if (socket != null) {
                            }
                            throw th;
                        }
                    }
                    bufferedInputStream2 = new BufferedInputStream(socket.getInputStream());
                } catch (IOException e12) {
                    e = e12;
                    bufferedInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
                f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C16177y0.m62516j(context);
                    }
                });
                return;
            }
        } catch (IOException e14) {
            e = e14;
            bufferedInputStream = null;
            socket = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            socket = null;
        }
        try {
            m62521o(bufferedInputStream2);
            bufferedOutputStream.close();
            bufferedInputStream2.close();
        } catch (IOException e15) {
            bufferedOutputStream2 = bufferedOutputStream;
            bufferedInputStream = bufferedInputStream2;
            e = e15;
            e.printStackTrace();
            f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.u0
                @Override // java.lang.Runnable
                public final void run() {
                    C16177y0.m62508b(context);
                }
            });
            if (bufferedOutputStream2 != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (socket == null) {
            }
        } catch (Throwable th6) {
            bufferedOutputStream2 = bufferedOutputStream;
            bufferedInputStream = bufferedInputStream2;
            th = th6;
            if (bufferedOutputStream2 != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (socket != null) {
            }
            throw th;
        }
        socket.close();
    }

    public C16177y0() {
    }

    /* renamed from: b */
    public static /* synthetic */ void m62508b(Context context) {
        f57810e.set(-1);
        C16096a2.m62402c(context).m62408i();
        ContentScreenFloatManager.INSTANCE.releaseFloatView();
    }

    /* renamed from: j */
    public static /* synthetic */ void m62516j(Context context) {
        f57810e.set(-1);
        C16096a2.m62402c(context).m62408i();
        ContentScreenFloatManager.INSTANCE.releaseFloatView();
    }

    /* renamed from: l */
    public void m62519l() {
        f57811f.set(false);
    }

    /* renamed from: n */
    public boolean m62520n() {
        return f57811f.get();
    }

    /* renamed from: o */
    public final void m62521o(InputStream is2) throws IOException {
        byte[] bArr = new byte[8];
        try {
            is2.read(bArr);
            m62518k(bArr);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q */
    public void m62523q(final Context context, final int command, final String ip2, final int port, final String connectCode) {
        f57807b.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.w0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C16177y0.m62513g(this.f57793a, command, connectCode, context, ip2, port);
            }
        });
    }

    /* renamed from: r */
    public void m62524r(final Context context, final int command, final String ip2, final int port) {
        f57808c.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.x0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C16177y0.m62509c(this.f57800a, command, context, ip2, port);
            }
        });
    }

    /* renamed from: s */
    public void m62525s(final Context context, final int command, final String ip2, final int port, final String rtspUrl) {
        f57807b.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.t0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C16177y0.m62510d(this.f57775a, command, rtspUrl, context, ip2, port);
            }
        });
    }

    /* renamed from: t */
    public void m62526t(c onIcSocketListener) {
        this.f57816a = onIcSocketListener;
    }

    /* renamed from: c */
    public static /* synthetic */ void m62509c(C16177y0 c16177y0, int i11, Context context, String str, int i12) throws Throwable {
        c16177y0.getClass();
        f57810e.set(i11);
        if (i11 != 11 && i11 != 22) {
            if (i11 == 5) {
                c16177y0.m62522p(context, str, i12, C16144n0.m62492f(i11));
                return;
            }
            return;
        }
        c16177y0.m62522p(context, str, i12, C16144n0.m62493g(i11));
    }

    /* renamed from: d */
    public static /* synthetic */ void m62510d(C16177y0 c16177y0, int i11, String str, Context context, String str2, int i12) throws Throwable {
        c16177y0.getClass();
        f57810e.set(i11);
        c16177y0.m62522p(context, str2, i12, C16144n0.m62490d(i11, str));
    }

    /* renamed from: g */
    public static /* synthetic */ void m62513g(C16177y0 c16177y0, int i11, String str, Context context, String str2, int i12) throws Throwable {
        c16177y0.getClass();
        f57810e.set(i11);
        c16177y0.m62522p(context, str2, i12, C16144n0.m62489c(i11, str));
    }

    /* renamed from: m */
    public static C16177y0 m62517m() {
        return b.f57817a;
    }

    /* renamed from: k */
    public final void m62518k(byte[] buf) {
        int[] iArrM62494h = C16144n0.m62494h(buf);
        int i11 = iArrM62494h[0];
        int i12 = iArrM62494h[1];
        if (i11 == 16 && i12 == 258) {
            f57811f.set(false);
            if (this.f57816a != null) {
                f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57757a.f57816a.mo62446a();
                    }
                });
            }
            f57810e.set(-1);
            return;
        }
        if (i11 == 16 && i12 == 257) {
            AtomicInteger atomicInteger = f57810e;
            int i13 = atomicInteger.get();
            if (i13 != 10 && i13 != 21) {
                if (i13 != 11 && i13 != 22) {
                    if (i13 == 13) {
                        atomicInteger.set(-1);
                        if (this.f57816a != null) {
                            f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.p0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f57764a.f57816a.onSuccess();
                                }
                            });
                            return;
                        }
                        return;
                    }
                } else {
                    f57811f.set(false);
                    atomicInteger.set(-1);
                    return;
                }
            } else {
                f57811f.set(true);
                atomicInteger.set(-1);
                return;
            }
        }
        if (i11 == 4 && i12 == 257) {
            AtomicInteger atomicInteger2 = f57810e;
            int i14 = atomicInteger2.get();
            if (i14 == 4) {
                f57811f.set(true);
                f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBus.getDefault().post(new C33977d(C16177y0.f57811f.get()));
                    }
                });
                atomicInteger2.set(-1);
                return;
            } else if (i14 == 5) {
                f57811f.set(false);
                f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBus.getDefault().post(new C33977d(C16177y0.f57811f.get()));
                    }
                });
                atomicInteger2.set(-1);
                return;
            }
        }
        if (i11 == 4 && i12 == 258) {
            f57811f.set(false);
            f57809d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.s0
                @Override // java.lang.Runnable
                public final void run() {
                    EventBus.getDefault().post(new C33977d(C16177y0.f57811f.get()));
                }
            });
            f57810e.set(-1);
        }
    }
}
