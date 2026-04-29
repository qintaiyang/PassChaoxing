package kotlin.reflect.jvm.internal;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35893k;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/CreateKCallableVisitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1#2:312\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35789h extends C35893k<KCallableImpl<?>, C35487h2> {

    /* renamed from: a */
    @NotNull
    public final KDeclarationContainerImpl f133945a;

    public C35789h(@NotNull KDeclarationContainerImpl container) {
        C35645f0.m144276p(container, "container");
        this.f133945a = container;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35893k, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public KCallableImpl<?> mo145115l(@NotNull InterfaceC35962w descriptor, @NotNull C35487h2 data) {
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(data, "data");
        return new KFunctionImpl(this.f133945a, descriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35893k, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
    @NotNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public KCallableImpl<?> mo145114c(@NotNull InterfaceC35920o0 descriptor, @NotNull C35487h2 data) {
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(data, "data");
        int i11 = (descriptor.mo145381d0() != null ? 1 : 0) + (descriptor.mo145383g0() != null ? 1 : 0);
        if (descriptor.mo145430E()) {
            if (i11 == 0) {
                return new KMutableProperty0Impl(this.f133945a, descriptor);
            }
            if (i11 == 1) {
                return new KMutableProperty1Impl(this.f133945a, descriptor);
            }
            if (i11 == 2) {
                return new KMutableProperty2Impl(this.f133945a, descriptor);
            }
        } else {
            if (i11 == 0) {
                return new KProperty0Impl(this.f133945a, descriptor);
            }
            if (i11 == 1) {
                return new KProperty1Impl(this.f133945a, descriptor);
            }
            if (i11 == 2) {
                return new KProperty2Impl(this.f133945a, descriptor);
            }
        }
        throw new KotlinReflectionInternalError("Unsupported property: " + descriptor);
    }
}
