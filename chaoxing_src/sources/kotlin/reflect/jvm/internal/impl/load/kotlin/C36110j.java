package kotlin.reflect.jvm.internal.impl.load.kotlin;

import k60.C35274e;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35959u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36377o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import kotlin.text.C36680l0;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38944d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmPackagePartSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackagePartSource.kt\norg/jetbrains/kotlin/load/kotlin/JvmPackagePartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36110j implements InterfaceC36360e {

    /* renamed from: b */
    @NotNull
    public final C38944d f135020b;

    /* renamed from: c */
    @Nullable
    public final C38944d f135021c;

    /* renamed from: d */
    @Nullable
    public final C36377o<C37674e> f135022d;

    /* renamed from: e */
    public final boolean f135023e;

    /* renamed from: f */
    @NotNull
    public final DeserializedContainerAbiStability f135024f;

    /* renamed from: g */
    @Nullable
    public final InterfaceC36116p f135025g;

    /* renamed from: h */
    @NotNull
    public final String f135026h;

    public C36110j(@NotNull C38944d className, @Nullable C38944d c38944d, @NotNull ProtoBuf.Package packageProto, @NotNull InterfaceC35272c nameResolver, @Nullable C36377o<C37674e> c36377o, boolean z11, @NotNull DeserializedContainerAbiStability abiStability, @Nullable InterfaceC36116p interfaceC36116p) {
        String string;
        C35645f0.m144276p(className, "className");
        C35645f0.m144276p(packageProto, "packageProto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(abiStability, "abiStability");
        this.f135020b = className;
        this.f135021c = c38944d;
        this.f135022d = c36377o;
        this.f135023e = z11;
        this.f135024f = abiStability;
        this.f135025g = interfaceC36116p;
        GeneratedMessageLite.C36217f<ProtoBuf.Package, Integer> packageModuleName = JvmProtoBuf.f135256m;
        C35645f0.m144275o(packageModuleName, "packageModuleName");
        Integer num = (Integer) C35274e.m140397a(packageProto, packageModuleName);
        this.f135026h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e
    @NotNull
    /* renamed from: a */
    public String mo146620a() {
        return "Class '" + m146621d().m147292b().m147303b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0
    @NotNull
    /* renamed from: b */
    public InterfaceC35959u0 mo132017b() {
        InterfaceC35959u0 NO_SOURCE_FILE = InterfaceC35959u0.f134544a;
        C35645f0.m144275o(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @NotNull
    /* renamed from: d */
    public final C36202b m146621d() {
        return new C36202b(m146622e().m158910g(), m146625h());
    }

    @NotNull
    /* renamed from: e */
    public C38944d m146622e() {
        return this.f135020b;
    }

    @Nullable
    /* renamed from: f */
    public C38944d m146623f() {
        return this.f135021c;
    }

    @Nullable
    /* renamed from: g */
    public final InterfaceC36116p m146624g() {
        return this.f135025g;
    }

    @NotNull
    public String toString() {
        return C36110j.class.getSimpleName() + ": " + m146622e();
    }

    @NotNull
    /* renamed from: h */
    public final C36206f m146625h() {
        String strM158909f = m146622e().m158909f();
        C35645f0.m144275o(strM158909f, "className.internalName");
        C36206f c36206fM147335h = C36206f.m147335h(C36680l0.m150127P5(strM158909f, '/', null, 2, null));
        C35645f0.m144275o(c36206fM147335h, "identifier(className.int….substringAfterLast('/'))");
        return c36206fM147335h;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C36110j(@NotNull InterfaceC36116p kotlinClass, @NotNull ProtoBuf.Package packageProto, @NotNull InterfaceC35272c nameResolver, @Nullable C36377o<C37674e> c36377o, boolean z11, @NotNull DeserializedContainerAbiStability abiStability) {
        C35645f0.m144276p(kotlinClass, "kotlinClass");
        C35645f0.m144276p(packageProto, "packageProto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(abiStability, "abiStability");
        C38944d c38944dM158905b = C38944d.m158905b(kotlinClass.mo132034c());
        C35645f0.m144275o(c38944dM158905b, "byClassId(kotlinClass.classId)");
        String strM146580e = kotlinClass.mo132033b().m146580e();
        C38944d c38944dM158907d = null;
        if (strM146580e != null && strM146580e.length() > 0) {
            c38944dM158907d = C38944d.m158907d(strM146580e);
        }
        this(c38944dM158905b, c38944dM158907d, packageProto, nameResolver, c36377o, z11, abiStability, kotlinClass);
    }
}
