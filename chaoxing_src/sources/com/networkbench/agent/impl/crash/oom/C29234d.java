package com.networkbench.agent.impl.crash.oom;

import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.crash.C29223c;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p412j.EnumC29470d;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.C29697h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonParseException;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29234d {

    /* renamed from: a */
    private static final String f110280a = "NBSAgent.OOMJsonFileProcess";

    /* renamed from: b */
    private static final String f110281b = ".json";

    /* renamed from: c */
    private static final int f110282c = 5;

    /* renamed from: d */
    private File f110283d;

    public C29234d(File file) {
        this.f110283d = file;
    }

    /* renamed from: b */
    private static File[] m117411b(File file) {
        return m117410a(file, f110281b);
    }

    /* renamed from: a */
    public void m117415a(File file) {
        File[] fileArrM117411b = m117411b(this.f110283d);
        if (fileArrM117411b == null || fileArrM117411b.length == 0) {
            Logger.debug(f110280a, "local oom json file is empty");
            return;
        }
        for (File file2 : fileArrM117411b) {
            if (!file2.equals(file)) {
                Logger.debug(f110280a, "upload oom json file is:" + file2.getAbsolutePath());
                if (file2.length() == 0) {
                    Logger.debug(f110280a, "oom json is empty, skip upload");
                } else {
                    try {
                        String strM119796b = C29697h.m119796b(file2);
                        m117417a(strM119796b, file2);
                        try {
                            if (C29705p.m119822v().m119870aG()) {
                                NBSAppAgent.debugLog(strM119796b, "TingyunSDK_OOM");
                            }
                        } catch (Throwable th2) {
                            C29245h.m117483j("NBSPageData addAll() has an error : " + th2);
                        }
                    } catch (Throwable th3) {
                        Logger.error(f110280a, "upload old oom json file is failed", th3);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private int m117412d() {
        return m117411b(this.f110283d).length;
    }

    /* renamed from: b */
    public boolean m117418b() {
        return m117412d() > 5;
    }

    /* renamed from: c */
    public void m117419c() {
        m117416a(f110281b);
        m117416a(".content");
    }

    public C29234d(C29692c c29692c) {
        this.f110283d = new File(c29692c.m119749f() + "/nbsperformance/oom/memory/hprof-aly");
        Logger.debug(f110280a, "oomJsDir is:" + this.f110283d.getAbsolutePath());
    }

    /* renamed from: a */
    private static File[] m117410a(File file, final String str) {
        if (file != null && file.exists()) {
            File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.networkbench.agent.impl.crash.oom.d.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2.isFile() && file2.getName().contains(str)) {
                        return true;
                    }
                    return false;
                }
            });
            return fileArrListFiles == null ? new File[0] : fileArrListFiles;
        }
        return new File[0];
    }

    /* renamed from: a */
    public void m117417a(String str, File file) {
        if (C29682ag.m119654f()) {
            Logger.error(f110280a, "reportOOMInfo happened in ui thread");
            return;
        }
        C29232b c29232b = new C29232b();
        c29232b.m117406a(str);
        try {
            String strM119796b = C29697h.m119796b(new File(file.getAbsolutePath().replace(f110281b, ".content")));
            if (C29713x.m120074c(strM119796b)) {
                Logger.warning(f110280a, "content file is empty or not exist");
                return;
            }
            C29223c c29223cCrashParseFromString = NBSCrashTransaction.crashParseFromString(strM119796b);
            if (c29223cCrashParseFromString == null) {
                Logger.error(f110280a, "crash == null");
            } else {
                c29223cCrashParseFromString.m117338a(c29232b);
                m117409a(c29223cCrashParseFromString, file);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m117409a(C29223c c29223c, File file) {
        if (C29705p.m119822v().m119952l()) {
            Logger.debug(f110280a, "report oom info sourceFile:" + file);
            try {
                C29688c.m119730a().m119733a(new RunnableC29236f(m117413a(c29223c.asJsonArray(), C29705p.m119822v().m119834L()).toString(), C29706q.f112311a, EnumC29470d.CRASH_DATA, c29223c.m117336a(), file));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public JsonObject m117413a(JsonArray jsonArray, String str) throws JsonParseException {
        if (jsonArray != null) {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray2 = new JsonArray();
            jsonArray2.add(jsonArray);
            jsonObject.add("data", jsonArray2);
            String strM119277o = NBSAgent.getImpl().m119277o();
            if (strM119277o == null) {
                strM119277o = "";
            }
            jsonObject.addProperty("did", strM119277o);
            jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceInformation().asJsonArray());
            jsonObject.add("app", NBSAgent.getApplicationInformation().asJsonArray());
            return jsonObject;
        }
        throw new IllegalArgumentException("crash message error");
    }

    /* renamed from: a */
    public File m117414a() {
        File file = null;
        long jLastModified = 0;
        for (File file2 : m117411b(this.f110283d)) {
            if (jLastModified < file2.lastModified()) {
                jLastModified = file2.lastModified();
                file = file2;
            }
        }
        return file;
    }

    /* renamed from: a */
    public void m117416a(String str) {
        Logger.debug(f110280a, "delete dir is:" + this.f110283d + ", fileSuffic:" + str);
        File[] fileArrM117410a = m117410a(this.f110283d, str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("allFiles length is:");
        sb2.append(fileArrM117410a.length);
        Logger.debug(f110280a, sb2.toString());
        Arrays.sort(fileArrM117410a, new Comparator<File>() { // from class: com.networkbench.agent.impl.crash.oom.d.2
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(File file, File file2) {
                return Long.compare(file2.lastModified(), file.lastModified());
            }
        });
        Logger.debug(f110280a, "after sort allFiles length is:" + fileArrM117410a.length);
        for (int i11 = 5; i11 < fileArrM117410a.length; i11++) {
            File file = fileArrM117410a[i11];
            if (file != null && file.exists()) {
                Logger.debug(f110280a, "delete over threshold file is:" + fileArrM117410a[i11].getAbsolutePath());
                fileArrM117410a[i11].delete();
            }
        }
    }
}
