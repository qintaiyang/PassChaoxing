package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.AbstractC35270a;
import k60.InterfaceC35272c;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nProtoBasedClassDataFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoBasedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/ProtoBasedClassDataFinder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1194#2,2:44\n1222#2,4:46\n*S KotlinDebug\n*F\n+ 1 ProtoBasedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/ProtoBasedClassDataFinder\n*L\n32#1:44,2\n32#1:46,4\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36381s implements InterfaceC36368f {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35272c f135922a;

    /* renamed from: b */
    @NotNull
    public final AbstractC35270a f135923b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39210l<C36202b, InterfaceC35957t0> f135924c;

    /* renamed from: d */
    @NotNull
    public final Map<C36202b, ProtoBuf.Class> f135925d;

    /* JADX WARN: Multi-variable type inference failed */
    public C36381s(@NotNull ProtoBuf.PackageFragment proto, @NotNull InterfaceC35272c nameResolver, @NotNull AbstractC35270a metadataVersion, @NotNull InterfaceC39210l<? super C36202b, ? extends InterfaceC35957t0> classSource) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        C35645f0.m144276p(classSource, "classSource");
        this.f135922a = nameResolver;
        this.f135923b = metadataVersion;
        this.f135924c = classSource;
        List<ProtoBuf.Class> class_List = proto.getClass_List();
        C35645f0.m144275o(class_List, "proto.class_List");
        List<ProtoBuf.Class> list = class_List;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(C36380r.m148527a(this.f135922a, ((ProtoBuf.Class) obj).getFqName()), obj);
        }
        this.f135925d = linkedHashMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36368f
    @Nullable
    /* renamed from: a */
    public C36367e mo146574a(@NotNull C36202b classId) {
        C35645f0.m144276p(classId, "classId");
        ProtoBuf.Class r02 = this.f135925d.get(classId);
        if (r02 == null) {
            return null;
        }
        return new C36367e(this.f135922a, r02, this.f135923b, this.f135924c.invoke(classId));
    }

    @NotNull
    /* renamed from: b */
    public final Collection<C36202b> m148529b() {
        return this.f135925d.keySet();
    }
}
