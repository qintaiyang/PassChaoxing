package cn.fly.mcl.p048a;

import android.content.Context;
import android.os.Bundle;
import cn.fly.FlySDK;
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;
import cn.fly.commons.C2881x;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p050c.C2892b;
import cn.fly.mcl.tcp.C2902h;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: cn.fly.mcl.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2887a {

    /* renamed from: a */
    public static final String f3511a = C2881x.m3681b("004PcbTchc");

    /* renamed from: b */
    private static volatile C2887a f3512b;

    /* renamed from: c */
    private volatile Set<String> f3513c;

    /* renamed from: d */
    private String f3514d;

    /* renamed from: b */
    public boolean m3737b() {
        return this.f3513c != null && this.f3513c.size() > 0;
    }

    private C2887a() {
    }

    /* renamed from: a */
    public static C2887a m3727a() {
        if (f3512b == null) {
            synchronized (C2887a.class) {
                try {
                    if (f3512b == null) {
                        f3512b = new C2887a();
                    }
                } finally {
                }
            }
        }
        return f3512b;
    }

    /* renamed from: b */
    public void m3736b(String str, C2774a c2774a) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString(f3511a, str);
            c2774a.f2912e = bundle;
        }
    }

    /* renamed from: a */
    public void m3734a(Context context, C2781b.a aVar) {
        this.f3514d = FlyMCL.SDK_TAG;
        C2781b.m2908a(context);
        boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
        C2892b.m3772a().m3776b("init apc, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            C2781b.m2912a(this.f3514d, aVar);
        }
    }

    /* renamed from: a */
    public void m3735a(final AbstractC3003d<Void> abstractC3003d) {
        if (!C2902h.m3839b().f3603j) {
            if (abstractC3003d != null) {
                abstractC3003d.mo3001a(null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
        C2892b.m3772a().m3776b("qy tp svc, main p: " + zIsInMainProcess);
        if (!zIsInMainProcess) {
            arrayList.add(FlySDK.getContext().getPackageName());
        }
        C2781b.m2911a(new AbstractC3003d<Set<String>>() { // from class: cn.fly.mcl.a.a.1
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(Set<String> set) {
                Bundle bundle;
                arrayList.addAll(set);
                C2892b.m3772a().m3776b("qy : " + arrayList.toString());
                C2887a.this.f3513c = new LinkedHashSet();
                for (String str : arrayList) {
                    C2774a c2774a = new C2774a();
                    c2774a.f2908a = 1;
                    try {
                        C2892b.m3772a().m3776b("sd apc mg : " + c2774a.toString() + " to ->" + str);
                        C2774a c2774aM2907a = C2781b.m2907a(1, str, C2887a.this.f3514d, c2774a, 5000L);
                        if (c2774aM2907a != null && (bundle = c2774aM2907a.f2912e) != null && c2774aM2907a.f2908a == 1 && bundle.getBoolean("isTcpAvailable")) {
                            C2887a.this.f3513c.add(str);
                        }
                    } catch (Throwable th) {
                        C2892b.m3772a().m3776b("query tcp exp : " + th.getMessage());
                    }
                }
                C2892b.m3772a().m3776b("apc available pg : " + C2887a.this.f3513c.toString());
                AbstractC3003d abstractC3003d2 = abstractC3003d;
                if (abstractC3003d2 != null) {
                    abstractC3003d2.mo3001a(null);
                }
            }
        });
    }

    /* renamed from: a */
    public C2774a m3731a(int i9, Bundle bundle, String str, int i10) {
        try {
            C2774a c2774a = new C2774a();
            c2774a.f2908a = i9;
            c2774a.f2912e = bundle;
            C2892b.m3772a().m3776b("apc fw mg : " + i9 + " " + c2774a.toString() + " to ->" + str);
            return C2781b.m2907a(1, str, this.f3514d, c2774a, i10);
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return null;
        }
    }

    /* renamed from: a */
    public String m3733a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i9, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        C2774a c2774aM2907a;
        Bundle bundle;
        if (m3737b()) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(this.f3513c);
            for (String str3 : arrayList) {
                StringPart stringPart2 = stringPart;
                C2774a c2774a = new C2774a();
                c2774a.f2908a = 2;
                String str4 = str;
                String str5 = str2;
                HashMap<String, String> map2 = map;
                int i10 = i9;
                NetworkHelper.NetworkTimeOut networkTimeOut2 = networkTimeOut;
                c2774a.f2912e = C2888b.m3738a(str4, str5, map2, stringPart2, i10, networkTimeOut2);
                try {
                    C2892b.m3772a().m3776b("apc sd mg : " + c2774a.toString() + " to ->" + str3);
                    c2774aM2907a = C2781b.m2907a(1, str3, this.f3514d, c2774a, (long) networkTimeOut2.readTimout);
                } catch (Throwable th) {
                    C2892b.m3772a().m3775a(th);
                }
                if (c2774aM2907a != null && c2774aM2907a.f2908a == 2 && (bundle = c2774aM2907a.f2912e) != null) {
                    C2892b c2892bM3772a = C2892b.m3772a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("apc receive rp mg : ");
                    String str6 = f3511a;
                    sb.append(bundle.getString(str6));
                    c2892bM3772a.m3776b(sb.toString());
                    return bundle.getString(str6);
                }
                C2892b.m3772a().m3776b("apc receive rp : " + c2774aM2907a);
                str = str4;
                str2 = str5;
                map = map2;
                stringPart = stringPart2;
                i9 = i10;
                networkTimeOut = networkTimeOut2;
            }
            return null;
        }
        C2892b.m3772a().m3773a("apc list is null");
        return null;
    }

    /* renamed from: a */
    public C2774a m3732a(String str, C2774a c2774a) {
        C2892b.m3772a().m3773a("apc received mg " + c2774a + " from -> " + str);
        if (c2774a == null) {
            return null;
        }
        C2774a c2774a2 = new C2774a();
        c2774a2.f2908a = c2774a.f2908a;
        int i9 = c2774a.f2908a;
        if (i9 == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isTcpAvailable", C2902h.m3839b().m3876e());
            c2774a2.f2912e = bundle;
            return c2774a2;
        }
        if (i9 == 2) {
            c2774a2.f2911d = C2888b.m3739a(c2774a.f2912e);
            return c2774a2;
        }
        if (i9 == 9004) {
            return c2774a2;
        }
        return null;
    }
}
