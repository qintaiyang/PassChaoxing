package z50;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.load.java.C36041s;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSpecialJvmAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1620#2,3:43\n*S KotlinDebug\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n*L\n22#1:43,3\n*E\n"})
/* renamed from: z50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41877a {

    /* renamed from: a */
    @NotNull
    public static final C41877a f151980a = new C41877a();

    /* renamed from: b */
    @NotNull
    public static final Set<C36202b> f151981b;

    /* renamed from: c */
    @NotNull
    public static final C36202b f151982c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z50.a$a */
    public static final class a implements InterfaceC36116p.c {

        /* renamed from: a */
        public final /* synthetic */ Ref.BooleanRef f151983a;

        public a(Ref.BooleanRef booleanRef) {
            this.f151983a = booleanRef;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146486c(@NotNull C36202b classId, @NotNull InterfaceC35957t0 source) {
            C35645f0.m144276p(classId, "classId");
            C35645f0.m144276p(source, "source");
            if (!C35645f0.m144267g(classId, C36041s.f134839a.m146332a())) {
                return null;
            }
            this.f151983a.element = true;
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
        /* renamed from: a */
        public void mo146485a() {
        }
    }

    static {
        List listM142542Q = C35381h0.m142542Q(C36042t.f134844a, C36042t.f134854k, C36042t.f134855l, C36042t.f134847d, C36042t.f134849f, C36042t.f134852i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM142542Q.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(C36202b.m147291m((C36203c) it.next()));
        }
        f151981b = linkedHashSet;
        C36202b c36202bM147291m = C36202b.m147291m(C36042t.f134853j);
        C35645f0.m144275o(c36202bM147291m, "topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION)");
        f151982c = c36202bM147291m;
    }

    @NotNull
    /* renamed from: a */
    public final C36202b m169321a() {
        return f151982c;
    }

    @NotNull
    /* renamed from: b */
    public final Set<C36202b> m169322b() {
        return f151981b;
    }

    /* renamed from: c */
    public final boolean m169323c(@NotNull InterfaceC36116p klass) {
        C35645f0.m144276p(klass, "klass");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        klass.mo132035d(new a(booleanRef), null);
        return booleanRef.element;
    }
}
