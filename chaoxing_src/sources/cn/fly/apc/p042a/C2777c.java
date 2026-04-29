package cn.fly.apc.p042a;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.apc.APCException;
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;
import cn.fly.commons.C2868k;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ReflectHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: cn.fly.apc.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2777c {

    /* renamed from: a */
    private static C2777c f2927a = new C2777c();

    /* renamed from: i */
    private static final String[] f2928i = {C2797l.m3050a("037dAelegemegelggemgjRg_ekeeejKdg]emMedjIejel.f emidhigkeigefeeifmhjhkhlfffehj"), "cn.fly.service.action.FLY_AC_SERVICE"};

    /* renamed from: f */
    private C2781b.c f2933f;

    /* renamed from: g */
    private Bundle f2934g;

    /* renamed from: h */
    private C2781b.b f2935h;

    /* renamed from: b */
    private HashMap<String, C2781b.a> f2929b = new HashMap<>();

    /* renamed from: c */
    private ServiceConnectionC2776b f2930c = new ServiceConnectionC2776b();

    /* renamed from: e */
    private byte[] f2932e = new byte[0];

    /* renamed from: d */
    private HashMap<String, C2779e> f2931d = new HashMap<>();

    /* renamed from: a */
    public static C2777c m2888a() {
        return f2927a;
    }

    /* renamed from: a */
    public void m2896a(String str, C2781b.a aVar) {
        C2780f.m2902a().m2905b("[addIpcMsgListener] %s", str);
        this.f2929b.put(str, aVar);
        synchronized (this.f2932e) {
            try {
                if (this.f2931d.containsKey(str)) {
                    C2780f.m2902a().m2905b("[addIpcMsgListener] %s", "buf msg found, callback right now");
                    C2779e c2779eRemove = this.f2931d.remove(str);
                    aVar.mo2913a(c2779eRemove.f2943c, c2779eRemove.f2941a, c2779eRemove.f2945e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public C2781b.b m2897b() {
        return this.f2935h;
    }

    private C2777c() {
    }

    /* renamed from: a */
    public C2774a m2891a(int i9, String str, String str2, C2774a c2774a, long j9) throws Throwable {
        boolean zM3585b = C2868k.m3568a().m3585b();
        C2780f.m2902a().m2903a("[EC] isClear snd mg: " + zM3585b, new Object[0]);
        if (zM3585b) {
            if (TextUtils.isEmpty(str)) {
                C2780f.m2902a().m2905b("[sendMessage] pkg not allowed null.", new Object[0]);
                throw new APCException("pkg not allowed null.");
            }
            if (c2774a == null) {
                C2780f.m2902a().m2905b("[sendMessage] param not allowed null.", new Object[0]);
                throw new APCException("param not allowed null.");
            }
            if (i9 == 1) {
                return this.f2930c.m2887a(str, str2, c2774a, j9);
            }
            C2780f.m2902a().m2905b("type " + i9 + " not support.", new Object[0]);
            throw new APCException("type " + i9 + " not support.");
        }
        throw new APCException("ec is not clear");
    }

    /* renamed from: a */
    public void m2895a(final AbstractC3003d<Set<String>> abstractC3003d) {
        final HashSet hashSet = new HashSet();
        try {
            boolean zM3585b = C2868k.m3568a().m3585b();
            C2780f.m2902a().m2903a("[EC] isClear apcsvcl: " + zM3585b, new Object[0]);
            if (!zM3585b) {
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(hashSet);
                    return;
                }
                return;
            }
            ReflectHelper.importClass("android.content.Intent");
            C2963DH.RequestBuilder requestBuilderRequester = C2963DH.requester(FlySDK.getContext());
            for (String str : f2928i) {
                requestBuilderRequester = requestBuilderRequester.queryIntentServices((Intent) ReflectHelper.newInstance("Intent", str), 0);
            }
            requestBuilderRequester.request(new C2963DH.DHResponder() { // from class: cn.fly.apc.a.c.1
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    int length = C2777c.f2928i.length;
                    for (int i9 = 0; i9 < length; i9++) {
                        List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i9);
                        if (listQueryIntentServices != null) {
                            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                                String str2 = serviceInfo.packageName;
                                if (serviceInfo.exported && !C2781b.m2906a().getPackageName().equals(str2)) {
                                    hashSet.add(resolveInfo.serviceInfo.packageName);
                                }
                            }
                        }
                    }
                    C2780f.m2902a().m2905b("[getMAPCServiceList] list: %s", hashSet);
                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                    if (abstractC3003d2 != null) {
                        abstractC3003d2.mo3001a(hashSet);
                    }
                }
            });
        } catch (Throwable th) {
            C2780f.m2902a().m2904a(th);
            if (abstractC3003d != null) {
                abstractC3003d.mo3001a(hashSet);
            }
        }
    }

    /* renamed from: a */
    public C2779e m2890a(C2779e c2779e) {
        try {
            C2781b.a aVar = this.f2929b.get(c2779e.f2942b);
            C2780f.m2902a().m2905b("[MGRC] innerMessage: %s, listener: %s", c2779e, aVar);
            if (aVar != null) {
                C2774a c2774aMo2913a = aVar.mo2913a(c2779e.f2943c, c2779e.f2941a, c2779e.f2945e);
                C2780f.m2902a().m2905b("[MGRC] listener apcMessage: %s", c2774aMo2913a);
                return new C2779e(c2774aMo2913a, c2779e.f2942b, c2779e.f2945e);
            }
            C2780f.m2902a().m2905b("[MGRC] No listener detected, buffer this msg", new Object[0]);
            this.f2931d.put(c2779e.f2942b, c2779e);
            return null;
        } catch (Throwable th) {
            C2780f.m2902a().m2905b("[MGRC] exception %s", th.getMessage());
            C2780f.m2902a().m2904a(th);
            return null;
        }
    }

    /* renamed from: a */
    public void m2894a(C2781b.c cVar) {
        C2780f.m2902a().m2905b("[regAcSvcLis] %s", "done");
        this.f2933f = cVar;
        if (this.f2934g != null) {
            C2780f.m2902a().m2905b("[regAcSvcLis] %s", "bufBundle detected, callback");
            this.f2933f.mo2916a(new Bundle(this.f2934g));
            this.f2933f = null;
            return;
        }
        C2780f.m2902a().m2905b("[regAcSvcLis] %s", "no bufBundle, nothing to do");
    }

    /* renamed from: a */
    public void m2893a(C2781b.b bVar) {
        C2780f.m2902a().m2905b("[regMgReqLis] %s", "done");
        this.f2935h = bVar;
    }

    /* renamed from: a */
    public void m2892a(Bundle bundle) {
        if (this.f2933f != null) {
            C2780f.m2902a().m2905b("[onAcSvcAct] %s", "listener detected, callback");
            this.f2933f.mo2916a(bundle);
        } else {
            C2780f.m2902a().m2905b("[onAcSvcAct] %s", "no listener detected, cache");
            this.f2934g = new Bundle(bundle);
        }
    }
}
