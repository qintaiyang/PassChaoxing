package anet.channel.strategy;

import android.content.Context;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.StrategyStatObject;
import anet.channel.util.ALog;
import anet.channel.util.SerializeHelper;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2507m {

    /* renamed from: a */
    private static File f1679a;

    /* renamed from: b */
    private static volatile boolean f1680b;

    /* renamed from: c */
    private static Comparator<File> f1681c = new C2508n();

    /* renamed from: a */
    public static void m1696a(Context context) {
        if (context != null) {
            try {
                File file = new File(context.getFilesDir(), "awcn_strategy");
                f1679a = file;
                if (!m1698a(file)) {
                    ALog.m1718e("awcn.StrategySerializeHelper", "create directory failed!!!", null, MapBundleKey.MapObjKey.OBJ_DIR, f1679a.getAbsolutePath());
                }
                if (!GlobalAppRuntimeInfo.isTargetProcess()) {
                    String currentProcess = GlobalAppRuntimeInfo.getCurrentProcess();
                    File file2 = new File(f1679a, currentProcess.substring(currentProcess.indexOf(58) + 1));
                    f1679a = file2;
                    if (!m1698a(file2)) {
                        ALog.m1718e("awcn.StrategySerializeHelper", "create directory failed!!!", null, MapBundleKey.MapObjKey.OBJ_DIR, f1679a.getAbsolutePath());
                    }
                }
                ALog.m1719i("awcn.StrategySerializeHelper", "StrateyFolder", null, "path", f1679a.getAbsolutePath());
                if (!f1680b) {
                    m1700c();
                } else {
                    m1695a();
                    f1680b = false;
                }
            } catch (Throwable th) {
                ALog.m1717e("awcn.StrategySerializeHelper", "StrategySerializeHelper initialize failed!!!", null, th, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public static synchronized File[] m1699b() {
        File file = f1679a;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, f1681c);
        }
        return fileArrListFiles;
    }

    /* renamed from: c */
    public static synchronized void m1700c() {
        try {
            File[] fileArrM1699b = m1699b();
            if (fileArrM1699b == null) {
                return;
            }
            int i9 = 0;
            for (File file : fileArrM1699b) {
                if (!file.isDirectory()) {
                    if (System.currentTimeMillis() - file.lastModified() > 172800000) {
                        file.delete();
                    } else if (file.getName().startsWith("WIFI")) {
                        int i10 = i9 + 1;
                        if (i9 > 10) {
                            file.delete();
                        }
                        i9 = i10;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m1698a(File file) {
        if (file == null || file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    /* renamed from: a */
    public static File m1693a(String str) {
        m1698a(f1679a);
        return new File(f1679a, str);
    }

    /* renamed from: a */
    public static synchronized void m1695a() {
        ALog.m1719i("awcn.StrategySerializeHelper", "clear start.", null, new Object[0]);
        File file = f1679a;
        if (file == null) {
            ALog.m1721w("awcn.StrategySerializeHelper", "folder path not initialized, wait to clear", null, new Object[0]);
            f1680b = true;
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
        ALog.m1719i("awcn.StrategySerializeHelper", "clear end.", null, new Object[0]);
    }

    /* renamed from: a */
    public static synchronized void m1697a(Serializable serializable, String str, StrategyStatObject strategyStatObject) {
        SerializeHelper.persist(serializable, m1693a(str), strategyStatObject);
    }

    /* renamed from: a */
    public static synchronized <T> T m1694a(String str, StrategyStatObject strategyStatObject) {
        return (T) SerializeHelper.restore(m1693a(str), strategyStatObject);
    }
}
