package kotlin.reflect.jvm.internal.impl.load.java.components;

import h60.InterfaceC33558a;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35388j1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36296t;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JavaDeprecatedAnnotationDescriptor extends JavaAnnotationDescriptor {

    /* renamed from: h */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134608h = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JavaDeprecatedAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: g */
    @NotNull
    public final InterfaceC36409h f134609g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDeprecatedAnnotationDescriptor(@Nullable InterfaceC33558a interfaceC33558a, @NotNull C36010d c11) {
        super(c11, interfaceC33558a, C35803h.a.f134101y);
        C35645f0.m144276p(c11, "c");
        this.f134609g = c11.m146080e().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends C36296t>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor$allValueArguments$2
            @Override // q50.InterfaceC39199a
            @NotNull
            public final Map<C36206f, ? extends C36296t> invoke() {
                return C35388j1.m142585k(C35632j1.m144207a(C35985b.f134618a.m145971b(), new C36296t("Deprecated in Java")));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: a */
    public Map<C36206f, AbstractC36283g<?>> mo145388a() {
        return (Map) C36413l.m148597a(this.f134609g, this, f134608h[0]);
    }
}
