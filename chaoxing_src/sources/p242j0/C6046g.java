package p242j0;

import androidx.annotation.NonNull;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6046g extends j<Float> {
    public C6046g() {
    }

    public C6046g(@NonNull Float f10) {
        super(f10);
    }

    /* renamed from: e */
    public Float m20360e(C6041b<Float> c6041b) {
        Object obj = ((j) this).c;
        if (obj != null) {
            return (Float) obj;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Float m20359a(C6041b<Float> c6041b) {
        return Float.valueOf(C6005i.m20236k(c6041b.m20352g().floatValue(), c6041b.m20347b().floatValue(), c6041b.m20348c()) + m20360e(c6041b).floatValue());
    }
}
