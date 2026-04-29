package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36632p0<T> implements InterfaceC36625m<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136402a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<T, Boolean> f136403b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.p0$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136404a;

        /* renamed from: b */
        public int f136405b = -1;

        /* renamed from: c */
        public T f136406c;

        /* renamed from: d */
        public final /* synthetic */ C36632p0<T> f136407d;

        public a(C36632p0<T> c36632p0) {
            this.f136407d = c36632p0;
            this.f136404a = c36632p0.f136402a.iterator();
        }

        /* renamed from: a */
        private final void m149592a() {
            if (this.f136404a.hasNext()) {
                T next = this.f136404a.next();
                if (((Boolean) this.f136407d.f136403b.invoke(next)).booleanValue()) {
                    this.f136405b = 1;
                    this.f136406c = next;
                    return;
                }
            }
            this.f136405b = 0;
        }

        /* renamed from: c */
        public final Iterator<T> m149593c() {
            return this.f136404a;
        }

        /* renamed from: d */
        public final T m149594d() {
            return this.f136406c;
        }

        /* renamed from: h */
        public final int m149595h() {
            return this.f136405b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f136405b == -1) {
                m149592a();
            }
            return this.f136405b == 1;
        }

        /* renamed from: i */
        public final void m149596i(T t11) {
            this.f136406c = t11;
        }

        /* renamed from: j */
        public final void m149597j(int i11) {
            this.f136405b = i11;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f136405b == -1) {
                m149592a();
            }
            if (this.f136405b == 0) {
                throw new NoSuchElementException();
            }
            T t11 = this.f136406c;
            this.f136406c = null;
            this.f136405b = -1;
            return t11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36632p0(@NotNull InterfaceC36625m<? extends T> sequence, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(sequence, "sequence");
        C35645f0.m144276p(predicate, "predicate");
        this.f136402a = sequence;
        this.f136403b = predicate;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
