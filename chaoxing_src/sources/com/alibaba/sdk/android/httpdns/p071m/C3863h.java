package com.alibaba.sdk.android.httpdns.p071m;

import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p069k.C3827d;
import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p069k.C3829f;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p069k.C3834k;
import com.alibaba.sdk.android.httpdns.p069k.C3836m;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3833j;
import com.alibaba.sdk.android.httpdns.p070l.C3846j;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3863h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.m.h$a */
    public class a implements InterfaceC3833j<C3862g> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3833j
        /* renamed from: a */
        public C3862g mo8218a(String str, String str2) {
            return C3862g.m8410a(str2);
        }
    }

    /* renamed from: a */
    public static void m8417a(C3800b c3800b, String str, int i9, InterfaceC3832i<C3862g> interfaceC3832i) {
        C3856a[] c3856aArrM8418a;
        RequestIpType requestIpType;
        String str2 = "/" + c3800b.m8149b() + "/ss?platform=android&sdk_version=2.5.0&region=global" + C3846j.m8325a();
        HttpDnsSettings.NetworkDetector networkDetectorM8132a = c3800b.m8132a();
        if (networkDetectorM8132a == null || networkDetectorM8132a.getNetType(c3800b.m8131a()) != NetType.v6) {
            c3856aArrM8418a = m8418a(c3800b.m8134a().m8085b(), c3800b.m8134a().m8084b(), c3800b.m8148b().m8085b(), c3800b.m8148b().m8084b(), c3800b.m8133a().m8085b(), c3800b.m8133a().m8084b());
            requestIpType = RequestIpType.v4;
        } else {
            c3856aArrM8418a = m8418a(c3800b.m8134a().m8083a(), c3800b.m8134a().m8082a(), c3800b.m8148b().m8083a(), c3800b.m8148b().m8082a(), c3800b.m8133a().m8083a(), c3800b.m8133a().m8082a());
            requestIpType = RequestIpType.v6;
        }
        C3828e c3828e = new C3828e(c3800b.m8159e(), c3856aArrM8418a[0].m8390a(), c3856aArrM8418a[0].m8389a(c3800b.m8159e()), str2, c3800b.m8130a(), requestIpType);
        c3828e.m8285c(c3800b.m8160f());
        try {
            c3800b.m8154c().execute(new C3829f(new C3834k(new C3830g(new C3830g(new C3827d(c3828e, new a()), new C3836m(i9, c3800b.m8136a())), new C3860e(c3856aArrM8418a)), c3856aArrM8418a.length - 1), interfaceC3832i));
        } catch (Throwable th) {
            interfaceC3832i.mo8220a(th);
        }
    }

    /* renamed from: a */
    private static C3856a[] m8418a(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2, String[] strArr3, int[] iArr3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (strArr != null) {
            int i9 = 0;
            while (i9 < strArr.length) {
                arrayList.add(strArr[i9]);
                arrayList2.add(Integer.valueOf((iArr == null || iArr.length <= i9) ? -1 : iArr[i9]));
                i9++;
            }
        }
        if (strArr2 != null) {
            int i10 = 0;
            while (i10 < strArr2.length) {
                arrayList.add(strArr2[i10]);
                arrayList2.add(Integer.valueOf((iArr2 == null || iArr2.length <= i10) ? -1 : iArr2[i10]));
                i10++;
            }
        }
        if (strArr3 != null) {
            int i11 = 0;
            while (i11 < strArr3.length) {
                arrayList.add(strArr3[i11]);
                arrayList2.add(Integer.valueOf((iArr3 == null || iArr3.length <= i11) ? -1 : iArr3[i11]));
                i11++;
            }
        }
        C3856a[] c3856aArr = new C3856a[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            c3856aArr[i12] = new C3856a((String) arrayList.get(i12), ((Integer) arrayList2.get(i12)).intValue());
        }
        return c3856aArr;
    }
}
