package cn.fly.tools.p085a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3387n;
import cn.fly.commons.C3391r;
import cn.fly.commons.CSCenter;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.C3479DH;
import com.umeng.analytics.pro.C30761bd;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.tools.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3440f {

    /* renamed from: a */
    private static C3440f f5638a = null;

    /* renamed from: c */
    private static long f5639c = 0;

    /* renamed from: d */
    private static String f5640d = "not_inited";

    /* renamed from: e */
    private static String f5641e;

    /* renamed from: b */
    private InterfaceC3435a f5642b;

    /* renamed from: a */
    private static void m7459a(HashMap<String, Object> map) {
    }

    /* renamed from: c */
    private boolean m7464c() {
        return ((Integer) C3327c.m6532a("nv", 0)).intValue() == 1;
    }

    /* renamed from: d */
    private boolean m7466d() {
        return m7467e();
    }

    /* renamed from: e */
    private boolean m7467e() {
        boolean z11 = true;
        try {
            if ("cn.fly.FlySDK".equals(FlySDK.class.getName())) {
                if (C3387n.m6897a("023ac.bjcdWe*cabjAaDbibdbdbiUcKdgbjcbcjcb_dcgdQbh").equals(CSCenter.class.getName())) {
                    z11 = false;
                }
            }
        } catch (Throwable th2) {
            m7458a(th2);
        }
        m7457a("ck-cn: " + z11, new String[0]);
        return z11;
    }

    /* renamed from: b */
    public boolean m7476b(Context context) {
        return C3436b.m7296b(context);
    }

    private C3440f(Context context) {
        String str;
        String str2;
        String str3 = "1";
        String strM7468f = m7468f();
        try {
            f5639c = System.currentTimeMillis();
            f5641e = m7469g();
            boolean zM7464c = m7464c();
            boolean zM7460a = m7460a();
            boolean zM7462b = m7462b();
            boolean zM7466d = m7466d();
            boolean zIsDREnable = CSCenter.getInstance().isDREnable();
            int i11 = C3449c.m7704a(context).m7709d().mo7544ar().targetSdkVersion;
            int oSVersionIntForFly = C3479DH.SyncMtd.getOSVersionIntForFly();
            boolean zM6936e = C3391r.m6936e();
            try {
                try {
                    boolean z11 = true;
                    boolean z12 = Looper.getMainLooper() == Looper.myLooper();
                    try {
                        m7457a("inMa " + z12 + " 3nv " + zM7464c + " 3xu: " + zM7462b + ", 3xd: " + zM7460a + ", dre: " + zIsDREnable + ", obf: " + zM7466d + ", tar: " + i11 + ", api: " + oSVersionIntForFly + ", ovBklv: " + zM6936e, strM7468f, "constructor", C30761bd.f117862a);
                        if (i11 < 30 || oSVersionIntForFly < 30) {
                            m7457a("2x", new String[0]);
                            f5640d = "29nm";
                            this.f5642b = new C3441g();
                        } else {
                            m7457a("3xx", new String[0]);
                            if (!z12 && zM7464c && !zM7466d) {
                                m7457a("30nv", new String[0]);
                                this.f5642b = C3439e.m7442a();
                                f5640d = "30nv";
                            }
                            if (this.f5642b == null && zIsDREnable && zM7460a) {
                                C3436b c3436b = new C3436b();
                                if (c3436b.m7297a(context)) {
                                    m7457a("3xd", new String[0]);
                                    f5640d = "30df";
                                    this.f5642b = c3436b;
                                }
                            }
                            if (!zM7462b || zM7466d) {
                                z11 = false;
                            }
                            if (this.f5642b == null && z11) {
                                if (zM6936e) {
                                    C3438d c3438d = new C3438d();
                                    if (c3438d.m7372a(context)) {
                                        m7457a("36u", new String[0]);
                                        f5640d = "36us";
                                        this.f5642b = c3438d;
                                    }
                                } else {
                                    C3437c c3437c = new C3437c();
                                    if (c3437c.m7300a(context)) {
                                        m7457a("3xu", new String[0]);
                                        f5640d = "30us";
                                        this.f5642b = c3437c;
                                    }
                                }
                            }
                        }
                        if (this.f5642b != null) {
                            m7457a("1", strM7468f, "constructor", "inited");
                        } else {
                            m7457a("0", strM7468f, "constructor", "inited");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = "0";
                        str3 = "1";
                        str2 = "inited";
                        if (this.f5642b != null) {
                            m7457a(str3, strM7468f, "constructor", str2);
                        } else {
                            m7456a(str, th, strM7468f, "constructor", str2);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = "inited";
                    str = "0";
                    str3 = "1";
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = "inited";
                str = "0";
            }
        } catch (Throwable th5) {
            th = th5;
            str = "0";
            str2 = "inited";
        }
    }

    /* renamed from: a */
    public static synchronized C3440f m7455a(Context context) {
        try {
            if (f5638a == null && context != null) {
                f5638a = new C3440f(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5638a;
    }

    /* renamed from: c */
    private static String m7463c(Throwable th2) {
        try {
            String name = th2.getClass().getName();
            String strM7465d = m7465d(th2);
            String string = th2.getStackTrace().length > 0 ? th2.getStackTrace()[0].toString() : "";
            Throwable cause = th2;
            while (cause != null && cause.getCause() != null) {
                cause = cause.getCause();
            }
            if (cause == null || cause == th2) {
                return NLog.getStackTraceString(th2);
            }
            return name + Constants.COLON_SEPARATOR + strM7465d + "\n" + string + "\n......\nCaused by:\n" + NLog.getStackTraceString(cause);
        } catch (Throwable unused) {
            return NLog.getStackTraceString(th2);
        }
    }

    /* renamed from: d */
    private static String m7465d(Throwable th2) {
        String message = th2.getMessage();
        if (TextUtils.isEmpty(message)) {
            return "";
        }
        if (message.length() <= 200) {
            return message;
        }
        return message.substring(0, 200) + "\n[Message over limit size:200, cut!]";
    }

    /* renamed from: g */
    private String m7469g() {
        String str = "";
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            C3479DH.requester(FlySDK.getContext()).getSecurePch().request(new C3479DH.DHResponder() { // from class: cn.fly.tools.a.f.1
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                    linkedBlockingQueue.offer(dHResponse.getSecurePch());
                }
            });
            try {
                str = (String) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7925e(th2);
            }
        } catch (Throwable th3) {
            FlyLog.getInstance().m7925e(th3);
        }
        return str;
    }

    /* renamed from: b */
    public Class m7475b(String str) throws Throwable {
        InterfaceC3435a interfaceC3435a = this.f5642b;
        if (interfaceC3435a != null) {
            return interfaceC3435a.mo7295b(str);
        }
        return null;
    }

    /* renamed from: f */
    private String m7468f() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "00000000-0000-0000-0000-000000000000";
        }
    }

    /* renamed from: b */
    private boolean m7462b() {
        return ((Integer) C3327c.m6532a(C3387n.m6897a("002;bedg"), 0)).intValue() == 1;
    }

    /* renamed from: b */
    private static String m7461b(Throwable th2) {
        try {
            String strM7463c = m7463c(th2);
            if (!TextUtils.isEmpty(strM7463c)) {
                return strM7463c.substring(0, Math.min(strM7463c.length(), 512));
            }
            return "";
        } catch (Throwable th3) {
            return "lmt stack err. msg: " + th3.getMessage();
        }
    }

    /* renamed from: a */
    public <T> T m7470a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2, T t11) throws Throwable {
        String str2;
        if (this.f5642b == null) {
            return t11;
        }
        String strM7468f = m7468f();
        String str3 = "|";
        if (cls == null) {
            str2 = "|";
        } else {
            try {
                str2 = "|clz:" + cls.getName();
            } catch (Throwable unused) {
            }
        }
        try {
            String str4 = str2 + "|";
            if (obj != null) {
                str4 = str4 + "rcv:" + obj.getClass().getName();
            }
            str3 = str4 + "|mn:" + str;
        } catch (Throwable unused2) {
            str3 = str2;
        }
        try {
            m7457a("start" + str3, strM7468f, C3387n.m6897a("012<bgVc4bbbicfCd7didbejccbfcb"), "step");
            T t12 = (T) this.f5642b.mo7290a(cls, obj, str, clsArr, objArr, cls2);
            m7457a("end", strM7468f, C3387n.m6897a("012?bgVc$bbbicfId>didbejccbfcb"), "step");
            return t12;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m7472a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls, T t11) throws Throwable {
        String str3 = "|";
        if (this.f5642b == null) {
            return t11;
        }
        String strM7468f = m7468f();
        try {
            String str4 = "|cn:" + str;
            try {
                String str5 = str4 + "|";
                if (obj != null) {
                    str5 = str5 + "rcv:" + obj.getClass().getName();
                }
                str3 = str5 + "|mn:" + str2;
            } catch (Throwable unused) {
                str3 = str4;
            }
        } catch (Throwable unused2) {
        }
        try {
            m7457a("start" + str3, strM7468f, C3387n.m6897a("012+bg=c,bbbicf'dRdidbejccbfcj"), "step");
            T t12 = (T) this.f5642b.mo7292a(str, obj, str2, clsArr, objArr, cls);
            m7457a("end", strM7468f, C3387n.m6897a("012)bg?c@bbbicfTdPdidbejccbfcj"), "step");
            return t12;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m7471a(String str) throws Throwable {
        if (this.f5642b == null) {
            return null;
        }
        String strM7468f = m7468f();
        try {
            m7457a("start" + ("|cn:" + str), strM7468f, C3387n.m6897a("012cd1dedicc[c!dgIgbcad"), "step");
            T t11 = (T) this.f5642b.mo7291a(str);
            m7457a("end", strM7468f, C3387n.m6897a("012cdRdediccAc5dg[gbcad"), "step");
            return t11;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m7473a(String str, String str2, Object obj, Class<?> cls, T t11) throws Throwable {
        String str3 = "|";
        if (this.f5642b == null) {
            return t11;
        }
        String strM7468f = m7468f();
        try {
            String str4 = "|cn:" + str;
            try {
                str4 = str4 + "|fn:" + str2;
                str3 = str4 + "|";
                if (obj != null) {
                    str3 = str3 + "rcv:" + obj.getClass().getName();
                }
            } catch (Throwable unused) {
                str3 = str4;
            }
        } catch (Throwable unused2) {
        }
        try {
            m7457a("start" + str3, strM7468f, C3387n.m6897a("009>ch dgAdieabg<deYba"), "step");
            T t12 = (T) this.f5642b.mo7293a(str, str2, obj, cls);
            m7457a("end", strM7468f, C3387n.m6897a("009BchYdg;dieabg_de=ba"), "step");
            return t12;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m7474a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        if (this.f5642b == null) {
            return null;
        }
        String strM7468f = m7468f();
        try {
            m7457a("start" + ("|cn:" + str), strM7468f, C3387n.m6897a("014cd.dediccZcZdg>gbcad%bfej"), "step");
            T t11 = (T) this.f5642b.mo7294a(str, clsArr, objArr);
            m7457a("end", strM7468f, C3387n.m6897a("014cd'dediccBc(dg gbcadXbfej"), "step");
            return t11;
        } finally {
        }
    }

    /* renamed from: a */
    public static void m7457a(String str, String... strArr) {
        if (strArr != null) {
            HashMap map = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                FlyLog.getInstance().m7919d("[HH][BT] " + strArr[1] + " " + strArr[0] + " " + str, new Object[0]);
                map.put("uid", strArr[0]);
                if (length > 1) {
                    map.put("method", strArr[1]);
                }
                if (length > 2) {
                    map.put(strArr[2], str);
                }
                m7459a((HashMap<String, Object>) map);
                return;
            }
            FlyLog.getInstance().m7919d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().m7919d("[HH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public static void m7456a(String str, Throwable th2, String... strArr) {
        if (strArr != null) {
            HashMap map = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                String message = "";
                String strM7461b = th2 != null ? m7461b(th2) : "";
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[HH][BT] ");
                sb2.append(strArr[1]);
                sb2.append(" ");
                sb2.append(strArr[0]);
                sb2.append(" ");
                sb2.append(str);
                sb2.append("\nexcMsg: ");
                if (th2 != null) {
                    message = th2.getMessage();
                }
                sb2.append(message);
                sb2.append("\nexcStk: ");
                sb2.append(strM7461b);
                flyLog.m7919d(sb2.toString(), new Object[0]);
                map.put("uid", strArr[0]);
                if (length > 1) {
                    map.put("method", strArr[1]);
                }
                if (length > 2) {
                    map.put(strArr[2], str);
                }
                if (th2 != null) {
                    map.put("excClz", th2.getClass().getName());
                    map.put("excMsg", th2.getMessage());
                    map.put("excStk", strM7461b);
                }
                m7459a((HashMap<String, Object>) map);
                return;
            }
            FlyLog.getInstance().m7919d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().m7919d("[HH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public static void m7458a(Throwable th2) {
        FlyLog.getInstance().m7921d(th2, "[HH] ", new Object[0]);
    }

    /* renamed from: a */
    private boolean m7460a() {
        return ((Integer) C3327c.m6532a(C3387n.m6897a("002]bacd"), 0)).intValue() == 1;
    }
}
