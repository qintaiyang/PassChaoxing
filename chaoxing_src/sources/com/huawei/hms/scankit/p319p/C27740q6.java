package com.huawei.hms.scankit.p319p;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27740q6 {

    /* renamed from: a */
    private final C27717o3 f104615a;

    /* renamed from: b */
    private final List<C27727p3> f104616b;

    /* renamed from: a */
    private C27727p3 m111893a(int i11) {
        if (i11 >= this.f104616b.size()) {
            List<C27727p3> list = this.f104616b;
            C27727p3 c27727p3M111847c = list.get(list.size() - 1);
            for (int size = this.f104616b.size(); size <= i11; size++) {
                C27717o3 c27717o3 = this.f104615a;
                c27727p3M111847c = c27727p3M111847c.m111847c(new C27727p3(c27717o3, new int[]{1, c27717o3.m111778a((size - 1) + c27717o3.m111777a())}));
                this.f104616b.add(c27727p3M111847c);
            }
        }
        return this.f104616b.get(i11);
    }

    public C27740q6(C27717o3 c27717o3) {
        this.f104615a = c27717o3;
        ArrayList arrayList = new ArrayList();
        this.f104616b = arrayList;
        arrayList.add(new C27727p3(c27717o3, new int[]{1}));
    }

    /* renamed from: a */
    public void m111894a(int[] iArr, int i11) {
        if (i11 != 0) {
            int length = iArr.length - i11;
            if (length > 0) {
                C27727p3 c27727p3M111893a = m111893a(i11);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] iArrM111842a = new C27727p3(this.f104615a, iArr2).m111840a(i11, 1).m111845b(c27727p3M111893a)[1].m111842a();
                int length2 = i11 - iArrM111842a.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    iArr[length + i12] = 0;
                }
                System.arraycopy(iArrM111842a, 0, iArr, length + length2, iArrM111842a.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
