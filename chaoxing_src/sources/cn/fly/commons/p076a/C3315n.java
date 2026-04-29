package cn.fly.commons.p076a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3388o;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3526k;
import cn.fly.tools.utils.Data;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.a.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3315n extends AbstractRunnableC3304c {
    public C3315n() {
        super(C3388o.m6899a("0020fgdi"), 0L, C3388o.m6899a("005Kfgdiej(dj"), 3600L, AbstractRunnableC3304c.m6265a(C3388o.m6899a("0020fgdi"), (Long) 0L));
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        m6363n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m6363n() {
        C3479DH.requester(FlySDK.getContext()).getMwfo().getMwlfo().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.n.2
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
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
                            Object obj = next.get(C3388o.m6899a("005,fjeleleefl"));
                            if (obj != null && String.valueOf(obj).equals(str)) {
                                map.putAll(next);
                                break;
                            }
                        }
                        map.remove(C3388o.m6899a("005Jfjeleleefl"));
                        map.remove(C3388o.m6899a("004Teleleefl"));
                    }
                } else if (TextUtils.isEmpty(str2) || C3388o.m6899a("014$iedgEeGeh_eCdkfg'e_iffifididcig").equalsIgnoreCase(str2)) {
                    return;
                }
                map.putAll(mwfo);
                map.put("ssmt", str2);
                map.put("bsmt", str);
                C3315n.this.m6278a("WIMT", map, true);
                TreeMap treeMap = new TreeMap();
                treeMap.put("ssmt", str2);
                treeMap.put("bsmt", str);
                C3322ae.m6432b().m6444a(C3322ae.f4814i, Data.MD5(new JSONObject((Map) treeMap).toString()));
            }
        });
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: d */
    public void mo6282d() {
        C3526k.m8330a().m8333a(getClass().getName(), new C3526k.a() { // from class: cn.fly.commons.a.n.1
            @Override // cn.fly.tools.utils.C3526k.a
            /* renamed from: a */
            public void mo6364a() {
                if (C3315n.this.mo6284f()) {
                    C3315n.this.m6363n();
                }
            }
        });
    }
}
