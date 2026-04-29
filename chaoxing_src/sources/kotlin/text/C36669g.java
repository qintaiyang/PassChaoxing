package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36669g implements InterfaceC36625m<C41568l> {

    /* renamed from: a */
    @NotNull
    public final CharSequence f136444a;

    /* renamed from: b */
    public final int f136445b;

    /* renamed from: c */
    public final int f136446c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC39214p<CharSequence, Integer, Pair<Integer, Integer>> f136447d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.g$a */
    public static final class a implements Iterator<C41568l>, InterfaceC39452a {

        /* renamed from: a */
        public int f136448a = -1;

        /* renamed from: b */
        public int f136449b;

        /* renamed from: c */
        public int f136450c;

        /* renamed from: d */
        public C41568l f136451d;

        /* renamed from: e */
        public int f136452e;

        public a() {
            int iM168272I = C41577u.m168272I(C36669g.this.f136445b, 0, C36669g.this.f136444a.length());
            this.f136449b = iM168272I;
            this.f136450c = iM168272I;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m149853a() {
            Pair pair;
            if (this.f136450c < 0) {
                this.f136448a = 0;
                this.f136451d = null;
                return;
            }
            if (C36669g.this.f136446c > 0) {
                int i11 = this.f136452e + 1;
                this.f136452e = i11;
                if (i11 >= C36669g.this.f136446c) {
                    this.f136451d = new C41568l(this.f136449b, C36680l0.m150080A3(C36669g.this.f136444a));
                    this.f136450c = -1;
                } else if (this.f136450c <= C36669g.this.f136444a.length() && (pair = (Pair) C36669g.this.f136447d.invoke(C36669g.this.f136444a, Integer.valueOf(this.f136450c))) != null) {
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    this.f136451d = C41577u.m168316W1(this.f136449b, iIntValue);
                    int i12 = iIntValue + iIntValue2;
                    this.f136449b = i12;
                    this.f136450c = i12 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f136451d = new C41568l(this.f136449b, C36680l0.m150080A3(C36669g.this.f136444a));
                    this.f136450c = -1;
                }
            }
            this.f136448a = 1;
        }

        /* renamed from: c */
        public final int m149854c() {
            return this.f136452e;
        }

        /* renamed from: d */
        public final int m149855d() {
            return this.f136449b;
        }

        /* renamed from: h */
        public final C41568l m149856h() {
            return this.f136451d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f136448a == -1) {
                m149853a();
            }
            return this.f136448a == 1;
        }

        /* renamed from: i */
        public final int m149857i() {
            return this.f136450c;
        }

        /* renamed from: j */
        public final int m149858j() {
            return this.f136448a;
        }

        @Override // java.util.Iterator
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public C41568l next() {
            if (this.f136448a == -1) {
                m149853a();
            }
            if (this.f136448a == 0) {
                throw new NoSuchElementException();
            }
            C41568l c41568l = this.f136451d;
            C35645f0.m144274n(c41568l, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f136451d = null;
            this.f136448a = -1;
            return c41568l;
        }

        /* renamed from: l */
        public final void m149860l(int i11) {
            this.f136452e = i11;
        }

        /* renamed from: m */
        public final void m149861m(int i11) {
            this.f136449b = i11;
        }

        /* renamed from: n */
        public final void m149862n(C41568l c41568l) {
            this.f136451d = c41568l;
        }

        /* renamed from: o */
        public final void m149863o(int i11) {
            this.f136450c = i11;
        }

        /* renamed from: p */
        public final void m149864p(int i11) {
            this.f136448a = i11;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36669g(@NotNull CharSequence input, int i11, int i12, @NotNull InterfaceC39214p<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        C35645f0.m144276p(input, "input");
        C35645f0.m144276p(getNextMatch, "getNextMatch");
        this.f136444a = input;
        this.f136445b = i11;
        this.f136446c = i12;
        this.f136447d = getNextMatch;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<C41568l> iterator() {
        return new a();
    }
}
