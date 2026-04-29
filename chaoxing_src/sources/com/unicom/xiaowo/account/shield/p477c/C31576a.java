package com.unicom.xiaowo.account.shield.p477c;

import android.content.Context;
import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.unicom.xiaowo.account.shield.p475a.C31571a;
import com.unicom.xiaowo.account.shield.p475a.C31572b;
import com.unicom.xiaowo.account.shield.p478d.C31580b;
import com.unicom.xiaowo.account.shield.p478d.InterfaceC31579a;
import com.unicom.xiaowo.account.shield.p479e.C31584c;
import com.unicom.xiaowo.account.shield.p479e.C31586e;
import com.unicom.xiaowo.account.shield.p479e.C31589h;
import com.unicom.xiaowo.account.shield.p479e.C31591j;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p886qi.C39290b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31576a {

    /* renamed from: c */
    private C31577b f121151c;

    /* renamed from: d */
    private String f121152d;

    /* renamed from: b */
    private ExecutorService f121150b = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    private ScheduledExecutorService f121149a = Executors.newScheduledThreadPool(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.unicom.xiaowo.account.shield.c.a$a */
    public interface a {
        /* renamed from: a */
        void mo127524a(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public HashMap<String, String> m127516b() {
        HashMap<String, String> map = new HashMap<>();
        map.put(Constants.KEY_MODEL, Build.MODEL);
        map.put("system", Build.VERSION.RELEASE);
        map.put("woodcock", C31589h.m127580i());
        return map;
    }

    public void finalize() {
        ScheduledExecutorService scheduledExecutorService = this.f121149a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f121149a = null;
        }
        ExecutorService executorService = this.f121150b;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f121150b = null;
        }
        this.f121151c = null;
        this.f121152d = null;
    }

    /* renamed from: a */
    public void m127520a(Context context, int i11, int i12, a aVar) {
        this.f121151c = new C31577b(aVar);
        try {
            m127512a();
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
            this.f121149a = scheduledExecutorServiceNewScheduledThreadPool;
            scheduledExecutorServiceNewScheduledThreadPool.schedule(new Runnable() { // from class: com.unicom.xiaowo.account.shield.c.a.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (C31576a.this) {
                        try {
                            if (C31576a.this.f121151c != null) {
                                C31576a.this.f121151c.m127525a(10000, "请求超时");
                                C31576a.this.f121151c = null;
                                C31576a.this.m127512a();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, i11, TimeUnit.MILLISECONDS);
            m127513a(context, i12);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m127512a() {
        try {
            ScheduledExecutorService scheduledExecutorService = this.f121149a;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
                this.f121149a = null;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m127513a(Context context, int i11) {
        this.f121152d = C31571a.m127502a();
        m127521a(context, i11, new InterfaceC31579a() { // from class: com.unicom.xiaowo.account.shield.c.a.2
            @Override // com.unicom.xiaowo.account.shield.p478d.InterfaceC31579a
            /* renamed from: a */
            public void mo127522a(int i12, String str) {
                synchronized (C31576a.this) {
                    if (C31576a.this.f121151c == null) {
                        return;
                    }
                    if (i12 == 0) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            int iOptInt = jSONObject.optInt("code");
                            String strOptString = jSONObject.optString("msg");
                            String strOptString2 = jSONObject.optString("data");
                            if (iOptInt == 0) {
                                String strDecode = URLDecoder.decode(C31571a.m127503a(strOptString2, C31576a.this.f121152d), "UTF-8");
                                if (C31576a.this.f121151c != null) {
                                    C31576a.this.f121151c.m127527a(strOptString, strDecode);
                                }
                            } else if (C31576a.this.f121151c != null) {
                                C31576a.this.f121151c.m127526a(iOptInt, strOptString, strOptString2);
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            if (C31576a.this.f121151c != null) {
                                C31576a.this.f121151c.m127526a(10002, "异常" + e11.getMessage(), str);
                            }
                        }
                    } else if (C31576a.this.f121151c != null) {
                        C31576a.this.f121151c.m127525a(i12, str);
                    }
                    C31576a.this.f121151c = null;
                    C31576a.this.m127512a();
                }
            }
        });
    }

    /* renamed from: a */
    private String m127511a(Context context, int i11, String str) {
        String str2;
        try {
            String packageName = context.getPackageName();
            String strM127599b = C31591j.m127599b(context, context.getPackageName());
            if (packageName == null) {
                packageName = "";
            }
            if (strM127599b == null) {
                strM127599b = "";
            }
            String strM127563a = C31589h.m127563a();
            if (i11 == 2) {
                str2 = "";
            } else {
                str2 = "1";
            }
            String str3 = "" + System.currentTimeMillis();
            String strM127505a = C31572b.m127505a(C31591j.m127602c(context).getBytes());
            String strM127603d = C31591j.m127603d(str);
            String strM127593a = C31591j.m127593a(str2 + strM127563a + "30100jsonp" + strM127505a + strM127603d + packageName + strM127599b + str3 + "5.2.0AR002B1125" + C31589h.m127566b());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.tencent.connect.common.Constants.PARAM_CLIENT_ID, strM127563a);
            jSONObject.put("client_type", "30100");
            jSONObject.put("format", C31572b.m127504a("jsonp"));
            jSONObject.put("version", C31572b.m127504a("5.2.0AR002B1125"));
            if (i11 != 2) {
                jSONObject.put("business_type", C31572b.m127504a(str2));
            }
            jSONObject.put("packname", C31572b.m127504a(packageName));
            jSONObject.put("packsign", C31572b.m127504a(strM127599b));
            jSONObject.put("timeStamp", C31572b.m127504a(str3));
            jSONObject.put("key", C31572b.m127504a(strM127603d));
            jSONObject.put("fp", C31572b.m127504a(strM127505a));
            jSONObject.put("sign", C31572b.m127504a(strM127593a));
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m127514a(Context context, int i11, String str, final Network network, final InterfaceC31579a interfaceC31579a) {
        synchronized (this) {
            if (this.f121150b == null || this.f121151c == null) {
                return;
            }
            try {
                final String str2 = str + C31586e.m127557a(m127511a(context, i11, this.f121152d), "&");
                this.f121150b.submit(new Runnable() { // from class: com.unicom.xiaowo.account.shield.c.a.3
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        String strM127538a;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            strM127538a = new C31580b().m127538a(str2, C31576a.this.m127516b(), network);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (TextUtils.isEmpty(strM127538a)) {
                            interfaceC31579a.mo127522a(C39290b.f142888z, "网络请求响应为空");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } else {
                            interfaceC31579a.mo127522a(0, strM127538a);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                });
            } catch (Exception e11) {
                interfaceC31579a.mo127522a(10009, "10009" + e11.getMessage());
            }
        }
    }

    /* renamed from: a */
    public void m127521a(final Context context, final int i11, final InterfaceC31579a interfaceC31579a) {
        InterfaceC31579a interfaceC31579a2;
        Exception exc;
        try {
            int iM127592a = C31591j.m127592a(context.getApplicationContext());
            C31589h.m127567b(iM127592a);
            if (iM127592a == 1) {
                try {
                    C31584c.m127548a().m127554a(context, "https://opencloud.wostore.cn/openapi/netauth/precheck/wp?", new C31584c.a() { // from class: com.unicom.xiaowo.account.shield.c.a.4
                        @Override // com.unicom.xiaowo.account.shield.p479e.C31584c.a
                        /* renamed from: a */
                        public void mo127523a(boolean z11, Network network) {
                            if (C31576a.this.f121151c == null) {
                                return;
                            }
                            if (z11) {
                                C31576a.this.m127514a(context, i11, "https://opencloud.wostore.cn/openapi/netauth/precheck/wp?", network, interfaceC31579a);
                            } else {
                                interfaceC31579a.mo127522a(10003, "无法切换至数据网络");
                            }
                        }
                    });
                    return;
                } catch (Exception e11) {
                    exc = e11;
                    interfaceC31579a2 = interfaceC31579a;
                    exc.printStackTrace();
                    interfaceC31579a2.mo127522a(10005, "网络判断异常" + exc.getMessage());
                }
            }
            try {
                if (iM127592a == 0) {
                    m127514a(context, i11, "https://opencloud.wostore.cn/openapi/netauth/precheck/wp?", null, interfaceC31579a);
                } else {
                    interfaceC31579a.mo127522a(10004, "数据网络未开启");
                }
            } catch (Exception e12) {
                e = e12;
                exc = e;
                exc.printStackTrace();
                interfaceC31579a2.mo127522a(10005, "网络判断异常" + exc.getMessage());
            }
        } catch (Exception e13) {
            e = e13;
            interfaceC31579a2 = interfaceC31579a;
        }
    }
}
