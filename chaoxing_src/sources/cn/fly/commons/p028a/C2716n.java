package cn.fly.commons.p028a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2789o;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.a.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2716n extends AbstractRunnableC2705c {
    public C2716n() {
        super(C2789o.m3336a("0020fgdi"), 0L, C2789o.m3336a("005Kfgdiej(dj"), 3600L, AbstractRunnableC2705c.m2669a(C2789o.m3336a("0020fgdi"), (Long) 0L));
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        m2772n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m2772n() {
        DH.requester(FlySDK.getContext()).getMwfo().getMwlfo().request(new DH.DHResponder() { // from class: cn.fly.commons.a.n.2
            public void onResponse(DH.DHResponse dHResponse) {
                HashMap<String, Object> map = new HashMap<>();
                HashMap mwfo = dHResponse.getMwfo();
                if (mwfo == null) {
                    return;
                }
                String str = (String) mwfo.get("bsmt");
                String str2 = (String) mwfo.get("ssmt");
                if (!TextUtils.isEmpty(str)) {
                    ArrayList mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        Iterator it = mwlfo.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            HashMap map2 = (HashMap) it.next();
                            Object obj = map2.get(C2789o.m3336a("005,fjeleleefl"));
                            if (obj != null && String.valueOf(obj).equals(str)) {
                                map.putAll(map2);
                                break;
                            }
                        }
                        map.remove(C2789o.m3336a("005Jfjeleleefl"));
                        map.remove(C2789o.m3336a("004Teleleefl"));
                    }
                } else if (TextUtils.isEmpty(str2) || C2789o.m3336a("014$iedgEeGeh_eCdkfg'e_iffifididcig").equalsIgnoreCase(str2)) {
                    return;
                }
                map.putAll(mwfo);
                map.put("ssmt", str2);
                map.put("bsmt", str);
                C2716n.this.m2682a("WIMT", map, true);
                TreeMap treeMap = new TreeMap();
                treeMap.put("ssmt", str2);
                treeMap.put("bsmt", str);
                C2723ae.m2847b().m2859a(C2723ae.f2865i, Data.MD5(new JSONObject(treeMap).toString()));
            }
        });
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: d */
    public void mo2686d() {
        k.a().a(getClass().getName(), new k.a() { // from class: cn.fly.commons.a.n.1
            /* renamed from: a */
            public void m2773a() {
                if (C2716n.this.mo2688f()) {
                    C2716n.this.m2772n();
                }
            }
        });
    }
}
