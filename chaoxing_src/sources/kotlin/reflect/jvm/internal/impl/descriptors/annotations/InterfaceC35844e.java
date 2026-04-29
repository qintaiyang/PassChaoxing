package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35844e extends Iterable<InterfaceC35842c>, InterfaceC39452a {

    /* renamed from: w0 */
    @NotNull
    public static final a f134204w0 = a.f134205a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.e$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f134205a = new a();

        /* renamed from: b */
        @NotNull
        public static final InterfaceC35844e f134206b = new C42253a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.e$a$a, reason: collision with other inner class name */
        public static final class C42253a implements InterfaceC35844e {
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
            public boolean isEmpty() {
                return true;
            }

            @Nullable
            /* renamed from: a */
            public Void m145397a(@NotNull C36203c fqName) {
                C35645f0.m144276p(fqName, "fqName");
                return null;
            }

            @NotNull
            public String toString() {
                return "EMPTY";
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
            /* renamed from: b */
            public /* bridge */ /* synthetic */ InterfaceC35842c mo145390b(C36203c c36203c) {
                return (InterfaceC35842c) m145397a(c36203c);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
            /* renamed from: f0 */
            public boolean mo145391f0(@NotNull C36203c c36203c) {
                return b.m145399b(this, c36203c);
            }

            @Override // java.lang.Iterable
            @NotNull
            public Iterator<InterfaceC35842c> iterator() {
                return C35381h0.m142535J().iterator();
            }
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC35844e m145395a(@NotNull List<? extends InterfaceC35842c> annotations) {
            C35645f0.m144276p(annotations, "annotations");
            return annotations.isEmpty() ? f134206b : new C35845f(annotations);
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC35844e m145396b() {
            return f134206b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/Annotations$DefaultImpls\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n288#2,2:124\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/Annotations$DefaultImpls\n*L\n29#1:124,2\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.e$b */
    public static final class b {
        @Nullable
        /* renamed from: a */
        public static InterfaceC35842c m145398a(@NotNull InterfaceC35844e interfaceC35844e, @NotNull C36203c fqName) {
            InterfaceC35842c next;
            C35645f0.m144276p(fqName, "fqName");
            Iterator<InterfaceC35842c> it = interfaceC35844e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C35645f0.m144267g(next.mo145389d(), fqName)) {
                    break;
                }
            }
            return next;
        }

        /* renamed from: b */
        public static boolean m145399b(@NotNull InterfaceC35844e interfaceC35844e, @NotNull C36203c fqName) {
            C35645f0.m144276p(fqName, "fqName");
            return interfaceC35844e.mo145390b(fqName) != null;
        }
    }

    @Nullable
    /* renamed from: b */
    InterfaceC35842c mo145390b(@NotNull C36203c c36203c);

    /* renamed from: f0 */
    boolean mo145391f0(@NotNull C36203c c36203c);

    boolean isEmpty();
}
