package cn.fly.commons.p028a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2792r;
import cn.fly.commons.C2798x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.d;
import cn.fly.tools.utils.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.fly.commons.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2707e extends AbstractRunnableC2705c {
    public C2707e() {
        super("l", 0L, C2798x.m3412b("004fKdi@ci"), 86400L, AbstractRunnableC2705c.m2669a("l", (Long) 0L));
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() throws Throwable {
        long jM2865b = C2723ae.m2847b().m2865b("key_lgwst", 0L);
        if (DH.SyncMtd.checkPermission(C2798x.m3412b("036cd8cbcicjchcbckRie)cicechehehchcj,dWckdcejecdfhcfhcgfeddfbddcgdkebecebfh")) && DH.SyncMtd.checkPermission(C2798x.m3412b("036cd-cbcicjchcbckGieKcicechehehchcj1dPckecdcdcfhdkdkcgfeddfbddcgdkebecebfh")) && System.currentTimeMillis() - jM2865b >= 1800000) {
            C2792r.m3358a(new d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.e.1
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void m2709a(ArrayList<HashMap<String, Object>> arrayList) {
                    C2723ae.m2847b().m2857a("key_lgwst", System.currentTimeMillis());
                    C2707e.this.m2707a(arrayList);
                }
            });
        } else {
            m2707a((ArrayList<HashMap<String, Object>>) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2707a(ArrayList<HashMap<String, Object>> arrayList) {
        try {
            m2708a(arrayList, 2);
            m2708a(arrayList, 1);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    /* renamed from: a */
    private void m2708a(final ArrayList<HashMap<String, Object>> arrayList, final int i2) {
        DH.RequestBuilder mbcdi = DH.requester(FlySDK.getContext()).getMcdi().getMbcdi();
        if (i2 == 1) {
            mbcdi.getPosCommForce(30, 0, true, false);
        } else {
            mbcdi.getPosCommForce(0, 15, true, false);
        }
        mbcdi.request(new DH.DHResponder() { // from class: cn.fly.commons.a.e.2
            public void onResponse(DH.DHResponse dHResponse) {
                List posCommForce = dHResponse.getPosCommForce(new int[0]);
                if (posCommForce == null || posCommForce.isEmpty()) {
                    return;
                }
                List<HashMap<String, Object>> listM2675a = C2707e.this.m2675a(posCommForce);
                if (listM2675a != null && !listM2675a.isEmpty()) {
                    for (HashMap<String, Object> map : listM2675a) {
                        if (map != null && !map.isEmpty()) {
                            C2707e.this.m2683a(map, map);
                            String mcdi = dHResponse.getMcdi();
                            String mbcdi2 = dHResponse.getMbcdi();
                            if (!TextUtils.isEmpty(mbcdi2)) {
                                map.put("cbsmt", mbcdi2);
                            }
                            if (!TextUtils.isEmpty(mcdi)) {
                                map.put("cssmt", mcdi);
                            }
                            if (C2707e.this.m2690h()) {
                                map.put("pt", 1);
                            } else {
                                map.put("pt", 2);
                            }
                            map.put("lctpmt", Integer.valueOf(i2));
                            ArrayList arrayList2 = arrayList;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                map.put("wilmt", arrayList);
                            }
                            C2707e.this.m2681a("LCMT", map);
                        }
                    }
                }
                if (i2 == 1) {
                    e.a().a(posCommForce.get(posCommForce.size() - 1));
                }
            }
        });
    }
}
