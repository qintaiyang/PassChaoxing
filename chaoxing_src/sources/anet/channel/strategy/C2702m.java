package anet.channel.strategy;

import android.content.Context;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.StrategyStatObject;
import anet.channel.util.ALog;
import anet.channel.util.SerializeHelper;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2702m {

    /* renamed from: a */
    private static File f2409a;

    /* renamed from: b */
    private static volatile boolean f2410b;

    /* renamed from: c */
    private static Comparator<File> f2411c = new C2703n();

    /* renamed from: a */
    public static void m2632a(Context context) {
        if (context != null) {
            try {
                File file = new File(context.getFilesDir(), "awcn_strategy");
                f2409a = file;
                if (!m2634a(file)) {
                    ALog.m2654e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", f2409a.getAbsolutePath());
                }
                if (!GlobalAppRuntimeInfo.isTargetProcess()) {
                    String currentProcess = GlobalAppRuntimeInfo.getCurrentProcess();
                    File file2 = new File(f2409a, currentProcess.substring(currentProcess.indexOf(58) + 1));
                    f2409a = file2;
                    if (!m2634a(file2)) {
                        ALog.m2654e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", f2409a.getAbsolutePath());
                    }
                }
                ALog.m2655i("awcn.StrategySerializeHelper", "StrateyFolder", null, "path", f2409a.getAbsolutePath());
                if (!f2410b) {
                    m2636c();
                } else {
                    m2631a();
                    f2410b = false;
                }
            } catch (Throwable th2) {
                ALog.m2653e("awcn.StrategySerializeHelper", "StrategySerializeHelper initialize failed!!!", null, th2, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public static synchronized File[] m2635b() {
        File file = f2409a;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, f2411c);
        }
        return fileArrListFiles;
    }

    /* renamed from: c */
    public static synchronized void m2636c() {
        try {
            File[] fileArrM2635b = m2635b();
            if (fileArrM2635b == null) {
                return;
            }
            int i11 = 0;
            for (File file : fileArrM2635b) {
                if (!file.isDirectory()) {
                    if (System.currentTimeMillis() - file.lastModified() > 172800000) {
                        file.delete();
                    } else if (file.getName().startsWith("WIFI")) {
                        int i12 = i11 + 1;
                        if (i11 > 10) {
                            file.delete();
                        }
                        i11 = i12;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private static boolean m2634a(File file) {
        if (file == null || file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    /* renamed from: a */
    public static File m2629a(String str) {
        m2634a(f2409a);
        return new File(f2409a, str);
    }

    /* renamed from: a */
    public static synchronized void m2631a() {
        ALog.m2655i("awcn.StrategySerializeHelper", "clear start.", null, new Object[0]);
        File file = f2409a;
        if (file == null) {
            ALog.m2657w("awcn.StrategySerializeHelper", "folder path not initialized, wait to clear", null, new Object[0]);
            f2410b = true;
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
            }
        }
        ALog.m2655i("awcn.StrategySerializeHelper", "clear end.", null, new Object[0]);
    }

    /* renamed from: a */
    public static synchronized void m2633a(Serializable serializable, String str, StrategyStatObject strategyStatObject) {
        SerializeHelper.persist(serializable, m2629a(str), strategyStatObject);
    }

    /* renamed from: a */
    public static synchronized <T> T m2630a(String str, StrategyStatObject strategyStatObject) {
        return (T) SerializeHelper.restore(m2629a(str), strategyStatObject);
    }
}
