package com.baidu.mshield;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.core.C4524a;
import com.baidu.mshield.key.C4526a;
import com.baidu.mshield.p122b.p123a.C4502a;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p129rp.Receiver;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4539b;
import com.baidu.mshield.utility.C4544g;
import com.baidu.sec.privacy.InterfaceC4795a;
import com.baidu.sec.privacy.p163b.C4797b;
import com.baidu.xclient.gdid.C4845a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import p284n2.C6276i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.MH */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4498MH {
    private static boolean isLoad;
    private static Receiver sdkRceiver;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.MH$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f12536a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f12537b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mshield.MH$a$a, reason: collision with other inner class name */
        public class C7979a implements InterfaceC4795a {
            @Override // com.baidu.sec.privacy.InterfaceC4795a
            /* renamed from: a */
            public boolean mo11962a() {
                C4510a.m12010b("MethodImpl.isAgreePolicy()=" + C4524a.m12072a());
                return C4524a.m12072a();
            }

            public C7979a(a aVar) {
            }
        }

        public a(Context context, HashMap map) {
            this.f12536a = context;
            this.f12537b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4510a.m12010b("===pre isUserAuthPrv===");
            C4845a.m13695f(this.f12536a);
            C4797b.m13503a(this.f12536a, "mshield", new C7979a(this));
            C4502a.f12541a = "985050001";
            if (!C4498MH.initAppkey(this.f12536a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C4539b.m12239a(this.f12536a).m12245b();
            String[] strArrM12238i = C4538a.m12238i(this.f12536a);
            if (strArrM12238i.length == 2) {
                C4498MH.registerSDKReceiver(this.f12536a);
                String str = strArrM12238i[0];
                C4502a.f12541a = str;
                C4524a.m12069a(this.f12536a, str, strArrM12238i[1], this.f12537b, 0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public static String gzfi(Context context, String str, int i9, String str2, HashMap<String, String> map) {
        try {
            if (C4538a.m12237h(context) == 1) {
                if (!isLoad) {
                    init(context, map);
                }
                return C4524a.m12067a(context, str, i9, str2);
            }
            Bundle bundle = new Bundle();
            bundle.putString("accountId", str);
            bundle.putInt("scene", i9);
            bundle.putString("para", str2);
            bundle.putBundle("property", obtainBundleFromProperties(map));
            return C4544g.m12275a(context, "gzfi", bundle).getString(C6276i.f19320c, "");
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return "";
        }
    }

    public static String getVersion(Context context) {
        return "4.2.4";
    }

    public static String init(Context context, HashMap<String, String> map) {
        try {
            if (C4538a.m12237h(context) != 1) {
                return C4544g.m12275a(context, "init", obtainBundleFromProperties(map)).getString(C6276i.f19320c, "");
            }
            if (!isLoad) {
                initPlugin(context, map);
                isLoad = true;
            }
            return m11960gz(context);
        } catch (Throwable th) {
            C4538a.m12229a(th);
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
            } catch (Throwable th) {
                C4538a.m12229a(th);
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
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    private static void unregisterSDKReceiver(Context context) {
        try {
            Receiver receiver = sdkRceiver;
            if (receiver != null) {
                context.unregisterReceiver(receiver);
                sdkRceiver = null;
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    private C4498MH() {
    }

    /* renamed from: gz */
    public static String m11960gz(Context context) {
        return C4524a.m12074b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean initAppkey(Context context) {
        boolean z9;
        String[] strArrM12232c = C4538a.m12232c(context);
        if (strArrM12232c != null && strArrM12232c.length == 2 && !TextUtils.isEmpty(strArrM12232c[0]) && !TextUtils.isEmpty(strArrM12232c[1])) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9 || C4526a.m12079a(context)) {
            return true;
        }
        return false;
    }

    public static void setAgreePolicy(Context context, boolean z9) {
        try {
            if (C4538a.m12237h(context) == 1) {
                C4524a.m12071a(z9);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("_agree_policy", z9);
            C4544g.m12275a(context, "setAgreePolicy", bundle);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    public static void setAppStatus(Context context, boolean z9) {
        try {
            if (C4538a.m12237h(context) == 1) {
                if (isLoad) {
                    C4524a.m12075b(z9);
                }
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean("_app_status", z9);
                C4544g.m12275a(context, "setAppStatus", bundle);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: ud */
    public static void m11961ud(Context context, HashMap<String, String> map) {
        try {
            if (C4538a.m12237h(context) == 1) {
                if (isLoad) {
                    C4524a.m12070a(context, map);
                    return;
                }
                return;
            }
            C4544g.m12275a(context, "ud", obtainBundleFromProperties(map));
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    public static void unInitPlugin(Context context) {
        try {
            unregisterSDKReceiver(context);
            EngineImpl.getInstance(context).unload();
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    public static String gzfi(Context context, String str, int i9, HashMap<String, String> map) {
        return gzfi(context, str, i9, null, map);
    }
}
