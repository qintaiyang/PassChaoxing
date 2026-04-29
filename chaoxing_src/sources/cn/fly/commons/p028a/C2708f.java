package cn.fly.commons.p028a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2798x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.b.h;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2708f extends AbstractRunnableC2705c {

    /* renamed from: c */
    private static volatile a f2767c;

    /* renamed from: cn.fly.commons.a.f$a */
    public class a {

        /* renamed from: b */
        private long f2770b;

        /* renamed from: c */
        private long f2771c;

        /* renamed from: d */
        private AtomicInteger f2772d;

        private a() {
            this.f2772d = new AtomicInteger(0);
            e.a().a(new e.a() { // from class: cn.fly.commons.a.f.a.1
                /* renamed from: a */
                public void m2719a() {
                    if (!C2728c.m2983d()) {
                        return;
                    }
                    if (System.currentTimeMillis() - a.this.f2770b >= ((Integer) C2728c.m2953a("gpdi", 120)).intValue() * 1000) {
                        FlyLog.getInstance().d("[cl] tme > ", new Object[0]);
                        a.this.m2714a();
                        a.this.f2770b = System.currentTimeMillis();
                    }
                    a.this.m2715b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m2715b() {
            if (this.f2772d.get() >= 3 || System.currentTimeMillis() - this.f2771c < ((Integer) C2728c.m2953a("gpdi", 120)).intValue() * 1000) {
                return;
            }
            m2717c();
        }

        /* renamed from: c */
        private void m2717c() {
            float fA;
            Object objC = e.a().c();
            this.f2772d.getAndIncrement();
            this.f2771c = System.currentTimeMillis();
            Object objB = e.a().b();
            if (objC == null || objB == null) {
                fA = 0.0f;
            } else {
                try {
                    fA = new h.a(objC).a(objB);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    return;
                }
            }
            if (objC != null) {
                if (objB == null || fA > ((Float) C2728c.m2953a("gped", Float.valueOf(10.0f))).floatValue()) {
                    FlyLog.getInstance().d("[cl] cur != las", new Object[0]);
                    e.a().a(objC);
                    C2708f.this.m2672a(objC);
                    RunnableC2706d.m2700a().m2703a(C2708f.this, 0L, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m2714a() {
            this.f2772d.getAndSet(0);
        }
    }

    public C2708f() {
        super(C2798x.m3412b("0022cjCf"), 0L, C2798x.m3412b("006Pcj1f3diWcig"), 60L, AbstractRunnableC2705c.m2669a(C2798x.m3412b("0022cjCf"), (Long) 0L));
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        HashMap<String, Object> map;
        if (this.f2738b == null) {
            m2711n();
            return;
        }
        FlyLog.getInstance().d("[cl] paramObj not null", new Object[0]);
        Object obj = this.f2738b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        List<HashMap<String, Object>> listM2675a = m2675a((List) arrayList);
        if (listM2675a == null || listM2675a.isEmpty() || (map = listM2675a.get(listM2675a.size() - 1)) == null || map.isEmpty()) {
            return;
        }
        map.put("pt", 4);
        m2681a("O_LCMT", map);
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: d */
    public void mo2686d() {
        if (f2767c == null) {
            f2767c = new a();
        }
    }

    /* renamed from: n */
    private void m2711n() {
        DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).getMbcdi().getMcdi().request(new DH.DHResponder() { // from class: cn.fly.commons.a.f.1
            public void onResponse(DH.DHResponse dHResponse) {
                List<HashMap<String, Object>> listM2675a;
                JSONObject jSONObject;
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty() || (listM2675a = C2708f.this.m2675a(dHResponse.getPosCommForce(new int[0]))) == null || listM2675a.isEmpty()) {
                    return;
                }
                HashMap<String, Object> map = listM2675a.get(listM2675a.size() - 1);
                if (map == null || map.isEmpty()) {
                    return;
                }
                C2708f.this.m2683a(map, map);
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
                    jSONObject = new JSONObject(C2708f.this.m2684b(dHResponse.getPosCommForce(new int[0]).get(listM2675a.size() - 1)));
                } else {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("ltdmt", map2.get("ltdmt"));
                    treeMap.put("lndmt", map2.get("lndmt"));
                    jSONObject = new JSONObject(treeMap);
                }
                String strMD5 = Data.MD5(jSONObject.toString());
                C2723ae c2723aeM2847b = C2723ae.m2847b();
                String str = C2723ae.f2863g;
                String strM2866b = c2723aeM2847b.m2866b(str, (String) null);
                C2723ae c2723aeM2847b2 = C2723ae.m2847b();
                String str2 = C2723ae.f2864h;
                long jM2865b = c2723aeM2847b2.m2865b(str2, 0L);
                long jLongValue = ((Long) C2708f.this.m2674a(C2798x.m3412b("006WcjQf+di>cif"), (String) 3600L)).longValue() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strM2866b) || !strM2866b.equals(strMD5) || jCurrentTimeMillis - jM2865b >= jLongValue) {
                    int i2 = C2708f.this.m2690h() ? 1 : jCurrentTimeMillis - jM2865b >= jLongValue ? 2 : 3;
                    map.put("pt", Integer.valueOf(i2));
                    if (map2 != null && !map2.isEmpty()) {
                        map2.put("pt", Integer.valueOf(i2));
                    }
                    C2708f.this.m2681a("O_LCMT", map);
                    C2723ae.m2847b().m2859a(str, strMD5);
                    C2723ae.m2847b().m2857a(str2, jCurrentTimeMillis);
                }
            }
        });
    }
}
