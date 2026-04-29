package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35462k;
import kotlin.coroutines.intrinsics.C35460b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC35462k
/* renamed from: kotlin.sequences.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36629o<T> {
    @Nullable
    /* renamed from: a */
    public abstract Object mo149569a(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    @Nullable
    /* renamed from: d */
    public abstract Object mo149570d(@NotNull Iterator<? extends T> it, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    @Nullable
    /* renamed from: c */
    public final Object m149583c(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return C35487h2.f133515a;
        }
        Object objMo149570d = mo149570d(iterable.iterator(), interfaceC35446e);
        return objMo149570d == C35460b.m143544l() ? objMo149570d : C35487h2.f133515a;
    }

    @Nullable
    /* renamed from: h */
    public final Object m149584h(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objMo149570d = mo149570d(interfaceC36625m.iterator(), interfaceC35446e);
        if (objMo149570d == C35460b.m143544l()) {
            return objMo149570d;
        }
        return C35487h2.f133515a;
    }
}
