package com.umeng.crash;

import android.os.Process;
import com.umeng.crash.C30976f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30974d implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    private static final C30974d f119527c = new C30974d();

    /* renamed from: a */
    C30976f.b f119528a;

    /* renamed from: b */
    Thread.UncaughtExceptionHandler f119529b;

    /* renamed from: a */
    public static C30974d m126522a() {
        return f119527c;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        C30976f.b bVar;
        C30973c c30973cM126519a;
        String strM126542a;
        File file;
        BufferedOutputStream bufferedOutputStream;
        UCrash.m126512a().mo126529c("UCrash.Java", "uncaughtException time: " + new Date());
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f119529b;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        try {
            C30976f.b bVar2 = this.f119528a;
            if (bVar2 == null) {
                UCrash.m126512a().mo126530d("UCrash.Java", "config null.");
            } else {
                C30976f.a aVar = bVar2.f119536a;
                if (aVar == null) {
                    UCrash.m126512a().mo126530d("UCrash.Java", "callback null.");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    BufferedOutputStream bufferedOutputStream2 = null;
                    try {
                        C30979i c30979iM126531a = C30979i.m126531a();
                        if (c30979iM126531a.f119556b && c30979iM126531a.f119555a.f119547l) {
                            try {
                                UCrashJNI.onJavaCrashed();
                            } catch (Throwable th3) {
                                UCrash.m126512a().mo126527a("UCrash.Native", "notifyJavaCrashed failed", th3);
                            }
                        }
                        c30973cM126519a = C30973c.m126519a();
                        strM126542a = C30981k.m126542a(jCurrentTimeMillis, "_java.log");
                        file = new File(c30973cM126519a.f119510c, strM126542a);
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false));
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    try {
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126562a("java", jCurrentTimeMillis, strM126542a));
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126579i());
                        String str = c30973cM126519a.f119513f;
                        StringWriter stringWriter = new StringWriter();
                        th2.printStackTrace(new PrintWriter(stringWriter));
                        String str2 = String.format(Locale.US, "Process Name: '%s'\nThread Name: '%s'\nBack traces starts.\n%sBack traces ends.\n", str, thread.getName(), stringWriter);
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, str2);
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126576f());
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126578h());
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126574e());
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126577g());
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126564a(this.f119528a.f119540e));
                        if (this.f119528a.f119540e) {
                            C30981k.m126545a(bufferedOutputStream, C30983m.m126568b(thread.getName()));
                        }
                        if (this.f119528a.f119541f) {
                            C30981k.m126544a((OutputStream) bufferedOutputStream);
                            C30981k.m126545a(bufferedOutputStream, C30983m.m126569c());
                        }
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126580j());
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126581k());
                        C30981k.m126544a((OutputStream) bufferedOutputStream);
                        C30981k.m126545a(bufferedOutputStream, C30983m.m126583m());
                        if (this.f119528a.f119539d) {
                            C30981k.m126544a((OutputStream) bufferedOutputStream);
                            C30981k.m126545a(bufferedOutputStream, C30983m.m126566b());
                        }
                        aVar.mo126513a("java", bufferedOutputStream);
                        bufferedOutputStream.flush();
                        aVar.mo126514a("java", file.getPath());
                        C30981k.m126543a((Closeable) bufferedOutputStream);
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedOutputStream2 = bufferedOutputStream;
                        try {
                            UCrash.m126512a().mo126527a("UCrash.Java", "java crash failed", th);
                            C30981k.m126543a((Closeable) bufferedOutputStream2);
                            bVar = this.f119528a;
                            if (bVar != null) {
                            }
                            C30975e.m126523a().m126524b();
                            Process.killProcess(Process.myPid());
                            System.exit(10);
                        } catch (Throwable th6) {
                            C30981k.m126543a((Closeable) bufferedOutputStream2);
                            throw th6;
                        }
                    }
                }
            }
        } catch (Throwable th7) {
            UCrash.m126512a().mo126527a("UCrash.Java", "handleException failed", th7);
        }
        bVar = this.f119528a;
        if (bVar != null || !bVar.f119538c) {
            C30975e.m126523a().m126524b();
            Process.killProcess(Process.myPid());
            System.exit(10);
        } else {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f119529b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th2);
            }
        }
    }

    private C30974d() {
    }
}
