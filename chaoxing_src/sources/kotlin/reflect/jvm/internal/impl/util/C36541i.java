package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36541i implements InterfaceC36538f {

    /* renamed from: a */
    @NotNull
    public static final C36541i f136183a = new C36541i();

    /* renamed from: b */
    @NotNull
    public static final String f136184b = "second parameter must be of type KProperty<*> or its supertype";

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    /* renamed from: b */
    public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        InterfaceC35850b1 secondParameter = functionDescriptor.mo145382g().get(1);
        ReflectionTypes.C35793b c35793b = ReflectionTypes.f133950k;
        C35645f0.m144275o(secondParameter, "secondParameter");
        AbstractC36466d0 abstractC36466d0M145126a = c35793b.m145126a(DescriptorUtilsKt.m148123p(secondParameter));
        if (abstractC36466d0M145126a == null) {
            return false;
        }
        AbstractC36466d0 type = secondParameter.getType();
        C35645f0.m144275o(type, "secondParameter.type");
        return TypeUtilsKt.m149023r(abstractC36466d0M145126a, TypeUtilsKt.m149027v(type));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @NotNull
    public String getDescription() {
        return f136184b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @Nullable
    /* renamed from: a */
    public String mo149078a(@NotNull InterfaceC35962w interfaceC35962w) {
        return InterfaceC36538f.a.m149092a(this, interfaceC35962w);
    }
}
