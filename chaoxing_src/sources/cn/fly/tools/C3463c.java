package cn.fly.tools;

import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3397x;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;
import java.io.File;

/* renamed from: cn.fly.tools.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3463c {
    /* renamed from: a */
    public static int m7895a(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m7898a("1001", str)) {
            return -1;
        }
        return applicationInfo.uid;
    }

    /* renamed from: b */
    public static String m7899b(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m7898a("1004", str)) {
            return null;
        }
        return applicationInfo.name;
    }

    /* renamed from: c */
    public static int m7901c(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m7898a("1005", str)) {
            return -1;
        }
        return applicationInfo.labelRes;
    }

    /* renamed from: d */
    public static CharSequence m7904d(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m7898a("1006", str)) {
            return null;
        }
        return applicationInfo.nonLocalizedLabel;
    }

    /* renamed from: e */
    public static boolean m7906e(ApplicationInfo applicationInfo, String str) {
        return applicationInfo != null && m7898a("1007", str) && applicationInfo.enabled;
    }

    /* renamed from: f */
    public static String m7908f(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m7898a("1008", str)) {
            return null;
        }
        return applicationInfo.processName;
    }

    /* renamed from: g */
    public static CharSequence m7910g(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m7898a("1101", str)) {
            return null;
        }
        return m7897a(applicationInfo);
    }

    /* renamed from: a */
    private static CharSequence m7897a(ApplicationInfo applicationInfo) {
        CharSequence charSequenceLoadLabel = null;
        try {
            synchronized ("1101") {
                try {
                    File file = new File(FlySDK.getContext().getFilesDir(), ".llnps");
                    if (!file.exists()) {
                        file.createNewFile();
                        charSequenceLoadLabel = applicationInfo.loadLabel(FlySDK.getContext().getPackageManager());
                        file.delete();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return charSequenceLoadLabel;
        } catch (Throwable unused) {
            return charSequenceLoadLabel;
        }
    }

    /* renamed from: b */
    public static Signature[] m7900b(Object obj, String str) {
        if (obj == null || !m7898a("2002", str)) {
            return null;
        }
        return (Signature[]) ReflectHelper.getInstanceField(obj, C3397x.m6972b("010Eehchdi*dchQcfciMe6eh"), null);
    }

    /* renamed from: c */
    public static String m7902c(Object obj, String str) {
        return (obj == null || !m7898a("2004", str)) ? "1.0" : (String) ReflectHelper.getInstanceField(obj, C3397x.m6972b("011WccTe4ciehchcjMd%df3c;ce:e"), "1.0");
    }

    /* renamed from: d */
    public static long m7903d(Object obj, String str) {
        if (obj == null || !m7898a("2005", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.getInstanceField(obj, C3397x.m6972b("016.dechciehKh1dd9d,ehEhcffFebchce(e"), 0L)).longValue();
    }

    /* renamed from: e */
    public static long m7905e(Object obj, String str) {
        if (obj == null || !m7898a("2006", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.getInstanceField(obj, C3397x.m6972b("014fc(eh-h'djQi6cb4che*ebchceOe"), 0L)).longValue();
    }

    /* renamed from: f */
    public static int m7907f(Object obj, String str) {
        if (obj == null || !m7898a("2007", str)) {
            return 0;
        }
        return ((Integer) ReflectHelper.getInstanceField(obj, C3397x.m6972b("011 cc9e_ciehchcj5d3dccjcbXe"), 0)).intValue();
    }

    /* renamed from: g */
    public static long m7909g(Object obj, String str) {
        if (obj == null || !m7898a("2101", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3397x.m6972b("018Qdi9eh<edcj'dYdifj!eZciehchcj.d(dccjcb7e"), 0L, new Object[0])).longValue();
    }

    /* renamed from: a */
    public static ApplicationInfo m7896a(Object obj, String str) {
        if (obj == null || !m7898a("2001", str)) {
            return null;
        }
        return (ApplicationInfo) ReflectHelper.getInstanceField(obj, C3397x.m6972b("015ciifWch3bchMchcjKdDdd2dHdecj"), null);
    }

    /* renamed from: a */
    public static boolean m7898a(String str, String str2) {
        boolean zContains;
        String str3 = (String) C3327c.m6532a("aps", (Object) null);
        if (str3 == null) {
            return true;
        }
        String[] strArrSplit = str3.split(";");
        if (TextUtils.equals(str2, C3479DH.SyncMtd.getPackageName())) {
            if (strArrSplit.length <= 1) {
                return true;
            }
            zContains = strArrSplit[1].contains(str);
        } else {
            if (strArrSplit.length <= 0) {
                return true;
            }
            zContains = strArrSplit[0].contains(str);
        }
        return !zContains;
    }
}
