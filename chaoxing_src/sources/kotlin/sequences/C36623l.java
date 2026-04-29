package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36623l<T1, T2, V> implements InterfaceC36625m<V> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T1> f136380a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36625m<T2> f136381b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39214p<T1, T2, V> f136382c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.l$a */
    public static final class a implements Iterator<V>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T1> f136383a;

        /* renamed from: b */
        public final Iterator<T2> f136384b;

        /* renamed from: c */
        public final /* synthetic */ C36623l<T1, T2, V> f136385c;

        public a(C36623l<T1, T2, V> c36623l) {
            this.f136385c = c36623l;
            this.f136383a = c36623l.f136380a.iterator();
            this.f136384b = c36623l.f136381b.iterator();
        }

        /* renamed from: a */
        public final Iterator<T1> m149567a() {
            return this.f136383a;
        }

        /* renamed from: c */
        public final Iterator<T2> m149568c() {
            return this.f136384b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136383a.hasNext() && this.f136384b.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return (V) this.f136385c.f136382c.invoke(this.f136383a.next(), this.f136384b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36623l(@NotNull InterfaceC36625m<? extends T1> sequence1, @NotNull InterfaceC36625m<? extends T2> sequence2, @NotNull InterfaceC39214p<? super T1, ? super T2, ? extends V> transform) {
        C35645f0.m144276p(sequence1, "sequence1");
        C35645f0.m144276p(sequence2, "sequence2");
        C35645f0.m144276p(transform, "transform");
        this.f136380a = sequence1;
        this.f136381b = sequence2;
        this.f136382c = transform;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<V> iterator() {
        return new a(this);
    }
}
