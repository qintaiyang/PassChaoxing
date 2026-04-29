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
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.ExecutorDispatcher;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.verify.AbstractC3569c;
import cn.fly.verify.C3579e;
import cn.fly.verify.C3634v;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3622k;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import uz.C40592d;

/* renamed from: cn.fly.verify.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3623l {

    /* renamed from: a */
    private static volatile String f6776a;

    /* renamed from: b */
    private static Integer f6777b;

    /* renamed from: d */
    private static Integer f6779d;

    /* renamed from: f */
    private static List<Integer> f6781f;

    /* renamed from: c */
    private static Object f6778c = new Object();

    /* renamed from: e */
    private static Object f6780e = new Object();

    /* renamed from: g */
    private static Object f6782g = new Object();

    /* renamed from: a */
    public static int m9076a() {
        Integer num;
        try {
            num = (Integer) m9078a(new AbstractC3569c<Integer>() { // from class: cn.fly.verify.util.l.1
                /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
                @Override // cn.fly.verify.AbstractC3569c
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Integer mo8761d() {
                    int i11 = 0;
                    try {
                        String strM9032b = C3616e.m9032b();
                        if ("45412".equals(strM9032b) || "46000".equals(strM9032b) || "46002".equals(strM9032b) || "46004".equals(strM9032b) || "46007".equals(strM9032b) || "46008".equals(strM9032b)) {
                            i11 = 1;
                        } else if ("46001".equals(strM9032b) || "46006".equals(strM9032b) || "46009".equals(strM9032b)) {
                            i11 = 2;
                        } else if ("46003".equals(strM9032b) || "46005".equals(strM9032b)) {
                            i11 = 3;
                        } else if ("46011".equals(strM9032b)) {
                        }
                    } catch (Throwable th2) {
                        C3634v.m9149a(th2, "Check mobile data encountered exception");
                    }
                    return Integer.valueOf(i11);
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
    public static int m9086b(Context context) {
        try {
            if (m9092c(context)) {
                return ((Boolean) C3479DH.SyncMtd.invokeInstanceMethod((ConnectivityManager) C3479DH.SyncMtd.getSystemServiceSafe("connectivity"), "getMobileDataEnabled", new Object[0])).booleanValue() ? 1 : 0;
            }
            return 0;
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "isMobileDataEnabled");
            return -1;
        }
    }

    /* renamed from: c */
    public static String m9090c() {
        int iM9076a = m9076a();
        return iM9076a != 1 ? iM9076a != 2 ? iM9076a != 3 ? "UNKNOWN" : "CTCC" : "CUCC" : "CMCC";
    }

    /* renamed from: g */
    public static int m9096g() {
        try {
            if (C3579e.m8843q() == 0) {
                C3634v.m9147a("not allowed sid");
                return -1;
            }
            if (C3616e.m9050m() >= 30) {
                return SubscriptionManager.getActiveDataSubscriptionId();
            }
            if (C3616e.m9050m() >= 24) {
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
    public static int m9077a(boolean z11) {
        boolean zIsPhoneStateDataEnable;
        int iIntValue;
        synchronized (f6778c) {
            if (f6777b == null || z11) {
                f6777b = -1;
                try {
                } catch (Throwable th2) {
                    C3634v.m9148a(th2);
                }
                if (C3616e.m9050m() >= 22) {
                    boolean z12 = true;
                    try {
                        zIsPhoneStateDataEnable = CSCenter.getInstance().isPhoneStateDataEnable();
                    } catch (Throwable unused) {
                        C3634v.m9147a("no cscenter ");
                        zIsPhoneStateDataEnable = true;
                    }
                    if (C3579e.m8845s() != 1) {
                        z12 = false;
                    }
                    if (!z12) {
                        C3634v.m9147a("not allowed slots");
                    }
                    if (zIsPhoneStateDataEnable && z12) {
                        f6777b = Integer.valueOf(C3627p.m9139a(C3479DH.SyncMtd.getSystemServiceSafe("telephony_subscription_service")).getActiveSubscriptionInfoCount());
                    } else if (z12) {
                        f6777b = Integer.valueOf(CSCenter.getInstance().getActiveSubscriptionInfoCount());
                        C3634v.m9147a("cscenter getsubcount " + f6777b);
                    } else {
                        f6777b = -1;
                    }
                    iIntValue = f6777b.intValue();
                } else {
                    iIntValue = f6777b.intValue();
                }
            }
        }
        return iIntValue;
    }

    /* renamed from: b */
    public static int m9087b(boolean z11) {
        boolean zIsPhoneStateDataEnable;
        int iIntValue;
        synchronized (f6780e) {
            if (f6779d == null || z11) {
                try {
                    try {
                        zIsPhoneStateDataEnable = CSCenter.getInstance().isPhoneStateDataEnable();
                    } catch (Throwable unused) {
                        C3634v.m9147a("no cscenter ");
                        zIsPhoneStateDataEnable = true;
                    }
                    boolean z12 = C3579e.m8845s() == 1;
                    if (!z12) {
                        C3634v.m9147a("not allowed slots");
                    }
                    if (zIsPhoneStateDataEnable && z12) {
                        f6779d = 0;
                        try {
                            Class<?> clsLoadClass = FlySDK.getContext().getClassLoader().loadClass("android.os.SystemProperties");
                            String str = ((String) clsLoadClass.getMethod(C40592d.f148095f, String.class).invoke(clsLoadClass, "gsm.sim.state")) + ((String) clsLoadClass.getMethod(C40592d.f148095f, String.class).invoke(clsLoadClass, "gsm.sim.state.2"));
                            if (!TextUtils.isEmpty(str)) {
                                String[] strArrSplit = str.split(",");
                                if (strArrSplit.length > 0) {
                                    for (String str2 : strArrSplit) {
                                        if (!TextUtils.isEmpty(str2) && !"ABSENT".equals(str2) && !"NOT_READY".equals(str2)) {
                                            f6779d = Integer.valueOf(f6779d.intValue() + 1);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            C3634v.m9148a(th2);
                        }
                    } else if (z12) {
                        f6779d = Integer.valueOf(CSCenter.getInstance().getActiveSubscriptionInfoCount());
                        C3634v.m9147a("cscenter getsubcount2 " + f6779d);
                    } else {
                        f6779d = -1;
                    }
                } catch (Throwable th3) {
                    C3634v.m9148a(th3);
                    f6779d = -1;
                }
                iIntValue = f6779d.intValue();
            } else {
                iIntValue = f6779d.intValue();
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
    public static List<Integer> m9091c(boolean z11) {
        boolean zIsPhoneStateDataEnable;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        List<Integer> list;
        synchronized (f6782g) {
            if (f6781f == null || z11) {
                f6781f = new ArrayList();
                try {
                } catch (Throwable th2) {
                    C3634v.m9148a(th2);
                }
                if (C3616e.m9050m() >= 22) {
                    boolean z12 = true;
                    try {
                        zIsPhoneStateDataEnable = CSCenter.getInstance().isPhoneStateDataEnable();
                    } catch (Throwable unused) {
                        C3634v.m9147a("no cscenter");
                        zIsPhoneStateDataEnable = true;
                    }
                    if (C3579e.m8844r() != 1) {
                        z12 = false;
                    }
                    if (!z12) {
                        C3634v.m9147a("not allowed sids");
                    }
                    if (zIsPhoneStateDataEnable && z12) {
                        activeSubscriptionInfoList = C3627p.m9139a(C3479DH.SyncMtd.getSystemServiceSafe("telephony_subscription_service")).getActiveSubscriptionInfoList();
                    } else if (z12) {
                        activeSubscriptionInfoList = CSCenter.getInstance().getActiveSubscriptionInfoList();
                        C3634v.m9147a("cscenter getsublist");
                    } else {
                        activeSubscriptionInfoList = null;
                    }
                    if (activeSubscriptionInfoList == null || activeSubscriptionInfoList.isEmpty()) {
                        list = f6781f;
                    } else {
                        Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                        while (it.hasNext()) {
                            f6781f.add(Integer.valueOf(C3630s.m9142a(it.next()).getSubscriptionId()));
                        }
                        list = f6781f;
                    }
                }
            }
        }
        return list;
    }

    /* renamed from: j */
    public static String m9099j() {
        if (TextUtils.isEmpty(f6776a)) {
            f6776a = NetCommunicator.getDUID(new FLYVERIFY());
        }
        return f6776a;
    }

    /* renamed from: a */
    public static <T> T m9078a(final AbstractC3569c<T> abstractC3569c) throws Throwable {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return abstractC3569c.m8771a();
        }
        Thread thread = new Thread(new C3622k.a() { // from class: cn.fly.verify.util.l.3
            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8918a() {
                AbstractC3569c abstractC3569c2 = abstractC3569c;
                if (abstractC3569c2 != null) {
                    abstractC3569c2.m8771a();
                }
            }
        });
        thread.start();
        thread.join(800L);
        T tM8772b = abstractC3569c.m8772b();
        if (tM8772b != null || abstractC3569c.m8773c() == null) {
            return tM8772b;
        }
        throw abstractC3569c.m8773c();
    }

    /* renamed from: b */
    public static String m9088b() {
        try {
            return C3616e.m9032b();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "getMNC encountered exception");
            return "-1";
        }
    }

    /* renamed from: c */
    public static boolean m9092c(Context context) {
        try {
            if (C3616e.m9050m() > 22) {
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
    public static boolean m9093d() {
        String strM9043g = C3616e.m9043g();
        if (!"wifi".equalsIgnoreCase(strM9043g) && !"2g".equalsIgnoreCase(strM9043g) && !"3g".equalsIgnoreCase(strM9043g) && !"4g".equalsIgnoreCase(strM9043g) && !NetworkUtil.NETWORK_CLASS_5G.equalsIgnoreCase(strM9043g)) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static Activity m9094e() {
        Object instanceField;
        try {
            Map map = (Map) ReflectHelper.getInstanceField(C3479DH.SyncMtd.currentActivityThread(), "mActivities");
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
    public static String m9095f() {
        String string = UUID.randomUUID().toString();
        try {
            string = UUID.nameUUIDFromBytes((string + System.currentTimeMillis() + Math.random()).getBytes("utf8")).toString();
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(string)) {
            return string.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        }
        return string;
    }

    /* renamed from: h */
    public static String m9097h() {
        String strM9088b = m9088b();
        try {
            if ("45412".equals(strM9088b)) {
                return "CMHK";
            }
            if (!"46000".equals(strM9088b) && !"46002".equals(strM9088b) && !"46004".equals(strM9088b) && !"46007".equals(strM9088b) && !"46008".equals(strM9088b)) {
                if (!"46001".equals(strM9088b) && !"46006".equals(strM9088b) && !"46009".equals(strM9088b)) {
                    if (!"46003".equals(strM9088b) && !"46005".equals(strM9088b)) {
                        if ("46011".equals(strM9088b)) {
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
    public static String m9098i() {
        String strM9097h = m9097h();
        if ("CMHK".equals(strM9097h)) {
            return "CMCC";
        }
        return strM9097h;
    }

    /* renamed from: k */
    public static String m9100k() {
        try {
            return ((TelephonyManager) FlySDK.getContext().getSystemService("phone")).getSimOperator();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m9101l() {
        try {
            return Data.MD5(FlySDK.getContext().getPackageManager().getPackageInfo(FlySDK.getContext().getPackageName(), 64).signatures[0].toByteArray());
        } catch (Exception e11) {
            FlyLog.getInstance().m7936w(e11);
            return null;
        }
    }

    /* renamed from: m */
    public static int m9102m() {
        int iM9086b = m9086b(FlySDK.getContext());
        String strM9043g = C3616e.m9043g();
        if (iM9086b == 1 && "wifi".equalsIgnoreCase(strM9043g)) {
            return 1;
        }
        if (iM9086b == 1 && !"none".equalsIgnoreCase(strM9043g)) {
            return 2;
        }
        if (iM9086b == 1) {
            return 3;
        }
        if (iM9086b == -1 && "wifi".equalsIgnoreCase(strM9043g)) {
            return 4;
        }
        if (iM9086b == -1 && !"none".equalsIgnoreCase(strM9043g)) {
            return 5;
        }
        if (iM9086b == -1) {
            return 6;
        }
        if (iM9086b == 0 && "wifi".equalsIgnoreCase(strM9043g)) {
            return 7;
        }
        if (iM9086b == 0 && !"none".equalsIgnoreCase(strM9043g)) {
            return 8;
        }
        return 9;
    }

    /* renamed from: a */
    public static String m9079a(int i11) {
        return i11 == 1 ? "CMCC" : i11 == 2 ? "CUCC" : i11 == 3 ? "CTCC" : "UNKNOWN";
    }

    /* renamed from: b */
    public static void m9089b(final C3616e.a<Boolean> aVar) {
        C3616e.m9034b(new C3616e.a<String>() { // from class: cn.fly.verify.util.l.2
            @Override // cn.fly.verify.util.C3616e.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(String str, Throwable th2) {
                C3616e.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResult(Boolean.valueOf("wifi".equalsIgnoreCase(str)), th2);
                }
            }
        });
    }

    /* renamed from: a */
    public static String m9080a(int i11, String str) {
        int stringRes = cn.fly.tools.utils.ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_error_msg_" + i11);
        return stringRes > 0 ? FlySDK.getContext().getString(stringRes) : str;
    }

    /* renamed from: a */
    public static String m9081a(String str, String str2) {
        int stringRes = cn.fly.tools.utils.ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_" + str);
        return stringRes > 0 ? C3625n.m9119d(stringRes) : str2;
    }

    /* renamed from: a */
    public static String m9082a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        stringWriter.getBuffer().getClass();
        return stringWriter.getBuffer().toString();
    }

    /* renamed from: a */
    public static void m9083a(ExecutorDispatcher.SafeRunnable safeRunnable) {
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
    public static void m9084a(C3616e.a<Boolean> aVar) {
        C3616e.m9030a(aVar);
    }

    /* renamed from: a */
    public static boolean m9085a(Context context) {
        return m9086b(context) == 1;
    }
}
