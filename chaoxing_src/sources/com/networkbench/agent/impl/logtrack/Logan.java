package com.networkbench.agent.impl.logtrack;

import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.Map;
import me.C37737b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Logan {
    public static int STACK_INVOKE_INDEX = 7;

    /* renamed from: a */
    private static OnLoganProtocolStatus f111337a;

    /* renamed from: b */
    private static C29525d f111338b;

    /* renamed from: c */
    static boolean f111339c;

    /* renamed from: a */
    public static void m118684a(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && file2.length() == 0) {
                file2.delete();
            }
        }
    }

    /* renamed from: d */
    public static void m118686d(String str, int i11) {
        m118687d(str, "", i11);
    }

    /* renamed from: e */
    public static void m118689e(String str, int i11) {
        m118690e(str, "", i11);
    }

    /* renamed from: i */
    public static void m118693i(String str, int i11) {
        m118694i(str, "", i11);
    }

    /* renamed from: s */
    public static void m118698s(String[] strArr, SendLogRunnable sendLogRunnable) {
        C29525d c29525d = f111338b;
        if (c29525d == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        c29525d.m118730a(strArr, sendLogRunnable);
    }

    /* renamed from: v */
    public static void m118699v(String str, int i11) {
        m118700v(str, "", i11);
    }

    /* renamed from: w */
    public static void m118702w(String str, int i11) {
        m118703w(str, "", i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.Logan$a */
    public class C29519a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (file.isFile() && file.getName().contains(C29531j.f111457a)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    public static void m118687d(String str, String str2, int i11) {
        m118688d(str, str2, i11, System.currentTimeMillis());
    }

    public static void deleteAllCopyFile(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || (fileArrListFiles = file.listFiles(new C29519a())) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            file2.delete();
        }
    }

    /* renamed from: e */
    public static void m118690e(String str, String str2, int i11) {
        m118691e(str, str2, i11, System.currentTimeMillis());
    }

    /* renamed from: f */
    public static void m118692f() {
        C29525d c29525d = f111338b;
        if (c29525d == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        c29525d.m118727a();
    }

    public static Map<String, Long> getAllFilesInfo() {
        File[] fileArrM118760a;
        C29525d c29525d = f111338b;
        if (c29525d == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        File fileM118731b = c29525d.m118731b();
        if (!fileM118731b.exists() || (fileArrM118760a = C29531j.m118760a(fileM118731b)) == null) {
            return null;
        }
        if (fileArrM118760a.length > 1) {
            C29531j.m118759a(fileArrM118760a);
        }
        HashMap map = new HashMap();
        for (File file : fileArrM118760a) {
            try {
                map.put(C29531j.m118758a(Long.parseLong(file.getName())), Long.valueOf(file.length()));
            } catch (NumberFormatException unused) {
            }
        }
        return map;
    }

    /* renamed from: i */
    public static void m118694i(String str, String str2, int i11) {
        m118695i(str, str2, i11, System.currentTimeMillis());
    }

    public static void setDebug(boolean z11) {
        f111339c = z11;
    }

    public static void setOnLoganProtocolStatus(OnLoganProtocolStatus onLoganProtocolStatus) {
        f111337a = onLoganProtocolStatus;
    }

    /* renamed from: v */
    public static void m118700v(String str, String str2, int i11) {
        m118701v(str, str2, i11, System.currentTimeMillis());
    }

    /* renamed from: w */
    public static void m118703w(String str, String str2, int i11) {
        m118704w(str, str2, i11, System.currentTimeMillis());
    }

    /* renamed from: d */
    public static void m118688d(String str, String str2, int i11, long j11) {
        C29525d c29525d = f111338b;
        if (c29525d != null) {
            c29525d.m118729a(str, i11, EnumC29524c.LOG_LEVEL_DEBUG, str2, j11);
            return;
        }
        throw new RuntimeException("Please initialize Logan first");
    }

    /* renamed from: e */
    public static void m118691e(String str, String str2, int i11, long j11) {
        C29525d c29525d = f111338b;
        if (c29525d != null) {
            c29525d.m118729a(str, i11, EnumC29524c.LOG_LEVEL_ERROR, str2, j11);
            return;
        }
        throw new RuntimeException("Please initialize Logan first");
    }

    /* renamed from: i */
    public static void m118695i(String str, String str2, int i11, long j11) {
        C29525d c29525d = f111338b;
        if (c29525d != null) {
            c29525d.m118729a(str, i11, EnumC29524c.LOG_LEVEL_INFO, str2, j11);
            return;
        }
        throw new RuntimeException("Please initialize Logan first");
    }

    public static void init(LoganConfig loganConfig) {
        C29525d c29525dM118724a = C29525d.m118724a(loganConfig);
        f111338b = c29525dM118724a;
        if (c29525dM118724a != null) {
            deleteAllCopyFile(c29525dM118724a.m118731b());
            m118684a(f111338b.m118731b());
        }
    }

    /* renamed from: v */
    public static void m118701v(String str, String str2, int i11, long j11) {
        C29525d c29525d = f111338b;
        if (c29525d != null) {
            c29525d.m118729a(str, i11, EnumC29524c.LOG_LEVEL_VERBOSE, str2, j11);
            return;
        }
        throw new RuntimeException("Please initialize Logan first");
    }

    /* renamed from: w */
    public static void m118704w(String str, String str2, int i11, long j11) {
        C29525d c29525d = f111338b;
        if (c29525d != null) {
            c29525d.m118729a(str, i11, EnumC29524c.LOG_LEVEL_WARNING, str2, j11);
            return;
        }
        throw new RuntimeException("Please initialize Logan first");
    }

    /* renamed from: s */
    public static void m118696s(String str, String str2, String str3, String str4, String str5, String str6, String str7, SendLogCallback sendLogCallback) {
        HashMap map = new HashMap();
        map.put("fileDate", str2);
        map.put(C37737b.f139172f, str3);
        map.put("unionId", str4);
        map.put("deviceId", str5);
        map.put("buildVersion", str6);
        map.put("appVersion", str7);
        map.put("platform", "1");
        m118697s(str, str2, map, sendLogCallback);
    }

    /* renamed from: a */
    public static void m118685a(String str, int i11) {
        OnLoganProtocolStatus onLoganProtocolStatus = f111337a;
        if (onLoganProtocolStatus != null) {
            onLoganProtocolStatus.loganProtocolStatus(str, i11);
        }
    }

    /* renamed from: s */
    public static void m118697s(String str, String str2, Map<String, String> map, SendLogCallback sendLogCallback) {
        if (f111338b != null) {
            C29530i c29530i = new C29530i();
            c29530i.m118755a(str);
            c29530i.m118754a(sendLogCallback);
            c29530i.m118756a(map);
            f111338b.m118730a(new String[]{str2}, c29530i);
            return;
        }
        throw new RuntimeException("Please initialize Logan first");
    }
}
