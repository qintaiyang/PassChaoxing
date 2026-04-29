package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import me.C37737b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStaticScopeForKotlinEnum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticScopeForKotlinEnum.kt\norg/jetbrains/kotlin/resolve/scopes/StaticScopeForKotlinEnum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1#2:63\n857#3,2:64\n857#3,2:66\n*S KotlinDebug\n*F\n+ 1 StaticScopeForKotlinEnum.kt\norg/jetbrains/kotlin/resolve/scopes/StaticScopeForKotlinEnum\n*L\n53#1:64,2\n56#1:66,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StaticScopeForKotlinEnum extends AbstractC36324f {

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f135694e = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(StaticScopeForKotlinEnum.class), C37737b.f139187u, "getProperties()Ljava/util/List;"))};

    /* renamed from: b */
    @NotNull
    public final InterfaceC35854d f135695b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36409h f135696c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36409h f135697d;

    public StaticScopeForKotlinEnum(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35854d containingClass) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(containingClass, "containingClass");
        this.f135695b = containingClass;
        containingClass.mo470h();
        ClassKind classKind = ClassKind.ENUM_CLASS;
        this.f135696c = storageManager.mo148555d(new InterfaceC39199a<List<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum$functions$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35955s0> invoke() {
                return C35381h0.m142542Q(C36270c.m147992g(this.this$0.f135695b), C36270c.m147993h(this.this$0.f135695b));
            }
        });
        this.f135697d = storageManager.mo148555d(new InterfaceC39199a<List<? extends InterfaceC35920o0>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum$properties$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35920o0> invoke() {
                return C35381h0.m142543R(C36270c.m147991f(this.this$0.f135695b));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        List<InterfaceC35920o0> listM148252n = m148252n();
        C36555e c36555e = new C36555e();
        for (Object obj : listM148252n) {
            if (C35645f0.m144267g(((InterfaceC35920o0) obj).getName(), name)) {
                c36555e.add(obj);
            }
        }
        return c36555e;
    }

    @Nullable
    /* renamed from: j */
    public Void m148248j(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public List<CallableMemberDescriptor> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return C35411r0.m143197I4(m148251m(), m148252n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C36555e<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        List<InterfaceC35955s0> listM148251m = m148251m();
        C36555e<InterfaceC35955s0> c36555e = new C36555e<>();
        for (Object obj : listM148251m) {
            if (C35645f0.m144267g(((InterfaceC35955s0) obj).getName(), name)) {
                c36555e.add(obj);
            }
        }
        return c36555e;
    }

    /* renamed from: m */
    public final List<InterfaceC35955s0> m148251m() {
        return (List) C36413l.m148597a(this.f135696c, this, f135694e[0]);
    }

    /* renamed from: n */
    public final List<InterfaceC35920o0> m148252n() {
        return (List) C36413l.m148597a(this.f135697d, this, f135694e[1]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: h */
    public /* bridge */ /* synthetic */ InterfaceC35860f mo146093h(C36206f c36206f, InterfaceC32981b interfaceC32981b) {
        return (InterfaceC35860f) m148248j(c36206f, interfaceC32981b);
    }
}
