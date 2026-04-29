package p669j0;

import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35005h extends C35007j<Integer> {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Integer m139012e(C34999b<Integer> c34999b) {
        T t11 = this.f132463c;
        if (t11 != 0) {
            return (Integer) t11;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // p669j0.C35007j
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer mo47a(C34999b<Integer> c34999b) {
        return Integer.valueOf(C33738i.m136666l(c34999b.m139004g().intValue(), c34999b.m138999b().intValue(), c34999b.m139000c()) + m139012e(c34999b).intValue());
    }
}
