package kotlin.collections.builders;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
/* renamed from: kotlin.collections.builders.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35360b {
    /* renamed from: i */
    public static final <T> int m142457i(T[] tArr, int i11, int i12) {
        int iHashCode = 1;
        for (int i13 = 0; i13 < i12; i13++) {
            T t11 = tArr[i11 + i13];
            iHashCode = (iHashCode * 31) + (t11 != null ? t11.hashCode() : 0);
        }
        return iHashCode;
    }

    @NotNull
    /* renamed from: d */
    public static final <E> E[] m142452d(int i11) {
        if (i11 >= 0) {
            return (E[]) new Object[i11];
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    @NotNull
    /* renamed from: e */
    public static final <T> T[] m142453e(@NotNull T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i11);
        C35645f0.m144275o(tArr2, "copyOf(...)");
        return tArr2;
    }

    /* renamed from: f */
    public static final <E> void m142454f(@NotNull E[] eArr, int i11) {
        C35645f0.m144276p(eArr, "<this>");
        eArr[i11] = null;
    }

    /* renamed from: g */
    public static final <E> void m142455g(@NotNull E[] eArr, int i11, int i12) {
        C35645f0.m144276p(eArr, "<this>");
        while (i11 < i12) {
            m142454f(eArr, i11);
            i11++;
        }
    }

    /* renamed from: j */
    public static final <T> String m142458j(T[] tArr, int i11, int i12, Collection<? extends T> collection) {
        StringBuilder sb2 = new StringBuilder((i12 * 3) + 2);
        sb2.append("[");
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 > 0) {
                sb2.append(", ");
            }
            T t11 = tArr[i11 + i13];
            if (t11 == collection) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(t11);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    /* renamed from: h */
    public static final <T> boolean m142456h(T[] tArr, int i11, int i12, List<?> list) {
        if (i12 != list.size()) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C35645f0.m144267g(tArr[i11 + i13], list.get(i13))) {
                return false;
            }
        }
        return true;
    }
}
