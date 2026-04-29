package cn.fly.mcl.p081a;

import android.content.Context;
import android.os.Bundle;
import cn.fly.FlySDK;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;
import cn.fly.commons.C3397x;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p083c.C3408b;
import cn.fly.mcl.tcp.C3418h;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: cn.fly.mcl.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3403a {

    /* renamed from: a */
    public static final String f5218a = C3397x.m6972b("004PcbTchc");

    /* renamed from: b */
    private static volatile C3403a f5219b;

    /* renamed from: c */
    private volatile Set<String> f5220c;

    /* renamed from: d */
    private String f5221d;

    /* renamed from: b */
    public boolean m7028b() {
        return this.f5220c != null && this.f5220c.size() > 0;
    }

    private C3403a() {
    }

    /* renamed from: a */
    public static C3403a m7018a() {
        if (f5219b == null) {
            synchronized (C3403a.class) {
                try {
                    if (f5219b == null) {
                        f5219b = new C3403a();
                    }
                } finally {
                }
            }
        }
        return f5219b;
    }

    /* renamed from: b */
    public void m7027b(String str, C3290a c3290a) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString(f5218a, str);
            c3290a.f4619e = bundle;
        }
    }

    /* renamed from: a */
    public void m7025a(Context context, C3297b.a aVar) {
        this.f5221d = FlyMCL.SDK_TAG;
        C3297b.m6199a(context);
        boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
        C3408b.m7063a().m7067b("init apc, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            C3297b.m6203a(this.f5221d, aVar);
        }
    }

    /* renamed from: a */
    public void m7026a(final AbstractC3519d<Void> abstractC3519d) {
        if (!C3418h.m7130b().f5310j) {
            if (abstractC3519d != null) {
                abstractC3519d.mo6292a(null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
        C3408b.m7063a().m7067b("qy tp svc, main p: " + zIsInMainProcess);
        if (!zIsInMainProcess) {
            arrayList.add(FlySDK.getContext().getPackageName());
        }
        C3297b.m6202a(new AbstractC3519d<Set<String>>() { // from class: cn.fly.mcl.a.a.1
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(Set<String> set) {
                Bundle bundle;
                arrayList.addAll(set);
                C3408b.m7063a().m7067b("qy : " + arrayList.toString());
                C3403a.this.f5220c = new LinkedHashSet();
                for (String str : arrayList) {
                    C3290a c3290a = new C3290a();
                    c3290a.f4615a = 1;
                    try {
                        C3408b.m7063a().m7067b("sd apc mg : " + c3290a.toString() + " to ->" + str);
                        C3290a c3290aM6198a = C3297b.m6198a(1, str, C3403a.this.f5221d, c3290a, 5000L);
                        if (c3290aM6198a != null && (bundle = c3290aM6198a.f4619e) != null && c3290aM6198a.f4615a == 1 && bundle.getBoolean("isTcpAvailable")) {
                            C3403a.this.f5220c.add(str);
                        }
                    } catch (Throwable th2) {
                        C3408b.m7063a().m7067b("query tcp exp : " + th2.getMessage());
                    }
                }
                C3408b.m7063a().m7067b("apc available pg : " + C3403a.this.f5220c.toString());
                AbstractC3519d abstractC3519d2 = abstractC3519d;
                if (abstractC3519d2 != null) {
                    abstractC3519d2.mo6292a(null);
                }
            }
        });
    }

    /* renamed from: a */
    public C3290a m7022a(int i11, Bundle bundle, String str, int i12) {
        try {
            C3290a c3290a = new C3290a();
            c3290a.f4615a = i11;
            c3290a.f4619e = bundle;
            C3408b.m7063a().m7067b("apc fw mg : " + i11 + " " + c3290a.toString() + " to ->" + str);
            return C3297b.m6198a(1, str, this.f5221d, c3290a, i12);
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public String m7024a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i11, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        C3290a c3290aM6198a;
        Bundle bundle;
        if (m7028b()) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(this.f5220c);
            for (String str3 : arrayList) {
                StringPart stringPart2 = stringPart;
                C3290a c3290a = new C3290a();
                c3290a.f4615a = 2;
                String str4 = str;
                String str5 = str2;
                HashMap<String, String> map2 = map;
                int i12 = i11;
                NetworkHelper.NetworkTimeOut networkTimeOut2 = networkTimeOut;
                c3290a.f4619e = C3404b.m7029a(str4, str5, map2, stringPart2, i12, networkTimeOut2);
                try {
                    C3408b.m7063a().m7067b("apc sd mg : " + c3290a.toString() + " to ->" + str3);
                    c3290aM6198a = C3297b.m6198a(1, str3, this.f5221d, c3290a, (long) networkTimeOut2.readTimout);
                } catch (Throwable th2) {
                    C3408b.m7063a().m7066a(th2);
                }
                if (c3290aM6198a != null && c3290aM6198a.f4615a == 2 && (bundle = c3290aM6198a.f4619e) != null) {
                    C3408b c3408bM7063a = C3408b.m7063a();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("apc receive rp mg : ");
                    String str6 = f5218a;
                    sb2.append(bundle.getString(str6));
                    c3408bM7063a.m7067b(sb2.toString());
                    return bundle.getString(str6);
                }
                C3408b.m7063a().m7067b("apc receive rp : " + c3290aM6198a);
                str = str4;
                str2 = str5;
                map = map2;
                stringPart = stringPart2;
                i11 = i12;
                networkTimeOut = networkTimeOut2;
            }
            return null;
        }
        C3408b.m7063a().m7064a("apc list is null");
        return null;
    }

    /* renamed from: a */
    public C3290a m7023a(String str, C3290a c3290a) {
        C3408b.m7063a().m7064a("apc received mg " + c3290a + " from -> " + str);
        if (c3290a == null) {
            return null;
        }
        C3290a c3290a2 = new C3290a();
        c3290a2.f4615a = c3290a.f4615a;
        int i11 = c3290a.f4615a;
        if (i11 == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isTcpAvailable", C3418h.m7130b().m7167e());
            c3290a2.f4619e = bundle;
            return c3290a2;
        }
        if (i11 == 2) {
            c3290a2.f4618d = C3404b.m7030a(c3290a.f4619e);
            return c3290a2;
        }
        if (i11 == 9004) {
            return c3290a2;
        }
        return null;
    }
}
