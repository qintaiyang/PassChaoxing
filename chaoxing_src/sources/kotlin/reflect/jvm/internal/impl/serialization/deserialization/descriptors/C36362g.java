package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import b60.InterfaceC2886b;
import e60.C32734a;
import f60.InterfaceC32981b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k60.AbstractC35270a;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36372j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeserializedPackageMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1360#2:82\n1446#2,5:83\n1747#2,3:88\n*S KotlinDebug\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n*L\n55#1:82\n55#1:83,5\n58#1:88,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36362g extends DeserializedMemberScope {

    /* renamed from: g */
    @NotNull
    public final InterfaceC35864g0 f135849g;

    /* renamed from: h */
    @NotNull
    public final String f135850h;

    /* renamed from: i */
    @NotNull
    public final C36203c f135851i;

    public C36362g(@NotNull InterfaceC35864g0 packageDescriptor, @NotNull ProtoBuf.Package proto, @NotNull InterfaceC35272c nameResolver, @NotNull AbstractC35270a metadataVersion, @Nullable InterfaceC36360e interfaceC36360e, @NotNull C36370h components, @NotNull String debugName, @NotNull InterfaceC39199a<? extends Collection<C36206f>> classNames) {
        C35645f0.m144276p(packageDescriptor, "packageDescriptor");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        C35645f0.m144276p(components, "components");
        C35645f0.m144276p(debugName, "debugName");
        C35645f0.m144276p(classNames, "classNames");
        ProtoBuf.TypeTable typeTable = proto.getTypeTable();
        C35645f0.m144275o(typeTable, "proto.typeTable");
        C35276g c35276g = new C35276g(typeTable);
        C35277h.a aVar = C35277h.f133252b;
        ProtoBuf.VersionRequirementTable versionRequirementTable = proto.getVersionRequirementTable();
        C35645f0.m144275o(versionRequirementTable, "proto.versionRequirementTable");
        C36372j c36372jM148484a = components.m148484a(packageDescriptor, nameResolver, c35276g, aVar.m140421a(versionRequirementTable), metadataVersion, interfaceC36360e);
        List<ProtoBuf.Function> functionList = proto.getFunctionList();
        C35645f0.m144275o(functionList, "proto.functionList");
        List<ProtoBuf.Property> propertyList = proto.getPropertyList();
        C35645f0.m144275o(propertyList, "proto.propertyList");
        List<ProtoBuf.TypeAlias> typeAliasList = proto.getTypeAliasList();
        C35645f0.m144275o(typeAliasList, "proto.typeAliasList");
        super(c36372jM148484a, functionList, propertyList, typeAliasList, classNames);
        this.f135849g = packageDescriptor;
        this.f135850h = debugName;
        this.f135851i = packageDescriptor.mo145436d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: e */
    public void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        C32734a.m133120b(m148409q().m148515c().m148498o(), location, this.f135849g, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        return super.mo146093h(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* renamed from: j */
    public void mo148390j(@NotNull Collection<InterfaceC35911k> result, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(nameFilter, "nameFilter");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @NotNull
    /* renamed from: n */
    public C36202b mo148393n(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return new C36202b(this.f135851i, name);
    }

    @NotNull
    public String toString() {
        return this.f135850h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* renamed from: x */
    public boolean mo148413x(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        if (super.mo148413x(name)) {
            return true;
        }
        Iterable<InterfaceC2886b> iterableM148494k = m148409q().m148515c().m148494k();
        if ((iterableM148494k instanceof Collection) && ((Collection) iterableM148494k).isEmpty()) {
            return false;
        }
        Iterator<InterfaceC2886b> it = iterableM148494k.iterator();
        while (it.hasNext()) {
            if (it.next().mo4001a(this.f135851i, name)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        Collection<InterfaceC35911k> collectionM148406k = m148406k(kindFilter, nameFilter, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<InterfaceC2886b> iterableM148494k = m148409q().m148515c().m148494k();
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC2886b> it = iterableM148494k.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, it.next().mo4003c(this.f135851i));
        }
        return C35411r0.m143197I4(collectionM148406k, arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @Nullable
    /* renamed from: t */
    public Set<C36206f> mo148394t() {
        return C35424v1.m143436k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @NotNull
    /* renamed from: u */
    public Set<C36206f> mo148395u() {
        return C35424v1.m143436k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @NotNull
    /* renamed from: v */
    public Set<C36206f> mo148396v() {
        return C35424v1.m143436k();
    }
}
