package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v60.InterfaceC40669g;
import v60.InterfaceC40671i;
import v60.InterfaceC40675m;
import v60.InterfaceC40676n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36521x {
    @Nullable
    /* renamed from: a */
    public static final InterfaceC40669g m149063a(@NotNull InterfaceC36479h1 interfaceC36479h1, @NotNull InterfaceC40669g inlineClassType) {
        C35645f0.m144276p(interfaceC36479h1, "<this>");
        C35645f0.m144276p(inlineClassType, "inlineClassType");
        return m149064b(interfaceC36479h1, inlineClassType, new HashSet());
    }

    /* renamed from: b */
    public static final InterfaceC40669g m149064b(InterfaceC36479h1 interfaceC36479h1, InterfaceC40669g interfaceC40669g, HashSet<InterfaceC40675m> hashSet) {
        InterfaceC40669g interfaceC40669gM149064b;
        boolean z11;
        InterfaceC40675m interfaceC40675mMo148170M = interfaceC36479h1.mo148170M(interfaceC40669g);
        if (!hashSet.add(interfaceC40675mMo148170M)) {
            return null;
        }
        InterfaceC40676n interfaceC40676nMo148158E = interfaceC36479h1.mo148158E(interfaceC40675mMo148170M);
        if (interfaceC40676nMo148158E != null) {
            InterfaceC40669g interfaceC40669gMo148218r = interfaceC36479h1.mo148218r(interfaceC40676nMo148158E);
            InterfaceC40669g interfaceC40669gM149064b2 = m149064b(interfaceC36479h1, interfaceC40669gMo148218r, hashSet);
            if (interfaceC40669gM149064b2 == null) {
                return null;
            }
            if (!interfaceC36479h1.mo148175R(interfaceC36479h1.mo148170M(interfaceC40669gMo148218r)) && (!(interfaceC40669gMo148218r instanceof InterfaceC40671i) || !interfaceC36479h1.mo148227v0((InterfaceC40671i) interfaceC40669gMo148218r))) {
                z11 = false;
            } else {
                z11 = true;
            }
            if ((interfaceC40669gM149064b2 instanceof InterfaceC40671i) && interfaceC36479h1.mo148227v0((InterfaceC40671i) interfaceC40669gM149064b2) && interfaceC36479h1.mo148208m(interfaceC40669g) && z11) {
                return interfaceC36479h1.mo148167J(interfaceC40669gMo148218r);
            }
            if (!interfaceC36479h1.mo148208m(interfaceC40669gM149064b2) && interfaceC36479h1.mo148212o(interfaceC40669g)) {
                return interfaceC36479h1.mo148167J(interfaceC40669gM149064b2);
            }
            return interfaceC40669gM149064b2;
        }
        if (interfaceC36479h1.mo148175R(interfaceC40675mMo148170M)) {
            InterfaceC40669g interfaceC40669gMo148153B0 = interfaceC36479h1.mo148153B0(interfaceC40669g);
            if (interfaceC40669gMo148153B0 == null || (interfaceC40669gM149064b = m149064b(interfaceC36479h1, interfaceC40669gMo148153B0, hashSet)) == null) {
                return null;
            }
            if (!interfaceC36479h1.mo148208m(interfaceC40669g)) {
                return interfaceC40669gM149064b;
            }
            if (!interfaceC36479h1.mo148208m(interfaceC40669gM149064b) && (!(interfaceC40669gM149064b instanceof InterfaceC40671i) || !interfaceC36479h1.mo148227v0((InterfaceC40671i) interfaceC40669gM149064b))) {
                return interfaceC36479h1.mo148167J(interfaceC40669gM149064b);
            }
        }
        return interfaceC40669g;
    }
}
