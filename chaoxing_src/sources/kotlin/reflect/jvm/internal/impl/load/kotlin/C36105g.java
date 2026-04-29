package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36367e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36368f;
import kotlin.reflect.jvm.internal.impl.utils.C36553c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36105g implements InterfaceC36368f {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36114n f134984a;

    /* renamed from: b */
    @NotNull
    public final DeserializedDescriptorResolver f134985b;

    public C36105g(@NotNull InterfaceC36114n kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver) {
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        C35645f0.m144276p(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f134984a = kotlinClassFinder;
        this.f134985b = deserializedDescriptorResolver;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36368f
    @Nullable
    /* renamed from: a */
    public C36367e mo146574a(@NotNull C36202b classId) {
        C35645f0.m144276p(classId, "classId");
        InterfaceC36116p interfaceC36116pM146661b = C36115o.m146661b(this.f134984a, classId, C36553c.m149129a(this.f134985b.m146515d().m148490g()));
        if (interfaceC36116pM146661b == null) {
            return null;
        }
        C35645f0.m144267g(interfaceC36116pM146661b.mo132034c(), classId);
        return this.f134985b.m146521j(interfaceC36116pM146661b);
    }
}
