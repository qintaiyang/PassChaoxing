package cn.fly.mcl.p033a;

import android.content.Context;
import android.os.Bundle;
import cn.fly.FlySDK;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;
import cn.fly.commons.C2798x;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p035c.C2809b;
import cn.fly.mcl.tcp.C2819h;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: cn.fly.mcl.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2804a {

    /* renamed from: a */
    public static final String f3269a = C2798x.m3412b("004PcbTchc");

    /* renamed from: b */
    private static volatile C2804a f3270b;

    /* renamed from: c */
    private volatile Set<String> f3271c;

    /* renamed from: d */
    private String f3272d;

    /* renamed from: b */
    public boolean m3472b() {
        return this.f3271c != null && this.f3271c.size() > 0;
    }

    private C2804a() {
    }

    /* renamed from: a */
    public static C2804a m3462a() {
        if (f3270b == null) {
            synchronized (C2804a.class) {
                try {
                    if (f3270b == null) {
                        f3270b = new C2804a();
                    }
                } finally {
                }
            }
        }
        return f3270b;
    }

    /* renamed from: b */
    public void m3471b(String str, C2691a c2691a) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString(f3269a, str);
            c2691a.f2670e = bundle;
        }
    }

    /* renamed from: a */
    public void m3469a(Context context, C2698b.a aVar) {
        this.f3272d = FlyMCL.SDK_TAG;
        C2698b.m2603a(context);
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        C2809b.m3533a().m3537b("init apc, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            C2698b.m2607a(this.f3272d, aVar);
        }
    }

    /* renamed from: a */
    public void m3470a(final d<Void> dVar) {
        if (!C2819h.m3607b().f3361j) {
            if (dVar != null) {
                dVar.a((Object) null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        C2809b.m3533a().m3537b("qy tp svc, main p: " + zIsInMainProcess);
        if (!zIsInMainProcess) {
            arrayList.add(FlySDK.getContext().getPackageName());
        }
        C2698b.m2606a(new d<Set<String>>() { // from class: cn.fly.mcl.a.a.1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m3473a(Set<String> set) {
                Bundle bundle;
                arrayList.addAll(set);
                C2809b.m3533a().m3537b("qy : " + arrayList.toString());
                C2804a.this.f3271c = new LinkedHashSet();
                for (String str : arrayList) {
                    C2691a c2691a = new C2691a();
                    c2691a.f2666a = 1;
                    try {
                        C2809b.m3533a().m3537b("sd apc mg : " + c2691a.toString() + " to ->" + str);
                        C2691a c2691aM2602a = C2698b.m2602a(1, str, C2804a.this.f3272d, c2691a, 5000L);
                        if (c2691aM2602a != null && (bundle = c2691aM2602a.f2670e) != null && c2691aM2602a.f2666a == 1 && bundle.getBoolean("isTcpAvailable")) {
                            C2804a.this.f3271c.add(str);
                        }
                    } catch (Throwable th) {
                        C2809b.m3533a().m3537b("query tcp exp : " + th.getMessage());
                    }
                }
                C2809b.m3533a().m3537b("apc available pg : " + C2804a.this.f3271c.toString());
                d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.a((Object) null);
                }
            }
        });
    }

    /* renamed from: a */
    public C2691a m3466a(int i2, Bundle bundle, String str, int i3) {
        try {
            C2691a c2691a = new C2691a();
            c2691a.f2666a = i2;
            c2691a.f2670e = bundle;
            C2809b.m3533a().m3537b("apc fw mg : " + i2 + " " + c2691a.toString() + " to ->" + str);
            return C2698b.m2602a(1, str, this.f3272d, c2691a, i3);
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return null;
        }
    }

    /* renamed from: a */
    public String m3468a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        C2691a c2691aM2602a;
        Bundle bundle;
        if (m3472b()) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(this.f3271c);
            for (String str3 : arrayList) {
                StringPart stringPart2 = stringPart;
                C2691a c2691a = new C2691a();
                c2691a.f2666a = 2;
                String str4 = str;
                String str5 = str2;
                HashMap<String, String> map2 = map;
                int i3 = i2;
                NetworkHelper.NetworkTimeOut networkTimeOut2 = networkTimeOut;
                c2691a.f2670e = C2805b.m3475a(str4, str5, map2, stringPart2, i3, networkTimeOut2);
                try {
                    C2809b.m3533a().m3537b("apc sd mg : " + c2691a.toString() + " to ->" + str3);
                    c2691aM2602a = C2698b.m2602a(1, str3, this.f3272d, c2691a, (long) networkTimeOut2.readTimout);
                } catch (Throwable th) {
                    C2809b.m3533a().m3536a(th);
                }
                if (c2691aM2602a != null && c2691aM2602a.f2666a == 2 && (bundle = c2691aM2602a.f2670e) != null) {
                    C2809b c2809bM3533a = C2809b.m3533a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("apc receive rp mg : ");
                    String str6 = f3269a;
                    sb.append(bundle.getString(str6));
                    c2809bM3533a.m3537b(sb.toString());
                    return bundle.getString(str6);
                }
                C2809b.m3533a().m3537b("apc receive rp : " + c2691aM2602a);
                str = str4;
                str2 = str5;
                map = map2;
                stringPart = stringPart2;
                i2 = i3;
                networkTimeOut = networkTimeOut2;
            }
            return null;
        }
        C2809b.m3533a().m3534a("apc list is null");
        return null;
    }

    /* renamed from: a */
    public C2691a m3467a(String str, C2691a c2691a) {
        C2809b.m3533a().m3534a("apc received mg " + c2691a + " from -> " + str);
        if (c2691a == null) {
            return null;
        }
        C2691a c2691a2 = new C2691a();
        c2691a2.f2666a = c2691a.f2666a;
        int i2 = c2691a.f2666a;
        if (i2 == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isTcpAvailable", C2819h.m3607b().m3644e());
            c2691a2.f2670e = bundle;
            return c2691a2;
        }
        if (i2 == 2) {
            c2691a2.f2669d = C2805b.m3476a(c2691a.f2670e);
            return c2691a2;
        }
        if (i2 == 9004) {
            return c2691a2;
        }
        return null;
    }
}
