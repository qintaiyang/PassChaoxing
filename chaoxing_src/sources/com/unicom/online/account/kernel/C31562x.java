package com.unicom.online.account.kernel;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.umeng.analytics.pro.C30761bd;
import com.unicom.online.account.kernel.C31530af;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;
import p502d2.C32378c;

/* renamed from: com.unicom.online.account.kernel.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31562x {

    /* renamed from: a */
    C31563y f121125a;

    /* renamed from: c */
    private ExecutorService f121127c = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private ScheduledExecutorService f121126b = Executors.newScheduledThreadPool(1);

    /* renamed from: a */
    public static String m127494a(Context context, int i11) {
        String str;
        String strM127393a;
        String strM127489a;
        String strM127367b;
        try {
            String strM127372c = C31535ak.m127372c();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(System.currentTimeMillis());
            String string = sb2.toString();
            String strM127326d = C31527ac.m127326d();
            String packageName = context.getPackageName();
            String strM127329a = C31528ad.m127329a(context, C31536al.m127413g());
            String strM127387a = C31536al.m127387a();
            String strSubstring = strM127387a.substring(0, 16);
            String strSubstring2 = strM127387a.substring(16, 32);
            C31543e.m127429a().f121052c = System.currentTimeMillis();
            if (C31527ac.f120972a) {
                str = "3.1";
                strM127393a = C31553o.m127483a(C31556r.m127487a(strM127329a.getBytes("Utf-8"), strSubstring.getBytes(), strSubstring2.getBytes()));
                strM127489a = C31553o.m127483a(C31556r.m127486a(strM127387a.getBytes(), C31554p.m127485a("045C5DD4890819CEB16B0A66ED62B2FFA29B08F3CBF344A52A3A100ECB271BBEF3A9BC3743E753CA16EF238A1E55B72E95659A70425064D506B48F8EE3442786F7")));
            } else {
                str = "2.1";
                strM127393a = C31536al.m127393a(strM127329a, strSubstring, strSubstring2);
                strM127489a = C31557s.m127489a(strM127387a, "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCVc1ecjpc5k7TkabF935iQONDZ0/E5XWPVv9FEsI59XTRW0+BCMK1MODRSWMvHFrPMh9ZilnRr7qXuAKCBEynQEghmpIVvMYhFu48FAI9bKfkI5lKuQK+tc4X0+zTbNrpedNoKXK4C7dDjTETBH6prwWE9j5WsAf0gbjUbIs3FxwIDAQAB");
            }
            String strM127390a = C31527ac.f120976e.equalsIgnoreCase("sm3") ? C31536al.m127390a(context, context.getPackageName()) : C31536al.m127391a(context, context.getPackageName(), C31527ac.f120976e);
            if (C31527ac.m127320a(i11)) {
                strM127367b = C31535ak.m127367b();
                if (!TextUtils.isEmpty(strM127367b)) {
                    strM127367b = "0";
                }
            } else {
                strM127367b = "";
            }
            String strReplaceAll = (strM127390a + "\n" + strM127372c + "\n" + str + "\njson\n" + strM127367b + "\n" + packageName + "\n" + strM127393a + "\n" + strM127326d + "\n" + strM127489a + "\n" + string).replaceAll("\n", "");
            String strM127406c = C31527ac.f120972a ? C31536al.m127406c(strReplaceAll) : C31536al.m127392a(strReplaceAll);
            String strM127482a = C31553o.m127482a(strM127393a);
            String strM127482a2 = C31553o.m127482a(strM127489a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("androidMd5", strM127390a);
            jSONObject.put("apiKey", strM127372c);
            jSONObject.put(C32378c.f125370m, str);
            jSONObject.put("format", "json");
            if (C31527ac.m127320a(i11)) {
                jSONObject.put("operator", strM127367b);
            }
            jSONObject.put("packName", packageName);
            jSONObject.put("privateIp", strM127482a);
            jSONObject.put("sdkVersion", strM127326d);
            jSONObject.put("secretKey", strM127482a2);
            jSONObject.put("timeStamp", string);
            jSONObject.put("sign", strM127406c);
            return jSONObject.toString();
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: b */
    private void m127497b(Context context, int i11) throws Throwable {
        m127495a(context, i11, new InterfaceC31564z() { // from class: com.unicom.online.account.kernel.x.2
            @Override // com.unicom.online.account.kernel.InterfaceC31564z
            /* renamed from: a */
            public final void mo127500a(int i12, int i13, String str) {
                synchronized (C31562x.this) {
                    if (C31562x.this.f121125a == null) {
                        return;
                    }
                    if (i13 == 1) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            int iOptInt = jSONObject.optInt("code");
                            String strOptString = jSONObject.optString("msg");
                            String strOptString2 = jSONObject.optString("data");
                            String strOptString3 = jSONObject.optString("seq");
                            if (C31538an.m127418a(strOptString3).booleanValue()) {
                                strOptString3 = C31547i.m127450g();
                            }
                            String strM127450g = strOptString3;
                            if (iOptInt == 100) {
                                String strM127387a = C31536al.m127387a();
                                String strSubstring = strM127387a.substring(0, 16);
                                String strSubstring2 = strM127387a.substring(16, 32);
                                String str2 = C31527ac.f120972a ? new String(C31556r.m127488b(C31553o.m127484b(strOptString2), strSubstring.getBytes(), strSubstring2.getBytes())) : URLDecoder.decode(C31536al.m127400b(strOptString2, strSubstring, strSubstring2), "UTF-8");
                                if (TextUtils.isEmpty(str2)) {
                                    C31534aj.m127355a(2, "\nmsg=" + strOptString + "\ndata=" + strOptString2 + "\nseq=" + strM127450g + "\n");
                                    C31562x.this.f121125a.m127501a(i12, 410002, "返回数据异常", strOptString2, strM127450g);
                                } else {
                                    C31534aj.m127355a(2, "\nmsg=" + strOptString + "\ncontent=" + str2 + "\nseq=" + strM127450g + "\n");
                                    C31563y c31563y = C31562x.this.f121125a;
                                    try {
                                        if (c31563y.f121141a != null) {
                                            if (C31538an.m127418a(strM127450g).booleanValue()) {
                                                strM127450g = C31547i.m127450g();
                                            }
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put(AbstractC30272b.JSON_ERRORCODE, 100);
                                            jSONObject2.put("resultMsg", strOptString);
                                            jSONObject2.put("seq", strM127450g);
                                            if (TextUtils.isEmpty(str2)) {
                                                jSONObject2.put("resultData", "");
                                            } else {
                                                try {
                                                    jSONObject2.put("resultData", new JSONObject(str2));
                                                } catch (JSONException unused) {
                                                    jSONObject2.put("resultData", str2);
                                                }
                                                if (C31527ac.m127323b(i12)) {
                                                    jSONObject2.put(C30761bd.f117863b, System.currentTimeMillis() + 60000);
                                                }
                                            }
                                            c31563y.f121141a.onResult(jSONObject2.toString());
                                            c31563y.f121141a = null;
                                        }
                                    } catch (Exception e11) {
                                        C31534aj.m127356a(e11);
                                    }
                                }
                            } else {
                                if (iOptInt == -2 && !TextUtils.isEmpty(C31535ak.m127380f())) {
                                    strOptString = strOptString + "apn is " + C31535ak.m127380f();
                                }
                                String str3 = strOptString;
                                C31534aj.m127355a(2, "\nmsg=" + str3 + "\ndata=" + strOptString2 + "\nseq=" + strM127450g + "\n");
                                C31562x.this.f121125a.m127501a(i12, iOptInt, str3, strOptString2, strM127450g);
                            }
                        } catch (Exception e12) {
                            C31534aj.m127355a(2, "\nresponse=" + str + "\n");
                            C31562x.this.f121125a.m127501a(i12, 410002, "返回数据异常" + e12.getMessage(), str, "");
                        }
                    } else {
                        C31534aj.m127355a(2, "\nresponse=" + str + "\n");
                        C31562x.this.f121125a.m127501a(i12, i13, str, "", C31547i.m127450g());
                    }
                    C31562x c31562x = C31562x.this;
                    c31562x.f121125a = null;
                    C31562x.m127496a(c31562x);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m127498a(Context context, int i11, final int i12, InterfaceC31546h interfaceC31546h) throws Throwable {
        C31563y c31563y = new C31563y();
        this.f121125a = c31563y;
        c31563y.f121141a = interfaceC31546h;
        try {
            this.f121126b.schedule(new Runnable() { // from class: com.unicom.online.account.kernel.x.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (C31562x.this) {
                        try {
                            C31563y c31563y2 = C31562x.this.f121125a;
                            if (c31563y2 != null) {
                                c31563y2.m127501a(i12, 410000, "请求超时", "", C31547i.m127450g());
                                C31562x.this.f121125a = null;
                                C31534aj.m127355a(3, "end:" + System.currentTimeMillis());
                                C31562x.m127496a(C31562x.this);
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, i11, TimeUnit.MILLISECONDS);
            m127497b(context, i12);
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
    }

    /* renamed from: a */
    private void m127495a(final Context context, final int i11, final InterfaceC31564z interfaceC31564z) throws Throwable {
        int iM127398b;
        try {
            iM127398b = C31536al.m127398b(context.getApplicationContext());
            C31535ak.m127376d(iM127398b);
        } catch (Exception e11) {
            e = e11;
        }
        try {
            if (iM127398b == 1) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C31530af.m127336a().m127341a(context, new C31530af.a() { // from class: com.unicom.online.account.kernel.x.3
                    @Override // com.unicom.online.account.kernel.C31530af.a
                    /* renamed from: a */
                    public final void mo127344a(boolean z11, Object obj) throws Throwable {
                        if (!z11) {
                            interfaceC31564z.mo127500a(i11, 410003, "无法切换至数据网络");
                            return;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        C31543e.m127429a().f121051b = jCurrentTimeMillis2;
                        C31534aj.m127357a("select Data Channel cost:" + jCurrentTimeMillis2 + NBSSpanMetricUnit.Millisecond);
                        C31562x.this.m127499a(context, i11, obj, interfaceC31564z);
                    }
                });
            } else if (iM127398b != 0) {
                interfaceC31564z.mo127500a(i11, 410004, "数据网络未开启");
            } else {
                C31543e.m127429a().f121051b = 0L;
                m127499a(context, i11, (Object) null, interfaceC31564z);
            }
        } catch (Exception e12) {
            e = e12;
            Exception exc = e;
            C31534aj.m127356a(exc);
            interfaceC31564z.mo127500a(i11, 410005, "网络判断异常" + exc.getMessage());
        }
    }

    /* renamed from: a */
    public final void m127499a(final Context context, int i11, final Object obj, InterfaceC31564z interfaceC31564z) throws Throwable {
        final int i12;
        final InterfaceC31564z interfaceC31564z2;
        synchronized (this) {
            try {
                try {
                    i12 = i11;
                    interfaceC31564z2 = interfaceC31564z;
                    try {
                        this.f121127c.submit(new Runnable() { // from class: com.unicom.online.account.kernel.x.4
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public final void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    int i13 = i12;
                                    if (i13 != 2 && i13 != 3 && i13 != 4 && i13 != 5 && i13 != 24 && i13 != 25) {
                                        interfaceC31564z2.mo127500a(i13, 410009, "410009no this type");
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    String str = C31535ak.m127368b(i12) + C31532ah.m127346a(C31562x.m127494a(context, i12), "&");
                                    C31543e.m127429a().f121053d = 0;
                                    C31525aa c31525aa = new C31525aa();
                                    Context context2 = context;
                                    HashMap<String, String> map = new HashMap<>();
                                    map.put("user-agent", "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 %sSafari/533.1");
                                    map.put(DispatchConstants.NET_TYPE, "2");
                                    map.put("os", "android");
                                    map.put(HttpHeaders.ACCEPT, "*/*");
                                    String strM127316a = c31525aa.m127316a(context2, str, map, obj);
                                    if (C31535ak.m127384h() == 1) {
                                        try {
                                            C31530af.m127336a().m127343b();
                                            C31534aj.m127357a("\ncall releaseNetwork() \n");
                                        } catch (Exception e11) {
                                            C31534aj.m127356a(e11);
                                        }
                                    }
                                    if (TextUtils.isEmpty(strM127316a)) {
                                        interfaceC31564z2.mo127500a(i12, 410002, "返回数据异常");
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    } else {
                                        interfaceC31564z2.mo127500a(i12, 1, strM127316a);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                } catch (Exception e12) {
                                    C31534aj.m127356a(e12);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        });
                    } catch (Exception e11) {
                        e = e11;
                        interfaceC31564z2.mo127500a(i12, 410009, "410009" + e.getMessage());
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                i12 = i11;
                interfaceC31564z2 = interfaceC31564z;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m127496a(C31562x c31562x) {
        try {
            ScheduledExecutorService scheduledExecutorService = c31562x.f121126b;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
                c31562x.f121126b = null;
            }
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
    }
}
