package p669j0;

import androidx.annotation.NonNull;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35004g extends C35007j<Float> {
    public C35004g() {
    }

    public C35004g(@NonNull Float f11) {
        super(f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Float m139010e(C34999b<Float> c34999b) {
        T t11 = this.f132463c;
        if (t11 != 0) {
            return (Float) t11;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // p669j0.C35007j
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Float mo47a(C34999b<Float> c34999b) {
        return Float.valueOf(C33738i.m136665k(c34999b.m139004g().floatValue(), c34999b.m138999b().floatValue(), c34999b.m139000c()) + m139010e(c34999b).floatValue());
    }
}
