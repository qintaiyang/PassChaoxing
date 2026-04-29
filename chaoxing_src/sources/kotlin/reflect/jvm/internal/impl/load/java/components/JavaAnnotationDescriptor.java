package kotlin.reflect.jvm.internal.impl.load.java.components;

import h60.InterfaceC33558a;
import h60.InterfaceC33560b;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35997f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JavaAnnotationDescriptor implements InterfaceC35842c, InterfaceC35997f {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134598f = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* renamed from: a */
    @NotNull
    public final C36203c f134599a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35957t0 f134600b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36409h f134601c;

    /* renamed from: d */
    @Nullable
    public final InterfaceC33560b f134602d;

    /* renamed from: e */
    public final boolean f134603e;

    public JavaAnnotationDescriptor(@NotNull final C36010d c11, @Nullable InterfaceC33558a interfaceC33558a, @NotNull C36203c fqName) {
        InterfaceC35957t0 NO_SOURCE;
        Collection<InterfaceC33560b> arguments;
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(fqName, "fqName");
        this.f134599a = fqName;
        if (interfaceC33558a == null || (NO_SOURCE = c11.m146076a().m146066t().mo132051a(interfaceC33558a)) == null) {
            NO_SOURCE = InterfaceC35957t0.f134543a;
            C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
        }
        this.f134600b = NO_SOURCE;
        this.f134601c = c11.m146080e().mo148555d(new InterfaceC39199a<AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor$type$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36484j0 invoke() {
                AbstractC36484j0 abstractC36484j0Mo145407u = c11.m146079d().mo145426s().m145230o(this.mo145389d()).mo145407u();
                C35645f0.m144275o(abstractC36484j0Mo145407u, "c.module.builtIns.getBui…qName(fqName).defaultType");
                return abstractC36484j0Mo145407u;
            }
        });
        this.f134602d = (interfaceC33558a == null || (arguments = interfaceC33558a.getArguments()) == null) ? null : (InterfaceC33560b) C35411r0.m143200J2(arguments);
        boolean z11 = false;
        if (interfaceC33558a != null && interfaceC33558a.mo135839e()) {
            z11 = true;
        }
        this.f134603e = z11;
    }

    @Nullable
    /* renamed from: b */
    public final InterfaceC33560b m145954b() {
        return this.f134602d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 getType() {
        return (AbstractC36484j0) C36413l.m148597a(this.f134601c, this, f134598f[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: d */
    public C36203c mo145389d() {
        return this.f134599a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35997f
    /* renamed from: e */
    public boolean mo145956e() {
        return this.f134603e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    public InterfaceC35957t0 getSource() {
        return this.f134600b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: a */
    public Map<C36206f, AbstractC36283g<?>> mo145388a() {
        return C35391k1.m142667z();
    }
}
