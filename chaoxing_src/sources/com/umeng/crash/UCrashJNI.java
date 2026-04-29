package com.umeng.crash;

import android.app.ActivityManager;
import com.umeng.crash.C30976f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class UCrashJNI {
    public static native int init(String str, boolean z11);

    public static native void onJavaCrashed();

    public static native int registerAnr(boolean z11);

    public static native int registerNative(boolean z11);

    private static void onAnr(String str) {
        String str2;
        C30979i.m126531a();
        UCrash.m126512a().mo126529c("UCrash.Native", "onAnr time: " + new Date() + " path:" + str);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            C30976f.b bVar = C30979i.m126531a().f119555a;
            if (bVar == null) {
                UCrash.m126512a().mo126530d("UCrash.Native", "onAnr config null.");
                return;
            }
            C30976f.a aVar = bVar.f119536a;
            if (aVar == null) {
                UCrash.m126512a().mo126530d("UCrash.Native", "onAnr callback null.");
                return;
            }
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str, true));
            try {
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126561a(C30983m.m126582l()));
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126583m());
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
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126580j());
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126574e());
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, C30983m.m126581k());
                if (bVar.f119551p) {
                    C30981k.m126544a((OutputStream) bufferedOutputStream2);
                    C30981k.m126545a(bufferedOutputStream2, C30983m.m126569c());
                }
                aVar.mo126513a("anr", bufferedOutputStream2);
                C30979i.m126532a(str, (OutputStream) bufferedOutputStream2, false);
                String str3 = String.format(Locale.US, "Process Name: '%s'\nThread Name: '%s'\nANR Time: %s\n\nANR Info:\n", C30973c.m126519a().f119513f, C30983m.m126582l(), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date()));
                C30981k.m126544a((OutputStream) bufferedOutputStream2);
                C30981k.m126545a(bufferedOutputStream2, str3);
                bufferedOutputStream2.flush();
                Objects.requireNonNull(C30979i.m126531a());
                ActivityManager.ProcessErrorStateInfo processErrorStateInfoM126559a = C30983m.m126559a();
                if (processErrorStateInfoM126559a != null) {
                    str2 = processErrorStateInfoM126559a.longMsg;
                } else {
                    str2 = "(get failed)";
                    try {
                        UCrash.m126512a().mo126530d("UCrash.Native", "checkProcessAnrState false, not ANR.");
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException e11) {
                            UCrash.m126512a().mo126527a("UCrash.Native", "close outputStream failed", e11);
                        }
                        File file = new File(str);
                        if (file.exists()) {
                            file.delete();
                        }
                        File file2 = new File(str + ".traces.dp");
                        if (file2.exists()) {
                            file2.delete();
                        }
                        File file3 = new File(str + ".traces.hk");
                        if (file3.exists()) {
                            file3.delete();
                        }
                        C30981k.m126543a((Closeable) bufferedOutputStream2);
                        return;
                    } catch (Exception unused) {
                    }
                }
                C30981k.m126545a(bufferedOutputStream2, str2);
                bufferedOutputStream2.flush();
                C30979i.m126532a(str, (OutputStream) bufferedOutputStream2, true);
                aVar.mo126514a("anr", str);
                C30981k.m126543a((Closeable) bufferedOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                try {
                    UCrash.m126512a().mo126527a("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
                } finally {
                    C30981k.m126543a((Closeable) bufferedOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static String getValue(int i11) {
        C30979i c30979iM126531a = C30979i.m126531a();
        if (i11 == 1) {
            return C30983m.m126579i();
        }
        if (i11 == 100) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c30979iM126531a.f119558d = jCurrentTimeMillis;
            c30979iM126531a.f119557c = C30981k.m126542a(jCurrentTimeMillis, "_jni.log");
            return C30973c.m126519a().f119510c + File.separator + c30979iM126531a.f119557c;
        }
        if (i11 == 101) {
            return C30983m.m126562a("jni", c30979iM126531a.f119558d, c30979iM126531a.f119557c);
        }
        if (i11 == 200) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            c30979iM126531a.f119558d = jCurrentTimeMillis2;
            c30979iM126531a.f119557c = C30981k.m126542a(jCurrentTimeMillis2, "_anr.log");
            return C30973c.m126519a().f119510c + File.separator + c30979iM126531a.f119557c;
        }
        if (i11 == 201) {
            return C30983m.m126562a("anr", c30979iM126531a.f119558d, c30979iM126531a.f119557c);
        }
        return "";
    }

    private static void onAnrSignal() {
        C30979i.m126531a();
        C30979i.m126534b();
    }

    private static void onCrash(String str, boolean z11, String str2) {
        C30979i.m126531a();
        C30979i.m126533a(str, z11, str2);
    }
}
