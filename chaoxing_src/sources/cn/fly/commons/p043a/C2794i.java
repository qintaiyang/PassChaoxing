package cn.fly.commons.p043a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2871n;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2794i extends AbstractRunnableC2788c {
    public C2794i() {
        super(C2870m.m3590a("0039hkgehk"), 0L, C2870m.m3590a("006Ohkgehkgl^fl"), 2592000L, AbstractRunnableC2788c.m2974a(C2870m.m3590a("0039hkgehk"), (Long) 0L));
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        C2963DH.requester(FlySDK.getContext()).getSA().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.i.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                boolean z9;
                ArrayList<HashMap<String, String>> sa = dHResponse.getSA();
                if (sa != null && !sa.isEmpty()) {
                    long jM3159b = C2806ae.m3141b().m3159b(C2806ae.f3102d, 0L);
                    long jMo3000m = C2794i.this.mo3000m() * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jMo3000m >= jM3159b) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        ArrayList<HashMap<String, String>> arrayListFromFile = ResHelper.readArrayListFromFile(C2871n.f3411e, true);
                        Iterator<HashMap<String, String>> it = sa.iterator();
                        loop0: while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str = it.next().get(C2870m.m3590a("003lCgjgl"));
                            if (!TextUtils.isEmpty(str)) {
                                Iterator<HashMap<String, String>> it2 = arrayListFromFile.iterator();
                                while (it2.hasNext()) {
                                    if (str.equals(it2.next().get(C2870m.m3590a("003l_gjgl")))) {
                                        break;
                                    }
                                }
                                z9 = true;
                                break loop0;
                            }
                        }
                    }
                    if (z9) {
                        C2794i.this.m2982a(0L, "SALMT", sa);
                        ResHelper.saveArrayListToFile(sa, C2871n.f3411e, true);
                        C2806ae.m3141b().m3151a(C2806ae.f3102d, jCurrentTimeMillis);
                    }
                }
            }
        });
    }
}
