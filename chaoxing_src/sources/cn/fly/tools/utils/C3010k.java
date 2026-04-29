package cn.fly.tools.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2858e;
import cn.fly.commons.C2872o;
import cn.fly.commons.C2875r;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: cn.fly.tools.utils.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3010k {

    /* renamed from: a */
    private static volatile C3010k f4445a;

    /* renamed from: b */
    private BroadcastReceiver f4446b;

    /* renamed from: c */
    private final ConcurrentHashMap<String, a> f4447c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private volatile long f4448d = 0;

    /* renamed from: cn.fly.tools.utils.k$a */
    public interface a {
        /* renamed from: a */
        void mo3073a();
    }

    /* renamed from: a */
    public static C3010k m5039a() {
        if (f4445a == null) {
            synchronized (C3010k.class) {
                try {
                    if (f4445a == null) {
                        f4445a = new C3010k();
                    }
                } finally {
                }
            }
        }
        return f4445a;
    }

    private C3010k() {
        this.f4446b = null;
        if (!C2858e.m3505c() && !C2858e.m3506d()) {
            return;
        }
        this.f4446b = new BroadcastReceiver() { // from class: cn.fly.tools.utils.k.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                C3010k.m5039a().m5041a(context, intent);
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C2872o.m3608a("029de!dcdjdkdidcdl<efiWdlfgdiefdidlelfcfdfcgidhedfkfdegidgi"));
        C2875r.m3622a(this.f4446b, intentFilter);
    }

    /* renamed from: a */
    public void m5042a(String str, a aVar) {
        if (aVar == null || str == null || this.f4447c.containsKey(str)) {
            return;
        }
        this.f4447c.put(str, aVar);
    }

    /* renamed from: a */
    public void m5041a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!C2872o.m3608a("029de9dcdjdkdidcdlFefi4dlfgdiefdidlelfcfdfcgidhedfkfdegidgi").equals(intent.getAction()) || intent.getParcelableExtra(C2872o.m3608a("011efiKfgdkdjeheeAeUefdk")) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f4448d > 2000) {
                this.f4448d = jCurrentTimeMillis;
                C2797l.m3049a().m3060b(2500L, new AbstractRunnableC3008i() { // from class: cn.fly.tools.utils.k.2
                    @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                    /* renamed from: a */
                    public void mo2871a() {
                        if (C2858e.m3512j()) {
                            C2963DH.requester(FlySDK.getContext()).getMwfoForce(true).request(new C2963DH.DHResponder() { // from class: cn.fly.tools.utils.k.2.1
                                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                                public void onResponse(C2963DH.DHResponse dHResponse) {
                                    HashMap<String, Object> mwfoForce = dHResponse.getMwfoForce(new int[0]);
                                    if (mwfoForce == null) {
                                        return;
                                    }
                                    String str = (String) mwfoForce.get("ssmt");
                                    String str2 = (String) mwfoForce.get("bsmt");
                                    FlyLog.getInstance().m4628d("[MCM] cdi " + str + " bcdi " + str2 + " len " + C3010k.m5039a().f4447c.size(), new Object[0]);
                                    if (TextUtils.isEmpty(str2) && (TextUtils.isEmpty(str) || C2872o.m3608a("014=iedg7e$ehJe2dkfg!e^iffifididcig").equalsIgnoreCase(str))) {
                                        return;
                                    }
                                    TreeMap treeMap = new TreeMap();
                                    treeMap.put("ssmt", str);
                                    treeMap.put("bsmt", str2);
                                    String strMD5 = Data.MD5(new JSONObject(treeMap).toString());
                                    String strM3160b = C2806ae.m3141b().m3160b(C2806ae.f3107i, (String) null);
                                    if (strM3160b == null || !strM3160b.equals(strMD5)) {
                                        Iterator it = C3010k.this.f4447c.values().iterator();
                                        while (it.hasNext()) {
                                            ((a) it.next()).mo3073a();
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }
}
