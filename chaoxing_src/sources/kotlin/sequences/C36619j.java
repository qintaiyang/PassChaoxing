package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36619j<T> implements InterfaceC36625m<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC39199a<T> f136369a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<T, T> f136370b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.j$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public T f136371a;

        /* renamed from: b */
        public int f136372b = -2;

        /* renamed from: c */
        public final /* synthetic */ C36619j<T> f136373c;

        public a(C36619j<T> c36619j) {
            this.f136373c = c36619j;
        }

        /* renamed from: a */
        private final void m149554a() {
            T t11;
            if (this.f136372b == -2) {
                t11 = (T) this.f136373c.f136369a.invoke();
            } else {
                InterfaceC39210l interfaceC39210l = this.f136373c.f136370b;
                T t12 = this.f136371a;
                C35645f0.m144273m(t12);
                t11 = (T) interfaceC39210l.invoke(t12);
            }
            this.f136371a = t11;
            this.f136372b = t11 == null ? 0 : 1;
        }

        /* renamed from: c */
        public final T m149555c() {
            return this.f136371a;
        }

        /* renamed from: d */
        public final int m149556d() {
            return this.f136372b;
        }

        /* renamed from: h */
        public final void m149557h(T t11) {
            this.f136371a = t11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f136372b < 0) {
                m149554a();
            }
            return this.f136372b == 1;
        }

        /* renamed from: i */
        public final void m149558i(int i11) {
            this.f136372b = i11;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f136372b < 0) {
                m149554a();
            }
            if (this.f136372b == 0) {
                throw new NoSuchElementException();
            }
            T t11 = this.f136371a;
            C35645f0.m144274n(t11, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f136372b = -1;
            return t11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36619j(@NotNull InterfaceC39199a<? extends T> getInitialValue, @NotNull InterfaceC39210l<? super T, ? extends T> getNextValue) {
        C35645f0.m144276p(getInitialValue, "getInitialValue");
        C35645f0.m144276p(getNextValue, "getNextValue");
        this.f136369a = getInitialValue;
        this.f136370b = getNextValue;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
