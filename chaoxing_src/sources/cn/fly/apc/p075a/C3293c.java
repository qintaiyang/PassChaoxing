package cn.fly.apc.p075a;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.apc.APCException;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;
import cn.fly.commons.C3384k;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: cn.fly.apc.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3293c {

    /* renamed from: a */
    private static C3293c f4634a = new C3293c();

    /* renamed from: i */
    private static final String[] f4635i = {C3313l.m6341a("037dAelegemegelggemgjRg_ekeeejKdg]emMedjIejel.f emidhigkeigefeeifmhjhkhlfffehj"), "cn.fly.service.action.FLY_AC_SERVICE"};

    /* renamed from: f */
    private C3297b.c f4640f;

    /* renamed from: g */
    private Bundle f4641g;

    /* renamed from: h */
    private C3297b.b f4642h;

    /* renamed from: b */
    private HashMap<String, C3297b.a> f4636b = new HashMap<>();

    /* renamed from: c */
    private ServiceConnectionC3292b f4637c = new ServiceConnectionC3292b();

    /* renamed from: e */
    private byte[] f4639e = new byte[0];

    /* renamed from: d */
    private HashMap<String, C3295e> f4638d = new HashMap<>();

    /* renamed from: a */
    public static C3293c m6179a() {
        return f4634a;
    }

    /* renamed from: a */
    public void m6187a(String str, C3297b.a aVar) {
        C3296f.m6193a().m6196b("[addIpcMsgListener] %s", str);
        this.f4636b.put(str, aVar);
        synchronized (this.f4639e) {
            try {
                if (this.f4638d.containsKey(str)) {
                    C3296f.m6193a().m6196b("[addIpcMsgListener] %s", "buf msg found, callback right now");
                    C3295e c3295eRemove = this.f4638d.remove(str);
                    aVar.mo6204a(c3295eRemove.f4650c, c3295eRemove.f4648a, c3295eRemove.f4652e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public C3297b.b m6188b() {
        return this.f4642h;
    }

    private C3293c() {
    }

    /* renamed from: a */
    public C3290a m6182a(int i11, String str, String str2, C3290a c3290a, long j11) throws Throwable {
        boolean zM6876b = C3384k.m6859a().m6876b();
        C3296f.m6193a().m6194a("[EC] isClear snd mg: " + zM6876b, new Object[0]);
        if (zM6876b) {
            if (TextUtils.isEmpty(str)) {
                C3296f.m6193a().m6196b("[sendMessage] pkg not allowed null.", new Object[0]);
                throw new APCException("pkg not allowed null.");
            }
            if (c3290a == null) {
                C3296f.m6193a().m6196b("[sendMessage] param not allowed null.", new Object[0]);
                throw new APCException("param not allowed null.");
            }
            if (i11 == 1) {
                return this.f4637c.m6178a(str, str2, c3290a, j11);
            }
            C3296f.m6193a().m6196b("type " + i11 + " not support.", new Object[0]);
            throw new APCException("type " + i11 + " not support.");
        }
        throw new APCException("ec is not clear");
    }

    /* renamed from: a */
    public void m6186a(final AbstractC3519d<Set<String>> abstractC3519d) {
        final HashSet hashSet = new HashSet();
        try {
            boolean zM6876b = C3384k.m6859a().m6876b();
            C3296f.m6193a().m6194a("[EC] isClear apcsvcl: " + zM6876b, new Object[0]);
            if (!zM6876b) {
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(hashSet);
                    return;
                }
                return;
            }
            ReflectHelper.importClass("android.content.Intent");
            C3479DH.RequestBuilder requestBuilderRequester = C3479DH.requester(FlySDK.getContext());
            for (String str : f4635i) {
                requestBuilderRequester = requestBuilderRequester.queryIntentServices((Intent) ReflectHelper.newInstance("Intent", str), 0);
            }
            requestBuilderRequester.request(new C3479DH.DHResponder() { // from class: cn.fly.apc.a.c.1
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    int length = C3293c.f4635i.length;
                    for (int i11 = 0; i11 < length; i11++) {
                        List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i11);
                        if (listQueryIntentServices != null) {
                            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                                String str2 = serviceInfo.packageName;
                                if (serviceInfo.exported && !C3297b.m6197a().getPackageName().equals(str2)) {
                                    hashSet.add(resolveInfo.serviceInfo.packageName);
                                }
                            }
                        }
                    }
                    C3296f.m6193a().m6196b("[getMAPCServiceList] list: %s", hashSet);
                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                    if (abstractC3519d2 != null) {
                        abstractC3519d2.mo6292a(hashSet);
                    }
                }
            });
        } catch (Throwable th2) {
            C3296f.m6193a().m6195a(th2);
            if (abstractC3519d != null) {
                abstractC3519d.mo6292a(hashSet);
            }
        }
    }

    /* renamed from: a */
    public C3295e m6181a(C3295e c3295e) {
        try {
            C3297b.a aVar = this.f4636b.get(c3295e.f4649b);
            C3296f.m6193a().m6196b("[MGRC] innerMessage: %s, listener: %s", c3295e, aVar);
            if (aVar != null) {
                C3290a c3290aMo6204a = aVar.mo6204a(c3295e.f4650c, c3295e.f4648a, c3295e.f4652e);
                C3296f.m6193a().m6196b("[MGRC] listener apcMessage: %s", c3290aMo6204a);
                return new C3295e(c3290aMo6204a, c3295e.f4649b, c3295e.f4652e);
            }
            C3296f.m6193a().m6196b("[MGRC] No listener detected, buffer this msg", new Object[0]);
            this.f4638d.put(c3295e.f4649b, c3295e);
            return null;
        } catch (Throwable th2) {
            C3296f.m6193a().m6196b("[MGRC] exception %s", th2.getMessage());
            C3296f.m6193a().m6195a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public void m6185a(C3297b.c cVar) {
        C3296f.m6193a().m6196b("[regAcSvcLis] %s", "done");
        this.f4640f = cVar;
        if (this.f4641g != null) {
            C3296f.m6193a().m6196b("[regAcSvcLis] %s", "bufBundle detected, callback");
            this.f4640f.mo6207a(new Bundle(this.f4641g));
            this.f4640f = null;
            return;
        }
        C3296f.m6193a().m6196b("[regAcSvcLis] %s", "no bufBundle, nothing to do");
    }

    /* renamed from: a */
    public void m6184a(C3297b.b bVar) {
        C3296f.m6193a().m6196b("[regMgReqLis] %s", "done");
        this.f4642h = bVar;
    }

    /* renamed from: a */
    public void m6183a(Bundle bundle) {
        if (this.f4640f != null) {
            C3296f.m6193a().m6196b("[onAcSvcAct] %s", "listener detected, callback");
            this.f4640f.mo6207a(bundle);
        } else {
            C3296f.m6193a().m6196b("[onAcSvcAct] %s", "no listener detected, cache");
            this.f4641g = new Bundle(bundle);
        }
    }
}
