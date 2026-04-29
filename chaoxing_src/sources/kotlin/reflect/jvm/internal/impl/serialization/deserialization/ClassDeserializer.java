package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import b60.InterfaceC2886b;
import java.util.Iterator;
import java.util.Set;
import k60.AbstractC35270a;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.C35869i0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nClassDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n288#3,2:93\n*S KotlinDebug\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n*L\n57#1:93,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ClassDeserializer {

    /* renamed from: c */
    @NotNull
    public static final C36328b f135746c = new C36328b(null);

    /* renamed from: d */
    @NotNull
    public static final Set<C36202b> f135747d = C35421u1.m143431f(C36202b.m147291m(C35803h.a.f134059d.m147324l()));

    /* renamed from: a */
    @NotNull
    public final C36370h f135748a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<C36327a, InterfaceC35854d> f135749b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer$a */
    public static final class C36327a {

        /* renamed from: a */
        @NotNull
        public final C36202b f135750a;

        /* renamed from: b */
        @Nullable
        public final C36367e f135751b;

        public C36327a(@NotNull C36202b classId, @Nullable C36367e c36367e) {
            C35645f0.m144276p(classId, "classId");
            this.f135750a = classId;
            this.f135751b = c36367e;
        }

        @Nullable
        /* renamed from: a */
        public final C36367e m148305a() {
            return this.f135751b;
        }

        @NotNull
        /* renamed from: b */
        public final C36202b m148306b() {
            return this.f135750a;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof C36327a) && C35645f0.m144267g(this.f135750a, ((C36327a) obj).f135750a);
        }

        public int hashCode() {
            return this.f135750a.hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer$b */
    public static final class C36328b {
        public /* synthetic */ C36328b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36328b() {
        }

        @NotNull
        /* renamed from: a */
        public final Set<C36202b> m148307a() {
            return ClassDeserializer.f135747d;
        }
    }

    public ClassDeserializer(@NotNull C36370h components) {
        C35645f0.m144276p(components, "components");
        this.f135748a = components;
        this.f135749b = components.m148504u().mo148553b(new InterfaceC39210l<C36327a, InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer$classes$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35854d invoke(@NotNull ClassDeserializer.C36327a key) {
                C35645f0.m144276p(key, "key");
                return this.this$0.m148303c(key);
            }
        });
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC35854d m148302e(ClassDeserializer classDeserializer, C36202b c36202b, C36367e c36367e, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c36367e = null;
        }
        return classDeserializer.m148304d(c36202b, c36367e);
    }

    @Nullable
    /* renamed from: d */
    public final InterfaceC35854d m148304d(@NotNull C36202b classId, @Nullable C36367e c36367e) {
        C35645f0.m144276p(classId, "classId");
        return this.f135749b.invoke(new C36327a(classId, c36367e));
    }

    /* renamed from: c */
    public final InterfaceC35854d m148303c(C36327a c36327a) {
        Object next;
        C36372j c36372jM148484a;
        DeserializedClassDescriptor deserializedClassDescriptor;
        C36202b c36202bM148306b = c36327a.m148306b();
        Iterator<InterfaceC2886b> it = this.f135748a.m148494k().iterator();
        while (it.hasNext()) {
            InterfaceC35854d interfaceC35854dMo4002b = it.next().mo4002b(c36202bM148306b);
            if (interfaceC35854dMo4002b != null) {
                return interfaceC35854dMo4002b;
            }
        }
        if (f135747d.contains(c36202bM148306b)) {
            return null;
        }
        C36367e c36367eM148305a = c36327a.m148305a();
        if (c36367eM148305a == null && (c36367eM148305a = this.f135748a.m148488e().mo146574a(c36202bM148306b)) == null) {
            return null;
        }
        InterfaceC35272c interfaceC35272cM148478a = c36367eM148305a.m148478a();
        ProtoBuf.Class classM148479b = c36367eM148305a.m148479b();
        AbstractC35270a abstractC35270aM148480c = c36367eM148305a.m148480c();
        InterfaceC35957t0 interfaceC35957t0M148481d = c36367eM148305a.m148481d();
        C36202b c36202bM147295g = c36202bM148306b.m147295g();
        if (c36202bM147295g != null) {
            InterfaceC35854d interfaceC35854dM148302e = m148302e(this, c36202bM147295g, null, 2, null);
            if (interfaceC35854dM148302e instanceof DeserializedClassDescriptor) {
                deserializedClassDescriptor = (DeserializedClassDescriptor) interfaceC35854dM148302e;
            } else {
                deserializedClassDescriptor = null;
            }
            if (deserializedClassDescriptor == null) {
                return null;
            }
            C36206f c36206fM147298j = c36202bM148306b.m147298j();
            C35645f0.m144275o(c36206fM147298j, "classId.shortClassName");
            if (!deserializedClassDescriptor.m148385c1(c36206fM147298j)) {
                return null;
            }
            c36372jM148484a = deserializedClassDescriptor.m148378V0();
        } else {
            InterfaceC35867h0 interfaceC35867h0M148501r = this.f135748a.m148501r();
            C36203c c36203cM147296h = c36202bM148306b.m147296h();
            C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
            Iterator<T> it2 = C35869i0.m145442c(interfaceC35867h0M148501r, c36203cM147296h).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    InterfaceC35864g0 interfaceC35864g0 = (InterfaceC35864g0) next;
                    if (!(interfaceC35864g0 instanceof AbstractC36374l)) {
                        break;
                    }
                    C36206f c36206fM147298j2 = c36202bM148306b.m147298j();
                    C35645f0.m144275o(c36206fM147298j2, "classId.shortClassName");
                    if (((AbstractC36374l) interfaceC35864g0).m148524G0(c36206fM147298j2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC35864g0 interfaceC35864g02 = (InterfaceC35864g0) next;
            if (interfaceC35864g02 == null) {
                return null;
            }
            C36370h c36370h = this.f135748a;
            ProtoBuf.TypeTable typeTable = classM148479b.getTypeTable();
            C35645f0.m144275o(typeTable, "classProto.typeTable");
            C35276g c35276g = new C35276g(typeTable);
            C35277h.a aVar = C35277h.f133252b;
            ProtoBuf.VersionRequirementTable versionRequirementTable = classM148479b.getVersionRequirementTable();
            C35645f0.m144275o(versionRequirementTable, "classProto.versionRequirementTable");
            c36372jM148484a = c36370h.m148484a(interfaceC35864g02, interfaceC35272cM148478a, c35276g, aVar.m140421a(versionRequirementTable), abstractC35270aM148480c, null);
            abstractC35270aM148480c = abstractC35270aM148480c;
        }
        return new DeserializedClassDescriptor(c36372jM148484a, classM148479b, interfaceC35272cM148478a, abstractC35270aM148480c, interfaceC35957t0M148481d);
    }
}
