package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/DropSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
/* renamed from: kotlin.sequences.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36607d<T> implements InterfaceC36625m<T>, InterfaceC36609e<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136337a;

    /* renamed from: b */
    public final int f136338b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.d$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136339a;

        /* renamed from: b */
        public int f136340b;

        /* renamed from: a */
        private final void m149520a() {
            while (this.f136340b > 0 && this.f136339a.hasNext()) {
                this.f136339a.next();
                this.f136340b--;
            }
        }

        /* renamed from: c */
        public final Iterator<T> m149521c() {
            return this.f136339a;
        }

        /* renamed from: d */
        public final int m149522d() {
            return this.f136340b;
        }

        /* renamed from: h */
        public final void m149523h(int i11) {
            this.f136340b = i11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(C36607d<T> c36607d) {
            this.f136339a = c36607d.f136337a.iterator();
            this.f136340b = c36607d.f136338b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m149520a();
            return this.f136339a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m149520a();
            return this.f136339a.next();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36607d(@NotNull InterfaceC36625m<? extends T> sequence, int i11) {
        C35645f0.m144276p(sequence, "sequence");
        this.f136337a = sequence;
        this.f136338b = i11;
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i11 + '.').toString());
    }

    @Override // kotlin.sequences.InterfaceC36609e
    @NotNull
    /* renamed from: a */
    public InterfaceC36625m<T> mo149518a(int i11) {
        int i12 = this.f136338b + i11;
        return i12 < 0 ? new C36607d(this, i11) : new C36607d(this.f136337a, i12);
    }

    @Override // kotlin.sequences.InterfaceC36609e
    @NotNull
    /* renamed from: b */
    public InterfaceC36625m<T> mo149519b(int i11) {
        int i12 = this.f136338b;
        int i13 = i12 + i11;
        return i13 < 0 ? new C36630o0(this, i11) : new C36628n0(this.f136337a, i12, i13);
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
