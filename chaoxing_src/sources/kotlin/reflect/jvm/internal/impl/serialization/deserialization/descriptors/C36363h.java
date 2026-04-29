package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import k60.C35271b;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36363h extends C35908z implements InterfaceC36358c {

    /* renamed from: E */
    @NotNull
    public final ProtoBuf.Property f135852E;

    /* renamed from: F */
    @NotNull
    public final InterfaceC35272c f135853F;

    /* renamed from: G */
    @NotNull
    public final C35276g f135854G;

    /* renamed from: H */
    @NotNull
    public final C35277h f135855H;

    /* renamed from: I */
    @Nullable
    public final InterfaceC36360e f135856I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36363h(@NotNull InterfaceC35911k containingDeclaration, @Nullable InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e annotations, @NotNull Modality modality, @NotNull AbstractC35954s visibility, boolean z11, @NotNull C36206f name, @NotNull CallableMemberDescriptor.Kind kind, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, @NotNull ProtoBuf.Property proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull C35277h versionRequirementTable, @Nullable InterfaceC36360e interfaceC36360e) {
        super(containingDeclaration, interfaceC35920o0, annotations, modality, visibility, z11, name, kind, InterfaceC35957t0.f134543a, z12, z13, z16, false, z14, z15);
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(modality, "modality");
        C35645f0.m144276p(visibility, "visibility");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(versionRequirementTable, "versionRequirementTable");
        this.f135852E = proto;
        this.f135853F = nameResolver;
        this.f135854G = typeTable;
        this.f135855H = versionRequirementTable;
        this.f135856I = interfaceC36360e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: C */
    public C35276g mo148462C() {
        return this.f135854G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z
    @NotNull
    /* renamed from: M0 */
    public C35908z mo145723M0(@NotNull InterfaceC35911k newOwner, @NotNull Modality newModality, @NotNull AbstractC35954s newVisibility, @Nullable InterfaceC35920o0 interfaceC35920o0, @NotNull CallableMemberDescriptor.Kind kind, @NotNull C36206f newName, @NotNull InterfaceC35957t0 source) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(newModality, "newModality");
        C35645f0.m144276p(newVisibility, "newVisibility");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(newName, "newName");
        C35645f0.m144276p(source, "source");
        return new C36363h(newOwner, interfaceC35920o0, getAnnotations(), newModality, newVisibility, mo145430E(), newName, kind, mo145429C0(), isConst(), isExternal(), mo145433Y(), mo479r0(), mo148463M(), mo148464b0(), mo148462C(), m148471d1(), mo148465c0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: b0 */
    public InterfaceC35272c mo148464b0() {
        return this.f135853F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @Nullable
    /* renamed from: c0 */
    public InterfaceC36360e mo148465c0() {
        return this.f135856I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.Property mo148463M() {
        return this.f135852E;
    }

    @NotNull
    /* renamed from: d1 */
    public C35277h m148471d1() {
        return this.f135855H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        Boolean boolMo140383d = C35271b.f133207D.mo140383d(mo148463M().getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_EXTERNAL_PROPERTY.get(proto.flags)");
        return boolMo140383d.booleanValue();
    }
}
