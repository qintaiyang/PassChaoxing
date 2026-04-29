package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.C35381h0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36621k<T> implements InterfaceC36625m<C35435z0<? extends T>> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136376a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.k$a */
    public static final class a implements Iterator<C35435z0<? extends T>>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136377a;

        /* renamed from: b */
        public int f136378b;

        /* renamed from: a */
        public final int m149560a() {
            return this.f136378b;
        }

        /* renamed from: c */
        public final Iterator<T> m149561c() {
            return this.f136377a;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C35435z0<T> next() {
            int i11 = this.f136378b;
            this.f136378b = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            return new C35435z0<>(i11, this.f136377a.next());
        }

        /* renamed from: h */
        public final void m149563h(int i11) {
            this.f136378b = i11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136377a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(C36621k<T> c36621k) {
            this.f136377a = c36621k.f136376a.iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36621k(@NotNull InterfaceC36625m<? extends T> sequence) {
        C35645f0.m144276p(sequence, "sequence");
        this.f136376a = sequence;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<C35435z0<T>> iterator() {
        return new a(this);
    }
}
