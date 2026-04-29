package cn.fly.commons.p076a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3387n;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3310i extends AbstractRunnableC3304c {
    public C3310i() {
        super(C3386m.m6881a("0039hkgehk"), 0L, C3386m.m6881a("006Ohkgehkgl^fl"), 2592000L, AbstractRunnableC3304c.m6265a(C3386m.m6881a("0039hkgehk"), (Long) 0L));
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        C3479DH.requester(FlySDK.getContext()).getSA().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.i.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                boolean z11;
                ArrayList<HashMap<String, String>> sa2 = dHResponse.getSA();
                if (sa2 != null && !sa2.isEmpty()) {
                    long jM6450b = C3322ae.m6432b().m6450b(C3322ae.f4809d, 0L);
                    long jMo6291m = C3310i.this.mo6291m() * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jMo6291m >= jM6450b) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        ArrayList<HashMap<String, String>> arrayListFromFile = ResHelper.readArrayListFromFile(C3387n.f5118e, true);
                        Iterator<HashMap<String, String>> it = sa2.iterator();
                        loop0: while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str = it.next().get(C3386m.m6881a("003lCgjgl"));
                            if (!TextUtils.isEmpty(str)) {
                                Iterator<HashMap<String, String>> it2 = arrayListFromFile.iterator();
                                while (it2.hasNext()) {
                                    if (str.equals(it2.next().get(C3386m.m6881a("003l_gjgl")))) {
                                        break;
                                    }
                                }
                                z11 = true;
                                break loop0;
                            }
                        }
                    }
                    if (z11) {
                        C3310i.this.m6273a(0L, "SALMT", sa2);
                        ResHelper.saveArrayListToFile(sa2, C3387n.f5118e, true);
                        C3322ae.m6432b().m6442a(C3322ae.f4809d, jCurrentTimeMillis);
                    }
                }
            }
        });
    }
}
