package cn.fly.commons.p076a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3397x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3520e;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.fly.commons.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3306e extends AbstractRunnableC3304c {
    public C3306e() {
        super(NotifyType.LIGHTS, 0L, C3397x.m6972b("004fKdi@ci"), 86400L, AbstractRunnableC3304c.m6265a(NotifyType.LIGHTS, (Long) 0L));
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() throws Throwable {
        long jM6450b = C3322ae.m6432b().m6450b("key_lgwst", 0L);
        if (C3479DH.SyncMtd.checkPermission(C3397x.m6972b("036cd8cbcicjchcbckRie)cicechehehchcj,dWckdcejecdfhcfhcgfeddfbddcgdkebecebfh")) && C3479DH.SyncMtd.checkPermission(C3397x.m6972b("036cd-cbcicjchcbckGieKcicechehehchcj1dPckecdcdcfhdkdkcgfeddfbddcgdkebecebfh")) && System.currentTimeMillis() - jM6450b >= 1800000) {
            C3391r.m6921a(new AbstractC3519d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.e.1
                @Override // cn.fly.tools.utils.AbstractC3519d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo6292a(ArrayList<HashMap<String, Object>> arrayList) {
                    C3322ae.m6432b().m6442a("key_lgwst", System.currentTimeMillis());
                    C3306e.this.m6300a(arrayList);
                }
            });
        } else {
            m6300a((ArrayList<HashMap<String, Object>>) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6300a(ArrayList<HashMap<String, Object>> arrayList) {
        try {
            m6301a(arrayList, 2);
            m6301a(arrayList, 1);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    /* renamed from: a */
    private void m6301a(final ArrayList<HashMap<String, Object>> arrayList, final int i11) {
        C3479DH.RequestBuilder mbcdi = C3479DH.requester(FlySDK.getContext()).getMcdi().getMbcdi();
        if (i11 == 1) {
            mbcdi.getPosCommForce(30, 0, true, false);
        } else {
            mbcdi.getPosCommForce(0, 15, true, false);
        }
        mbcdi.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.e.2
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                List posCommForce = dHResponse.getPosCommForce(new int[0]);
                if (posCommForce == null || posCommForce.isEmpty()) {
                    return;
                }
                List<HashMap<String, Object>> listM6271a = C3306e.this.m6271a(posCommForce);
                if (listM6271a != null && !listM6271a.isEmpty()) {
                    for (HashMap<String, Object> map : listM6271a) {
                        if (map != null && !map.isEmpty()) {
                            C3306e.this.m6279a(map, map);
                            String mcdi = dHResponse.getMcdi();
                            String mbcdi2 = dHResponse.getMbcdi();
                            if (!TextUtils.isEmpty(mbcdi2)) {
                                map.put("cbsmt", mbcdi2);
                            }
                            if (!TextUtils.isEmpty(mcdi)) {
                                map.put("cssmt", mcdi);
                            }
                            if (C3306e.this.m6286h()) {
                                map.put(AdvertisementOption.PRIORITY_VALID_TIME, 1);
                            } else {
                                map.put(AdvertisementOption.PRIORITY_VALID_TIME, 2);
                            }
                            map.put("lctpmt", Integer.valueOf(i11));
                            ArrayList arrayList2 = arrayList;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                map.put("wilmt", arrayList);
                            }
                            C3306e.this.m6277a("LCMT", map);
                        }
                    }
                }
                if (i11 == 1) {
                    C3520e.m8241a().m8263a(posCommForce.get(posCommForce.size() - 1));
                }
            }
        });
    }
}
