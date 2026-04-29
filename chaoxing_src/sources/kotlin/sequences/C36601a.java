package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36601a<T> implements InterfaceC36625m<T> {

    /* renamed from: a */
    @NotNull
    public final AtomicReference<InterfaceC36625m<T>> f136329a;

    public C36601a(@NotNull InterfaceC36625m<? extends T> sequence) {
        C35645f0.m144276p(sequence, "sequence");
        this.f136329a = new AtomicReference<>(sequence);
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        InterfaceC36625m<T> andSet = this.f136329a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
