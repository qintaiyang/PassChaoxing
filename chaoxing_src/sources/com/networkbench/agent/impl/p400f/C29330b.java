package com.networkbench.agent.impl.p400f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.data.EnumC29273d;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import java.lang.reflect.InvocationTargetException;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29330b {

    /* renamed from: d */
    private static C29705p f110795d = C29705p.m119822v();

    /* renamed from: a */
    static int f110792a = -1;

    /* renamed from: b */
    static double f110793b = -1.0d;

    /* renamed from: c */
    static String f110794c = "";

    /* renamed from: a */
    public static String m118055a(PrivacyDataType privacyDataType) {
        if (m118062d(privacyDataType)) {
            return "";
        }
        switch (AnonymousClass1.f110796a[privacyDataType.ordinal()]) {
        }
        return "";
    }

    /* renamed from: b */
    public static double m118058b(PrivacyDataType privacyDataType) {
        if (!m118062d(privacyDataType) && AnonymousClass1.f110796a[privacyDataType.ordinal()] == 8) {
            return m118057b();
        }
        return 0.0d;
    }

    /* renamed from: c */
    public static int m118059c(PrivacyDataType privacyDataType) {
        if (m118062d(privacyDataType)) {
            return 0;
        }
        int i11 = AnonymousClass1.f110796a[privacyDataType.ordinal()];
        if (i11 == 9) {
            return m118068j();
        }
        if (i11 != 10) {
            return 0;
        }
        return m118070l();
    }

    /* renamed from: d */
    public static boolean m118062d(PrivacyDataType privacyDataType) {
        return C29329a.m118049a().m118052a(privacyDataType);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.f.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f110796a;

        static {
            int[] iArr = new int[PrivacyDataType.values().length];
            f110796a = iArr;
            try {
                iArr[PrivacyDataType.PrivacyDataManufacturer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataManufacturerModel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataOSVersion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataBundleId.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataAppName.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataAppVersion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataCarrierCode.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataDeviceType.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataNetType.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f110796a[PrivacyDataType.PrivacyDataDeviceSize.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: d */
    public static String m118061d() {
        return Build.MODEL;
    }

    /* renamed from: e */
    public static String m118063e() {
        return f110795d.m119833K().getPackageName();
    }

    /* renamed from: f */
    public static String m118064f() {
        try {
            PackageManager packageManager = f110795d.m119833K().getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(f110795d.m119833K().getPackageName(), 0);
            return applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo).toString() : f110795d.m119833K().getPackageName();
        } catch (Throwable th2) {
            String packageName = f110795d.m119833K().getPackageName();
            C29705p.f112214B.mo117461e(th2.toString());
            return packageName;
        }
    }

    /* renamed from: g */
    public static String m118065g() {
        if (C29682ag.m119682r(f110794c)) {
            try {
                f110794c = f110795d.m119833K().getPackageManager().getPackageInfo(f110795d.m119833K().getPackageName(), 0).versionName;
            } catch (Throwable unused) {
            }
        }
        return f110794c;
    }

    /* renamed from: i */
    public static String m118067i() {
        return "";
    }

    /* renamed from: j */
    public static int m118068j() {
        TelephonyManager telephonyManager;
        try {
            if (!C29709t.m120038a(f110795d.m119833K())) {
                return 0;
            }
            if (C29709t.m120044b(f110795d.m119833K())) {
                return 1;
            }
            if (m118056a(f110795d.m119833K()) && (telephonyManager = (TelephonyManager) f110795d.m119833K().getSystemService("phone")) != null) {
                return telephonyManager.getNetworkType();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: l */
    private static int m118070l() {
        int i11 = f110795d.m119833K().getResources().getConfiguration().screenLayout & 15;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 > 3 ? EnumC29273d.XLARGE.ordinal() : EnumC29273d.UNKNOWN.ordinal() : EnumC29273d.LARGE.ordinal() : EnumC29273d.NORMAL.ordinal() : EnumC29273d.SMALL.ordinal();
    }

    /* renamed from: n */
    private static String m118072n() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod(C40592d.f148095f, String.class).invoke(cls, "hw_sc.build.platform.version");
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
            return null;
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return null;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: h */
    public static String m118066h() {
        return NBSAgent.getActiveNetworkCarrier();
    }

    /* renamed from: k */
    private static String m118069k() {
        if (m118071m()) {
            return "HarmonyOS";
        }
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    private static boolean m118071m() throws ClassNotFoundException {
        if (C29705p.m119822v().f112305e) {
            try {
                Class.forName("ohos.utils.system.SystemCapability");
                return true;
            } catch (ClassNotFoundException unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public static double m118057b() {
        double d11 = f110793b;
        if (d11 != -1.0d) {
            return d11;
        }
        f110793b = 0.0d;
        try {
            DisplayMetrics displayMetrics = f110795d.m119833K().getResources().getDisplayMetrics();
            f110793b = Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d));
        } catch (Throwable unused) {
        }
        return f110793b;
    }

    /* renamed from: c */
    public static String m118060c() {
        return Build.MANUFACTURER;
    }

    /* renamed from: a */
    public static String m118054a() throws ClassNotFoundException {
        boolean zM118071m = m118071m();
        String strM118072n = m118072n();
        if (zM118071m) {
            return !TextUtils.isEmpty(strM118072n) ? strM118072n : Build.VERSION.RELEASE;
        }
        return Build.VERSION.RELEASE;
    }

    /* renamed from: a */
    public static boolean m118056a(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        if (context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) != 0) {
            return false;
        }
        C29705p.f112214B.mo117454a("isGetNetworkTypePermission get READ_PHONE_STATE permission");
        return true;
    }
}
