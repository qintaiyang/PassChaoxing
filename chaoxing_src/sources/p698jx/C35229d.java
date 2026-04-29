package p698jx;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jx.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C35229d {

    /* renamed from: a */
    public final C35226a f133082a;

    /* renamed from: b */
    public final List<C35227b> f133083b;

    /* renamed from: a */
    public final C35227b m140183a(int i11) {
        if (i11 >= this.f133083b.size()) {
            List<C35227b> list = this.f133083b;
            C35227b c35227bM140177i = list.get(list.size() - 1);
            for (int size = this.f133083b.size(); size <= i11; size++) {
                C35226a c35226a = this.f133082a;
                c35227bM140177i = c35227bM140177i.m140177i(new C35227b(c35226a, new int[]{1, c35226a.m140161c((size - 1) + c35226a.m140162d())}));
                this.f133083b.add(c35227bM140177i);
            }
        }
        return this.f133083b.get(i11);
    }

    /* renamed from: b */
    public void m140184b(int[] iArr, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i11;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        C35227b c35227bM140183a = m140183a(i11);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM140173e = new C35227b(this.f133082a, iArr2).m140178j(i11, 1).m140170b(c35227bM140183a)[1].m140173e();
        int length2 = i11 - iArrM140173e.length;
        for (int i12 = 0; i12 < length2; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArrM140173e, 0, iArr, length + length2, iArrM140173e.length);
    }

    public C35229d(C35226a c35226a) {
        this.f133082a = c35226a;
        ArrayList arrayList = new ArrayList();
        this.f133083b = arrayList;
        arrayList.add(new C35227b(c35226a, new int[]{1}));
    }
}
