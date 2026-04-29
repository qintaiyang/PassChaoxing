package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.crash.C30976f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import org.json.JSONObject;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UCrash {

    /* renamed from: a */
    private static boolean f119492a;

    /* renamed from: b */
    private static final C30978h f119493b = new C30978h();

    /* renamed from: a */
    public static InterfaceC30977g m126512a() {
        return f119493b;
    }

    public static void generateCustomLog(final String str, final boolean z11) {
        if (f119492a) {
            C30972b.m126517a(new Runnable() { // from class: com.umeng.crash.UCrash.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Removed duplicated region for block: B:39:0x0102 A[Catch: all -> 0x003f, Exception -> 0x0156, TRY_LEAVE, TryCatch #4 {Exception -> 0x0156, blocks: (B:37:0x00dd, B:39:0x0102, B:44:0x0114, B:46:0x012a, B:47:0x012b, B:43:0x010f), top: B:67:0x00dd, outer: #6 }] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x012a A[Catch: all -> 0x003f, Exception -> 0x0156, TryCatch #4 {Exception -> 0x0156, blocks: (B:37:0x00dd, B:39:0x0102, B:44:0x0114, B:46:0x012a, B:47:0x012b, B:43:0x010f), top: B:67:0x00dd, outer: #6 }] */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    BufferedOutputStream bufferedOutputStream;
                    String string;
                    JSONObject jSONObject;
                    C30976f.b bVar;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        Application application = C30973c.m126519a().f119508a;
                        if (!C30980j.m126538a(application)) {
                            Log.e("UCrash", "generate custom log over limit. config:" + C30973c.m126519a().f119522o);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        C30971a c30971aM126515a = C30971a.m126515a();
                        String str2 = str;
                        boolean z12 = z11;
                        try {
                            bVar = c30971aM126515a.f119503a;
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream = null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                        try {
                            if (bVar == null) {
                                UCrash.m126512a().mo126530d("UCrash.Custom", "config null.");
                            } else {
                                C30976f.a aVar = bVar.f119536a;
                                if (aVar == null) {
                                    UCrash.m126512a().mo126530d("UCrash.Custom", "callback null.");
                                } else {
                                    if (bVar.f119552q) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        C30973c c30973cM126519a = C30973c.m126519a();
                                        String strM126542a = C30981k.m126542a(jCurrentTimeMillis, "_exception.log");
                                        File file = new File(c30973cM126519a.f119510c, strM126542a);
                                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false));
                                        try {
                                            C30981k.m126545a(bufferedOutputStream, C30983m.m126562a("exception", jCurrentTimeMillis, strM126542a));
                                            C30981k.m126544a((OutputStream) bufferedOutputStream);
                                            C30981k.m126545a(bufferedOutputStream, C30983m.m126579i());
                                            C30981k.m126544a((OutputStream) bufferedOutputStream);
                                            C30981k.m126545a(bufferedOutputStream, str2 + "\n");
                                            if (z12) {
                                                C30981k.m126544a((OutputStream) bufferedOutputStream);
                                                C30981k.m126545a(bufferedOutputStream, C30983m.m126569c());
                                            }
                                            aVar.mo126513a("exception", bufferedOutputStream);
                                            bufferedOutputStream.flush();
                                            aVar.mo126514a("exception", file.getPath());
                                        } catch (Throwable th4) {
                                            th = th4;
                                            try {
                                                UCrash.m126512a().mo126527a("UCrash.Custom", "custom log failed", th);
                                                C30981k.m126543a((Closeable) bufferedOutputStream);
                                                SharedPreferences sharedPreferences = application.getSharedPreferences("um_crash_cfg", 0);
                                                string = sharedPreferences.getString("k_generate", null);
                                                UCrash.m126512a().mo126526a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                                                if (TextUtils.isEmpty(string)) {
                                                }
                                                long jOptLong = jSONObject.optLong("ts", 0L);
                                                int iOptInt = jSONObject.optInt(C35196j.f132967g, 0);
                                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                if (C30980j.m126537a(jCurrentTimeMillis2, jOptLong)) {
                                                }
                                                jSONObject.put("ts", jCurrentTimeMillis2);
                                                jSONObject.put(C35196j.f132967g, i);
                                                sharedPreferences.edit().putString("k_generate", jSONObject.toString()).apply();
                                                UCrash.m126512a().mo126526a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                                return;
                                            } catch (Throwable th5) {
                                                C30981k.m126543a((Closeable) bufferedOutputStream);
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                                throw th5;
                                            }
                                        }
                                        C30981k.m126543a((Closeable) bufferedOutputStream);
                                        SharedPreferences sharedPreferences2 = application.getSharedPreferences("um_crash_cfg", 0);
                                        string = sharedPreferences2.getString("k_generate", null);
                                        UCrash.m126512a().mo126526a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                                        if (TextUtils.isEmpty(string)) {
                                            jSONObject = new JSONObject();
                                        } else {
                                            try {
                                                jSONObject = new JSONObject(string);
                                            } catch (Exception unused) {
                                                jSONObject = new JSONObject();
                                            }
                                        }
                                        long jOptLong2 = jSONObject.optLong("ts", 0L);
                                        int iOptInt2 = jSONObject.optInt(C35196j.f132967g, 0);
                                        long jCurrentTimeMillis22 = System.currentTimeMillis();
                                        int i11 = C30980j.m126537a(jCurrentTimeMillis22, jOptLong2) ? 1 + iOptInt2 : 1;
                                        jSONObject.put("ts", jCurrentTimeMillis22);
                                        jSONObject.put(C35196j.f132967g, i11);
                                        sharedPreferences2.edit().putString("k_generate", jSONObject.toString()).apply();
                                        UCrash.m126512a().mo126526a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    UCrash.m126512a().mo126530d("UCrash.Custom", "custom disabled");
                                }
                            }
                            SharedPreferences sharedPreferences22 = application.getSharedPreferences("um_crash_cfg", 0);
                            string = sharedPreferences22.getString("k_generate", null);
                            UCrash.m126512a().mo126526a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                            if (TextUtils.isEmpty(string)) {
                            }
                            long jOptLong22 = jSONObject.optLong("ts", 0L);
                            int iOptInt22 = jSONObject.optInt(C35196j.f132967g, 0);
                            long jCurrentTimeMillis222 = System.currentTimeMillis();
                            if (C30980j.m126537a(jCurrentTimeMillis222, jOptLong22)) {
                            }
                            jSONObject.put("ts", jCurrentTimeMillis222);
                            jSONObject.put(C35196j.f132967g, i11);
                            sharedPreferences22.edit().putString("k_generate", jSONObject.toString()).apply();
                            UCrash.m126512a().mo126526a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } catch (Exception unused2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        C30981k.m126543a((Closeable) null);
                    } catch (Throwable th6) {
                        UCrash.m126512a().mo126527a("UCrash", "generate custom log failed", th6);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            });
        } else {
            Log.e("UCrash", "please call init first.");
        }
    }

    public static synchronized void init(final Context context, final UCrashConfig uCrashConfig) {
        if (f119492a) {
            f119493b.mo126529c("UCrash", "init: skipped. already initialized.");
            return;
        }
        if (context == null || uCrashConfig == null) {
            return;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        C30976f.a aVar = new C30976f.a() { // from class: com.umeng.crash.UCrash.1
            @Override // com.umeng.crash.C30976f.a
            /* renamed from: a */
            public final void mo126513a(String str, OutputStream outputStream) throws IOException {
                Map<String, String> extras;
                UCrashCallback uCrashCallback = uCrashConfig.callback;
                if (uCrashCallback == null || (extras = uCrashCallback.getExtras(str)) == null || extras.isEmpty()) {
                    return;
                }
                for (String str2 : extras.keySet()) {
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = extras.get(str2);
                        if (!TextUtils.isEmpty(str3)) {
                            C30981k.m126544a(outputStream);
                            C30981k.m126545a(outputStream, str2 + "\n" + str3 + "\n");
                        }
                    }
                }
            }

            @Override // com.umeng.crash.C30976f.a
            /* renamed from: a */
            public final void mo126514a(String str, String str2) {
                UCrash.m126512a().mo126528b("UCrash", "type: " + str + ", path: " + str2);
                File file = new File(str2);
                final File fileM126555a = C30982l.m126555a(file);
                UCrashConfig uCrashConfig2 = uCrashConfig;
                if (uCrashConfig2.backupEnable && !TextUtils.isEmpty(uCrashConfig2.backupDir)) {
                    File file2 = new File(uCrashConfig.backupDir);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    file.renameTo(new File(file2, file.getName()));
                } else {
                    file.delete();
                }
                if ("exception".equals(str) && !uCrashConfig.customUploadImmediately) {
                    UCrash.m126512a().mo126528b("UCrash", "custom log upload now: false");
                    return;
                }
                Runnable runnable = new Runnable() { // from class: com.umeng.crash.UCrash.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public final void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C309681 c309681 = C309681.this;
                        C30982l.m126557a(context, uCrashConfig.url, fileM126555a, true);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    try {
                        Thread thread = new Thread(runnable);
                        thread.start();
                        thread.join(C23470c.f86893b);
                        return;
                    } catch (Throwable th2) {
                        UCrash.m126512a().mo126527a("UCrash", "upload log failed", th2);
                        return;
                    }
                }
                runnable.run();
            }
        };
        boolean z11 = false;
        C30978h.f119553a = uCrashConfig.logEnable || C30983m.m126573d();
        C30976f.b bVar = new C30976f.b();
        bVar.f119536a = aVar;
        if (uCrashConfig.anrEnable && UMUtils.isMainProgress(context)) {
            z11 = true;
        }
        bVar.f119547l = z11;
        bVar.f119550o = true;
        bVar.f119549n = true;
        bVar.f119548m = uCrashConfig.anrTraceHkEnable;
        bVar.f119542g = uCrashConfig.nativeCrashEnable;
        bVar.f119545j = uCrashConfig.nativeDumpAllThreads;
        bVar.f119543h = uCrashConfig.nativeCrashRethrow;
        bVar.f119537b = uCrashConfig.javaCrashEnable;
        bVar.f119538c = uCrashConfig.javaCrashRethrow;
        bVar.f119539d = true;
        bVar.f119540e = uCrashConfig.javaDumpAllThreads;
        bVar.f119552q = uCrashConfig.customEnable;
        C30973c.m126520a(context);
        C30973c c30973cM126519a = C30973c.m126519a();
        c30973cM126519a.f119522o = uCrashConfig.customFileSaveLimit;
        c30973cM126519a.f119523p = uCrashConfig.customFileUploadLimit;
        int iM126525a = C30976f.m126525a(context, bVar);
        C30972b.m126518b(new Runnable() { // from class: com.umeng.crash.UCrash.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Context context2 = context;
                    String str = uCrashConfig.url;
                    File[] fileArrM126547a = C30981k.m126547a();
                    if (fileArrM126547a.length != 0) {
                        int length = fileArrM126547a.length - 15;
                        if (length > 0) {
                            for (int i11 = 0; i11 < length; i11++) {
                                fileArrM126547a[i11].delete();
                                UCrash.m126512a().mo126528b("UCrash.Upload", "file over limit. delete old file: " + fileArrM126547a[i11].getName());
                            }
                        } else {
                            length = 0;
                        }
                        while (length < fileArrM126547a.length) {
                            if (fileArrM126547a[length].getName().endsWith("_anr.log")) {
                                File file = fileArrM126547a[length];
                                fileArrM126547a[length] = C30982l.m126555a(file);
                                file.delete();
                            }
                            C30982l.m126557a(context2, str, fileArrM126547a[length], false);
                            length++;
                        }
                    }
                    C30982l.m126556a(context, uCrashConfig.url);
                    C30981k.m126551c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    UCrash.m126512a().mo126527a("UCrash", "upload cache failed", th2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
        f119493b.mo126528b("UCrash", "init version: 1.1.0, code: ".concat(String.valueOf(iM126525a)));
        f119492a = true;
    }

    public static void reRegisterAnrHandler() {
        if (f119492a) {
            try {
                C30976f.b bVar = C30979i.m126531a().f119555a;
                if (bVar.f119547l) {
                    UCrashJNI.registerAnr(bVar.f119548m);
                }
            } catch (Throwable th2) {
                f119493b.mo126527a("UCrash.Native", "register anr failed", th2);
            }
        }
    }

    public static void addHeader(String str, String str2) {
        C30973c c30973cM126519a = C30973c.m126519a();
        synchronized (c30973cM126519a.f119524q) {
            c30973cM126519a.f119524q.put(str, str2);
        }
    }

    public static void updateCustomLogLimit(int i11, int i12) {
        C30973c.m126519a().f119522o = i11;
        C30973c.m126519a().f119523p = i12;
    }
}
