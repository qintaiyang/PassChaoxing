package cn.fly.commons.p076a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3397x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3454h;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3520e;
import cn.fly.tools.utils.Data;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3307f extends AbstractRunnableC3304c {

    /* renamed from: c */
    private static volatile a f4716c;

    /* renamed from: cn.fly.commons.a.f$a */
    public class a {

        /* renamed from: b */
        private long f4719b;

        /* renamed from: c */
        private long f4720c;

        /* renamed from: d */
        private AtomicInteger f4721d;

        private a() {
            this.f4721d = new AtomicInteger(0);
            C3520e.m8241a().m8262a(new C3520e.a() { // from class: cn.fly.commons.a.f.a.1
                @Override // cn.fly.tools.utils.C3520e.a
                /* renamed from: a */
                public void mo6310a() {
                    if (!C3327c.m6562d()) {
                        return;
                    }
                    if (System.currentTimeMillis() - a.this.f4719b >= ((Integer) C3327c.m6532a("gpdi", 120)).intValue() * 1000) {
                        FlyLog.getInstance().m7919d("[cl] tme > ", new Object[0]);
                        a.this.m6305a();
                        a.this.f4719b = System.currentTimeMillis();
                    }
                    a.this.m6306b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m6306b() {
            if (this.f4721d.get() >= 3 || System.currentTimeMillis() - this.f4720c < ((Integer) C3327c.m6532a("gpdi", 120)).intValue() * 1000) {
                return;
            }
            m6308c();
        }

        /* renamed from: c */
        private void m6308c() {
            float fM7767a;
            Object objM8266c = C3520e.m8241a().m8266c();
            this.f4721d.getAndIncrement();
            this.f4720c = System.currentTimeMillis();
            Object objM8265b = C3520e.m8241a().m8265b();
            if (objM8266c == null || objM8265b == null) {
                fM7767a = 0.0f;
            } else {
                try {
                    fM7767a = new C3454h.a(objM8266c).m7767a(objM8265b);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                    return;
                }
            }
            if (objM8266c != null) {
                if (objM8265b == null || fM7767a > ((Float) C3327c.m6532a("gped", Float.valueOf(10.0f))).floatValue()) {
                    FlyLog.getInstance().m7919d("[cl] cur != las", new Object[0]);
                    C3520e.m8241a().m8263a(objM8266c);
                    C3307f.this.m6268a(objM8266c);
                    RunnableC3305d.m6293a().m6296a(C3307f.this, 0L, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m6305a() {
            this.f4721d.getAndSet(0);
        }
    }

    public C3307f() {
        super(C3397x.m6972b("0022cjCf"), 0L, C3397x.m6972b("006Pcj1f3diWcig"), 60L, AbstractRunnableC3304c.m6265a(C3397x.m6972b("0022cjCf"), (Long) 0L));
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        HashMap<String, Object> map;
        if (this.f4687b == null) {
            m6302n();
            return;
        }
        FlyLog.getInstance().m7919d("[cl] paramObj not null", new Object[0]);
        Object obj = this.f4687b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        List<HashMap<String, Object>> listM6271a = m6271a((List) arrayList);
        if (listM6271a == null || listM6271a.isEmpty() || (map = listM6271a.get(listM6271a.size() - 1)) == null || map.isEmpty()) {
            return;
        }
        map.put(AdvertisementOption.PRIORITY_VALID_TIME, 4);
        m6277a("O_LCMT", map);
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: d */
    public void mo6282d() {
        if (f4716c == null) {
            f4716c = new a();
        }
    }

    /* renamed from: n */
    private void m6302n() {
        C3479DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).getMbcdi().getMcdi().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.f.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                List<HashMap<String, Object>> listM6271a;
                JSONObject jSONObject;
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty() || (listM6271a = C3307f.this.m6271a(dHResponse.getPosCommForce(new int[0]))) == null || listM6271a.isEmpty()) {
                    return;
                }
                HashMap<String, Object> map = listM6271a.get(listM6271a.size() - 1);
                if (map == null || map.isEmpty()) {
                    return;
                }
                C3307f.this.m6279a(map, map);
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
                    jSONObject = new JSONObject((Map) C3307f.this.m6280b(dHResponse.getPosCommForce(new int[0]).get(listM6271a.size() - 1)));
                } else {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("ltdmt", map2.get("ltdmt"));
                    treeMap.put("lndmt", map2.get("lndmt"));
                    jSONObject = new JSONObject((Map) treeMap);
                }
                String strMD5 = Data.MD5(jSONObject.toString());
                C3322ae c3322aeM6432b = C3322ae.m6432b();
                String str = C3322ae.f4812g;
                String strM6451b = c3322aeM6432b.m6451b(str, (String) null);
                C3322ae c3322aeM6432b2 = C3322ae.m6432b();
                String str2 = C3322ae.f4813h;
                long jM6450b = c3322aeM6432b2.m6450b(str2, 0L);
                long jLongValue = ((Long) C3307f.this.m6270a(C3397x.m6972b("006WcjQf+di>cif"), (String) 3600L)).longValue() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strM6451b) || !strM6451b.equals(strMD5) || jCurrentTimeMillis - jM6450b >= jLongValue) {
                    int i11 = C3307f.this.m6286h() ? 1 : jCurrentTimeMillis - jM6450b >= jLongValue ? 2 : 3;
                    map.put(AdvertisementOption.PRIORITY_VALID_TIME, Integer.valueOf(i11));
                    if (map2 != null && !map2.isEmpty()) {
                        map2.put(AdvertisementOption.PRIORITY_VALID_TIME, Integer.valueOf(i11));
                    }
                    C3307f.this.m6277a("O_LCMT", map);
                    C3322ae.m6432b().m6444a(str, strMD5);
                    C3322ae.m6432b().m6442a(str2, jCurrentTimeMillis);
                }
            }
        });
    }
}
