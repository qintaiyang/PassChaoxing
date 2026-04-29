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
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36506s0 {

    /* renamed from: e */
    @NotNull
    public static final a f136132e = new a(null);

    /* renamed from: a */
    @Nullable
    public final C36506s0 f136133a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35965x0 f136134b;

    /* renamed from: c */
    @NotNull
    public final List<InterfaceC36437c1> f136135c;

    /* renamed from: d */
    @NotNull
    public final Map<InterfaceC35967y0, InterfaceC36437c1> f136136d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTypeAliasExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1549#2:44\n1620#2,3:45\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n*L\n34#1:44\n34#1:45,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.s0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36506s0 m148997a(@Nullable C36506s0 c36506s0, @NotNull InterfaceC35965x0 typeAliasDescriptor, @NotNull List<? extends InterfaceC36437c1> arguments) {
            C35645f0.m144276p(typeAliasDescriptor, "typeAliasDescriptor");
            C35645f0.m144276p(arguments, "arguments");
            List<InterfaceC35967y0> parameters = typeAliasDescriptor.mo477q().getParameters();
            C35645f0.m144275o(parameters, "typeAliasDescriptor.typeConstructor.parameters");
            List<InterfaceC35967y0> list = parameters;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC35967y0) it.next()).mo145348a());
            }
            return new C36506s0(c36506s0, typeAliasDescriptor, arguments, C35391k1.m142601B0(C35411r0.m143358o6(arrayList, arguments)), null);
        }
    }

    public /* synthetic */ C36506s0(C36506s0 c36506s0, InterfaceC35965x0 interfaceC35965x0, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36506s0, interfaceC35965x0, list, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36506s0(C36506s0 c36506s0, InterfaceC35965x0 interfaceC35965x0, List<? extends InterfaceC36437c1> list, Map<InterfaceC35967y0, ? extends InterfaceC36437c1> map) {
        this.f136133a = c36506s0;
        this.f136134b = interfaceC35965x0;
        this.f136135c = list;
        this.f136136d = map;
    }

    @NotNull
    /* renamed from: a */
    public final List<InterfaceC36437c1> m148993a() {
        return this.f136135c;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35965x0 m148994b() {
        return this.f136134b;
    }

    @Nullable
    /* renamed from: c */
    public final InterfaceC36437c1 m148995c(@NotNull InterfaceC36526z0 constructor) {
        C35645f0.m144276p(constructor, "constructor");
        InterfaceC35860f interfaceC35860fMo486c = constructor.mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
            return this.f136136d.get(interfaceC35860fMo486c);
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m148996d(@NotNull InterfaceC35965x0 descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        if (C35645f0.m144267g(this.f136134b, descriptor)) {
            return true;
        }
        C36506s0 c36506s0 = this.f136133a;
        return c36506s0 != null ? c36506s0.m148996d(descriptor) : false;
    }
}
