package com.unicom.online.account.kernel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONObject;

/* renamed from: com.unicom.online.account.kernel.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31547i {

    /* renamed from: d */
    private static volatile C31547i f121076d;

    /* renamed from: a */
    public Context f121077a;

    /* renamed from: b */
    public String f121078b = "cuPreGetToken";

    /* renamed from: c */
    public String f121079c = "checkOk";

    /* renamed from: e */
    private ExecutorService f121080e = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public static String m127439b() {
        return C31527ac.m127326d();
    }

    /* renamed from: c */
    public static /* synthetic */ int m127442c(int i11) {
        return Math.abs(new Random().nextInt() % i11);
    }

    /* renamed from: d */
    public static String m127446d() {
        if (C31538an.m127418a(C31527ac.f120978g).booleanValue()) {
            C31527ac.f120978g = C31535ak.f121016e;
        }
        return C31527ac.f120978g;
    }

    /* renamed from: a */
    public static C31547i m127433a() {
        if (f121076d == null) {
            synchronized (C31547i.class) {
                try {
                    if (f121076d == null) {
                        f121076d = new C31547i();
                    }
                } finally {
                }
            }
        }
        return f121076d;
    }

    /* renamed from: c */
    public static void m127443c(Context context) {
        C31548j.m127459a(context);
    }

    /* renamed from: d */
    private static boolean m127447d(String str) {
        return str.equalsIgnoreCase(C31535ak.f121017f) || str.equalsIgnoreCase(C31535ak.f121018g) || str.equalsIgnoreCase(C31535ak.f121016e) || str.equalsIgnoreCase(C31535ak.f121019h);
    }

    /* renamed from: e */
    public static String m127448e() {
        return C31535ak.f121020i;
    }

    /* renamed from: b */
    public final void m127456b(String str) {
        C31533ai.m127351a(this.f121077a, str);
    }

    private C31547i() {
    }

    /* renamed from: a */
    public static String m127434a(int i11) {
        return (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 24 || i11 == 25) ? "Type".concat(String.valueOf(i11)) : "";
    }

    /* renamed from: b */
    public static boolean m127440b(int i11) {
        if (1 == i11) {
            C31527ac.m127321b(true);
            C31527ac.m127318a(true);
            C31527ac.m127324c(false);
        } else {
            C31527ac.m127321b(false);
            C31527ac.m127318a(false);
            C31527ac.m127324c(true);
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m127444c() {
        return C31527ac.m127319a();
    }

    /* renamed from: f */
    public static void m127449f() {
        C31530af.m127336a().m127343b();
    }

    /* renamed from: g */
    public static String m127450g() {
        return "seqEmpty" + System.currentTimeMillis() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + UUID.randomUUID().toString().substring(0, 6);
    }

    /* renamed from: a */
    public static String m127435a(int i11, int i12, String str, int i13, int i14, int i15, String str2) {
        return C31533ai.m127348a(i11, i12, str, i13, i14, i15, str2);
    }

    /* renamed from: b */
    public static boolean m127441b(Context context) {
        int iM127398b = C31536al.m127398b(context);
        return iM127398b == 0 || iM127398b == 1;
    }

    /* renamed from: c */
    public static boolean m127445c(String str) {
        if (m127447d(str)) {
            C31527ac.f120978g = str;
            return true;
        }
        C31527ac.f120978g = C31535ak.f121016e;
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e7, code lost:
    
        if (r1.equals("sha256") != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x010e, code lost:
    
        if (r1.equals("apikey") != false) goto L73;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m127451a(String str) throws Exception {
        if (this.f121077a == null) {
            return "sdk 未初始化, context 为空";
        }
        try {
            String lowerCase = str.toLowerCase();
            switch (lowerCase.hashCode()) {
                case -1705644026:
                    if (lowerCase.equals("testversion")) {
                        return C31527ac.m127327e();
                    }
                    throw new Exception("no info");
                case -1411271163:
                    break;
                case -1077289829:
                    if (lowerCase.equals("debuginfocosttime")) {
                        return C31536al.m127388a(3);
                    }
                    throw new Exception("no info");
                case -903629273:
                    break;
                case -202146594:
                    if (lowerCase.equals("debuginforesult")) {
                        return C31536al.m127388a(2);
                    }
                    throw new Exception("no info");
                case -197617279:
                    if (lowerCase.equals("debuginfo")) {
                        return C31536al.m127388a(0);
                    }
                    throw new Exception("no info");
                case 107902:
                    if (lowerCase.equals("md5")) {
                        Context context = this.f121077a;
                        return C31536al.m127391a(context, context.getPackageName(), str.toLowerCase());
                    }
                    throw new Exception("no info");
                case 113945:
                    if (lowerCase.equals("sm3")) {
                        if (!C31527ac.f120972a) {
                            return "sdk 未初始化支持国密";
                        }
                        Context context2 = this.f121077a;
                        return C31536al.m127390a(context2, context2.getPackageName());
                    }
                    throw new Exception("no info");
                case 3528965:
                    if (lowerCase.equals("sha1")) {
                        Context context3 = this.f121077a;
                        return C31536al.m127391a(context3, context3.getPackageName(), str.toLowerCase());
                    }
                    throw new Exception("no info");
                case 93029116:
                    if (lowerCase.equals("appid")) {
                        return C31535ak.m127372c();
                    }
                    throw new Exception("no info");
                case 667683678:
                    if (lowerCase.equals("sdkversion")) {
                        return C31527ac.m127326d();
                    }
                    throw new Exception("no info");
                case 781805572:
                    if (lowerCase.equals("deviceinfo")) {
                        return C31529ae.m127333a();
                    }
                    throw new Exception("no info");
                case 909712337:
                    if (lowerCase.equals(NewHtcHomeBadger.f139265c)) {
                        return this.f121077a.getApplicationContext().getPackageName();
                    }
                    throw new Exception("no info");
                case 1183900800:
                    if (lowerCase.equals("debuginfoall")) {
                        return C31536al.m127388a(1);
                    }
                    throw new Exception("no info");
                case 1285324646:
                    if (lowerCase.equals("bcproviderversion")) {
                        if (!C31527ac.f120972a) {
                            return "sdk 未初始化支持国密";
                        }
                        if (Security.getProvider("BC") == null) {
                            return "Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) is null";
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(Security.getProvider("BC").getVersion());
                        return sb2.toString();
                    }
                    throw new Exception("no info");
                default:
                    throw new Exception("no info");
            }
        } catch (Exception e11) {
            return "no info:" + e11.toString();
        }
    }

    /* renamed from: a */
    private static void m127436a(int i11, InterfaceC31546h interfaceC31546h, String str) {
        C31534aj.m127361c("type:" + i11 + "\nmsg:" + str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, 1);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("seq", m127450g());
            if (interfaceC31546h != null) {
                interfaceC31546h.onResult(jSONObject.toString());
            }
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
    }

    /* renamed from: a */
    public final void m127452a(Context context, int i11) {
        C31548j.m127461b(context, m127434a(i11), this.f121078b + this.f121079c);
    }

    /* renamed from: a */
    public static void m127437a(boolean z11) {
        C31534aj.m127358a(z11);
    }

    /* renamed from: a */
    public static boolean m127438a(Context context) {
        m127433a();
        C31549k.m127464b(context);
        return C31549k.m127463a(context);
    }

    /* renamed from: a */
    public final boolean m127453a(Context context, int i11, String str, String str2) {
        if (!str.equals(this.f121078b)) {
            return false;
        }
        return C31548j.m127460a(context, m127434a(i11), str + this.f121079c, str2);
    }

    /* renamed from: a */
    public final boolean m127454a(Context context, String str, String str2, boolean z11) {
        C31536al.m127402b();
        C31536al.m127411e("cuPreGetToken");
        C31536al.m127404c();
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (!TextUtils.isEmpty(C31535ak.m127372c())) {
                        C31534aj.m127361c("不可重复初始化");
                        return false;
                    }
                    C31527ac.f120974c = true;
                    C31527ac.f120972a = z11;
                    C31527ac.f120975d = true;
                    if (C31527ac.f120972a) {
                        C31534aj.m127357a(" MyApplication.enableGuoMi  ");
                    }
                    this.f121077a = context.getApplicationContext();
                    C31535ak.m127374c(str);
                    C31535ak.m127381f(C31536al.m127405c(this.f121077a));
                    Context context2 = this.f121077a;
                    String strM127415a = C31537am.m127415a(context2, "auth02");
                    if (TextUtils.isEmpty(strM127415a)) {
                        strM127415a = C31536al.m127399b(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "") + System.currentTimeMillis());
                        try {
                            SharedPreferences.Editor editorEdit = context2.getSharedPreferences("cu_auth", 0).edit();
                            editorEdit.putString("auth02", strM127415a);
                            editorEdit.commit();
                        } catch (Exception e11) {
                            C31534aj.m127356a(e11);
                        }
                    }
                    C31535ak.m127383g(strM127415a);
                    C31535ak.m127378e();
                    m127445c(new String(C31553o.m127484b("bXN2Ni53b3Ntcy5jbg==")));
                    C31525aa.f120967a = false;
                    C31525aa.f120968b = false;
                    if (C31527ac.m127322b()) {
                        try {
                            List<C31542d> listM127417b = C31537am.m127417b(this.f121077a, "DNSCache");
                            C31535ak.f121026o = listM127417b;
                            if (listM127417b.isEmpty()) {
                                C31535ak.m127364a(this.f121077a, m127446d());
                            }
                        } catch (Exception unused) {
                            C31535ak.f121026o = new ArrayList();
                        }
                        this.f121080e.submit(new Runnable() { // from class: com.unicom.online.account.kernel.i.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public final void run() throws UnknownHostException {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    C31534aj.m127357a("DNS cache size = " + C31535ak.f121026o.size() + "\n");
                                    for (int i11 = 0; i11 < C31535ak.f121026o.size(); i11++) {
                                        C31542d c31542d = C31535ak.f121026o.get(i11);
                                        InetAddress[] allByName = InetAddress.getAllByName(c31542d.f121058a);
                                        if (allByName != null && allByName.length > 0) {
                                            c31542d.f121059b = allByName[C31547i.m127442c(allByName.length)].getHostAddress();
                                            c31542d.f121060c = System.currentTimeMillis() + 259200000;
                                        }
                                        C31534aj.m127357a("DNS cache domain = " + c31542d.f121058a + "\n");
                                    }
                                    C31537am.m127416a(C31547i.this.f121077a, "DNSCache", new ArrayList(C31535ak.f121026o));
                                    C31534aj.m127357a("DNS cache refresh time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "\n");
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        });
                    }
                    C31534aj.m127357a(C31529ae.m127333a());
                    C31535ak.m127385h(Build.BRAND);
                    return true;
                }
            } catch (Exception e12) {
                C31534aj.m127356a(e12);
                return false;
            }
        }
        C31534aj.m127361c("初始化参数不能为空");
        return false;
    }

    /* renamed from: a */
    public final boolean m127455a(String str, int i11, int i12, InterfaceC31546h interfaceC31546h) {
        if (this.f121077a == null || TextUtils.isEmpty(C31535ak.m127372c()) || TextUtils.isEmpty(C31535ak.m127375d())) {
            m127436a(i12, interfaceC31546h, "sdk未初始化");
            return false;
        }
        C31536al.m127402b();
        C31536al.m127411e(str);
        C31536al.m127404c();
        C31535ak.m127373c(i11);
        return true;
    }
}
