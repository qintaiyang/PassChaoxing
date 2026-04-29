package kotlin.reflect.jvm.internal.impl.utils;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36552b {

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$a */
    public static class a<N> extends b<N, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l f136258a;

        /* renamed from: b */
        public final /* synthetic */ boolean[] f136259b;

        public a(InterfaceC39210l interfaceC39210l, boolean[] zArr) {
            this.f136258a = interfaceC39210l;
            this.f136259b = zArr;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.b, kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: b */
        public boolean mo144876b(N n11) {
            if (((Boolean) this.f136258a.invoke(n11)).booleanValue()) {
                this.f136259b[0] = true;
            }
            return !this.f136259b[0];
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo145300a() {
            return Boolean.valueOf(this.f136259b[0]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$c */
    public static abstract class c<N, R, C extends Iterable<R>> extends b<N, C> {

        /* renamed from: a */
        @NotNull
        public final C f136260a;

        /* renamed from: d */
        public static /* synthetic */ void m149125d(int i11) {
            String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 1 ? 3 : 2];
            if (i11 != 1) {
                objArr[0] = "result";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            }
            if (i11 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            } else {
                objArr[1] = "result";
            }
            if (i11 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        public c(@NotNull C c11) {
            if (c11 == null) {
                m149125d(0);
            }
            this.f136260a = c11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        @NotNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C mo145300a() {
            C c11 = this.f136260a;
            if (c11 == null) {
                m149125d(1);
            }
            return c11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$d */
    public interface d<N> {
        @NotNull
        /* renamed from: a */
        Iterable<? extends N> mo144886a(N n11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$e */
    public interface e<N, R> {
        /* renamed from: a */
        R mo145300a();

        /* renamed from: b */
        boolean mo144876b(N n11);

        /* renamed from: c */
        void mo148130c(N n11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$f */
    public static abstract class f<N, R> extends c<N, R, LinkedList<R>> {
        public f() {
            super(new LinkedList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$g */
    public interface g<N> {
        /* renamed from: a */
        boolean mo149127a(N n11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$h */
    public static class h<N> implements g<N> {

        /* renamed from: a */
        public final Set<N> f136261a;

        public h() {
            this(new HashSet());
        }

        /* renamed from: b */
        public static /* synthetic */ void m149128b(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        public h(@NotNull Set<N> set) {
            if (set == null) {
                m149128b(0);
            }
            this.f136261a = set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.g
        /* renamed from: a */
        public boolean mo149127a(N n11) {
            return this.f136261a.add(n11);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m149119a(int i11) {
        Object[] objArr = new Object[3];
        switch (i11) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT;
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i11) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: b */
    public static <N, R> R m149120b(@NotNull Collection<N> collection, @NotNull d<N> dVar, @NotNull e<N, R> eVar) {
        if (collection == null) {
            m149119a(4);
        }
        if (dVar == null) {
            m149119a(5);
        }
        if (eVar == null) {
            m149119a(6);
        }
        return (R) m149121c(collection, dVar, new h(), eVar);
    }

    /* renamed from: c */
    public static <N, R> R m149121c(@NotNull Collection<N> collection, @NotNull d<N> dVar, @NotNull g<N> gVar, @NotNull e<N, R> eVar) {
        if (collection == null) {
            m149119a(0);
        }
        if (dVar == null) {
            m149119a(1);
        }
        if (gVar == null) {
            m149119a(2);
        }
        if (eVar == null) {
            m149119a(3);
        }
        Iterator<N> it = collection.iterator();
        while (it.hasNext()) {
            m149122d(it.next(), dVar, gVar, eVar);
        }
        return eVar.mo145300a();
    }

    /* renamed from: d */
    public static <N> void m149122d(@NotNull N n11, @NotNull d<N> dVar, @NotNull g<N> gVar, @NotNull e<N, ?> eVar) {
        if (n11 == null) {
            m149119a(22);
        }
        if (dVar == null) {
            m149119a(23);
        }
        if (gVar == null) {
            m149119a(24);
        }
        if (eVar == null) {
            m149119a(25);
        }
        if (gVar.mo149127a(n11) && eVar.mo144876b(n11)) {
            Iterator<? extends N> it = dVar.mo144886a(n11).iterator();
            while (it.hasNext()) {
                m149122d(it.next(), dVar, gVar, eVar);
            }
            eVar.mo148130c(n11);
        }
    }

    /* renamed from: e */
    public static <N> Boolean m149123e(@NotNull Collection<N> collection, @NotNull d<N> dVar, @NotNull InterfaceC39210l<N, Boolean> interfaceC39210l) {
        if (collection == null) {
            m149119a(7);
        }
        if (dVar == null) {
            m149119a(8);
        }
        if (interfaceC39210l == null) {
            m149119a(9);
        }
        return (Boolean) m149120b(collection, dVar, new a(interfaceC39210l, new boolean[1]));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.b$b */
    public static abstract class b<N, R> implements e<N, R> {
        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: b */
        public boolean mo144876b(N n11) {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: c */
        public void mo148130c(N n11) {
        }
    }
}
