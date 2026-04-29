package cn.fly.verify.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FLYVERIFY;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.ExecutorDispatcher;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.verify.AbstractC3053c;
import cn.fly.verify.C3063e;
import cn.fly.verify.C3118v;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3106k;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: cn.fly.verify.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3107l {

    /* renamed from: a */
    private static volatile String f5069a;

    /* renamed from: b */
    private static Integer f5070b;

    /* renamed from: d */
    private static Integer f5072d;

    /* renamed from: f */
    private static List<Integer> f5074f;

    /* renamed from: c */
    private static Object f5071c = new Object();

    /* renamed from: e */
    private static Object f5073e = new Object();

    /* renamed from: g */
    private static Object f5075g = new Object();

    /* renamed from: a */
    public static int m5785a() {
        Integer num;
        try {
            num = (Integer) m5787a(new AbstractC3053c<Integer>() { // from class: cn.fly.verify.util.l.1
                /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
                @Override // cn.fly.verify.AbstractC3053c
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Integer mo5470d() {
                    int i9 = 0;
                    try {
                        String strM5741b = C3100e.m5741b();
                        if ("45412".equals(strM5741b) || "46000".equals(strM5741b) || "46002".equals(strM5741b) || "46004".equals(strM5741b) || "46007".equals(strM5741b) || "46008".equals(strM5741b)) {
                            i9 = 1;
                        } else if ("46001".equals(strM5741b) || "46006".equals(strM5741b) || "46009".equals(strM5741b)) {
                            i9 = 2;
                        } else if ("46003".equals(strM5741b) || "46005".equals(strM5741b)) {
                            i9 = 3;
                        } else if ("46011".equals(strM5741b)) {
                        }
                    } catch (Throwable th) {
                        C3118v.m5858a(th, "Check mobile data encountered exception");
                    }
                    return Integer.valueOf(i9);
                }
            });
        } catch (Throwable unused) {
            num = null;
        }
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: b */
    public static int m5795b(Context context) {
        try {
            if (m5801c(context)) {
                return ((Boolean) C2963DH.SyncMtd.invokeInstanceMethod((ConnectivityManager) C2963DH.SyncMtd.getSystemServiceSafe("connectivity"), "getMobileDataEnabled", new Object[0])).booleanValue() ? 1 : 0;
            }
            return 0;
        } catch (Throwable th) {
            C3118v.m5858a(th, "isMobileDataEnabled");
            return -1;
        }
    }

    /* renamed from: c */
    public static String m5799c() {
        int iM5785a = m5785a();
        return iM5785a != 1 ? iM5785a != 2 ? iM5785a != 3 ? "UNKNOWN" : "CTCC" : "CUCC" : "CMCC";
    }

    /* renamed from: g */
    public static int m5805g() {
        try {
            if (C3063e.m5552q() == 0) {
                C3118v.m5856a("not allowed sid");
                return -1;
            }
            if (C3100e.m5759m() >= 30) {
                return SubscriptionManager.getActiveDataSubscriptionId();
            }
            if (C3100e.m5759m() >= 24) {
                return SubscriptionManager.getDefaultDataSubscriptionId();
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084 A[Catch: all -> 0x008c, TryCatch #2 {, blocks: (B:4:0x0008, B:31:0x0084, B:32:0x008a, B:7:0x000e, B:30:0x0081, B:8:0x0010, B:15:0x0029, B:20:0x0033, B:25:0x0040, B:27:0x0058, B:28:0x007e, B:14:0x0022, B:12:0x0019), top: B:40:0x0008, inners: #1 }] */
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m5786a(boolean z9) {
        boolean zIsPhoneStateDataEnable;
        int iIntValue;
        synchronized (f5071c) {
            if (f5070b == null || z9) {
                f5070b = -1;
                try {
                } catch (Throwable th) {
                    C3118v.m5857a(th);
                }
                if (C3100e.m5759m() >= 22) {
                    boolean z10 = true;
                    try {
                        zIsPhoneStateDataEnable = CSCenter.getInstance().isPhoneStateDataEnable();
                    } catch (Throwable unused) {
                        C3118v.m5856a("no cscenter ");
                        zIsPhoneStateDataEnable = true;
                    }
                    if (C3063e.m5554s() != 1) {
                        z10 = false;
                    }
                    if (!z10) {
                        C3118v.m5856a("not allowed slots");
                    }
                    if (zIsPhoneStateDataEnable && z10) {
                        f5070b = Integer.valueOf(C3111p.m5848a(C2963DH.SyncMtd.getSystemServiceSafe("telephony_subscription_service")).getActiveSubscriptionInfoCount());
                    } else if (z10) {
                        f5070b = Integer.valueOf(CSCenter.getInstance().getActiveSubscriptionInfoCount());
                        C3118v.m5856a("cscenter getsubcount " + f5070b);
                    } else {
                        f5070b = -1;
                    }
                    iIntValue = f5070b.intValue();
                } else {
                    iIntValue = f5070b.intValue();
                }
            }
        }
        return iIntValue;
    }

    /* renamed from: b */
    public static int m5796b(boolean z9) {
        boolean zIsPhoneStateDataEnable;
        int iIntValue;
        synchronized (f5073e) {
            if (f5072d == null || z9) {
                try {
                    try {
                        zIsPhoneStateDataEnable = CSCenter.getInstance().isPhoneStateDataEnable();
                    } catch (Throwable unused) {
                        C3118v.m5856a("no cscenter ");
                        zIsPhoneStateDataEnable = true;
                    }
                    boolean z10 = C3063e.m5554s() == 1;
                    if (!z10) {
                        C3118v.m5856a("not allowed slots");
                    }
                    if (zIsPhoneStateDataEnable && z10) {
                        f5072d = 0;
                        try {
                            Class<?> clsLoadClass = FlySDK.getContext().getClassLoader().loadClass("android.os.SystemProperties");
                            String str = ((String) clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, "gsm.sim.state")) + ((String) clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, "gsm.sim.state.2"));
                            if (!TextUtils.isEmpty(str)) {
                                String[] strArrSplit = str.split(",");
                                if (strArrSplit.length > 0) {
                                    for (String str2 : strArrSplit) {
                                        if (!TextUtils.isEmpty(str2) && !"ABSENT".equals(str2) && !"NOT_READY".equals(str2)) {
                                            f5072d = Integer.valueOf(f5072d.intValue() + 1);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            C3118v.m5857a(th);
                        }
                    } else if (z10) {
                        f5072d = Integer.valueOf(CSCenter.getInstance().getActiveSubscriptionInfoCount());
                        C3118v.m5856a("cscenter getsubcount2 " + f5072d);
                    } else {
                        f5072d = -1;
                    }
                } catch (Throwable th2) {
                    C3118v.m5857a(th2);
                    f5072d = -1;
                }
                iIntValue = f5072d.intValue();
            } else {
                iIntValue = f5072d.intValue();
            }
        }
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008d A[Catch: all -> 0x0091, TryCatch #0 {, blocks: (B:4:0x0003, B:38:0x008d, B:39:0x008f, B:7:0x0009, B:37:0x008a, B:8:0x0010, B:15:0x0029, B:20:0x0033, B:25:0x0040, B:30:0x0064, B:32:0x006a, B:33:0x006e, B:35:0x0074, B:27:0x0052, B:14:0x0022), top: B:44:0x0003, inners: #2 }] */
    @SuppressLint({"MissingPermission"})
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<Integer> m5800c(boolean z9) {
        boolean zIsPhoneStateDataEnable;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        List<Integer> list;
        synchronized (f5075g) {
            if (f5074f == null || z9) {
                f5074f = new ArrayList();
                try {
                } catch (Throwable th) {
                    C3118v.m5857a(th);
                }
                if (C3100e.m5759m() >= 22) {
                    boolean z10 = true;
                    try {
                        zIsPhoneStateDataEnable = CSCenter.getInstance().isPhoneStateDataEnable();
                    } catch (Throwable unused) {
                        C3118v.m5856a("no cscenter");
                        zIsPhoneStateDataEnable = true;
                    }
                    if (C3063e.m5553r() != 1) {
                        z10 = false;
                    }
                    if (!z10) {
                        C3118v.m5856a("not allowed sids");
                    }
                    if (zIsPhoneStateDataEnable && z10) {
                        activeSubscriptionInfoList = C3111p.m5848a(C2963DH.SyncMtd.getSystemServiceSafe("telephony_subscription_service")).getActiveSubscriptionInfoList();
                    } else if (z10) {
                        activeSubscriptionInfoList = CSCenter.getInstance().getActiveSubscriptionInfoList();
                        C3118v.m5856a("cscenter getsublist");
                    } else {
                        activeSubscriptionInfoList = null;
                    }
                    if (activeSubscriptionInfoList == null || activeSubscriptionInfoList.isEmpty()) {
                        list = f5074f;
                    } else {
                        Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                        while (it.hasNext()) {
                            f5074f.add(Integer.valueOf(C3114s.m5851a(it.next()).getSubscriptionId()));
                        }
                        list = f5074f;
                    }
                }
            }
        }
        return list;
    }

    /* renamed from: j */
    public static String m5808j() {
        if (TextUtils.isEmpty(f5069a)) {
            f5069a = NetCommunicator.getDUID(new FLYVERIFY());
        }
        return f5069a;
    }

    /* renamed from: a */
    public static <T> T m5787a(final AbstractC3053c<T> abstractC3053c) throws Throwable {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return abstractC3053c.m5480a();
        }
        Thread thread = new Thread(new C3106k.a() { // from class: cn.fly.verify.util.l.3
            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5627a() {
                AbstractC3053c abstractC3053c2 = abstractC3053c;
                if (abstractC3053c2 != null) {
                    abstractC3053c2.m5480a();
                }
            }
        });
        thread.start();
        thread.join(800L);
        T tM5481b = abstractC3053c.m5481b();
        if (tM5481b != null || abstractC3053c.m5482c() == null) {
            return tM5481b;
        }
        throw abstractC3053c.m5482c();
    }

    /* renamed from: b */
    public static String m5797b() {
        try {
            return C3100e.m5741b();
        } catch (Throwable th) {
            C3118v.m5858a(th, "getMNC encountered exception");
            return "-1";
        }
    }

    /* renamed from: c */
    public static boolean m5801c(Context context) {
        try {
            if (C3100e.m5759m() > 22) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager.getSimState() == 1) {
                    return false;
                }
                if (telephonyManager.getSimState() == 0) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m5802d() {
        String strM5752g = C3100e.m5752g();
        if (!"wifi".equalsIgnoreCase(strM5752g) && !"2g".equalsIgnoreCase(strM5752g) && !"3g".equalsIgnoreCase(strM5752g) && !"4g".equalsIgnoreCase(strM5752g) && !"5g".equalsIgnoreCase(strM5752g)) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static Activity m5803e() {
        Object instanceField;
        try {
            Map map = (Map) ReflectHelper.getInstanceField(C2963DH.SyncMtd.currentActivityThread(), "mActivities");
            Iterator it = map.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (!((Boolean) ReflectHelper.getInstanceField(next, "paused")).booleanValue()) {
                        instanceField = ReflectHelper.getInstanceField(next, "activity");
                        break;
                    }
                } else {
                    for (Object obj : map.values()) {
                        if (!((Boolean) ReflectHelper.getInstanceField(obj, "stopped")).booleanValue()) {
                            instanceField = ReflectHelper.getInstanceField(obj, "activity");
                        }
                    }
                    return null;
                }
            }
            return (Activity) instanceField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static String m5804f() {
        String string = UUID.randomUUID().toString();
        try {
            string = UUID.nameUUIDFromBytes((string + System.currentTimeMillis() + Math.random()).getBytes("utf8")).toString();
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(string)) {
            return string.replace("-", "");
        }
        return string;
    }

    /* renamed from: h */
    public static String m5806h() {
        String strM5797b = m5797b();
        try {
            if ("45412".equals(strM5797b)) {
                return "CMHK";
            }
            if (!"46000".equals(strM5797b) && !"46002".equals(strM5797b) && !"46004".equals(strM5797b) && !"46007".equals(strM5797b) && !"46008".equals(strM5797b)) {
                if (!"46001".equals(strM5797b) && !"46006".equals(strM5797b) && !"46009".equals(strM5797b)) {
                    if (!"46003".equals(strM5797b) && !"46005".equals(strM5797b)) {
                        if ("46011".equals(strM5797b)) {
                            return "CTCC";
                        }
                        return "UNKNOWN";
                    }
                    return "CTCC";
                }
                return "CUCC";
            }
            return "CMCC";
        } catch (Throwable unused) {
            return "UNKNOWN";
        }
    }

    /* renamed from: i */
    public static String m5807i() {
        String strM5806h = m5806h();
        if ("CMHK".equals(strM5806h)) {
            return "CMCC";
        }
        return strM5806h;
    }

    /* renamed from: k */
    public static String m5809k() {
        try {
            return ((TelephonyManager) FlySDK.getContext().getSystemService("phone")).getSimOperator();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m5810l() {
        try {
            return Data.MD5(FlySDK.getContext().getPackageManager().getPackageInfo(FlySDK.getContext().getPackageName(), 64).signatures[0].toByteArray());
        } catch (Exception e10) {
            FlyLog.getInstance().m4645w(e10);
            return null;
        }
    }

    /* renamed from: m */
    public static int m5811m() {
        int iM5795b = m5795b(FlySDK.getContext());
        String strM5752g = C3100e.m5752g();
        if (iM5795b == 1 && "wifi".equalsIgnoreCase(strM5752g)) {
            return 1;
        }
        if (iM5795b == 1 && !"none".equalsIgnoreCase(strM5752g)) {
            return 2;
        }
        if (iM5795b == 1) {
            return 3;
        }
        if (iM5795b == -1 && "wifi".equalsIgnoreCase(strM5752g)) {
            return 4;
        }
        if (iM5795b == -1 && !"none".equalsIgnoreCase(strM5752g)) {
            return 5;
        }
        if (iM5795b == -1) {
            return 6;
        }
        if (iM5795b == 0 && "wifi".equalsIgnoreCase(strM5752g)) {
            return 7;
        }
        if (iM5795b == 0 && !"none".equalsIgnoreCase(strM5752g)) {
            return 8;
        }
        return 9;
    }

    /* renamed from: a */
    public static String m5788a(int i9) {
        return i9 == 1 ? "CMCC" : i9 == 2 ? "CUCC" : i9 == 3 ? "CTCC" : "UNKNOWN";
    }

    /* renamed from: b */
    public static void m5798b(final C3100e.a<Boolean> aVar) {
        C3100e.m5743b(new C3100e.a<String>() { // from class: cn.fly.verify.util.l.2
            @Override // cn.fly.verify.util.C3100e.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(String str, Throwable th) {
                C3100e.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResult(Boolean.valueOf("wifi".equalsIgnoreCase(str)), th);
                }
            }
        });
    }

    /* renamed from: a */
    public static String m5789a(int i9, String str) {
        int stringRes = cn.fly.tools.utils.ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_error_msg_" + i9);
        return stringRes > 0 ? FlySDK.getContext().getString(stringRes) : str;
    }

    /* renamed from: a */
    public static String m5790a(String str, String str2) {
        int stringRes = cn.fly.tools.utils.ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_" + str);
        return stringRes > 0 ? C3109n.m5828d(stringRes) : str2;
    }

    /* renamed from: a */
    public static String m5791a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        stringWriter.getBuffer().getClass();
        return stringWriter.getBuffer().toString();
    }

    /* renamed from: a */
    public static void m5792a(ExecutorDispatcher.SafeRunnable safeRunnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            safeRunnable.run();
        } else {
            try {
                new Thread(safeRunnable).start();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m5793a(C3100e.a<Boolean> aVar) {
        C3100e.m5739a(aVar);
    }

    /* renamed from: a */
    public static boolean m5794a(Context context) {
        return m5795b(context) == 1;
    }
}
