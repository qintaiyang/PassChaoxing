package cn.fly.tools;

import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2881x;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ReflectHelper;
import java.io.File;
import p284n2.C6273f;

/* renamed from: cn.fly.tools.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2947c {
    /* renamed from: a */
    public static int m4604a(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m4607a("1001", str)) {
            return -1;
        }
        return applicationInfo.uid;
    }

    /* renamed from: b */
    public static String m4608b(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m4607a("1004", str)) {
            return null;
        }
        return applicationInfo.name;
    }

    /* renamed from: c */
    public static int m4610c(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m4607a("1005", str)) {
            return -1;
        }
        return applicationInfo.labelRes;
    }

    /* renamed from: d */
    public static CharSequence m4613d(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m4607a("1006", str)) {
            return null;
        }
        return applicationInfo.nonLocalizedLabel;
    }

    /* renamed from: e */
    public static boolean m4615e(ApplicationInfo applicationInfo, String str) {
        return applicationInfo != null && m4607a("1007", str) && applicationInfo.enabled;
    }

    /* renamed from: f */
    public static String m4617f(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m4607a("1008", str)) {
            return null;
        }
        return applicationInfo.processName;
    }

    /* renamed from: g */
    public static CharSequence m4619g(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !m4607a("1101", str)) {
            return null;
        }
        return m4606a(applicationInfo);
    }

    /* renamed from: a */
    private static CharSequence m4606a(ApplicationInfo applicationInfo) {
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
                } catch (Throwable th) {
                    throw th;
                }
            }
            return charSequenceLoadLabel;
        } catch (Throwable unused) {
            return charSequenceLoadLabel;
        }
    }

    /* renamed from: b */
    public static Signature[] m4609b(Object obj, String str) {
        if (obj == null || !m4607a("2002", str)) {
            return null;
        }
        return (Signature[]) ReflectHelper.getInstanceField(obj, C2881x.m3681b("010Eehchdi*dchQcfciMe6eh"), null);
    }

    /* renamed from: c */
    public static String m4611c(Object obj, String str) {
        return (obj == null || !m4607a("2004", str)) ? "1.0" : (String) ReflectHelper.getInstanceField(obj, C2881x.m3681b("011WccTe4ciehchcjMd%df3c;ce:e"), "1.0");
    }

    /* renamed from: d */
    public static long m4612d(Object obj, String str) {
        if (obj == null || !m4607a("2005", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.getInstanceField(obj, C2881x.m3681b("016.dechciehKh1dd9d,ehEhcffFebchce(e"), 0L)).longValue();
    }

    /* renamed from: e */
    public static long m4614e(Object obj, String str) {
        if (obj == null || !m4607a("2006", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.getInstanceField(obj, C2881x.m3681b("014fc(eh-h'djQi6cb4che*ebchceOe"), 0L)).longValue();
    }

    /* renamed from: f */
    public static int m4616f(Object obj, String str) {
        if (obj == null || !m4607a("2007", str)) {
            return 0;
        }
        return ((Integer) ReflectHelper.getInstanceField(obj, C2881x.m3681b("011 cc9e_ciehchcj5d3dccjcbXe"), 0)).intValue();
    }

    /* renamed from: g */
    public static long m4618g(Object obj, String str) {
        if (obj == null || !m4607a("2101", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(obj, C2881x.m3681b("018Qdi9eh<edcj'dYdifj!eZciehchcj.d(dccjcb7e"), 0L, new Object[0])).longValue();
    }

    /* renamed from: a */
    public static ApplicationInfo m4605a(Object obj, String str) {
        if (obj == null || !m4607a("2001", str)) {
            return null;
        }
        return (ApplicationInfo) ReflectHelper.getInstanceField(obj, C2881x.m3681b("015ciifWch3bchMchcjKdDdd2dHdecj"), null);
    }

    /* renamed from: a */
    public static boolean m4607a(String str, String str2) {
        boolean zContains;
        String str3 = (String) C2811c.m3241a("aps", (Object) null);
        if (str3 == null) {
            return true;
        }
        String[] strArrSplit = str3.split(C6273f.f19308b);
        if (TextUtils.equals(str2, C2963DH.SyncMtd.getPackageName())) {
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
