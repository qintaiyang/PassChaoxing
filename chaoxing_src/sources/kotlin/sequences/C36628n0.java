package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SubSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
/* renamed from: kotlin.sequences.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36628n0<T> implements InterfaceC36625m<T>, InterfaceC36609e<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136392a;

    /* renamed from: b */
    public final int f136393b;

    /* renamed from: c */
    public final int f136394c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.n0$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136395a;

        /* renamed from: b */
        public int f136396b;

        /* renamed from: c */
        public final /* synthetic */ C36628n0<T> f136397c;

        public a(C36628n0<T> c36628n0) {
            this.f136397c = c36628n0;
            this.f136395a = c36628n0.f136392a.iterator();
        }

        /* renamed from: a */
        private final void m149579a() {
            while (this.f136396b < this.f136397c.f136393b && this.f136395a.hasNext()) {
                this.f136395a.next();
                this.f136396b++;
            }
        }

        /* renamed from: c */
        public final Iterator<T> m149580c() {
            return this.f136395a;
        }

        /* renamed from: d */
        public final int m149581d() {
            return this.f136396b;
        }

        /* renamed from: h */
        public final void m149582h(int i11) {
            this.f136396b = i11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m149579a();
            if (this.f136396b < this.f136397c.f136394c && this.f136395a.hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            m149579a();
            if (this.f136396b < this.f136397c.f136394c) {
                this.f136396b++;
                return this.f136395a.next();
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36628n0(@NotNull InterfaceC36625m<? extends T> sequence, int i11, int i12) {
        C35645f0.m144276p(sequence, "sequence");
        this.f136392a = sequence;
        this.f136393b = i11;
        this.f136394c = i12;
        if (i11 < 0) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i11).toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i12).toString());
        }
        if (i12 >= i11) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i12 + " < " + i11).toString());
    }

    /* renamed from: f */
    public final int m149578f() {
        return this.f136394c - this.f136393b;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // kotlin.sequences.InterfaceC36609e
    @NotNull
    /* renamed from: a */
    public InterfaceC36625m<T> mo149518a(int i11) {
        if (i11 >= m149578f()) {
            return SequencesKt__SequencesKt.m149285l();
        }
        return new C36628n0(this.f136392a, this.f136393b + i11, this.f136394c);
    }

    @Override // kotlin.sequences.InterfaceC36609e
    @NotNull
    /* renamed from: b */
    public InterfaceC36625m<T> mo149519b(int i11) {
        if (i11 >= m149578f()) {
            return this;
        }
        InterfaceC36625m<T> interfaceC36625m = this.f136392a;
        int i12 = this.f136393b;
        return new C36628n0(interfaceC36625m, i12, i11 + i12);
    }
}
