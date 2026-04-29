package kotlinx.coroutines;

import kotlinx.coroutines.internal.C37068s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37102m2 extends CoroutineDispatcher {
    @NotNull
    /* renamed from: l0 */
    public abstract AbstractC37102m2 mo151094l0();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        C37068s.m152564a(i11);
        return this;
    }

    @InterfaceC37239y1
    @Nullable
    /* renamed from: m0 */
    public final String m152689m0() {
        AbstractC37102m2 abstractC37102m2Mo151094l0;
        AbstractC37102m2 abstractC37102m2M151623e = C36829d1.m151623e();
        if (this == abstractC37102m2M151623e) {
            return "Dispatchers.Main";
        }
        try {
            abstractC37102m2Mo151094l0 = abstractC37102m2M151623e.mo151094l0();
        } catch (UnsupportedOperationException unused) {
            abstractC37102m2Mo151094l0 = null;
        }
        if (this != abstractC37102m2Mo151094l0) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String strM152689m0 = m152689m0();
        if (strM152689m0 == null) {
            return C37125r0.m152748a(this) + '@' + C37125r0.m152749b(this);
        }
        return strM152689m0;
    }
}
