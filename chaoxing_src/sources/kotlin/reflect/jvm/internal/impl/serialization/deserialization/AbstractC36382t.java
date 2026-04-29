package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import k60.C35271b;
import k60.C35276g;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36382t {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35272c f135926a;

    /* renamed from: b */
    @NotNull
    public final C35276g f135927b;

    /* renamed from: c */
    @Nullable
    public final InterfaceC35957t0 f135928c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.t$a */
    public static final class a extends AbstractC36382t {

        /* renamed from: d */
        @NotNull
        public final ProtoBuf.Class f135929d;

        /* renamed from: e */
        @Nullable
        public final a f135930e;

        /* renamed from: f */
        @NotNull
        public final C36202b f135931f;

        /* renamed from: g */
        @NotNull
        public final ProtoBuf.Class.Kind f135932g;

        /* renamed from: h */
        public final boolean f135933h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ProtoBuf.Class classProto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @Nullable InterfaceC35957t0 interfaceC35957t0, @Nullable a aVar) {
            super(nameResolver, typeTable, interfaceC35957t0, null);
            C35645f0.m144276p(classProto, "classProto");
            C35645f0.m144276p(nameResolver, "nameResolver");
            C35645f0.m144276p(typeTable, "typeTable");
            this.f135929d = classProto;
            this.f135930e = aVar;
            this.f135931f = C36380r.m148527a(nameResolver, classProto.getFqName());
            ProtoBuf.Class.Kind kindMo140383d = C35271b.f133224f.mo140383d(classProto.getFlags());
            this.f135932g = kindMo140383d == null ? ProtoBuf.Class.Kind.CLASS : kindMo140383d;
            Boolean boolMo140383d = C35271b.f133225g.mo140383d(classProto.getFlags());
            C35645f0.m144275o(boolMo140383d, "IS_INNER.get(classProto.flags)");
            this.f135933h = boolMo140383d.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t
        @NotNull
        /* renamed from: a */
        public C36203c mo148530a() {
            C36203c c36203cM147292b = this.f135931f.m147292b();
            C35645f0.m144275o(c36203cM147292b, "classId.asSingleFqName()");
            return c36203cM147292b;
        }

        @NotNull
        /* renamed from: e */
        public final C36202b m148534e() {
            return this.f135931f;
        }

        @NotNull
        /* renamed from: f */
        public final ProtoBuf.Class m148535f() {
            return this.f135929d;
        }

        @NotNull
        /* renamed from: g */
        public final ProtoBuf.Class.Kind m148536g() {
            return this.f135932g;
        }

        @Nullable
        /* renamed from: h */
        public final a m148537h() {
            return this.f135930e;
        }

        /* renamed from: i */
        public final boolean m148538i() {
            return this.f135933h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.t$b */
    public static final class b extends AbstractC36382t {

        /* renamed from: d */
        @NotNull
        public final C36203c f135934d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull C36203c fqName, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @Nullable InterfaceC35957t0 interfaceC35957t0) {
            super(nameResolver, typeTable, interfaceC35957t0, null);
            C35645f0.m144276p(fqName, "fqName");
            C35645f0.m144276p(nameResolver, "nameResolver");
            C35645f0.m144276p(typeTable, "typeTable");
            this.f135934d = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t
        @NotNull
        /* renamed from: a */
        public C36203c mo148530a() {
            return this.f135934d;
        }
    }

    public /* synthetic */ AbstractC36382t(InterfaceC35272c interfaceC35272c, C35276g c35276g, InterfaceC35957t0 interfaceC35957t0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35272c, c35276g, interfaceC35957t0);
    }

    @NotNull
    /* renamed from: a */
    public abstract C36203c mo148530a();

    public AbstractC36382t(InterfaceC35272c interfaceC35272c, C35276g c35276g, InterfaceC35957t0 interfaceC35957t0) {
        this.f135926a = interfaceC35272c;
        this.f135927b = c35276g;
        this.f135928c = interfaceC35957t0;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35272c m148531b() {
        return this.f135926a;
    }

    @Nullable
    /* renamed from: c */
    public final InterfaceC35957t0 m148532c() {
        return this.f135928c;
    }

    @NotNull
    /* renamed from: d */
    public final C35276g m148533d() {
        return this.f135927b;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + ": " + mo148530a();
    }
}
