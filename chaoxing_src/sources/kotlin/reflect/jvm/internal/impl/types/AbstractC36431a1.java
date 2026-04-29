package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36431a1 extends AbstractC36473f1 {

    /* renamed from: c */
    @NotNull
    public static final a f136040c = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTypeSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/TypeConstructorSubstitution$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1549#2:208\n1620#2,3:209\n*S KotlinDebug\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/TypeConstructorSubstitution$Companion\n*L\n96#1:208\n96#1:209,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.a1$a */
    public static final class a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.a1$a$a, reason: collision with other inner class name */
        public static final class C42267a extends AbstractC36431a1 {

            /* renamed from: d */
            public final /* synthetic */ Map<InterfaceC36526z0, InterfaceC36437c1> f136041d;

            /* renamed from: e */
            public final /* synthetic */ boolean f136042e;

            /* JADX WARN: Multi-variable type inference failed */
            public C42267a(Map<InterfaceC36526z0, ? extends InterfaceC36437c1> map, boolean z11) {
                this.f136041d = map;
                this.f136042e = z11;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
            /* renamed from: a */
            public boolean mo148736a() {
                return this.f136042e;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
            /* renamed from: f */
            public boolean mo146263f() {
                return this.f136041d.isEmpty();
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1
            @Nullable
            /* renamed from: k */
            public InterfaceC36437c1 mo148730k(@NotNull InterfaceC36526z0 key) {
                C35645f0.m144276p(key, "key");
                return this.f136041d.get(key);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: e */
        public static /* synthetic */ AbstractC36431a1 m148731e(a aVar, Map map, boolean z11, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            return aVar.m148735d(map, z11);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final AbstractC36473f1 m148732a(@NotNull AbstractC36466d0 kotlinType) {
            C35645f0.m144276p(kotlinType, "kotlinType");
            return m148733b(kotlinType.mo148013J0(), kotlinType.mo148011H0());
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final AbstractC36473f1 m148733b(@NotNull InterfaceC36526z0 typeConstructor, @NotNull List<? extends InterfaceC36437c1> arguments) {
            C35645f0.m144276p(typeConstructor, "typeConstructor");
            C35645f0.m144276p(arguments, "arguments");
            List<InterfaceC35967y0> parameters = typeConstructor.getParameters();
            C35645f0.m144275o(parameters, "typeConstructor.parameters");
            InterfaceC35967y0 interfaceC35967y0 = (InterfaceC35967y0) C35411r0.m143156A3(parameters);
            if (interfaceC35967y0 == null || !interfaceC35967y0.mo145402G()) {
                return new C36436c0(parameters, arguments);
            }
            List<InterfaceC35967y0> parameters2 = typeConstructor.getParameters();
            C35645f0.m144275o(parameters2, "typeConstructor.parameters");
            List<InterfaceC35967y0> list = parameters2;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC35967y0) it.next()).mo477q());
            }
            return m148731e(this, C35391k1.m142601B0(C35411r0.m143358o6(arrayList, arguments)), false, 2, null);
        }

        @InterfaceC38926k
        @InterfaceC38930o
        @NotNull
        /* renamed from: c */
        public final AbstractC36431a1 m148734c(@NotNull Map<InterfaceC36526z0, ? extends InterfaceC36437c1> map) {
            C35645f0.m144276p(map, "map");
            return m148731e(this, map, false, 2, null);
        }

        @InterfaceC38926k
        @InterfaceC38930o
        @NotNull
        /* renamed from: d */
        public final AbstractC36431a1 m148735d(@NotNull Map<InterfaceC36526z0, ? extends InterfaceC36437c1> map, boolean z11) {
            C35645f0.m144276p(map, "map");
            return new C42267a(map, z11);
        }
    }

    @Nullable
    /* renamed from: k */
    public abstract InterfaceC36437c1 mo148730k(@NotNull InterfaceC36526z0 interfaceC36526z0);

    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final AbstractC36473f1 m148728i(@NotNull InterfaceC36526z0 interfaceC36526z0, @NotNull List<? extends InterfaceC36437c1> list) {
        return f136040c.m148733b(interfaceC36526z0, list);
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    /* renamed from: j */
    public static final AbstractC36431a1 m148729j(@NotNull Map<InterfaceC36526z0, ? extends InterfaceC36437c1> map) {
        return f136040c.m148734c(map);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @Nullable
    /* renamed from: e */
    public InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 key) {
        C35645f0.m144276p(key, "key");
        return mo148730k(key.mo148013J0());
    }
}
