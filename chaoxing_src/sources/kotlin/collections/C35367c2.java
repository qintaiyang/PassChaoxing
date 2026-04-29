package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.C35467d2;
import kotlin.C35471e2;
import kotlin.C35705p1;
import kotlin.C35708q1;
import kotlin.C36649t1;
import kotlin.C36744u1;
import kotlin.C36760x1;
import kotlin.C36763y1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36755w;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35367c2 {
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUByte")
    /* renamed from: a */
    public static final int m142467a(@NotNull Iterable<C35705p1> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<C35705p1> it = iterable.iterator();
        int iM149667j = 0;
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(it.next().m144727o0() & 255));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    /* renamed from: b */
    public static final int m142468b(@NotNull Iterable<C36649t1> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<C36649t1> it = iterable.iterator();
        int iM149667j = 0;
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + it.next().m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfULong")
    /* renamed from: c */
    public static final long m142469c(@NotNull Iterable<C36760x1> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<C36760x1> it = iterable.iterator();
        long jM150955j = 0;
        while (it.hasNext()) {
            jM150955j = C36760x1.m150955j(jM150955j + it.next().m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUShort")
    /* renamed from: d */
    public static final int m142470d(@NotNull Iterable<C35467d2> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<C35467d2> it = iterable.iterator();
        int iM149667j = 0;
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(it.next().m143624o0() & C35467d2.f133506d));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: e */
    public static final byte[] m142471e(@NotNull Collection<C35705p1> collection) {
        C35645f0.m144276p(collection, "<this>");
        byte[] bArrM144729d = C35708q1.m144729d(collection.size());
        Iterator<C35705p1> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            C35708q1.m144741y(bArrM144729d, i11, it.next().m144727o0());
            i11++;
        }
        return bArrM144729d;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: f */
    public static final int[] m142472f(@NotNull Collection<C36649t1> collection) {
        C35645f0.m144276p(collection, "<this>");
        int[] iArrM150841d = C36744u1.m150841d(collection.size());
        Iterator<C36649t1> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            C36744u1.m150853y(iArrM150841d, i11, it.next().m149692q0());
            i11++;
        }
        return iArrM150841d;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: g */
    public static final long[] m142473g(@NotNull Collection<C36760x1> collection) {
        C35645f0.m144276p(collection, "<this>");
        long[] jArrM150982d = C36763y1.m150982d(collection.size());
        Iterator<C36760x1> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            C36763y1.m150994y(jArrM150982d, i11, it.next().m150980q0());
            i11++;
        }
        return jArrM150982d;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: h */
    public static final short[] m142474h(@NotNull Collection<C35467d2> collection) {
        C35645f0.m144276p(collection, "<this>");
        short[] sArrM143630d = C35471e2.m143630d(collection.size());
        Iterator<C35467d2> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            C35471e2.m143642y(sArrM143630d, i11, it.next().m143624o0());
            i11++;
        }
        return sArrM143630d;
    }
}
