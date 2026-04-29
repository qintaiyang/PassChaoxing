package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35869i0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeserializedClassDataFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedClassDataFinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36373k implements InterfaceC36368f {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35867h0 f135911a;

    public C36373k(@NotNull InterfaceC35867h0 packageFragmentProvider) {
        C35645f0.m144276p(packageFragmentProvider, "packageFragmentProvider");
        this.f135911a = packageFragmentProvider;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36368f
    @Nullable
    /* renamed from: a */
    public C36367e mo146574a(@NotNull C36202b classId) {
        C36367e c36367eMo146574a;
        C35645f0.m144276p(classId, "classId");
        InterfaceC35867h0 interfaceC35867h0 = this.f135911a;
        C36203c c36203cM147296h = classId.m147296h();
        C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
        for (InterfaceC35864g0 interfaceC35864g0 : C35869i0.m145442c(interfaceC35867h0, c36203cM147296h)) {
            if ((interfaceC35864g0 instanceof AbstractC36374l) && (c36367eMo146574a = ((AbstractC36374l) interfaceC35864g0).mo148309F0().mo146574a(classId)) != null) {
                return c36367eMo146574a;
            }
        }
        return null;
    }
}
