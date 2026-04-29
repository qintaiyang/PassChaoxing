package com.huawei.hms.hatool;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27428i1 {

    /* renamed from: a */
    private String f103252a;

    /* renamed from: b */
    private String f103253b;

    /* renamed from: c */
    private String f103254c;

    /* renamed from: d */
    private String f103255d;

    /* renamed from: e */
    private long f103256e;

    /* renamed from: a */
    public void m110257a() {
        C27460v.m110474c("StreamEventHandler", "Begin to handle stream events...");
        C27407b1 c27407b1 = new C27407b1();
        c27407b1.m110137b(this.f103254c);
        c27407b1.m110141d(this.f103253b);
        c27407b1.m110134a(this.f103255d);
        c27407b1.m110139c(String.valueOf(this.f103256e));
        if ("oper".equals(this.f103253b) && AbstractC27468z.m110518i(this.f103252a, "oper")) {
            C27448p0 c27448p0M110506a = C27466y.m110504a().m110506a(this.f103252a, this.f103256e);
            String strM110369a = c27448p0M110506a.m110369a();
            Boolean boolValueOf = Boolean.valueOf(c27448p0M110506a.m110371b());
            c27407b1.m110143f(strM110369a);
            c27407b1.m110142e(String.valueOf(boolValueOf));
        }
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        ArrayList arrayList = new ArrayList();
        arrayList.add(c27407b1);
        new C27436l0(this.f103252a, this.f103253b, AbstractC27451q0.m110396g(), arrayList, strReplace).m110307a();
    }

    public C27428i1(String str, String str2, String str3, String str4, long j11) {
        this.f103252a = str;
        this.f103253b = str2;
        this.f103254c = str3;
        this.f103255d = str4;
        this.f103256e = j11;
    }
}
