package com.alibaba.sdk.android.httpdns.p104m;

import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p102k.C4353d;
import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p102k.C4355f;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p102k.C4360k;
import com.alibaba.sdk.android.httpdns.p102k.C4362m;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4359j;
import com.alibaba.sdk.android.httpdns.p103l.C4372j;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4389h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.m.h$a */
    public class a implements InterfaceC4359j<C4388g> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4359j
        /* renamed from: a */
        public C4388g mo11500a(String str, String str2) {
            return C4388g.m11692a(str2);
        }
    }

    /* renamed from: a */
    public static void m11699a(C4326b c4326b, String str, int i11, InterfaceC4358i<C4388g> interfaceC4358i) {
        C4382a[] c4382aArrM11700a;
        RequestIpType requestIpType;
        String str2 = "/" + c4326b.m11431b() + "/ss?platform=android&sdk_version=2.5.0&region=global" + C4372j.m11607a();
        HttpDnsSettings.NetworkDetector networkDetectorM11414a = c4326b.m11414a();
        if (networkDetectorM11414a == null || networkDetectorM11414a.getNetType(c4326b.m11413a()) != NetType.v6) {
            c4382aArrM11700a = m11700a(c4326b.m11416a().m11367b(), c4326b.m11416a().m11366b(), c4326b.m11430b().m11367b(), c4326b.m11430b().m11366b(), c4326b.m11415a().m11367b(), c4326b.m11415a().m11366b());
            requestIpType = RequestIpType.v4;
        } else {
            c4382aArrM11700a = m11700a(c4326b.m11416a().m11365a(), c4326b.m11416a().m11364a(), c4326b.m11430b().m11365a(), c4326b.m11430b().m11364a(), c4326b.m11415a().m11365a(), c4326b.m11415a().m11364a());
            requestIpType = RequestIpType.v6;
        }
        C4354e c4354e = new C4354e(c4326b.m11441e(), c4382aArrM11700a[0].m11672a(), c4382aArrM11700a[0].m11671a(c4326b.m11441e()), str2, c4326b.m11412a(), requestIpType);
        c4354e.m11567c(c4326b.m11442f());
        try {
            c4326b.m11436c().execute(new C4355f(new C4360k(new C4356g(new C4356g(new C4353d(c4354e, new a()), new C4362m(i11, c4326b.m11418a())), new C4386e(c4382aArrM11700a)), c4382aArrM11700a.length - 1), interfaceC4358i));
        } catch (Throwable th2) {
            interfaceC4358i.mo11502a(th2);
        }
    }

    /* renamed from: a */
    private static C4382a[] m11700a(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2, String[] strArr3, int[] iArr3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (strArr != null) {
            int i11 = 0;
            while (i11 < strArr.length) {
                arrayList.add(strArr[i11]);
                arrayList2.add(Integer.valueOf((iArr == null || iArr.length <= i11) ? -1 : iArr[i11]));
                i11++;
            }
        }
        if (strArr2 != null) {
            int i12 = 0;
            while (i12 < strArr2.length) {
                arrayList.add(strArr2[i12]);
                arrayList2.add(Integer.valueOf((iArr2 == null || iArr2.length <= i12) ? -1 : iArr2[i12]));
                i12++;
            }
        }
        if (strArr3 != null) {
            int i13 = 0;
            while (i13 < strArr3.length) {
                arrayList.add(strArr3[i13]);
                arrayList2.add(Integer.valueOf((iArr3 == null || iArr3.length <= i13) ? -1 : iArr3[i13]));
                i13++;
            }
        }
        C4382a[] c4382aArr = new C4382a[arrayList.size()];
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            c4382aArr[i14] = new C4382a((String) arrayList.get(i14), ((Integer) arrayList2.get(i14)).intValue());
        }
        return c4382aArr;
    }
}
