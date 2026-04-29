package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35390k0 extends C35387j0 {
    /* renamed from: i0 */
    public static final <T> void m142595i0(@NotNull Iterator<? extends T> it, @NotNull InterfaceC39210l<? super T, C35487h2> operation) {
        C35645f0.m144276p(it, "<this>");
        C35645f0.m144276p(operation, "operation");
        while (it.hasNext()) {
            operation.invoke(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final <T> Iterator<T> m142596j0(Iterator<? extends T> it) {
        C35645f0.m144276p(it, "<this>");
        return it;
    }

    @NotNull
    /* renamed from: k0 */
    public static final <T> Iterator<C35435z0<T>> m142597k0(@NotNull Iterator<? extends T> it) {
        C35645f0.m144276p(it, "<this>");
        return new C35345b1(it);
    }
}
