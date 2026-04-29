package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import k60.AbstractC35270a;
import k60.C35276g;
import k60.C35277h;
import k60.C35278i;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36372j {

    /* renamed from: a */
    @NotNull
    public final C36370h f135902a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35272c f135903b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35911k f135904c;

    /* renamed from: d */
    @NotNull
    public final C35276g f135905d;

    /* renamed from: e */
    @NotNull
    public final C35277h f135906e;

    /* renamed from: f */
    @NotNull
    public final AbstractC35270a f135907f;

    /* renamed from: g */
    @Nullable
    public final InterfaceC36360e f135908g;

    /* renamed from: h */
    @NotNull
    public final TypeDeserializer f135909h;

    /* renamed from: i */
    @NotNull
    public final MemberDeserializer f135910i;

    public C36372j(@NotNull C36370h components, @NotNull InterfaceC35272c nameResolver, @NotNull InterfaceC35911k containingDeclaration, @NotNull C35276g typeTable, @NotNull C35277h versionRequirementTable, @NotNull AbstractC35270a metadataVersion, @Nullable InterfaceC36360e interfaceC36360e, @Nullable TypeDeserializer typeDeserializer, @NotNull List<ProtoBuf.TypeParameter> typeParameters) {
        String strMo146620a;
        C35645f0.m144276p(components, "components");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(versionRequirementTable, "versionRequirementTable");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        C35645f0.m144276p(typeParameters, "typeParameters");
        this.f135902a = components;
        this.f135903b = nameResolver;
        this.f135904c = containingDeclaration;
        this.f135905d = typeTable;
        this.f135906e = versionRequirementTable;
        this.f135907f = metadataVersion;
        this.f135908g = interfaceC36360e;
        this.f135909h = new TypeDeserializer(this, typeDeserializer, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + C36700v0.f136558b, (interfaceC36360e == null || (strMo146620a = interfaceC36360e.mo146620a()) == null) ? "[container not found]" : strMo146620a);
        this.f135910i = new MemberDeserializer(this);
    }

    /* renamed from: b */
    public static /* synthetic */ C36372j m148513b(C36372j c36372j, InterfaceC35911k interfaceC35911k, List list, InterfaceC35272c interfaceC35272c, C35276g c35276g, C35277h c35277h, AbstractC35270a abstractC35270a, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC35272c = c36372j.f135903b;
        }
        InterfaceC35272c interfaceC35272c2 = interfaceC35272c;
        if ((i11 & 8) != 0) {
            c35276g = c36372j.f135905d;
        }
        C35276g c35276g2 = c35276g;
        if ((i11 & 16) != 0) {
            c35277h = c36372j.f135906e;
        }
        C35277h c35277h2 = c35277h;
        if ((i11 & 32) != 0) {
            abstractC35270a = c36372j.f135907f;
        }
        return c36372j.m148514a(interfaceC35911k, list, interfaceC35272c2, c35276g2, c35277h2, abstractC35270a);
    }

    @NotNull
    /* renamed from: a */
    public final C36372j m148514a(@NotNull InterfaceC35911k descriptor, @NotNull List<ProtoBuf.TypeParameter> typeParameterProtos, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull C35277h versionRequirementTable, @NotNull AbstractC35270a metadataVersion) {
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(typeParameterProtos, "typeParameterProtos");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(versionRequirementTable, "versionRequirementTable");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        return new C36372j(this.f135902a, nameResolver, descriptor, typeTable, C35278i.m140424b(metadataVersion) ? versionRequirementTable : this.f135906e, metadataVersion, this.f135908g, this.f135909h, typeParameterProtos);
    }

    @NotNull
    /* renamed from: c */
    public final C36370h m148515c() {
        return this.f135902a;
    }

    @Nullable
    /* renamed from: d */
    public final InterfaceC36360e m148516d() {
        return this.f135908g;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC35911k m148517e() {
        return this.f135904c;
    }

    @NotNull
    /* renamed from: f */
    public final MemberDeserializer m148518f() {
        return this.f135910i;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC35272c m148519g() {
        return this.f135903b;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC36414m m148520h() {
        return this.f135902a.m148504u();
    }

    @NotNull
    /* renamed from: i */
    public final TypeDeserializer m148521i() {
        return this.f135909h;
    }

    @NotNull
    /* renamed from: j */
    public final C35276g m148522j() {
        return this.f135905d;
    }

    @NotNull
    /* renamed from: k */
    public final C35277h m148523k() {
        return this.f135906e;
    }
}
