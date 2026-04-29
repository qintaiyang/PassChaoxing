package l70;

import java.util.Collection;
import java.util.Comparator;
import s70.C40023a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l70.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37403m {

    /* renamed from: a */
    public static final int f138039a = 0;

    /* renamed from: b */
    public static final int f138040b = 1;

    /* renamed from: c */
    public static final int f138041c = 2;

    /* renamed from: d */
    public static final int f138042d = 4;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.m$a */
    public static class a implements Comparator<AbstractC37394d> {

        /* renamed from: a */
        public boolean f138043a;

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
            if (this.f138043a && C40023a.m162709g(abstractC37394d, abstractC37394d2)) {
                return 0;
            }
            return C40023a.m162706d(abstractC37394d, abstractC37394d2);
        }

        /* renamed from: b */
        public void m153681b(boolean z11) {
            this.f138043a = z11;
        }

        public a(boolean z11) {
            m153681b(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.m$c */
    public static abstract class c<Progress> extends b<Progress, Void> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.m$e */
    public static class e extends a {
        @Override // l70.InterfaceC37403m.a, java.util.Comparator
        /* renamed from: a */
        public int compare(AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
            if (this.f138043a && C40023a.m162709g(abstractC37394d, abstractC37394d2)) {
                return 0;
            }
            return Float.compare(abstractC37394d.mo153641m(), abstractC37394d2.mo153641m());
        }

        public e(boolean z11) {
            super(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.m$f */
    public static class f extends a {
        @Override // l70.InterfaceC37403m.a, java.util.Comparator
        /* renamed from: a */
        public int compare(AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
            if (this.f138043a && C40023a.m162709g(abstractC37394d, abstractC37394d2)) {
                return 0;
            }
            return Float.compare(abstractC37394d2.mo153641m(), abstractC37394d.mo153641m());
        }

        public f(boolean z11) {
            super(z11);
        }
    }

    /* renamed from: a */
    boolean mo153670a(AbstractC37394d abstractC37394d);

    /* renamed from: b */
    boolean mo153671b(AbstractC37394d abstractC37394d);

    /* renamed from: c */
    void mo153672c(boolean z11);

    void clear();

    /* renamed from: d */
    Object mo153673d();

    /* renamed from: e */
    InterfaceC37403m mo153674e(long j11, long j12);

    /* renamed from: f */
    void mo153675f(b<? super AbstractC37394d, ?> bVar);

    AbstractC37394d first();

    /* renamed from: g */
    boolean mo153676g(AbstractC37394d abstractC37394d);

    /* renamed from: h */
    Collection<AbstractC37394d> mo153677h();

    /* renamed from: i */
    InterfaceC37403m mo153678i(long j11, long j12);

    boolean isEmpty();

    /* renamed from: j */
    void mo153679j(b<? super AbstractC37394d, ?> bVar);

    AbstractC37394d last();

    int size();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.m$d */
    public static class d extends a {
        public d(boolean z11) {
            super(z11);
        }

        @Override // l70.InterfaceC37403m.a, java.util.Comparator
        /* renamed from: a */
        public int compare(AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
            return super.compare(abstractC37394d, abstractC37394d2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.m$b */
    public static abstract class b<Progress, Result> {

        /* renamed from: a */
        public static final int f138044a = 0;

        /* renamed from: b */
        public static final int f138045b = 1;

        /* renamed from: c */
        public static final int f138046c = 2;

        /* renamed from: d */
        public static final int f138047d = 3;

        /* renamed from: a */
        public abstract int mo63776a(Progress progress);

        /* renamed from: d */
        public Result mo153684d() {
            return null;
        }

        /* renamed from: b */
        public void mo153682b() {
        }

        /* renamed from: c */
        public void mo153683c() {
        }
    }
}
