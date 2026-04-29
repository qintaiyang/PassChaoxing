package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/TakeSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
/* renamed from: kotlin.sequences.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36630o0<T> implements InterfaceC36625m<T>, InterfaceC36609e<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136398a;

    /* renamed from: b */
    public final int f136399b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.o0$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public int f136400a;

        /* renamed from: b */
        public final Iterator<T> f136401b;

        /* renamed from: a */
        public final Iterator<T> m149587a() {
            return this.f136401b;
        }

        /* renamed from: c */
        public final int m149588c() {
            return this.f136400a;
        }

        /* renamed from: d */
        public final void m149589d(int i11) {
            this.f136400a = i11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136400a > 0 && this.f136401b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            int i11 = this.f136400a;
            if (i11 == 0) {
                throw new NoSuchElementException();
            }
            this.f136400a = i11 - 1;
            return this.f136401b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(C36630o0<T> c36630o0) {
            this.f136400a = c36630o0.f136399b;
            this.f136401b = c36630o0.f136398a.iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36630o0(@NotNull InterfaceC36625m<? extends T> sequence, int i11) {
        C35645f0.m144276p(sequence, "sequence");
        this.f136398a = sequence;
        this.f136399b = i11;
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i11 + '.').toString());
    }

    @Override // kotlin.sequences.InterfaceC36609e
    @NotNull
    /* renamed from: a */
    public InterfaceC36625m<T> mo149518a(int i11) {
        int i12 = this.f136399b;
        return i11 >= i12 ? SequencesKt__SequencesKt.m149285l() : new C36628n0(this.f136398a, i11, i12);
    }

    @Override // kotlin.sequences.InterfaceC36609e
    @NotNull
    /* renamed from: b */
    public InterfaceC36625m<T> mo149519b(int i11) {
        return i11 >= this.f136399b ? this : new C36630o0(this.f136398a, i11);
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
