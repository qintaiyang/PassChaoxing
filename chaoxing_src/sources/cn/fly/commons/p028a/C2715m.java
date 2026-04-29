package cn.fly.commons.p028a;

import android.content.pm.ApplicationInfo;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2780f;
import cn.fly.commons.C2784j;
import cn.fly.commons.C2791q;
import cn.fly.commons.C2798x;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.C2848c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.DH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.fly.commons.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2715m extends AbstractRunnableC2705c {

    /* renamed from: c */
    private static final String f2793c = C2798x.m3412b("0168edecdkebcgdjfkedfgecekcgebddgbfh");

    /* renamed from: d */
    private static final String f2794d = C2798x.m3412b("016'edecdkebcgfbecddedfhekcgekecebec");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Object m2766b(HashMap<String, Object> map) {
        try {
            map.put(C2798x.m3412b("005bifDec;h"), Long.valueOf(System.currentTimeMillis()));
            return m2767b(map, C2784j.m3284a().m3292a("gclg") + C2798x.m3412b("004kbif"));
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    public C2715m() {
        super(C2798x.m3412b("002if"), 0L, C2798x.m3412b("005ifMdi:ci"), 86400L, AbstractRunnableC2705c.m2669a(C2798x.m3412b("002if"), (Long) 0L));
    }

    /* renamed from: o */
    private void m2769o() {
        DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.a.m.1
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                final List list;
                HashMap<String, Object> map = new HashMap<>();
                String strM3341a = C2791q.m3341a();
                String strM3241a = C2780f.m3241a((FlyProduct) null);
                map.put(C2798x.m3412b("006ciiMdg,e?db"), strM3341a);
                map.put(C2798x.m3412b("006ciiiBdgdi"), DH.SyncMtd.getPackageName());
                map.put(C2798x.m3412b("006cii>ccTeNci"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
                map.put(C2798x.m3412b("0048cbcfchcb"), strM3241a);
                map.put(C2798x.m3412b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                map.put(C2798x.m3412b("011deh_efcjcidgVh$db3ie"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C2798x.m3412b("009fc]eh;h2fjYif)ecYh"), Long.valueOf(C2723ae.m2847b().m2865b(C2715m.f2793c, 0L)));
                String strEncodeToString = Base64.encodeToString((strM3341a + ":" + strM3241a).getBytes("utf-8"), 2);
                map.put(C2798x.m3412b("009fc!ehKhRfjDifKddcb"), strEncodeToString);
                HashMap map2 = (HashMap) C2715m.m2767b(map, C2784j.m3284a().m3292a("gclg") + C2798x.m3412b("004k_cc%if"));
                if (map2 == null || map2.size() == 0 || (list = (List) map2.get(C2798x.m3412b("004iZdgdieh"))) == null || list.size() <= 0) {
                    return;
                }
                C2723ae.m2847b().m2857a(C2715m.f2793c, System.currentTimeMillis());
                final ArrayList arrayList = new ArrayList();
                FlyLog.getInstance().d("[dhss] vpl", new Object[0]);
                DH.RequestBuilder requestBuilderRequester = DH.requester(FlySDK.getContext());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    requestBuilderRequester.getMpfos(180000, (String) it.next(), 0);
                }
                requestBuilderRequester.request(new DH.DHResponder() { // from class: cn.fly.commons.a.m.1.1
                    public void onResponse(DH.DHResponse dHResponse2) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            try {
                                Object mpfos = dHResponse2.getMpfos(new int[]{i2});
                                if (mpfos != null) {
                                    String str = (String) list.get(i2);
                                    ApplicationInfo applicationInfoM4007a = C2848c.m4007a(mpfos, str);
                                    HashMap map3 = new HashMap();
                                    map3.put(C2798x.m3412b("006ciiiSdgdi"), str);
                                    map3.put(C2798x.m3412b("006cii8cc7e_ci"), C2848c.m4013c(mpfos, str));
                                    if (applicationInfoM4007a != null) {
                                        int i3 = applicationInfoM4007a.flags;
                                        boolean z = true;
                                        boolean z2 = (i3 & 1) == 1;
                                        boolean z3 = (i3 & 128) != 0;
                                        String strM3412b = C2798x.m3412b("0054chehehdbeh");
                                        if (!z2 && !z3) {
                                            z = false;
                                        }
                                        map3.put(strM3412b, Boolean.valueOf(z));
                                    }
                                    arrayList.add(map3);
                                }
                            } catch (Throwable th) {
                                FlyLog.getInstance().d(th);
                            }
                        }
                    }
                });
                map.remove(C2798x.m3412b("011dehCefcjcidgXhHdb4ie"));
                map.remove(C2798x.m3412b("009fcTehKhEfjWif6ecHh"));
                map.remove(C2798x.m3412b("009fcQeh@hZfj,ifEddcb"));
                map.put(C2798x.m3412b("005XcecjcbRef"), DH.SyncMtd.getModelForFly());
                map.put(C2798x.m3412b("008IcbIchehZchceHe"), Long.valueOf(System.currentTimeMillis()));
                map.put(C2798x.m3412b("002Cchcb"), strEncodeToString);
                map.put(C2798x.m3412b("004iJdgdieh"), arrayList);
                Object objM2766b = C2715m.this.m2766b(map);
                if (objM2766b == null) {
                    objM2766b = C2715m.this.m2766b(map);
                }
                if (objM2766b == null) {
                    C2715m.this.m2770a(map);
                }
            }
        });
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            try {
                Thread.sleep(((Long) m2674a(m2687e(), (String) 0L)).longValue() * 1000);
                HashMap<String, Object> map = (HashMap) C2723ae.m2847b().m2872c(f2794d, null);
                if (map != null && !map.isEmpty() && m2766b(map) != null) {
                    m2770a((HashMap<String, Object>) null);
                }
            } catch (Throwable unused) {
            }
            m2769o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Object m2767b(HashMap<String, Object> map, String str) throws Throwable {
        if (!C2728c.m2983d()) {
            return null;
        }
        return new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b67" + C2798x.m3412b("023[ge'c+gc<bcGghcbhjgcOeUdeTeYcbIeZgkgc0e]gdgige>cYiede"), "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1").requestSynchronized(map, str, false);
    }

    /* renamed from: a */
    public synchronized void m2770a(HashMap<String, Object> map) {
        try {
            if (map == null) {
                C2723ae.m2847b().m2867b(f2794d);
            } else {
                C2723ae.m2847b().m2868b(f2794d, map);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
