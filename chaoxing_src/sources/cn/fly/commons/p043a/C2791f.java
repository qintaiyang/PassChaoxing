package cn.fly.commons.p043a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2881x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2938h;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3004e;
import cn.fly.tools.utils.Data;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2791f extends AbstractRunnableC2788c {

    /* renamed from: c */
    private static volatile a f3009c;

    /* renamed from: cn.fly.commons.a.f$a */
    public class a {

        /* renamed from: b */
        private long f3012b;

        /* renamed from: c */
        private long f3013c;

        /* renamed from: d */
        private AtomicInteger f3014d;

        private a() {
            this.f3014d = new AtomicInteger(0);
            C3004e.m4950a().m4971a(new C3004e.a() { // from class: cn.fly.commons.a.f.a.1
                @Override // cn.fly.tools.utils.C3004e.a
                /* renamed from: a */
                public void mo3019a() {
                    if (!C2811c.m3271d()) {
                        return;
                    }
                    if (System.currentTimeMillis() - a.this.f3012b >= ((Integer) C2811c.m3241a("gpdi", 120)).intValue() * 1000) {
                        FlyLog.getInstance().m4628d("[cl] tme > ", new Object[0]);
                        a.this.m3014a();
                        a.this.f3012b = System.currentTimeMillis();
                    }
                    a.this.m3015b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m3015b() {
            if (this.f3014d.get() >= 3 || System.currentTimeMillis() - this.f3013c < ((Integer) C2811c.m3241a("gpdi", 120)).intValue() * 1000) {
                return;
            }
            m3017c();
        }

        /* renamed from: c */
        private void m3017c() {
            float fM4476a;
            Object objM4975c = C3004e.m4950a().m4975c();
            this.f3014d.getAndIncrement();
            this.f3013c = System.currentTimeMillis();
            Object objM4974b = C3004e.m4950a().m4974b();
            if (objM4975c == null || objM4974b == null) {
                fM4476a = 0.0f;
            } else {
                try {
                    fM4476a = new C2938h.a(objM4975c).m4476a(objM4974b);
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                    return;
                }
            }
            if (objM4975c != null) {
                if (objM4974b == null || fM4476a > ((Float) C2811c.m3241a("gped", Float.valueOf(10.0f))).floatValue()) {
                    FlyLog.getInstance().m4628d("[cl] cur != las", new Object[0]);
                    C3004e.m4950a().m4972a(objM4975c);
                    C2791f.this.m2977a(objM4975c);
                    RunnableC2789d.m3002a().m3005a(C2791f.this, 0L, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m3014a() {
            this.f3014d.getAndSet(0);
        }
    }

    public C2791f() {
        super(C2881x.m3681b("0022cjCf"), 0L, C2881x.m3681b("006Pcj1f3diWcig"), 60L, AbstractRunnableC2788c.m2974a(C2881x.m3681b("0022cjCf"), (Long) 0L));
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        HashMap<String, Object> map;
        if (this.f2980b == null) {
            m3011n();
            return;
        }
        FlyLog.getInstance().m4628d("[cl] paramObj not null", new Object[0]);
        Object obj = this.f2980b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        List<HashMap<String, Object>> listM2980a = m2980a((List) arrayList);
        if (listM2980a == null || listM2980a.isEmpty() || (map = listM2980a.get(listM2980a.size() - 1)) == null || map.isEmpty()) {
            return;
        }
        map.put("pt", 4);
        m2986a("O_LCMT", map);
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: d */
    public void mo2991d() {
        if (f3009c == null) {
            f3009c = new a();
        }
    }

    /* renamed from: n */
    private void m3011n() {
        C2963DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).getMbcdi().getMcdi().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.f.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                List<HashMap<String, Object>> listM2980a;
                JSONObject jSONObject;
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty() || (listM2980a = C2791f.this.m2980a(dHResponse.getPosCommForce(new int[0]))) == null || listM2980a.isEmpty()) {
                    return;
                }
                HashMap<String, Object> map = listM2980a.get(listM2980a.size() - 1);
                if (map == null || map.isEmpty()) {
                    return;
                }
                C2791f.this.m2988a(map, map);
                HashMap map2 = map.get("nl") != null ? (HashMap) map.get("nl") : null;
                String mcdi = dHResponse.getMcdi();
                String mbcdi = dHResponse.getMbcdi();
                if (!TextUtils.isEmpty(mbcdi)) {
                    map.put("cbsmt", mbcdi);
                }
                if (!TextUtils.isEmpty(mcdi)) {
                    map.put("cssmt", mcdi);
                }
                if (map2 == null || map2.isEmpty()) {
                    jSONObject = new JSONObject(C2791f.this.m2989b(dHResponse.getPosCommForce(new int[0]).get(listM2980a.size() - 1)));
                } else {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("ltdmt", map2.get("ltdmt"));
                    treeMap.put("lndmt", map2.get("lndmt"));
                    jSONObject = new JSONObject(treeMap);
                }
                String strMD5 = Data.MD5(jSONObject.toString());
                C2806ae c2806aeM3141b = C2806ae.m3141b();
                String str = C2806ae.f3105g;
                String strM3160b = c2806aeM3141b.m3160b(str, (String) null);
                C2806ae c2806aeM3141b2 = C2806ae.m3141b();
                String str2 = C2806ae.f3106h;
                long jM3159b = c2806aeM3141b2.m3159b(str2, 0L);
                long jLongValue = ((Long) C2791f.this.m2979a(C2881x.m3681b("006WcjQf+di>cif"), (String) 3600L)).longValue() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strM3160b) || !strM3160b.equals(strMD5) || jCurrentTimeMillis - jM3159b >= jLongValue) {
                    int i9 = C2791f.this.m2995h() ? 1 : jCurrentTimeMillis - jM3159b >= jLongValue ? 2 : 3;
                    map.put("pt", Integer.valueOf(i9));
                    if (map2 != null && !map2.isEmpty()) {
                        map2.put("pt", Integer.valueOf(i9));
                    }
                    C2791f.this.m2986a("O_LCMT", map);
                    C2806ae.m3141b().m3153a(str, strMD5);
                    C2806ae.m3141b().m3151a(str2, jCurrentTimeMillis);
                }
            }
        });
    }
}
