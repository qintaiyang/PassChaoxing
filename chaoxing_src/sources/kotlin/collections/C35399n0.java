package kotlin.collections;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35399n0 extends C35396m0 {
    @NotNull
    /* renamed from: c1 */
    public static <T> List<T> m142787c1(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return new C35412r1(list);
    }

    @InterfaceC38925j(name = "asReversedMutable")
    @NotNull
    /* renamed from: d1 */
    public static <T> List<T> m142788d1(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        return new C35409q1(list);
    }

    /* renamed from: e1 */
    public static final int m142789e1(List<?> list, int i11) {
        if (i11 >= 0 && i11 <= C35381h0.m142537L(list)) {
            return C35381h0.m142537L(list) - i11;
        }
        throw new IndexOutOfBoundsException("Element index " + i11 + " must be in range [" + new C41568l(0, C35381h0.m142537L(list)) + "].");
    }

    /* renamed from: g1 */
    public static final int m142791g1(List<?> list, int i11) {
        if (i11 >= 0 && i11 <= list.size()) {
            return list.size() - i11;
        }
        throw new IndexOutOfBoundsException("Position index " + i11 + " must be in range [" + new C41568l(0, list.size()) + "].");
    }

    /* renamed from: f1 */
    public static final int m142790f1(List<?> list, int i11) {
        return C35381h0.m142537L(list) - i11;
    }
}
