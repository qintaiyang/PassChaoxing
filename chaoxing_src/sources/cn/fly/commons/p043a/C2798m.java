package cn.fly.commons.p043a;

import android.content.pm.ApplicationInfo;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2863f;
import cn.fly.commons.C2867j;
import cn.fly.commons.C2874q;
import cn.fly.commons.C2881x;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.C2947c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.C2963DH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.fly.commons.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2798m extends AbstractRunnableC2788c {

    /* renamed from: c */
    private static final String f3035c = C2881x.m3681b("0168edecdkebcgdjfkedfgecekcgebddgbfh");

    /* renamed from: d */
    private static final String f3036d = C2881x.m3681b("016'edecdkebcgfbecddedfhekcgekecebec");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Object m3066b(HashMap<String, Object> map) {
        try {
            map.put(C2881x.m3681b("005bifDec;h"), Long.valueOf(System.currentTimeMillis()));
            return m3067b(map, C2867j.m3556a().m3564a("gclg") + C2881x.m3681b("004kbif"));
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    public C2798m() {
        super(C2881x.m3681b("002if"), 0L, C2881x.m3681b("005ifMdi:ci"), 86400L, AbstractRunnableC2788c.m2974a(C2881x.m3681b("002if"), (Long) 0L));
    }

    /* renamed from: o */
    private void m3069o() {
        C2963DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.m.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                final List list;
                HashMap<String, Object> map = new HashMap<>();
                String strM3613a = C2874q.m3613a();
                String strM3520a = C2863f.m3520a((FlyProduct) null);
                map.put(C2881x.m3681b("006ciiMdg,e?db"), strM3613a);
                map.put(C2881x.m3681b("006ciiiBdgdi"), C2963DH.SyncMtd.getPackageName());
                map.put(C2881x.m3681b("006cii>ccTeNci"), Integer.valueOf(C2963DH.SyncMtd.getAppVersion()));
                map.put(C2881x.m3681b("0048cbcfchcb"), strM3520a);
                map.put(C2881x.m3681b("004ifch"), Integer.valueOf(C2963DH.SyncMtd.getPlatformCode()));
                map.put(C2881x.m3681b("011deh_efcjcidgVh$db3ie"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C2881x.m3681b("009fc]eh;h2fjYif)ecYh"), Long.valueOf(C2806ae.m3141b().m3159b(C2798m.f3035c, 0L)));
                String strEncodeToString = Base64.encodeToString((strM3613a + ":" + strM3520a).getBytes("utf-8"), 2);
                map.put(C2881x.m3681b("009fc!ehKhRfjDifKddcb"), strEncodeToString);
                HashMap map2 = (HashMap) C2798m.m3067b(map, C2867j.m3556a().m3564a("gclg") + C2881x.m3681b("004k_cc%if"));
                if (map2 == null || map2.size() == 0 || (list = (List) map2.get(C2881x.m3681b("004iZdgdieh"))) == null || list.size() <= 0) {
                    return;
                }
                C2806ae.m3141b().m3151a(C2798m.f3035c, System.currentTimeMillis());
                final ArrayList arrayList = new ArrayList();
                FlyLog.getInstance().m4628d("[dhss] vpl", new Object[0]);
                C2963DH.RequestBuilder requestBuilderRequester = C2963DH.requester(FlySDK.getContext());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    requestBuilderRequester.getMpfos(C2963DH.GPI_STRATEGY_VALIDITY_3_MINUTE, (String) it.next(), 0);
                }
                requestBuilderRequester.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.m.1.1
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse2) {
                        int size = list.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            try {
                                Object mpfos = dHResponse2.getMpfos(i9);
                                if (mpfos != null) {
                                    String str = (String) list.get(i9);
                                    ApplicationInfo applicationInfoM4605a = C2947c.m4605a(mpfos, str);
                                    HashMap map3 = new HashMap();
                                    map3.put(C2881x.m3681b("006ciiiSdgdi"), str);
                                    map3.put(C2881x.m3681b("006cii8cc7e_ci"), C2947c.m4611c(mpfos, str));
                                    if (applicationInfoM4605a != null) {
                                        int i10 = applicationInfoM4605a.flags;
                                        boolean z9 = true;
                                        boolean z10 = (i10 & 1) == 1;
                                        boolean z11 = (i10 & 128) != 0;
                                        String strM3681b = C2881x.m3681b("0054chehehdbeh");
                                        if (!z10 && !z11) {
                                            z9 = false;
                                        }
                                        map3.put(strM3681b, Boolean.valueOf(z9));
                                    }
                                    arrayList.add(map3);
                                }
                            } catch (Throwable th) {
                                FlyLog.getInstance().m4629d(th);
                            }
                        }
                    }
                });
                map.remove(C2881x.m3681b("011dehCefcjcidgXhHdb4ie"));
                map.remove(C2881x.m3681b("009fcTehKhEfjWif6ecHh"));
                map.remove(C2881x.m3681b("009fcQeh@hZfj,ifEddcb"));
                map.put(C2881x.m3681b("005XcecjcbRef"), C2963DH.SyncMtd.getModelForFly());
                map.put(C2881x.m3681b("008IcbIchehZchceHe"), Long.valueOf(System.currentTimeMillis()));
                map.put(C2881x.m3681b("002Cchcb"), strEncodeToString);
                map.put(C2881x.m3681b("004iJdgdieh"), arrayList);
                Object objM3066b = C2798m.this.m3066b(map);
                if (objM3066b == null) {
                    objM3066b = C2798m.this.m3066b(map);
                }
                if (objM3066b == null) {
                    C2798m.this.m3070a(map);
                }
            }
        });
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            try {
                Thread.sleep(((Long) m2979a(m2992e(), (String) 0L)).longValue() * 1000);
                HashMap<String, Object> map = (HashMap) C2806ae.m3141b().m3166c(f3036d, null);
                if (map != null && !map.isEmpty() && m3066b(map) != null) {
                    m3070a((HashMap<String, Object>) null);
                }
            } catch (Throwable unused) {
            }
            m3069o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Object m3067b(HashMap<String, Object> map, String str) throws Throwable {
        if (!C2811c.m3271d()) {
            return null;
        }
        return new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b67" + C2881x.m3681b("023[ge'c+gc<bcGghcbhjgcOeUdeTeYcbIeZgkgc0e]gdgige>cYiede"), "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1").requestSynchronized(map, str, false);
    }

    /* renamed from: a */
    public synchronized void m3070a(HashMap<String, Object> map) {
        try {
            if (map == null) {
                C2806ae.m3141b().m3161b(f3036d);
            } else {
                C2806ae.m3141b().m3162b(f3036d, map);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
