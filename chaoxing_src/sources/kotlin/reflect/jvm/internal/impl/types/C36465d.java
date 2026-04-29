package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40667e;
import v60.InterfaceC40669g;
import v60.InterfaceC40671i;
import v60.InterfaceC40674l;
import v60.InterfaceC40678p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36465d {

    /* renamed from: a */
    @NotNull
    public static final C36465d f136082a = new C36465d();

    /* renamed from: c */
    public final boolean m148886c(InterfaceC40678p interfaceC40678p, InterfaceC40669g interfaceC40669g, InterfaceC40669g interfaceC40669g2) {
        if (interfaceC40669g == interfaceC40669g2) {
            return true;
        }
        InterfaceC40671i interfaceC40671iMo148192e = interfaceC40678p.mo148192e(interfaceC40669g);
        InterfaceC40671i interfaceC40671iMo148192e2 = interfaceC40678p.mo148192e(interfaceC40669g2);
        if (interfaceC40671iMo148192e != null && interfaceC40671iMo148192e2 != null) {
            return m148884a(interfaceC40678p, interfaceC40671iMo148192e, interfaceC40671iMo148192e2);
        }
        InterfaceC40667e interfaceC40667eMo148174Q = interfaceC40678p.mo148174Q(interfaceC40669g);
        InterfaceC40667e interfaceC40667eMo148174Q2 = interfaceC40678p.mo148174Q(interfaceC40669g2);
        return interfaceC40667eMo148174Q != null && interfaceC40667eMo148174Q2 != null && m148884a(interfaceC40678p, interfaceC40678p.mo148196g(interfaceC40667eMo148174Q), interfaceC40678p.mo148196g(interfaceC40667eMo148174Q2)) && m148884a(interfaceC40678p, interfaceC40678p.mo148186b(interfaceC40667eMo148174Q), interfaceC40678p.mo148186b(interfaceC40667eMo148174Q2));
    }

    /* renamed from: b */
    public final boolean m148885b(@NotNull InterfaceC40678p context, @NotNull InterfaceC40669g a11, @NotNull InterfaceC40669g b11) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return m148886c(context, a11, b11);
    }

    /* renamed from: a */
    public final boolean m148884a(InterfaceC40678p interfaceC40678p, InterfaceC40671i interfaceC40671i, InterfaceC40671i interfaceC40671i2) {
        boolean z11;
        boolean z12;
        if (interfaceC40678p.mo148152B(interfaceC40671i) == interfaceC40678p.mo148152B(interfaceC40671i2) && interfaceC40678p.mo148211n0(interfaceC40671i) == interfaceC40678p.mo148211n0(interfaceC40671i2)) {
            if (interfaceC40678p.mo148223t0(interfaceC40671i) == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (interfaceC40678p.mo148223t0(interfaceC40671i2) == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z11 == z12 && interfaceC40678p.mo148203j0(interfaceC40678p.mo148194f(interfaceC40671i), interfaceC40678p.mo148194f(interfaceC40671i2))) {
                if (interfaceC40678p.mo148150A(interfaceC40671i, interfaceC40671i2)) {
                    return true;
                }
                int iMo148152B = interfaceC40678p.mo148152B(interfaceC40671i);
                for (int i11 = 0; i11 < iMo148152B; i11++) {
                    InterfaceC40674l interfaceC40674lMo148177T = interfaceC40678p.mo148177T(interfaceC40671i, i11);
                    InterfaceC40674l interfaceC40674lMo148177T2 = interfaceC40678p.mo148177T(interfaceC40671i2, i11);
                    if (interfaceC40678p.mo148215p0(interfaceC40674lMo148177T) != interfaceC40678p.mo148215p0(interfaceC40674lMo148177T2)) {
                        return false;
                    }
                    if (!interfaceC40678p.mo148215p0(interfaceC40674lMo148177T) && (interfaceC40678p.mo148209m0(interfaceC40674lMo148177T) != interfaceC40678p.mo148209m0(interfaceC40674lMo148177T2) || !m148886c(interfaceC40678p, interfaceC40678p.mo148198h(interfaceC40674lMo148177T), interfaceC40678p.mo148198h(interfaceC40674lMo148177T2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
