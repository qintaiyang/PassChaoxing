package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36634q0<T, R> implements InterfaceC36625m<R> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136415a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39214p<Integer, T, R> f136416b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.q0$a */
    public static final class a implements Iterator<R>, InterfaceC39452a {

        /* renamed from: a */
        public final Iterator<T> f136417a;

        /* renamed from: b */
        public int f136418b;

        /* renamed from: c */
        public final /* synthetic */ C36634q0<T, R> f136419c;

        public a(C36634q0<T, R> c36634q0) {
            this.f136419c = c36634q0;
            this.f136417a = c36634q0.f136415a.iterator();
        }

        /* renamed from: a */
        public final int m149602a() {
            return this.f136418b;
        }

        /* renamed from: c */
        public final Iterator<T> m149603c() {
            return this.f136417a;
        }

        /* renamed from: d */
        public final void m149604d(int i11) {
            this.f136418b = i11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136417a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            InterfaceC39214p interfaceC39214p = this.f136419c.f136416b;
            int i11 = this.f136418b;
            this.f136418b = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            return (R) interfaceC39214p.invoke(Integer.valueOf(i11), this.f136417a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36634q0(@NotNull InterfaceC36625m<? extends T> sequence, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transformer) {
        C35645f0.m144276p(sequence, "sequence");
        C35645f0.m144276p(transformer, "transformer");
        this.f136415a = sequence;
        this.f136416b = transformer;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<R> iterator() {
        return new a(this);
    }
}
