package cn.fly.commons.p076a;

import android.content.pm.ApplicationInfo;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3379f;
import cn.fly.commons.C3383j;
import cn.fly.commons.C3390q;
import cn.fly.commons.C3397x;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.C3463c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.C3479DH;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.fly.commons.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3314m extends AbstractRunnableC3304c {

    /* renamed from: c */
    private static final String f4742c = C3397x.m6972b("0168edecdkebcgdjfkedfgecekcgebddgbfh");

    /* renamed from: d */
    private static final String f4743d = C3397x.m6972b("016'edecdkebcgfbecddedfhekcgekecebec");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Object m6357b(HashMap<String, Object> map) {
        try {
            map.put(C3397x.m6972b("005bifDec;h"), Long.valueOf(System.currentTimeMillis()));
            return m6358b(map, C3383j.m6847a().m6855a("gclg") + C3397x.m6972b("004kbif"));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    public C3314m() {
        super(C3397x.m6972b("002if"), 0L, C3397x.m6972b("005ifMdi:ci"), 86400L, AbstractRunnableC3304c.m6265a(C3397x.m6972b("002if"), (Long) 0L));
    }

    /* renamed from: o */
    private void m6360o() {
        C3479DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.m.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                final List list;
                HashMap<String, Object> map = new HashMap<>();
                String strM6904a = C3390q.m6904a();
                String strM6811a = C3379f.m6811a((FlyProduct) null);
                map.put(C3397x.m6972b("006ciiMdg,e?db"), strM6904a);
                map.put(C3397x.m6972b("006ciiiBdgdi"), C3479DH.SyncMtd.getPackageName());
                map.put(C3397x.m6972b("006cii>ccTeNci"), Integer.valueOf(C3479DH.SyncMtd.getAppVersion()));
                map.put(C3397x.m6972b("0048cbcfchcb"), strM6811a);
                map.put(C3397x.m6972b("004ifch"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
                map.put(C3397x.m6972b("011deh_efcjcidgVh$db3ie"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C3397x.m6972b("009fc]eh;h2fjYif)ecYh"), Long.valueOf(C3322ae.m6432b().m6450b(C3314m.f4742c, 0L)));
                String strEncodeToString = Base64.encodeToString((strM6904a + Constants.COLON_SEPARATOR + strM6811a).getBytes("utf-8"), 2);
                map.put(C3397x.m6972b("009fc!ehKhRfjDifKddcb"), strEncodeToString);
                HashMap map2 = (HashMap) C3314m.m6358b(map, C3383j.m6847a().m6855a("gclg") + C3397x.m6972b("004k_cc%if"));
                if (map2 == null || map2.size() == 0 || (list = (List) map2.get(C3397x.m6972b("004iZdgdieh"))) == null || list.size() <= 0) {
                    return;
                }
                C3322ae.m6432b().m6442a(C3314m.f4742c, System.currentTimeMillis());
                final ArrayList arrayList = new ArrayList();
                FlyLog.getInstance().m7919d("[dhss] vpl", new Object[0]);
                C3479DH.RequestBuilder requestBuilderRequester = C3479DH.requester(FlySDK.getContext());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    requestBuilderRequester.getMpfos(C3479DH.GPI_STRATEGY_VALIDITY_3_MINUTE, (String) it.next(), 0);
                }
                requestBuilderRequester.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.m.1.1
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse2) {
                        int size = list.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            try {
                                Object mpfos = dHResponse2.getMpfos(i11);
                                if (mpfos != null) {
                                    String str = (String) list.get(i11);
                                    ApplicationInfo applicationInfoM7896a = C3463c.m7896a(mpfos, str);
                                    HashMap map3 = new HashMap();
                                    map3.put(C3397x.m6972b("006ciiiSdgdi"), str);
                                    map3.put(C3397x.m6972b("006cii8cc7e_ci"), C3463c.m7902c(mpfos, str));
                                    if (applicationInfoM7896a != null) {
                                        int i12 = applicationInfoM7896a.flags;
                                        boolean z11 = true;
                                        boolean z12 = (i12 & 1) == 1;
                                        boolean z13 = (i12 & 128) != 0;
                                        String strM6972b = C3397x.m6972b("0054chehehdbeh");
                                        if (!z12 && !z13) {
                                            z11 = false;
                                        }
                                        map3.put(strM6972b, Boolean.valueOf(z11));
                                    }
                                    arrayList.add(map3);
                                }
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m7920d(th2);
                            }
                        }
                    }
                });
                map.remove(C3397x.m6972b("011dehCefcjcidgXhHdb4ie"));
                map.remove(C3397x.m6972b("009fcTehKhEfjWif6ecHh"));
                map.remove(C3397x.m6972b("009fcQeh@hZfj,ifEddcb"));
                map.put(C3397x.m6972b("005XcecjcbRef"), C3479DH.SyncMtd.getModelForFly());
                map.put(C3397x.m6972b("008IcbIchehZchceHe"), Long.valueOf(System.currentTimeMillis()));
                map.put(C3397x.m6972b("002Cchcb"), strEncodeToString);
                map.put(C3397x.m6972b("004iJdgdieh"), arrayList);
                Object objM6357b = C3314m.this.m6357b(map);
                if (objM6357b == null) {
                    objM6357b = C3314m.this.m6357b(map);
                }
                if (objM6357b == null) {
                    C3314m.this.m6361a(map);
                }
            }
        });
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            try {
                Thread.sleep(((Long) m6270a(m6283e(), (String) 0L)).longValue() * 1000);
                HashMap<String, Object> map = (HashMap) C3322ae.m6432b().m6457c(f4743d, null);
                if (map != null && !map.isEmpty() && m6357b(map) != null) {
                    m6361a((HashMap<String, Object>) null);
                }
            } catch (Throwable unused) {
            }
            m6360o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Object m6358b(HashMap<String, Object> map, String str) throws Throwable {
        if (!C3327c.m6562d()) {
            return null;
        }
        return new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b67" + C3397x.m6972b("023[ge'c+gc<bcGghcbhjgcOeUdeTeYcbIeZgkgc0e]gdgige>cYiede"), "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1").requestSynchronized(map, str, false);
    }

    /* renamed from: a */
    public synchronized void m6361a(HashMap<String, Object> map) {
        try {
            if (map == null) {
                C3322ae.m6432b().m6452b(f4743d);
            } else {
                C3322ae.m6432b().m6453b(f4743d, map);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
