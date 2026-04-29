package kotlin.sequences;

import java.util.Iterator;
import kotlin.C35467d2;
import kotlin.C35705p1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36640t0 {
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUByte")
    /* renamed from: a */
    public static final int m149610a(@NotNull InterfaceC36625m<C35705p1> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<C35705p1> it = interfaceC36625m.iterator();
        int iM149667j = 0;
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(it.next().m144727o0() & 255));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    /* renamed from: b */
    public static final int m149611b(@NotNull InterfaceC36625m<C36649t1> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<C36649t1> it = interfaceC36625m.iterator();
        int iM149667j = 0;
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + it.next().m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfULong")
    /* renamed from: c */
    public static final long m149612c(@NotNull InterfaceC36625m<C36760x1> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<C36760x1> it = interfaceC36625m.iterator();
        long jM150955j = 0;
        while (it.hasNext()) {
            jM150955j = C36760x1.m150955j(jM150955j + it.next().m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUShort")
    /* renamed from: d */
    public static final int m149613d(@NotNull InterfaceC36625m<C35467d2> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<C35467d2> it = interfaceC36625m.iterator();
        int iM149667j = 0;
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(it.next().m143624o0() & C35467d2.f133506d));
        }
        return iM149667j;
    }
}
