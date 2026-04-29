package cn.fly.tools.p052a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2871n;
import cn.fly.commons.C2875r;
import cn.fly.commons.CSCenter;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.utils.C2963DH;
import com.arthenica.ffmpegkit.C4023g;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import p234i2.AbstractC6021e;

/* renamed from: cn.fly.tools.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2924f {

    /* renamed from: a */
    private static C2924f f3931a = null;

    /* renamed from: c */
    private static long f3932c = 0;

    /* renamed from: d */
    private static String f3933d = "not_inited";

    /* renamed from: e */
    private static String f3934e;

    /* renamed from: b */
    private InterfaceC2919a f3935b;

    /* renamed from: a */
    private static void m4168a(HashMap<String, Object> map) {
    }

    /* renamed from: c */
    private boolean m4173c() {
        return ((Integer) C2811c.m3241a("nv", 0)).intValue() == 1;
    }

    /* renamed from: d */
    private boolean m4175d() {
        return m4176e();
    }

    /* renamed from: e */
    private boolean m4176e() {
        boolean z9 = true;
        try {
            if ("cn.fly.FlySDK".equals(FlySDK.class.getName())) {
                if (C2871n.m3606a("023ac.bjcdWe*cabjAaDbibdbdbiUcKdgbjcbcjcb_dcgdQbh").equals(CSCenter.class.getName())) {
                    z9 = false;
                }
            }
        } catch (Throwable th) {
            m4167a(th);
        }
        m4166a("ck-cn: " + z9, new String[0]);
        return z9;
    }

    /* renamed from: b */
    public boolean m4185b(Context context) {
        return C2920b.m4005b(context);
    }

    private C2924f(Context context) {
        String str;
        String str2;
        String str3 = "1";
        String strM4177f = m4177f();
        try {
            f3932c = System.currentTimeMillis();
            f3934e = m4178g();
            boolean zM4173c = m4173c();
            boolean zM4169a = m4169a();
            boolean zM4171b = m4171b();
            boolean zM4175d = m4175d();
            boolean zIsDREnable = CSCenter.getInstance().isDREnable();
            int i9 = C2933c.m4413a(context).m4418d().mo4253ar().targetSdkVersion;
            int oSVersionIntForFly = C2963DH.SyncMtd.getOSVersionIntForFly();
            boolean zM3645e = C2875r.m3645e();
            try {
                try {
                    boolean z9 = true;
                    boolean z10 = Looper.getMainLooper() == Looper.myLooper();
                    try {
                        m4166a("inMa " + z10 + " 3nv " + zM4173c + " 3xu: " + zM4171b + ", 3xd: " + zM4169a + ", dre: " + zIsDREnable + ", obf: " + zM4175d + ", tar: " + i9 + ", api: " + oSVersionIntForFly + ", ovBklv: " + zM3645e, strM4177f, "constructor", "env");
                        if (i9 < 30 || oSVersionIntForFly < 30) {
                            m4166a("2x", new String[0]);
                            f3933d = "29nm";
                            this.f3935b = new C2925g();
                        } else {
                            m4166a("3xx", new String[0]);
                            if (!z10 && zM4173c && !zM4175d) {
                                m4166a("30nv", new String[0]);
                                this.f3935b = C2923e.m4151a();
                                f3933d = "30nv";
                            }
                            if (this.f3935b == null && zIsDREnable && zM4169a) {
                                C2920b c2920b = new C2920b();
                                if (c2920b.m4006a(context)) {
                                    m4166a("3xd", new String[0]);
                                    f3933d = "30df";
                                    this.f3935b = c2920b;
                                }
                            }
                            if (!zM4171b || zM4175d) {
                                z9 = false;
                            }
                            if (this.f3935b == null && z9) {
                                if (zM3645e) {
                                    C2922d c2922d = new C2922d();
                                    if (c2922d.m4081a(context)) {
                                        m4166a("36u", new String[0]);
                                        f3933d = "36us";
                                        this.f3935b = c2922d;
                                    }
                                } else {
                                    C2921c c2921c = new C2921c();
                                    if (c2921c.m4009a(context)) {
                                        m4166a("3xu", new String[0]);
                                        f3933d = "30us";
                                        this.f3935b = c2921c;
                                    }
                                }
                            }
                        }
                        if (this.f3935b != null) {
                            m4166a("1", strM4177f, "constructor", "inited");
                        } else {
                            m4166a("0", strM4177f, "constructor", "inited");
                        }
                    } catch (Throwable th) {
                        th = th;
                        str = "0";
                        str3 = "1";
                        str2 = "inited";
                        if (this.f3935b != null) {
                            m4166a(str3, strM4177f, "constructor", str2);
                        } else {
                            m4165a(str, th, strM4177f, "constructor", str2);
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
    public static synchronized C2924f m4164a(Context context) {
        try {
            if (f3931a == null && context != null) {
                f3931a = new C2924f(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3931a;
    }

    /* renamed from: c */
    private static String m4172c(Throwable th) {
        try {
            String name = th.getClass().getName();
            String strM4174d = m4174d(th);
            String string = th.getStackTrace().length > 0 ? th.getStackTrace()[0].toString() : "";
            Throwable cause = th;
            while (cause != null && cause.getCause() != null) {
                cause = cause.getCause();
            }
            if (cause == null || cause == th) {
                return NLog.getStackTraceString(th);
            }
            return name + ":" + strM4174d + "\n" + string + "\n......\nCaused by:\n" + NLog.getStackTraceString(cause);
        } catch (Throwable unused) {
            return NLog.getStackTraceString(th);
        }
    }

    /* renamed from: d */
    private static String m4174d(Throwable th) {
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
    private String m4178g() {
        String str = "";
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            C2963DH.requester(FlySDK.getContext()).getSecurePch().request(new C2963DH.DHResponder() { // from class: cn.fly.tools.a.f.1
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                    linkedBlockingQueue.offer(dHResponse.getSecurePch());
                }
            });
            try {
                str = (String) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                FlyLog.getInstance().m4634e(th);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m4634e(th2);
        }
        return str;
    }

    /* renamed from: b */
    public Class m4184b(String str) throws Throwable {
        InterfaceC2919a interfaceC2919a = this.f3935b;
        if (interfaceC2919a != null) {
            return interfaceC2919a.mo4004b(str);
        }
        return null;
    }

    /* renamed from: f */
    private String m4177f() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "00000000-0000-0000-0000-000000000000";
        }
    }

    /* renamed from: b */
    private boolean m4171b() {
        return ((Integer) C2811c.m3241a(C2871n.m3606a("002;bedg"), 0)).intValue() == 1;
    }

    /* renamed from: b */
    private static String m4170b(Throwable th) {
        try {
            String strM4172c = m4172c(th);
            if (!TextUtils.isEmpty(strM4172c)) {
                return strM4172c.substring(0, Math.min(strM4172c.length(), 512));
            }
            return "";
        } catch (Throwable th2) {
            return "lmt stack err. msg: " + th2.getMessage();
        }
    }

    /* renamed from: a */
    public <T> T m4179a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2, T t9) throws Throwable {
        String str2;
        if (this.f3935b == null) {
            return t9;
        }
        String strM4177f = m4177f();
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
            m4166a(C4023g.f8162d + str3, strM4177f, C2871n.m3606a("012<bgVc4bbbicfCd7didbejccbfcb"), "step");
            T t10 = (T) this.f3935b.mo3999a(cls, obj, str, clsArr, objArr, cls2);
            m4166a(C4023g.f8164f, strM4177f, C2871n.m3606a("012?bgVc$bbbicfId>didbejccbfcb"), "step");
            return t10;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m4181a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls, T t9) throws Throwable {
        String str3 = "|";
        if (this.f3935b == null) {
            return t9;
        }
        String strM4177f = m4177f();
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
            m4166a(C4023g.f8162d + str3, strM4177f, C2871n.m3606a("012+bg=c,bbbicf'dRdidbejccbfcj"), "step");
            T t10 = (T) this.f3935b.mo4001a(str, obj, str2, clsArr, objArr, cls);
            m4166a(C4023g.f8164f, strM4177f, C2871n.m3606a("012)bg?c@bbbicfTdPdidbejccbfcj"), "step");
            return t10;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m4180a(String str) throws Throwable {
        if (this.f3935b == null) {
            return null;
        }
        String strM4177f = m4177f();
        try {
            m4166a(C4023g.f8162d + ("|cn:" + str), strM4177f, C2871n.m3606a("012cd1dedicc[c!dgIgbcad"), "step");
            T t9 = (T) this.f3935b.mo4000a(str);
            m4166a(C4023g.f8164f, strM4177f, C2871n.m3606a("012cdRdediccAc5dg[gbcad"), "step");
            return t9;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m4182a(String str, String str2, Object obj, Class<?> cls, T t9) throws Throwable {
        String str3 = "|";
        if (this.f3935b == null) {
            return t9;
        }
        String strM4177f = m4177f();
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
            m4166a(C4023g.f8162d + str3, strM4177f, C2871n.m3606a("009>ch dgAdieabg<deYba"), "step");
            T t10 = (T) this.f3935b.mo4002a(str, str2, obj, cls);
            m4166a(C4023g.f8164f, strM4177f, C2871n.m3606a("009BchYdg;dieabg_de=ba"), "step");
            return t10;
        } finally {
        }
    }

    /* renamed from: a */
    public <T> T m4183a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        if (this.f3935b == null) {
            return null;
        }
        String strM4177f = m4177f();
        try {
            m4166a(C4023g.f8162d + ("|cn:" + str), strM4177f, C2871n.m3606a("014cd.dediccZcZdg>gbcad%bfej"), "step");
            T t9 = (T) this.f3935b.mo4003a(str, clsArr, objArr);
            m4166a(C4023g.f8164f, strM4177f, C2871n.m3606a("014cd'dediccBc(dg gbcadXbfej"), "step");
            return t9;
        } finally {
        }
    }

    /* renamed from: a */
    public static void m4166a(String str, String... strArr) {
        if (strArr != null) {
            HashMap map = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                FlyLog.getInstance().m4628d("[HH][BT] " + strArr[1] + " " + strArr[0] + " " + str, new Object[0]);
                map.put("uid", strArr[0]);
                if (length > 1) {
                    map.put(AbstractC6021e.f18743s, strArr[1]);
                }
                if (length > 2) {
                    map.put(strArr[2], str);
                }
                m4168a((HashMap<String, Object>) map);
                return;
            }
            FlyLog.getInstance().m4628d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().m4628d("[HH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public static void m4165a(String str, Throwable th, String... strArr) {
        if (strArr != null) {
            HashMap map = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                String message = "";
                String strM4170b = th != null ? m4170b(th) : "";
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
                sb.append(strM4170b);
                flyLog.m4628d(sb.toString(), new Object[0]);
                map.put("uid", strArr[0]);
                if (length > 1) {
                    map.put(AbstractC6021e.f18743s, strArr[1]);
                }
                if (length > 2) {
                    map.put(strArr[2], str);
                }
                if (th != null) {
                    map.put("excClz", th.getClass().getName());
                    map.put("excMsg", th.getMessage());
                    map.put("excStk", strM4170b);
                }
                m4168a((HashMap<String, Object>) map);
                return;
            }
            FlyLog.getInstance().m4628d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().m4628d("[HH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public static void m4167a(Throwable th) {
        FlyLog.getInstance().m4630d(th, "[HH] ", new Object[0]);
    }

    /* renamed from: a */
    private boolean m4169a() {
        return ((Integer) C2811c.m3241a(C2871n.m3606a("002]bacd"), 0)).intValue() == 1;
    }
}
