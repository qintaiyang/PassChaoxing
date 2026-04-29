package cn.fly.tools.p037a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2788n;
import cn.fly.commons.C2792r;
import cn.fly.commons.CSCenter;
import cn.fly.tools.FlyLog;
import cn.fly.tools.b.c;
import cn.fly.tools.log.NLog;
import cn.fly.tools.utils.DH;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.tools.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2841f {

    /* renamed from: a */
    private static C2841f f3689a = null;

    /* renamed from: c */
    private static long f3690c = 0;

    /* renamed from: d */
    private static String f3691d = "not_inited";

    /* renamed from: e */
    private static String f3692e;

    /* renamed from: b */
    private InterfaceC2836a f3693b;

    /* renamed from: a */
    private static void m3983a(HashMap<String, Object> map) {
    }

    /* renamed from: c */
    private boolean m3988c() {
        return ((Integer) C2728c.m2953a("nv", 0)).intValue() == 1;
    }

    /* renamed from: d */
    private boolean m3990d() {
        return m3991e();
    }

    /* renamed from: e */
    private boolean m3991e() {
        boolean z = true;
        try {
            if ("cn.fly.FlySDK".equals(FlySDK.class.getName())) {
                if (C2788n.m3334a("023ac.bjcdWe*cabjAaDbibdbdbiUcKdgbjcbcjcb_dcgdQbh").equals(CSCenter.class.getName())) {
                    z = false;
                }
            }
        } catch (Throwable th) {
            m3982a(th);
        }
        m3981a("ck-cn: " + z, new String[0]);
        return z;
    }

    /* renamed from: b */
    public boolean m4000b(Context context) {
        return C2837b.m3820b(context);
    }

    private C2841f(Context context) {
        String str;
        String str2;
        String str3 = "1";
        String strM3992f = m3992f();
        try {
            f3690c = System.currentTimeMillis();
            f3692e = m3993g();
            boolean zM3988c = m3988c();
            boolean zM3984a = m3984a();
            boolean zM3986b = m3986b();
            boolean zM3990d = m3990d();
            boolean zIsDREnable = CSCenter.getInstance().isDREnable();
            int i2 = c.a(context).d().ar().targetSdkVersion;
            int oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
            boolean zM3373e = C2792r.m3373e();
            try {
                try {
                    boolean z = true;
                    boolean z2 = Looper.getMainLooper() == Looper.myLooper();
                    try {
                        m3981a("inMa " + z2 + " 3nv " + zM3988c + " 3xu: " + zM3986b + ", 3xd: " + zM3984a + ", dre: " + zIsDREnable + ", obf: " + zM3990d + ", tar: " + i2 + ", api: " + oSVersionIntForFly + ", ovBklv: " + zM3373e, strM3992f, "constructor", "env");
                        if (i2 < 30 || oSVersionIntForFly < 30) {
                            m3981a("2x", new String[0]);
                            f3691d = "29nm";
                            this.f3693b = new C2842g();
                        } else {
                            m3981a("3xx", new String[0]);
                            if (!z2 && zM3988c && !zM3990d) {
                                m3981a("30nv", new String[0]);
                                this.f3693b = C2840e.m3966a();
                                f3691d = "30nv";
                            }
                            if (this.f3693b == null && zIsDREnable && zM3984a) {
                                C2837b c2837b = new C2837b();
                                if (c2837b.m3821a(context)) {
                                    m3981a("3xd", new String[0]);
                                    f3691d = "30df";
                                    this.f3693b = c2837b;
                                }
                            }
                            if (!zM3986b || zM3990d) {
                                z = false;
                            }
                            if (this.f3693b == null && z) {
                                if (zM3373e) {
                                    C2839d c2839d = new C2839d();
                                    if (c2839d.m3896a(context)) {
                                        m3981a("36u", new String[0]);
                                        f3691d = "36us";
                                        this.f3693b = c2839d;
                                    }
                                } else {
                                    C2838c c2838c = new C2838c();
                                    if (c2838c.m3824a(context)) {
                                        m3981a("3xu", new String[0]);
                                        f3691d = "30us";
                                        this.f3693b = c2838c;
                                    }
                                }
                            }
                        }
                        if (this.f3693b != null) {
                            m3981a("1", strM3992f, "constructor", "inited");
                        } else {
                            m3981a("0", strM3992f, "constructor", "inited");
                        }
                    } catch (Throwable th) {
                        th = th;
                        str = "0";
                        str3 = "1";
                        str2 = "inited";
                        if (this.f3693b != null) {
                            m3981a(str3, strM3992f, "constructor", str2);
                        } else {
                            m3980a(str, th, strM3992f, "constructor", str2);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = "inited";
                    str = "0";
                    str3 = "1";
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = "inited";
                str = "0";
            }
        } catch (Throwable th4) {
            th = th4;
            str = "0";
            str2 = "inited";
        }
    }

    /* renamed from: a */
    public static synchronized C2841f m3979a(Context context) {
        try {
            if (f3689a == null && context != null) {
                f3689a = new C2841f(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3689a;
    }

    /* renamed from: c */
    private static String m3987c(Throwable th) {
        try {
            String name = th.getClass().getName();
            String strM3989d = m3989d(th);
            String string = th.getStackTrace().length > 0 ? th.getStackTrace()[0].toString() : "";
            Throwable cause = th;
            while (cause != null && cause.getCause() != null) {
                cause = cause.getCause();
            }
            if (cause == null || cause == th) {
                return NLog.getStackTraceString(th);
            }
            return name + ":" + strM3989d + "\n" + string + "\n......\nCaused by:\n" + NLog.getStackTraceString(cause);
        } catch (Throwable unused) {
            return NLog.getStackTraceString(th);
        }
    }

    /* renamed from: d */
    private static String m3989d(Throwable th) {
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return "";
        }
        if (message.length() <= 200) {
            return message;
        }
        return message.substring(0, 200) + "\n[Message over limit size:200, cut!]";
    }

    /* renamed from: g */
    private String m3993g() {
        String str = "";
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            DH.requester(FlySDK.getContext()).getSecurePch().request(new DH.DHResponder() { // from class: cn.fly.tools.a.f.1
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    linkedBlockingQueue.offer(dHResponse.getSecurePch());
                }
            });
            try {
                str = (String) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                FlyLog.getInstance().e(th);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().e(th2);
        }
        return str;
    }

    /* renamed from: b */
    public Class m3999b(String str) throws Throwable {
        InterfaceC2836a interfaceC2836a = this.f3693b;
        if (interfaceC2836a != null) {
            return interfaceC2836a.mo3819b(str);
        }
        return null;
    }

    /* renamed from: f */
    private String m3992f() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "00000000-0000-0000-0000-000000000000";
        }
    }

    /* renamed from: b */
    private boolean m3986b() {
        return ((Integer) C2728c.m2953a(C2788n.m3334a("002;bedg"), 0)).intValue() == 1;
    }

    /* renamed from: b */
    private static String m3985b(Throwable th) {
        try {
            String strM3987c = m3987c(th);
            if (!TextUtils.isEmpty(strM3987c)) {
                return strM3987c.substring(0, Math.min(strM3987c.length(), 512));
            }
            return "";
        } catch (Throwable th2) {
            return "lmt stack err. msg: " + th2.getMessage();
        }
    }

    /* renamed from: a */
    public <T> T m3994a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2, T t2) throws Throwable {
        String str2;
        if (this.f3693b == null) {
            return t2;
        }
        String strM3992f = m3992f();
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
            m3981a("start" + str3, strM3992f, C2788n.m3334a("012<bgVc4bbbicfCd7didbejccbfcb"), "step");
            T t3 = (T) this.f3693b.mo3814a(cls, obj, str, clsArr, objArr, cls2);
            m3981a("end", strM3992f, C2788n.m3334a("012?bgVc$bbbicfId>didbejccbfcb"), "step");
            return t3;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m3996a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls, T t2) throws Throwable {
        String str3 = "|";
        if (this.f3693b == null) {
            return t2;
        }
        String strM3992f = m3992f();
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
            m3981a("start" + str3, strM3992f, C2788n.m3334a("012+bg=c,bbbicf'dRdidbejccbfcj"), "step");
            T t3 = (T) this.f3693b.mo3816a(str, obj, str2, clsArr, objArr, cls);
            m3981a("end", strM3992f, C2788n.m3334a("012)bg?c@bbbicfTdPdidbejccbfcj"), "step");
            return t3;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m3995a(String str) throws Throwable {
        if (this.f3693b == null) {
            return null;
        }
        String strM3992f = m3992f();
        try {
            m3981a("start" + ("|cn:" + str), strM3992f, C2788n.m3334a("012cd1dedicc[c!dgIgbcad"), "step");
            T t2 = (T) this.f3693b.mo3815a(str);
            m3981a("end", strM3992f, C2788n.m3334a("012cdRdediccAc5dg[gbcad"), "step");
            return t2;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m3997a(String str, String str2, Object obj, Class<?> cls, T t2) throws Throwable {
        String str3 = "|";
        if (this.f3693b == null) {
            return t2;
        }
        String strM3992f = m3992f();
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
            m3981a("start" + str3, strM3992f, C2788n.m3334a("009>ch dgAdieabg<deYba"), "step");
            T t3 = (T) this.f3693b.mo3817a(str, str2, obj, cls);
            m3981a("end", strM3992f, C2788n.m3334a("009BchYdg;dieabg_de=ba"), "step");
            return t3;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m3998a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        if (this.f3693b == null) {
            return null;
        }
        String strM3992f = m3992f();
        try {
            m3981a("start" + ("|cn:" + str), strM3992f, C2788n.m3334a("014cd.dediccZcZdg>gbcad%bfej"), "step");
            T t2 = (T) this.f3693b.mo3818a(str, clsArr, objArr);
            m3981a("end", strM3992f, C2788n.m3334a("014cd'dediccBc(dg gbcadXbfej"), "step");
            return t2;
        } finally {
        }
    }

    /* renamed from: a */
    public static void m3981a(String str, String... strArr) {
        if (strArr != null) {
            HashMap map = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                FlyLog.getInstance().d("[HH][BT] " + strArr[1] + " " + strArr[0] + " " + str, new Object[0]);
                map.put("uid", strArr[0]);
                if (length > 1) {
                    map.put("method", strArr[1]);
                }
                if (length > 2) {
                    map.put(strArr[2], str);
                }
                m3983a((HashMap<String, Object>) map);
                return;
            }
            FlyLog.getInstance().d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().d("[HH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public static void m3980a(String str, Throwable th, String... strArr) {
        if (strArr != null) {
            HashMap map = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                String message = "";
                String strM3985b = th != null ? m3985b(th) : "";
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append("[HH][BT] ");
                sb.append(strArr[1]);
                sb.append(" ");
                sb.append(strArr[0]);
                sb.append(" ");
                sb.append(str);
                sb.append("\nexcMsg: ");
                if (th != null) {
                    message = th.getMessage();
                }
                sb.append(message);
                sb.append("\nexcStk: ");
                sb.append(strM3985b);
                flyLog.d(sb.toString(), new Object[0]);
                map.put("uid", strArr[0]);
                if (length > 1) {
                    map.put("method", strArr[1]);
                }
                if (length > 2) {
                    map.put(strArr[2], str);
                }
                if (th != null) {
                    map.put("excClz", th.getClass().getName());
                    map.put("excMsg", th.getMessage());
                    map.put("excStk", strM3985b);
                }
                m3983a((HashMap<String, Object>) map);
                return;
            }
            FlyLog.getInstance().d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().d("[HH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public static void m3982a(Throwable th) {
        FlyLog.getInstance().d(th, "[HH] ", new Object[0]);
    }

    /* renamed from: a */
    private boolean m3984a() {
        return ((Integer) C2728c.m2953a(C2788n.m3334a("002]bacd"), 0)).intValue() == 1;
    }
}
