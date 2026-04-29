package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36611f<T> implements InterfaceC36625m<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136342a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<T, Boolean> f136343b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.f$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136344a;

        /* renamed from: b */
        public int f136345b = -1;

        /* renamed from: c */
        public T f136346c;

        /* renamed from: d */
        public final /* synthetic */ C36611f<T> f136347d;

        public a(C36611f<T> c36611f) {
            this.f136347d = c36611f;
            this.f136344a = c36611f.f136342a.iterator();
        }

        /* renamed from: a */
        private final void m149526a() {
            while (this.f136344a.hasNext()) {
                T next = this.f136344a.next();
                if (!((Boolean) this.f136347d.f136343b.invoke(next)).booleanValue()) {
                    this.f136346c = next;
                    this.f136345b = 1;
                    return;
                }
            }
            this.f136345b = 0;
        }

        /* renamed from: c */
        public final int m149527c() {
            return this.f136345b;
        }

        /* renamed from: d */
        public final Iterator<T> m149528d() {
            return this.f136344a;
        }

        /* renamed from: h */
        public final T m149529h() {
            return this.f136346c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f136345b == -1) {
                m149526a();
            }
            return this.f136345b == 1 || this.f136344a.hasNext();
        }

        /* renamed from: i */
        public final void m149530i(int i11) {
            this.f136345b = i11;
        }

        /* renamed from: j */
        public final void m149531j(T t11) {
            this.f136346c = t11;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f136345b == -1) {
                m149526a();
            }
            if (this.f136345b != 1) {
                return this.f136344a.next();
            }
            T t11 = this.f136346c;
            this.f136346c = null;
            this.f136345b = 0;
            return t11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36611f(@NotNull InterfaceC36625m<? extends T> sequence, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(sequence, "sequence");
        C35645f0.m144276p(predicate, "predicate");
        this.f136342a = sequence;
        this.f136343b = predicate;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
