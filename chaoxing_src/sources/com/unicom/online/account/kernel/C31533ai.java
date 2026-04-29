package com.unicom.online.account.kernel;

import android.content.Context;
import android.util.Log;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import org.json.JSONObject;

/* renamed from: com.unicom.online.account.kernel.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31533ai {

    /* renamed from: a */
    private static ExecutorService f120995a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static ExecutorService f120996b = Executors.newCachedThreadPool();

    /* renamed from: a */
    public static String m127348a(int i11, int i12, String str, int i13, int i14, int i15, String str2) {
        if (!C31527ac.m127319a()) {
            return "";
        }
        if (C31538an.m127418a(str).booleanValue()) {
            str = C31547i.m127450g();
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("result", Integer.valueOf(i11));
            linkedHashMap.put("type", Integer.valueOf(i12));
            linkedHashMap.put("os", 1);
            linkedHashMap.put("apiKey", C31535ak.m127372c());
            linkedHashMap.put("seq", str);
            linkedHashMap.put("ret_code", Integer.valueOf(i13));
            linkedHashMap.put("sdk_v", C31527ac.m127326d());
            linkedHashMap.put("setTime", Integer.valueOf(i14));
            linkedHashMap.put(DispatchConstants.NET_TYPE, Integer.valueOf(C31535ak.m127362a()));
            linkedHashMap.put("access_process", new LinkedHashMap<String, Object>() { // from class: com.unicom.online.account.kernel.ai.3
                {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C31543e.m127429a().f121050a);
                    put("ifProtal", sb2.toString());
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(C31543e.m127429a().f121052c);
                    put("InitTime", sb3.toString());
                    put("forcedTime", "1");
                    if (C31543e.m127429a().f121054e != null) {
                        put("step1", C31543e.m127429a().f121054e.m127430a());
                    }
                    if (C31543e.m127429a().f121055f != null) {
                        put("step2", C31543e.m127429a().f121055f.m127430a());
                    }
                    if (C31543e.m127429a().f121056g != null) {
                        put("step3", C31543e.m127429a().f121056g.m127430a());
                    }
                    if (C31543e.m127429a().f121057h != null) {
                        put("step4", C31543e.m127429a().f121057h.m127430a());
                    }
                }
            });
            linkedHashMap.put("err_info", new LinkedHashMap<String, Object>(i15, str2) { // from class: com.unicom.online.account.kernel.ai.4

                /* renamed from: a */
                final /* synthetic */ int f121001a;

                /* renamed from: b */
                final /* synthetic */ String f121002b;

                {
                    this.f121001a = i15;
                    this.f121002b = str2;
                    put("err_code", Integer.valueOf(i15));
                    put("err_msg", str2);
                }
            });
            return new JSONObject((Map) linkedHashMap).toString();
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: a */
    private static String m127350a(TreeMap<String, Object> treeMap) throws Exception {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && C31538an.m127419b(key).booleanValue()) {
                    String strEncode = URLEncoder.encode(value.toString(), "UTF-8");
                    sb2.append(key);
                    sb2.append("=");
                    sb2.append(strEncode);
                    sb2.append("&");
                }
            }
            sb2.deleteCharAt(sb2.length() - 1);
            return sb2.toString();
        } catch (Exception e11) {
            Log.e("TAG", "getURLParames: " + e11.getMessage());
            throw new Exception("http请求参数出错");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m127352b(String str) {
        try {
            String strM127375d = C31535ak.m127375d();
            String strM127393a = C31536al.m127393a(str, strM127375d.substring(0, 16), strM127375d.substring(16, 32));
            String strM127489a = C31557s.m127489a(strM127375d, "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCqlsahFVMRr61qP/zUqXJlhwhEAR6ynO9ldpawnABDwDiHDymSzsSyyHKE2mS3178d0gGJ5v0TnpNh3+IiOQknpRUvAvXeA9P8DkCNBZBSwCEHo74xQ1+TLMk7f0Qn45GfMipLO0ryYCR4Xg4zE8TubqJ2oyy9pi/QoBdtjx+vJwIDAQAB");
            String strM127399b = C31536al.m127399b(C31535ak.f121022k + "?params=" + strM127393a + "&paramsKey=" + strM127489a);
            TreeMap treeMap = new TreeMap();
            HashMap map = new HashMap(16);
            treeMap.put("params", strM127393a);
            treeMap.put("paramsKey", strM127489a);
            treeMap.put("sign", strM127399b);
            map.put("sign", strM127399b);
            map.put("api-protocol", "1.1");
            try {
                return m127350a((TreeMap<String, Object>) treeMap);
            } catch (Exception e11) {
                C31534aj.m127356a(e11);
                return "";
            }
        } catch (Exception e12) {
            C31534aj.m127356a(e12);
            Log.d("TAG", "run: " + e12.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static void m127351a(final Context context, final String str) {
        if (C31527ac.m127319a()) {
            final C31539ao c31539ao = new C31539ao();
            FutureTask futureTask = new FutureTask(new Runnable() { // from class: com.unicom.online.account.kernel.ai.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    String str2;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    String strM127352b = C31533ai.m127352b(str);
                    if (C31538an.m127419b(strM127352b).booleanValue()) {
                        String str3 = "https://" + C31535ak.f121021j + C31535ak.f121022k;
                        C31539ao c31539ao2 = c31539ao;
                        new C31525aa();
                        c31539ao2.f121041a = C31525aa.m127314a(str3, strM127352b);
                        c31539ao.f121042b = strM127352b;
                        str2 = "日志管理回复:" + c31539ao.f121041a;
                    } else {
                        str2 = "日志数据-上传异常:";
                    }
                    C31534aj.m127357a(str2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, c31539ao);
            try {
                f120995a.execute(futureTask);
                C31539ao c31539ao2 = (C31539ao) futureTask.get();
                if (c31539ao2.f121041a.contains("\"code\":0")) {
                    f120996b.execute(new FutureTask(new Runnable() { // from class: com.unicom.online.account.kernel.ai.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public final void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            String strM127465a = C31550l.m127465a(context);
                            if (strM127465a == null) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            String str2 = "https://" + C31535ak.f121021j + C31535ak.f121022k;
                            new C31525aa();
                            if (C31525aa.m127314a(str2, strM127465a).contains("\"code\":0")) {
                                C31550l.m127468a(context, 1);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, c31539ao));
                } else {
                    C31550l.m127469a(context, c31539ao2.f121042b);
                }
                C31541c c31541c = C31543e.f121061i;
                c31541c.f121050a = 0;
                c31541c.f121051b = 0L;
                c31541c.f121052c = 0L;
                C31545g c31545g = c31541c.f121054e;
                if (c31545g != null) {
                    c31545g.m127431b();
                }
                C31545g c31545g2 = C31543e.f121061i.f121055f;
                if (c31545g2 != null) {
                    c31545g2.m127431b();
                }
                C31545g c31545g3 = C31543e.f121061i.f121056g;
                if (c31545g3 != null) {
                    c31545g3.m127431b();
                }
                C31545g c31545g4 = C31543e.f121061i.f121057h;
                if (c31545g4 != null) {
                    c31545g4.m127431b();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
