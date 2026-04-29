package p242j0;

import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6047h extends j<Integer> {
    /* renamed from: e */
    public Integer m20363e(C6041b<Integer> c6041b) {
        Object obj = ((j) this).c;
        if (obj != null) {
            return (Integer) obj;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer m20362a(C6041b<Integer> c6041b) {
        return Integer.valueOf(C6005i.m20237l(c6041b.m20352g().intValue(), c6041b.m20347b().intValue(), c6041b.m20348c()) + m20363e(c6041b).intValue());
    }
}
