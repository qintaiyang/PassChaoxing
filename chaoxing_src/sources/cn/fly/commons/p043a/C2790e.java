package cn.fly.commons.p043a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2875r;
import cn.fly.commons.C2881x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3004e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.fly.commons.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2790e extends AbstractRunnableC2788c {
    public C2790e() {
        super("l", 0L, C2881x.m3681b("004fKdi@ci"), 86400L, AbstractRunnableC2788c.m2974a("l", (Long) 0L));
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() throws Throwable {
        long jM3159b = C2806ae.m3141b().m3159b("key_lgwst", 0L);
        if (C2963DH.SyncMtd.checkPermission(C2881x.m3681b("036cd8cbcicjchcbckRie)cicechehehchcj,dWckdcejecdfhcfhcgfeddfbddcgdkebecebfh")) && C2963DH.SyncMtd.checkPermission(C2881x.m3681b("036cd-cbcicjchcbckGieKcicechehehchcj1dPckecdcdcfhdkdkcgfeddfbddcgdkebecebfh")) && System.currentTimeMillis() - jM3159b >= 1800000) {
            C2875r.m3630a(new AbstractC3003d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.e.1
                @Override // cn.fly.tools.utils.AbstractC3003d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo3001a(ArrayList<HashMap<String, Object>> arrayList) {
                    C2806ae.m3141b().m3151a("key_lgwst", System.currentTimeMillis());
                    C2790e.this.m3009a(arrayList);
                }
            });
        } else {
            m3009a((ArrayList<HashMap<String, Object>>) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3009a(ArrayList<HashMap<String, Object>> arrayList) {
        try {
            m3010a(arrayList, 2);
            m3010a(arrayList, 1);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
    }

    /* renamed from: a */
    private void m3010a(final ArrayList<HashMap<String, Object>> arrayList, final int i9) {
        C2963DH.RequestBuilder mbcdi = C2963DH.requester(FlySDK.getContext()).getMcdi().getMbcdi();
        if (i9 == 1) {
            mbcdi.getPosCommForce(30, 0, true, false);
        } else {
            mbcdi.getPosCommForce(0, 15, true, false);
        }
        mbcdi.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.e.2
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                List posCommForce = dHResponse.getPosCommForce(new int[0]);
                if (posCommForce == null || posCommForce.isEmpty()) {
                    return;
                }
                List<HashMap<String, Object>> listM2980a = C2790e.this.m2980a(posCommForce);
                if (listM2980a != null && !listM2980a.isEmpty()) {
                    for (HashMap<String, Object> map : listM2980a) {
                        if (map != null && !map.isEmpty()) {
                            C2790e.this.m2988a(map, map);
                            String mcdi = dHResponse.getMcdi();
                            String mbcdi2 = dHResponse.getMbcdi();
                            if (!TextUtils.isEmpty(mbcdi2)) {
                                map.put("cbsmt", mbcdi2);
                            }
                            if (!TextUtils.isEmpty(mcdi)) {
                                map.put("cssmt", mcdi);
                            }
                            if (C2790e.this.m2995h()) {
                                map.put("pt", 1);
                            } else {
                                map.put("pt", 2);
                            }
                            map.put("lctpmt", Integer.valueOf(i9));
                            ArrayList arrayList2 = arrayList;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                map.put("wilmt", arrayList);
                            }
                            C2790e.this.m2986a("LCMT", map);
                        }
                    }
                }
                if (i9 == 1) {
                    C3004e.m4950a().m4972a(posCommForce.get(posCommForce.size() - 1));
                }
            }
        });
    }
}
