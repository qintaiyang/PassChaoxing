package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import h60.InterfaceC33579r;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36025d extends LazyJavaScope {
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @Nullable
    /* renamed from: A */
    public InterfaceC35926r0 mo146131A() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC36025d(@NotNull C36010d c11) {
        super(c11, null, 2, 0 == true ? 1 : 0);
        C35645f0.m144276p(c11, "c");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: I */
    public LazyJavaScope.C36017a mo146142I(@NotNull InterfaceC33579r method, @NotNull List<? extends InterfaceC35967y0> methodTypeParameters, @NotNull AbstractC36466d0 returnType, @NotNull List<? extends InterfaceC35850b1> valueParameters) {
        C35645f0.m144276p(method, "method");
        C35645f0.m144276p(methodTypeParameters, "methodTypeParameters");
        C35645f0.m144276p(returnType, "returnType");
        C35645f0.m144276p(valueParameters, "valueParameters");
        return new LazyJavaScope.C36017a(returnType, null, valueParameters, methodTypeParameters, false, C35381h0.m142535J());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: t */
    public void mo146174t(@NotNull C36206f name, @NotNull Collection<InterfaceC35920o0> result) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(result, "result");
    }
}
