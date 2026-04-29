package cn.fly.commons.p043a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2872o;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3010k;
import cn.fly.tools.utils.Data;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.a.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2799n extends AbstractRunnableC2788c {
    public C2799n() {
        super(C2872o.m3608a("0020fgdi"), 0L, C2872o.m3608a("005Kfgdiej(dj"), 3600L, AbstractRunnableC2788c.m2974a(C2872o.m3608a("0020fgdi"), (Long) 0L));
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        m3072n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m3072n() {
        C2963DH.requester(FlySDK.getContext()).getMwfo().getMwlfo().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.n.2
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                HashMap<String, Object> map = new HashMap<>();
                HashMap<String, Object> mwfo = dHResponse.getMwfo();
                if (mwfo == null) {
                    return;
                }
                String str = (String) mwfo.get("bsmt");
                String str2 = (String) mwfo.get("ssmt");
                if (!TextUtils.isEmpty(str)) {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        Iterator<HashMap<String, Object>> it = mwlfo.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            HashMap<String, Object> next = it.next();
                            Object obj = next.get(C2872o.m3608a("005,fjeleleefl"));
                            if (obj != null && String.valueOf(obj).equals(str)) {
                                map.putAll(next);
                                break;
                            }
                        }
                        map.remove(C2872o.m3608a("005Jfjeleleefl"));
                        map.remove(C2872o.m3608a("004Teleleefl"));
                    }
                } else if (TextUtils.isEmpty(str2) || C2872o.m3608a("014$iedgEeGeh_eCdkfg'e_iffifididcig").equalsIgnoreCase(str2)) {
                    return;
                }
                map.putAll(mwfo);
                map.put("ssmt", str2);
                map.put("bsmt", str);
                C2799n.this.m2987a("WIMT", map, true);
                TreeMap treeMap = new TreeMap();
                treeMap.put("ssmt", str2);
                treeMap.put("bsmt", str);
                C2806ae.m3141b().m3153a(C2806ae.f3107i, Data.MD5(new JSONObject(treeMap).toString()));
            }
        });
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: d */
    public void mo2991d() {
        C3010k.m5039a().m5042a(getClass().getName(), new C3010k.a() { // from class: cn.fly.commons.a.n.1
            @Override // cn.fly.tools.utils.C3010k.a
            /* renamed from: a */
            public void mo3073a() {
                if (C2799n.this.mo2993f()) {
                    C2799n.this.m3072n();
                }
            }
        });
    }
}
