package com.umeng.crash;

import android.os.Handler;
import android.os.Looper;
import com.umeng.analytics.pro.C30847q;
import com.umeng.crash.C30976f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30979i {

    /* renamed from: e */
    private static final C30979i f119554e = new C30979i();

    /* renamed from: a */
    C30976f.b f119555a;

    /* renamed from: b */
    boolean f119556b;

    /* renamed from: c */
    String f119557c;

    /* renamed from: d */
    long f119558d;

    /* renamed from: f */
    private final long f119559f = 25000;

    /* renamed from: a */
    public static C30979i m126531a() {
        return f119554e;
    }

    /* renamed from: a */
    public final int m126535a(C30976f.b bVar) {
        if (bVar == null) {
            return -2;
        }
        try {
            System.loadLibrary("ucrash");
            this.f119555a = bVar;
            try {
                int iInit = UCrashJNI.init(C30973c.m126519a().f119517j, C30978h.f119553a);
                if (iInit != 0) {
                    UCrash.m126512a().mo126530d("UCrash.Native", "init failed code: ".concat(String.valueOf(iInit)));
                    return -4;
                }
                if (bVar.f119542g && UCrashJNI.registerNative(bVar.f119543h) != 0) {
                    return -5;
                }
                if (bVar.f119547l && UCrashJNI.registerAnr(bVar.f119548m) != 0) {
                    return -6;
                }
                this.f119556b = true;
                return 0;
            } catch (Throwable unused) {
                return -100;
            }
        } catch (Throwable unused2) {
            return -3;
        }
    }

    private C30979i() {
    }

    /* renamed from: b */
    public static void m126534b() {
        UCrash.m126512a().mo126529c("UCrash.Native", "onAnrSignal time: " + new Date());
        new Handler(Looper.getMainLooper()).sendEmptyMessage(0);
    }

    /* renamed from: a */
    public static void m126533a(String str, boolean z11, String str2) {
        UCrash.m126512a().mo126529c("UCrash.Native", "onCrash time: " + new Date());
        C30976f.b bVar = f119554e.f119555a;
        if (bVar == null) {
            UCrash.m126512a().mo126530d("UCrash.Native", "onCrash config null.");
            return;
        }
        C30976f.a aVar = bVar.f119536a;
        if (aVar == null) {
            UCrash.m126512a().mo126530d("UCrash.Native", "onCrash callback null.");
            return;
        }
        BufferedOutputStream bufferedOutputStream = null;
        if (z11) {
            try {
                str2 = C30983m.m126582l();
            } catch (Throwable th2) {
                th = th2;
                try {
                    UCrash.m126512a().mo126527a("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
                } finally {
                    C30981k.m126543a((Closeable) bufferedOutputStream);
                }
            }
        }
        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str, true));
        try {
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126561a(str2));
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126583m());
            if (bVar.f119545j) {
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, "dumping all threads:\n");
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126568b(str2));
            }
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126576f());
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126578h());
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126577g());
            if (bVar.f119544i) {
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126566b());
            }
            if (bVar.f119546k) {
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126569c());
            }
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126580j());
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126574e());
            C30981k.m126544a((OutputStream) bufferedOutputStream2);
            C30981k.m126545a(bufferedOutputStream2, C30983m.m126581k());
            aVar.mo126513a("jni", bufferedOutputStream2);
            bufferedOutputStream2.flush();
            aVar.mo126514a("jni", str);
            if (!bVar.f119543h) {
                C30975e.m126523a().m126524b();
            }
            C30981k.m126543a((Closeable) bufferedOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = bufferedOutputStream2;
            UCrash.m126512a().mo126527a("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
        }
    }

    /* renamed from: a */
    public static void m126532a(String str, OutputStream outputStream, boolean z11) throws Throwable {
        boolean z12;
        FileInputStream fileInputStream;
        Throwable th2;
        File file = new File(str + ".traces.hk");
        if (!file.exists() || file.length() <= 0) {
            z12 = false;
        } else {
            UCrash.m126512a().mo126528b("UCrash.Native", "anr traces hk exists");
            z12 = true;
        }
        File file2 = new File(str + ".traces.dp");
        if (file2.exists() && file2.length() > 0) {
            UCrash.m126512a().mo126528b("UCrash.Native", "anr traces dp exists");
            if (z12) {
                file2.delete();
            } else {
                file = file2;
            }
        }
        if (!file.exists()) {
            if (z11) {
                UCrash.m126512a().mo126528b("UCrash.Native", "anr traces not exists");
                return;
            }
            return;
        }
        C30981k.m126544a(outputStream);
        C30981k.m126545a(outputStream, "anr traces:\n");
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[C30847q.a.f118645u];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 != -1) {
                        outputStream.write(bArr, 0, i11);
                    } else {
                        outputStream.flush();
                        C30981k.m126543a(fileInputStream);
                        file.delete();
                        return;
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                C30981k.m126543a(fileInputStream);
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th2 = th4;
        }
    }
}
