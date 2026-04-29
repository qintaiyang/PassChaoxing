package com.chaoxing.mobile.intelligentclassroomfeitu;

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
import si.C40059e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16312o1 {

    /* renamed from: b */
    public static final ExecutorService f58321b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    public static final ExecutorService f58322c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    public static final Handler f58323d = new Handler();

    /* renamed from: e */
    public static final AtomicInteger f58324e = new AtomicInteger(-1);

    /* renamed from: f */
    public static final AtomicBoolean f58325f = new AtomicBoolean();

    /* renamed from: g */
    public static final int f58326g = 3000;

    /* renamed from: h */
    public static final int f58327h = 1700;

    /* renamed from: i */
    public static final int f58328i = 257;

    /* renamed from: j */
    public static final int f58329j = 258;

    /* renamed from: a */
    public c f58330a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.o1$b */
    public static class b {

        /* renamed from: a */
        public static final C16312o1 f58331a = new C16312o1();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.o1$c */
    public interface c {
        /* renamed from: a */
        void mo62895a();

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
    public final void m63069p(final Context context, String ip2, int port, byte[] data) throws Throwable {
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
                                f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.m1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C16312o1.m63059f(context);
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
                f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C16312o1.m63054a(context);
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
            m63068o(bufferedInputStream2);
            bufferedOutputStream.close();
            bufferedInputStream2.close();
        } catch (IOException e15) {
            bufferedOutputStream2 = bufferedOutputStream;
            bufferedInputStream = bufferedInputStream2;
            e = e15;
            e.printStackTrace();
            f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.m1
                @Override // java.lang.Runnable
                public final void run() {
                    C16312o1.m63059f(context);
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

    public C16312o1() {
    }

    /* renamed from: a */
    public static /* synthetic */ void m63054a(Context context) {
        f58324e.set(-1);
        C16233c2.m62796c(context).m62802i();
        ContentScreenFloatManager.INSTANCE.releaseFloatView();
    }

    /* renamed from: f */
    public static /* synthetic */ void m63059f(Context context) {
        f58324e.set(-1);
        C16233c2.m62796c(context).m62802i();
        ContentScreenFloatManager.INSTANCE.releaseFloatView();
    }

    /* renamed from: l */
    public void m63066l() {
        f58325f.set(false);
    }

    /* renamed from: n */
    public boolean m63067n() {
        return f58325f.get();
    }

    /* renamed from: o */
    public final void m63068o(InputStream is2) throws IOException {
        byte[] bArr = new byte[8];
        try {
            is2.read(bArr);
            m63065k(bArr);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q */
    public void m63070q(final Context context, final int command, final String ip2, final int port, final String connectCode) {
        f58321b.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.k1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C16312o1.m63060g(this.f58298a, command, connectCode, context, ip2, port);
            }
        });
    }

    /* renamed from: r */
    public void m63071r(final Context context, final int command, final String ip2, final int port) {
        f58322c.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.j1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C16312o1.m63062i(this.f58281a, command, context, ip2, port);
            }
        });
    }

    /* renamed from: s */
    public void m63072s(final Context context, final int command, final String ip2, final int port, final String rtspUrl) {
        f58321b.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.l1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C16312o1.m63061h(this.f58305a, command, rtspUrl, context, ip2, port);
            }
        });
    }

    /* renamed from: t */
    public void m63073t(c onIcSocketListener) {
        this.f58330a = onIcSocketListener;
    }

    /* renamed from: g */
    public static /* synthetic */ void m63060g(C16312o1 c16312o1, int i11, String str, Context context, String str2, int i12) throws Throwable {
        c16312o1.getClass();
        f58324e.set(i11);
        c16312o1.m63069p(context, str2, i12, C16246d1.m62870c(i11, str));
    }

    /* renamed from: h */
    public static /* synthetic */ void m63061h(C16312o1 c16312o1, int i11, String str, Context context, String str2, int i12) throws Throwable {
        c16312o1.getClass();
        f58324e.set(i11);
        c16312o1.m63069p(context, str2, i12, C16246d1.m62871d(i11, str));
    }

    /* renamed from: i */
    public static /* synthetic */ void m63062i(C16312o1 c16312o1, int i11, Context context, String str, int i12) throws Throwable {
        c16312o1.getClass();
        f58324e.set(i11);
        if (i11 != 11 && i11 != 22) {
            if (i11 == 5) {
                c16312o1.m63069p(context, str, i12, C16246d1.m62873f(i11));
                return;
            }
            return;
        }
        c16312o1.m63069p(context, str, i12, C16246d1.m62874g(i11));
    }

    /* renamed from: m */
    public static C16312o1 m63064m() {
        return b.f58331a;
    }

    /* renamed from: k */
    public final void m63065k(byte[] buf) {
        int[] iArrM62875h = C16246d1.m62875h(buf);
        int i11 = iArrM62875h[0];
        int i12 = iArrM62875h[1];
        if (i11 == 16 && i12 == 258) {
            f58325f.set(false);
            if (this.f58330a != null) {
                f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58162a.f58330a.mo62895a();
                    }
                });
            }
            f58324e.set(-1);
            return;
        }
        if (i11 == 16 && i12 == 257) {
            AtomicInteger atomicInteger = f58324e;
            int i13 = atomicInteger.get();
            if (i13 != 10 && i13 != 21) {
                if (i13 != 11 && i13 != 22) {
                    if (i13 == 13) {
                        atomicInteger.set(-1);
                        if (this.f58330a != null) {
                            f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.f1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f58166a.f58330a.onSuccess();
                                }
                            });
                            return;
                        }
                        return;
                    }
                } else {
                    f58325f.set(false);
                    atomicInteger.set(-1);
                    return;
                }
            } else {
                f58325f.set(true);
                atomicInteger.set(-1);
                return;
            }
        }
        if (i11 == 4 && i12 == 257) {
            AtomicInteger atomicInteger2 = f58324e;
            int i14 = atomicInteger2.get();
            if (i14 == 4) {
                f58325f.set(true);
                f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.g1
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBus.getDefault().post(new C40059e(C16312o1.f58325f.get()));
                    }
                });
                atomicInteger2.set(-1);
                return;
            } else if (i14 == 5) {
                f58325f.set(false);
                f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBus.getDefault().post(new C40059e(C16312o1.f58325f.get()));
                    }
                });
                atomicInteger2.set(-1);
                return;
            }
        }
        if (i11 == 4 && i12 == 258) {
            f58325f.set(false);
            f58323d.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.i1
                @Override // java.lang.Runnable
                public final void run() {
                    EventBus.getDefault().post(new C40059e(C16312o1.f58325f.get()));
                }
            });
            f58324e.set(-1);
        }
    }
}
