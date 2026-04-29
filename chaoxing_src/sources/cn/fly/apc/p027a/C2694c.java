package cn.fly.apc.p027a;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.apc.APCException;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;
import cn.fly.commons.C2785k;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: cn.fly.apc.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2694c {

    /* renamed from: a */
    private static C2694c f2685a = new C2694c();

    /* renamed from: i */
    private static final String[] f2686i = {C2714l.m2750a("037dAelegemegelggemgjRg_ekeeejKdg]emMedjIejel.f emidhigkeigefeeifmhjhkhlfffehj"), "cn.fly.service.action.FLY_AC_SERVICE"};

    /* renamed from: f */
    private C2698b.c f2691f;

    /* renamed from: g */
    private Bundle f2692g;

    /* renamed from: h */
    private C2698b.b f2693h;

    /* renamed from: b */
    private HashMap<String, C2698b.a> f2687b = new HashMap<>();

    /* renamed from: c */
    private ServiceConnectionC2693b f2688c = new ServiceConnectionC2693b();

    /* renamed from: e */
    private byte[] f2690e = new byte[0];

    /* renamed from: d */
    private HashMap<String, C2696e> f2689d = new HashMap<>();

    /* renamed from: a */
    public static C2694c m2583a() {
        return f2685a;
    }

    /* renamed from: a */
    public void m2591a(String str, C2698b.a aVar) {
        C2697f.m2597a().m2600b("[addIpcMsgListener] %s", str);
        this.f2687b.put(str, aVar);
        synchronized (this.f2690e) {
            try {
                if (this.f2689d.containsKey(str)) {
                    C2697f.m2597a().m2600b("[addIpcMsgListener] %s", "buf msg found, callback right now");
                    C2696e c2696eRemove = this.f2689d.remove(str);
                    aVar.mo2608a(c2696eRemove.f2701c, c2696eRemove.f2699a, c2696eRemove.f2703e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public C2698b.b m2592b() {
        return this.f2693h;
    }

    private C2694c() {
    }

    /* renamed from: a */
    public C2691a m2586a(int i2, String str, String str2, C2691a c2691a, long j2) throws Throwable {
        boolean zM3313b = C2785k.m3296a().m3313b();
        C2697f.m2597a().m2598a("[EC] isClear snd mg: " + zM3313b, new Object[0]);
        if (zM3313b) {
            if (TextUtils.isEmpty(str)) {
                C2697f.m2597a().m2600b("[sendMessage] pkg not allowed null.", new Object[0]);
                throw new APCException("pkg not allowed null.");
            }
            if (c2691a == null) {
                C2697f.m2597a().m2600b("[sendMessage] param not allowed null.", new Object[0]);
                throw new APCException("param not allowed null.");
            }
            if (i2 == 1) {
                return this.f2688c.m2582a(str, str2, c2691a, j2);
            }
            C2697f.m2597a().m2600b("type " + i2 + " not support.", new Object[0]);
            throw new APCException("type " + i2 + " not support.");
        }
        throw new APCException("ec is not clear");
    }

    /* renamed from: a */
    public void m2590a(final d<Set<String>> dVar) {
        final HashSet hashSet = new HashSet();
        try {
            boolean zM3313b = C2785k.m3296a().m3313b();
            C2697f.m2597a().m2598a("[EC] isClear apcsvcl: " + zM3313b, new Object[0]);
            if (!zM3313b) {
                if (dVar != null) {
                    dVar.a(hashSet);
                    return;
                }
                return;
            }
            ReflectHelper.importClass("android.content.Intent");
            DH.RequestBuilder requestBuilderRequester = DH.requester(FlySDK.getContext());
            for (String str : f2686i) {
                requestBuilderRequester = requestBuilderRequester.queryIntentServices((Intent) ReflectHelper.newInstance("Intent", new Object[]{str}), 0);
            }
            requestBuilderRequester.request(new DH.DHResponder() { // from class: cn.fly.apc.a.c.1
                public void onResponse(DH.DHResponse dHResponse) {
                    int length = C2694c.f2686i.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(new int[]{i2});
                        if (listQueryIntentServices != null) {
                            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                                String str2 = serviceInfo.packageName;
                                if (serviceInfo.exported && !C2698b.m2601a().getPackageName().equals(str2)) {
                                    hashSet.add(resolveInfo.serviceInfo.packageName);
                                }
                            }
                        }
                    }
                    C2697f.m2597a().m2600b("[getMAPCServiceList] list: %s", hashSet);
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(hashSet);
                    }
                }
            });
        } catch (Throwable th) {
            C2697f.m2597a().m2599a(th);
            if (dVar != null) {
                dVar.a(hashSet);
            }
        }
    }

    /* renamed from: a */
    public C2696e m2585a(C2696e c2696e) {
        try {
            C2698b.a aVar = this.f2687b.get(c2696e.f2700b);
            C2697f.m2597a().m2600b("[MGRC] innerMessage: %s, listener: %s", c2696e, aVar);
            if (aVar != null) {
                C2691a c2691aMo2608a = aVar.mo2608a(c2696e.f2701c, c2696e.f2699a, c2696e.f2703e);
                C2697f.m2597a().m2600b("[MGRC] listener apcMessage: %s", c2691aMo2608a);
                return new C2696e(c2691aMo2608a, c2696e.f2700b, c2696e.f2703e);
            }
            C2697f.m2597a().m2600b("[MGRC] No listener detected, buffer this msg", new Object[0]);
            this.f2689d.put(c2696e.f2700b, c2696e);
            return null;
        } catch (Throwable th) {
            C2697f.m2597a().m2600b("[MGRC] exception %s", th.getMessage());
            C2697f.m2597a().m2599a(th);
            return null;
        }
    }

    /* renamed from: a */
    public void m2589a(C2698b.c cVar) {
        C2697f.m2597a().m2600b("[regAcSvcLis] %s", "done");
        this.f2691f = cVar;
        if (this.f2692g != null) {
            C2697f.m2597a().m2600b("[regAcSvcLis] %s", "bufBundle detected, callback");
            this.f2691f.mo2611a(new Bundle(this.f2692g));
            this.f2691f = null;
            return;
        }
        C2697f.m2597a().m2600b("[regAcSvcLis] %s", "no bufBundle, nothing to do");
    }

    /* renamed from: a */
    public void m2588a(C2698b.b bVar) {
        C2697f.m2597a().m2600b("[regMgReqLis] %s", "done");
        this.f2693h = bVar;
    }

    /* renamed from: a */
    public void m2587a(Bundle bundle) {
        if (this.f2691f != null) {
            C2697f.m2597a().m2600b("[onAcSvcAct] %s", "listener detected, callback");
            this.f2691f.mo2611a(bundle);
        } else {
            C2697f.m2597a().m2600b("[onAcSvcAct] %s", "no listener detected, cache");
            this.f2692g = new Bundle(bundle);
        }
    }
}
