package com.baidu.mshield;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.core.C5050a;
import com.baidu.mshield.key.C5052a;
import com.baidu.mshield.p155b.p156a.C5028a;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p162rp.Receiver;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5065b;
import com.baidu.mshield.utility.C5070g;
import com.baidu.sec.privacy.InterfaceC5321a;
import com.baidu.sec.privacy.p196b.C5323b;
import com.baidu.xclient.gdid.C5371a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.MH */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5024MH {
    private static boolean isLoad;
    private static Receiver sdkRceiver;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.MH$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f14263a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f14264b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mshield.MH$a$a, reason: collision with other inner class name */
        public class C42046a implements InterfaceC5321a {
            @Override // com.baidu.sec.privacy.InterfaceC5321a
            /* renamed from: a */
            public boolean mo15243a() {
                C5036a.m15291b("MethodImpl.isAgreePolicy()=" + C5050a.m15353a());
                return C5050a.m15353a();
            }

            public C42046a(a aVar) {
            }
        }

        public a(Context context, HashMap map) {
            this.f14263a = context;
            this.f14264b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5036a.m15291b("===pre isUserAuthPrv===");
            C5371a.m16976f(this.f14263a);
            C5323b.m16784a(this.f14263a, "mshield", new C42046a(this));
            C5028a.f14268a = "985050001";
            if (!C5024MH.initAppkey(this.f14263a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C5065b.m15520a(this.f14263a).m15526b();
            String[] strArrM15519i = C5064a.m15519i(this.f14263a);
            if (strArrM15519i.length == 2) {
                C5024MH.registerSDKReceiver(this.f14263a);
                String str = strArrM15519i[0];
                C5028a.f14268a = str;
                C5050a.m15350a(this.f14263a, str, strArrM15519i[1], this.f14264b, 0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public static String gzfi(Context context, String str, int i11, String str2, HashMap<String, String> map) {
        try {
            if (C5064a.m15518h(context) == 1) {
                if (!isLoad) {
                    init(context, map);
                }
                return C5050a.m15348a(context, str, i11, str2);
            }
            Bundle bundle = new Bundle();
            bundle.putString("accountId", str);
            bundle.putInt("scene", i11);
            bundle.putString("para", str2);
            bundle.putBundle("property", obtainBundleFromProperties(map));
            return C5070g.m15556a(context, "gzfi", bundle).getString("result", "");
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return "";
        }
    }

    public static String getVersion(Context context) {
        return "4.2.4";
    }

    public static String init(Context context, HashMap<String, String> map) {
        try {
            if (C5064a.m15518h(context) != 1) {
                return C5070g.m15556a(context, "init", obtainBundleFromProperties(map)).getString("result", "");
            }
            if (!isLoad) {
                initPlugin(context, map);
                isLoad = true;
            }
            return m15241gz(context);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return "";
        }
    }

    private static void initPlugin(Context context, HashMap<String, String> map) {
        new Thread(new a(context, map)).start();
    }

    private static Bundle obtainBundleFromProperties(HashMap<String, String> map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    bundle.putString(str, map.get(str));
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerSDKReceiver(Context context) {
        try {
            sdkRceiver = new Receiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.b.r.p");
            context.registerReceiver(sdkRceiver, intentFilter);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    private static void unregisterSDKReceiver(Context context) {
        try {
            Receiver receiver = sdkRceiver;
            if (receiver != null) {
                context.unregisterReceiver(receiver);
                sdkRceiver = null;
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    private C5024MH() {
    }

    /* renamed from: gz */
    public static String m15241gz(Context context) {
        return C5050a.m15355b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean initAppkey(Context context) {
        boolean z11;
        String[] strArrM15513c = C5064a.m15513c(context);
        if (strArrM15513c != null && strArrM15513c.length == 2 && !TextUtils.isEmpty(strArrM15513c[0]) && !TextUtils.isEmpty(strArrM15513c[1])) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11 || C5052a.m15360a(context)) {
            return true;
        }
        return false;
    }

    public static void setAgreePolicy(Context context, boolean z11) {
        try {
            if (C5064a.m15518h(context) == 1) {
                C5050a.m15352a(z11);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("_agree_policy", z11);
            C5070g.m15556a(context, "setAgreePolicy", bundle);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    public static void setAppStatus(Context context, boolean z11) {
        try {
            if (C5064a.m15518h(context) == 1) {
                if (isLoad) {
                    C5050a.m15356b(z11);
                }
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean("_app_status", z11);
                C5070g.m15556a(context, "setAppStatus", bundle);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: ud */
    public static void m15242ud(Context context, HashMap<String, String> map) {
        try {
            if (C5064a.m15518h(context) == 1) {
                if (isLoad) {
                    C5050a.m15351a(context, map);
                    return;
                }
                return;
            }
            C5070g.m15556a(context, "ud", obtainBundleFromProperties(map));
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    public static void unInitPlugin(Context context) {
        try {
            unregisterSDKReceiver(context);
            EngineImpl.getInstance(context).unload();
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    public static String gzfi(Context context, String str, int i11, HashMap<String, String> map) {
        return gzfi(context, str, i11, null, map);
    }
}
