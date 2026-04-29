package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import h60.InterfaceC33586y;
import h60.InterfaceC33587z;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C36026e;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaTypeParameterResolver implements InterfaceC36029g {

    /* renamed from: a */
    @NotNull
    public final C36010d f134663a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35911k f134664b;

    /* renamed from: c */
    public final int f134665c;

    /* renamed from: d */
    @NotNull
    public final Map<InterfaceC33586y, Integer> f134666d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36408g<InterfaceC33586y, C36026e> f134667e;

    public LazyJavaTypeParameterResolver(@NotNull C36010d c11, @NotNull InterfaceC35911k containingDeclaration, @NotNull InterfaceC33587z typeParameterOwner, int i11) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(typeParameterOwner, "typeParameterOwner");
        this.f134663a = c11;
        this.f134664b = containingDeclaration;
        this.f134665c = i11;
        this.f134666d = C36551a.m149115d(typeParameterOwner.getTypeParameters());
        this.f134667e = c11.m146080e().mo148553b(new InterfaceC39210l<InterfaceC33586y, C36026e>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaTypeParameterResolver$resolve$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final C36026e invoke(@NotNull InterfaceC33586y typeParameter) {
                C35645f0.m144276p(typeParameter, "typeParameter");
                Integer num = (Integer) this.this$0.f134666d.get(typeParameter);
                if (num == null) {
                    return null;
                }
                LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver = this.this$0;
                return new C36026e(ContextKt.m146035h(ContextKt.m146029b(lazyJavaTypeParameterResolver.f134663a, lazyJavaTypeParameterResolver), lazyJavaTypeParameterResolver.f134664b.getAnnotations()), typeParameter, lazyJavaTypeParameterResolver.f134665c + num.intValue(), lazyJavaTypeParameterResolver.f134664b);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36029g
    @Nullable
    /* renamed from: a */
    public InterfaceC35967y0 mo146046a(@NotNull InterfaceC33586y javaTypeParameter) {
        C35645f0.m144276p(javaTypeParameter, "javaTypeParameter");
        C36026e c36026eInvoke = this.f134667e.invoke(javaTypeParameter);
        return c36026eInvoke != null ? c36026eInvoke : this.f134663a.m146081f().mo146046a(javaTypeParameter);
    }
}
