package d60;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32410j implements InterfaceC36375m {

    /* renamed from: b */
    @NotNull
    public static final C32410j f125415b = new C32410j();

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m
    /* renamed from: a */
    public void mo132045a(@NotNull CallableMemberDescriptor descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m
    /* renamed from: b */
    public void mo132046b(@NotNull InterfaceC35854d descriptor, @NotNull List<String> unresolvedSuperClasses) {
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }
}
