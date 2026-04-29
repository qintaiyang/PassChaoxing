package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36615h<T> implements InterfaceC36625m<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136350a;

    /* renamed from: b */
    public final boolean f136351b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39210l<T, Boolean> f136352c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.h$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136353a;

        /* renamed from: b */
        public int f136354b = -1;

        /* renamed from: c */
        public T f136355c;

        /* renamed from: d */
        public final /* synthetic */ C36615h<T> f136356d;

        public a(C36615h<T> c36615h) {
            this.f136356d = c36615h;
            this.f136353a = c36615h.f136350a.iterator();
        }

        /* renamed from: a */
        public final void m149537a() {
            while (this.f136353a.hasNext()) {
                T next = this.f136353a.next();
                if (((Boolean) this.f136356d.f136352c.invoke(next)).booleanValue() == this.f136356d.f136351b) {
                    this.f136355c = next;
                    this.f136354b = 1;
                    return;
                }
            }
            this.f136354b = 0;
        }

        /* renamed from: c */
        public final Iterator<T> m149538c() {
            return this.f136353a;
        }

        /* renamed from: d */
        public final T m149539d() {
            return this.f136355c;
        }

        /* renamed from: h */
        public final int m149540h() {
            return this.f136354b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f136354b == -1) {
                m149537a();
            }
            return this.f136354b == 1;
        }

        /* renamed from: i */
        public final void m149541i(T t11) {
            this.f136355c = t11;
        }

        /* renamed from: j */
        public final void m149542j(int i11) {
            this.f136354b = i11;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f136354b == -1) {
                m149537a();
            }
            if (this.f136354b == 0) {
                throw new NoSuchElementException();
            }
            T t11 = this.f136355c;
            this.f136355c = null;
            this.f136354b = -1;
            return t11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36615h(@NotNull InterfaceC36625m<? extends T> sequence, boolean z11, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(sequence, "sequence");
        C35645f0.m144276p(predicate, "predicate");
        this.f136350a = sequence;
        this.f136351b = z11;
        this.f136352c = predicate;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    public /* synthetic */ C36615h(InterfaceC36625m interfaceC36625m, boolean z11, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36625m, (i11 & 2) != 0 ? true : z11, interfaceC39210l);
    }
}
