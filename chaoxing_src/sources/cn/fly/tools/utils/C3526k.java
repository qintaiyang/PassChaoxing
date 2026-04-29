package cn.fly.tools.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3374e;
import cn.fly.commons.C3388o;
import cn.fly.commons.C3391r;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: cn.fly.tools.utils.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3526k {

    /* renamed from: a */
    private static volatile C3526k f6152a;

    /* renamed from: b */
    private BroadcastReceiver f6153b;

    /* renamed from: c */
    private final ConcurrentHashMap<String, a> f6154c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private volatile long f6155d = 0;

    /* renamed from: cn.fly.tools.utils.k$a */
    public interface a {
        /* renamed from: a */
        void mo6364a();
    }

    /* renamed from: a */
    public static C3526k m8330a() {
        if (f6152a == null) {
            synchronized (C3526k.class) {
                try {
                    if (f6152a == null) {
                        f6152a = new C3526k();
                    }
                } finally {
                }
            }
        }
        return f6152a;
    }

    private C3526k() {
        this.f6153b = null;
        if (!C3374e.m6796c() && !C3374e.m6797d()) {
            return;
        }
        this.f6153b = new BroadcastReceiver() { // from class: cn.fly.tools.utils.k.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                C3526k.m8330a().m8332a(context, intent);
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C3388o.m6899a("029de!dcdjdkdidcdl<efiWdlfgdiefdidlelfcfdfcgidhedfkfdegidgi"));
        C3391r.m6913a(this.f6153b, intentFilter);
    }

    /* renamed from: a */
    public void m8333a(String str, a aVar) {
        if (aVar == null || str == null || this.f6154c.containsKey(str)) {
            return;
        }
        this.f6154c.put(str, aVar);
    }

    /* renamed from: a */
    public void m8332a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!C3388o.m6899a("029de9dcdjdkdidcdlFefi4dlfgdiefdidlelfcfdfcgidhedfkfdegidgi").equals(intent.getAction()) || intent.getParcelableExtra(C3388o.m6899a("011efiKfgdkdjeheeAeUefdk")) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f6155d > C23470c.f86893b) {
                this.f6155d = jCurrentTimeMillis;
                C3313l.m6340a().m6351b(2500L, new AbstractRunnableC3524i() { // from class: cn.fly.tools.utils.k.2
                    @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                    /* renamed from: a */
                    public void mo6162a() {
                        if (C3374e.m6803j()) {
                            C3479DH.requester(FlySDK.getContext()).getMwfoForce(true).request(new C3479DH.DHResponder() { // from class: cn.fly.tools.utils.k.2.1
                                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                                public void onResponse(C3479DH.DHResponse dHResponse) {
                                    HashMap<String, Object> mwfoForce = dHResponse.getMwfoForce(new int[0]);
                                    if (mwfoForce == null) {
                                        return;
                                    }
                                    String str = (String) mwfoForce.get("ssmt");
                                    String str2 = (String) mwfoForce.get("bsmt");
                                    FlyLog.getInstance().m7919d("[MCM] cdi " + str + " bcdi " + str2 + " len " + C3526k.m8330a().f6154c.size(), new Object[0]);
                                    if (TextUtils.isEmpty(str2) && (TextUtils.isEmpty(str) || C3388o.m6899a("014=iedg7e$ehJe2dkfg!e^iffifididcig").equalsIgnoreCase(str))) {
                                        return;
                                    }
                                    TreeMap treeMap = new TreeMap();
                                    treeMap.put("ssmt", str);
                                    treeMap.put("bsmt", str2);
                                    String strMD5 = Data.MD5(new JSONObject((Map) treeMap).toString());
                                    String strM6451b = C3322ae.m6432b().m6451b(C3322ae.f4814i, (String) null);
                                    if (strM6451b == null || !strM6451b.equals(strMD5)) {
                                        Iterator it = C3526k.this.f6154c.values().iterator();
                                        while (it.hasNext()) {
                                            ((a) it.next()).mo6364a();
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }
}
