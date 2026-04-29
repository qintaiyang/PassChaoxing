package cn.fly.commons.p028a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2787m;
import cn.fly.commons.C2788n;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2711i extends AbstractRunnableC2705c {
    public C2711i() {
        super(C2787m.m3318a("0039hkgehk"), 0L, C2787m.m3318a("006Ohkgehkgl^fl"), 2592000L, AbstractRunnableC2705c.m2669a(C2787m.m3318a("0039hkgehk"), (Long) 0L));
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        DH.requester(FlySDK.getContext()).getSA().request(new DH.DHResponder() { // from class: cn.fly.commons.a.i.1
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z;
                ArrayList sa = dHResponse.getSA();
                if (sa != null && !sa.isEmpty()) {
                    long jM2865b = C2723ae.m2847b().m2865b(C2723ae.f2860d, 0L);
                    long jMo2695m = C2711i.this.mo2695m() * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jMo2695m >= jM2865b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ArrayList arrayListFromFile = ResHelper.readArrayListFromFile(C2788n.f3169e, true);
                        Iterator it = sa.iterator();
                        loop0: while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str = (String) ((HashMap) it.next()).get(C2787m.m3318a("003lCgjgl"));
                            if (!TextUtils.isEmpty(str)) {
                                Iterator it2 = arrayListFromFile.iterator();
                                while (it2.hasNext()) {
                                    if (str.equals(((HashMap) it2.next()).get(C2787m.m3318a("003l_gjgl")))) {
                                        break;
                                    }
                                }
                                z = true;
                                break loop0;
                            }
                        }
                    }
                    if (z) {
                        C2711i.this.m2677a(0L, "SALMT", sa);
                        ResHelper.saveArrayListToFile(sa, C2788n.f3169e, true);
                        C2723ae.m2847b().m2857a(C2723ae.f2860d, jCurrentTimeMillis);
                    }
                }
            }
        });
    }
}
