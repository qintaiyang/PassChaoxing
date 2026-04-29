package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36636r0<T, R> implements InterfaceC36625m<R> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136420a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<T, R> f136421b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.r0$a */
    public static final class a implements Iterator<R>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136422a;

        /* renamed from: b */
        public final /* synthetic */ C36636r0<T, R> f136423b;

        public a(C36636r0<T, R> c36636r0) {
            this.f136423b = c36636r0;
            this.f136422a = c36636r0.f136420a.iterator();
        }

        /* renamed from: a */
        public final Iterator<T> m149609a() {
            return this.f136422a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136422a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) this.f136423b.f136421b.invoke(this.f136422a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36636r0(@NotNull InterfaceC36625m<? extends T> sequence, @NotNull InterfaceC39210l<? super T, ? extends R> transformer) {
        C35645f0.m144276p(sequence, "sequence");
        C35645f0.m144276p(transformer, "transformer");
        this.f136420a = sequence;
        this.f136421b = transformer;
    }

    @NotNull
    /* renamed from: e */
    public final <E> InterfaceC36625m<E> m149608e(@NotNull InterfaceC39210l<? super R, ? extends Iterator<? extends E>> iterator) {
        C35645f0.m144276p(iterator, "iterator");
        return new C36617i(this.f136420a, this.f136421b, iterator);
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<R> iterator() {
        return new a(this);
    }
}
