package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36617i<T, R, E> implements InterfaceC36625m<E> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136358a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<T, R> f136359b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39210l<R, Iterator<E>> f136360c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.i$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f136361a = new a();

        /* renamed from: b */
        public static final int f136362b = 0;

        /* renamed from: c */
        public static final int f136363c = 1;

        /* renamed from: d */
        public static final int f136364d = 2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.i$b */
    public static final class b implements Iterator<E>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136365a;

        /* renamed from: b */
        public Iterator<? extends E> f136366b;

        /* renamed from: c */
        public int f136367c;

        /* renamed from: d */
        public final /* synthetic */ C36617i<T, R, E> f136368d;

        public b(C36617i<T, R, E> c36617i) {
            this.f136368d = c36617i;
            this.f136365a = c36617i.f136358a.iterator();
        }

        /* renamed from: a */
        public final boolean m149546a() {
            Iterator<? extends E> it = this.f136366b;
            if (it != null && it.hasNext()) {
                this.f136367c = 1;
                return true;
            }
            while (this.f136365a.hasNext()) {
                Iterator<? extends E> it2 = (Iterator) this.f136368d.f136360c.invoke(this.f136368d.f136359b.invoke(this.f136365a.next()));
                if (it2.hasNext()) {
                    this.f136366b = it2;
                    this.f136367c = 1;
                    return true;
                }
            }
            this.f136367c = 2;
            this.f136366b = null;
            return false;
        }

        /* renamed from: c */
        public final Iterator<E> m149547c() {
            return this.f136366b;
        }

        /* renamed from: d */
        public final Iterator<T> m149548d() {
            return this.f136365a;
        }

        /* renamed from: h */
        public final int m149549h() {
            return this.f136367c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i11 = this.f136367c;
            if (i11 == 1) {
                return true;
            }
            if (i11 == 2) {
                return false;
            }
            return m149546a();
        }

        /* renamed from: i */
        public final void m149550i(Iterator<? extends E> it) {
            this.f136366b = it;
        }

        /* renamed from: j */
        public final void m149551j(int i11) {
            this.f136367c = i11;
        }

        @Override // java.util.Iterator
        public E next() {
            int i11 = this.f136367c;
            if (i11 == 2) {
                throw new NoSuchElementException();
            }
            if (i11 == 0 && !m149546a()) {
                throw new NoSuchElementException();
            }
            this.f136367c = 0;
            Iterator<? extends E> it = this.f136366b;
            C35645f0.m144273m(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36617i(@NotNull InterfaceC36625m<? extends T> sequence, @NotNull InterfaceC39210l<? super T, ? extends R> transformer, @NotNull InterfaceC39210l<? super R, ? extends Iterator<? extends E>> iterator) {
        C35645f0.m144276p(sequence, "sequence");
        C35645f0.m144276p(transformer, "transformer");
        C35645f0.m144276p(iterator, "iterator");
        this.f136358a = sequence;
        this.f136359b = transformer;
        this.f136360c = iterator;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<E> iterator() {
        return new b(this);
    }
}
