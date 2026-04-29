package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import k60.C35274e;
import k60.C35276g;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.JvmFunctionSignature;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.C36041s;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36110j;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36207g;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36363h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import m60.AbstractC37673d;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36558k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.k$a */
    public static final class a extends AbstractC36558k {

        /* renamed from: a */
        @NotNull
        public final Field f136274a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Field field) {
            super(null);
            C35645f0.m144276p(field, "field");
            this.f136274a = field;
        }

        @Override // kotlin.reflect.jvm.internal.AbstractC36558k
        @NotNull
        /* renamed from: a */
        public String mo149170a() {
            StringBuilder sb2 = new StringBuilder();
            String name = this.f136274a.getName();
            C35645f0.m144275o(name, "field.name");
            sb2.append(C36041s.m146327b(name));
            sb2.append("()");
            Class<?> type = this.f136274a.getType();
            C35645f0.m144275o(type, "field.type");
            sb2.append(ReflectClassUtilKt.m145793b(type));
            return sb2.toString();
        }

        @NotNull
        /* renamed from: b */
        public final Field m149171b() {
            return this.f136274a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.k$b */
    public static final class b extends AbstractC36558k {

        /* renamed from: a */
        @NotNull
        public final Method f136275a;

        /* renamed from: b */
        @Nullable
        public final Method f136276b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Method getterMethod, @Nullable Method method) {
            super(null);
            C35645f0.m144276p(getterMethod, "getterMethod");
            this.f136275a = getterMethod;
            this.f136276b = method;
        }

        @Override // kotlin.reflect.jvm.internal.AbstractC36558k
        @NotNull
        /* renamed from: a */
        public String mo149170a() {
            return RuntimeTypeMapperKt.m145069b(this.f136275a);
        }

        @NotNull
        /* renamed from: b */
        public final Method m149172b() {
            return this.f136275a;
        }

        @Nullable
        /* renamed from: c */
        public final Method m149173c() {
            return this.f136276b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.k$c */
    public static final class c extends AbstractC36558k {

        /* renamed from: a */
        @NotNull
        public final InterfaceC35920o0 f136277a;

        /* renamed from: b */
        @NotNull
        public final ProtoBuf.Property f136278b;

        /* renamed from: c */
        @NotNull
        public final JvmProtoBuf.JvmPropertySignature f136279c;

        /* renamed from: d */
        @NotNull
        public final InterfaceC35272c f136280d;

        /* renamed from: e */
        @NotNull
        public final C35276g f136281e;

        /* renamed from: f */
        @NotNull
        public final String f136282f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull InterfaceC35920o0 descriptor, @NotNull ProtoBuf.Property proto, @NotNull JvmProtoBuf.JvmPropertySignature signature, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable) {
            String str;
            super(null);
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(proto, "proto");
            C35645f0.m144276p(signature, "signature");
            C35645f0.m144276p(nameResolver, "nameResolver");
            C35645f0.m144276p(typeTable, "typeTable");
            this.f136277a = descriptor;
            this.f136278b = proto;
            this.f136279c = signature;
            this.f136280d = nameResolver;
            this.f136281e = typeTable;
            if (signature.hasGetter()) {
                str = nameResolver.getString(signature.getGetter().getName()) + nameResolver.getString(signature.getGetter().getDesc());
            } else {
                AbstractC37673d.a aVarM154774d = C37678i.m154774d(C37678i.f138769a, proto, nameResolver, typeTable, false, 8, null);
                if (aVarM154774d == null) {
                    throw new KotlinReflectionInternalError("No field signature for property: " + descriptor);
                }
                String strM154765d = aVarM154774d.m154765d();
                str = C36041s.m146327b(strM154765d) + m149175c() + "()" + aVarM154774d.m154766e();
            }
            this.f136282f = str;
        }

        @Override // kotlin.reflect.jvm.internal.AbstractC36558k
        @NotNull
        /* renamed from: a */
        public String mo149170a() {
            return this.f136282f;
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC35920o0 m149174b() {
            return this.f136277a;
        }

        /* renamed from: c */
        public final String m149175c() {
            String string;
            InterfaceC35911k interfaceC35911kMo468b = this.f136277a.mo468b();
            C35645f0.m144275o(interfaceC35911kMo468b, "descriptor.containingDeclaration");
            if (C35645f0.m144267g(this.f136277a.getVisibility(), C35925r.f134478d) && (interfaceC35911kMo468b instanceof DeserializedClassDescriptor)) {
                ProtoBuf.Class classM148379W0 = ((DeserializedClassDescriptor) interfaceC35911kMo468b).m148379W0();
                GeneratedMessageLite.C36217f<ProtoBuf.Class, Integer> classModuleName = JvmProtoBuf.f135252i;
                C35645f0.m144275o(classModuleName, "classModuleName");
                Integer num = (Integer) C35274e.m140397a(classM148379W0, classModuleName);
                if (num == null || (string = this.f136280d.getString(num.intValue())) == null) {
                    string = "main";
                }
                return '$' + C36207g.m147343b(string);
            }
            if (!C35645f0.m144267g(this.f136277a.getVisibility(), C35925r.f134475a) || !(interfaceC35911kMo468b instanceof InterfaceC35864g0)) {
                return "";
            }
            InterfaceC35920o0 interfaceC35920o0 = this.f136277a;
            C35645f0.m144274n(interfaceC35920o0, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            InterfaceC36360e interfaceC36360eMo148465c0 = ((C36363h) interfaceC35920o0).mo148465c0();
            if (!(interfaceC36360eMo148465c0 instanceof C36110j)) {
                return "";
            }
            C36110j c36110j = (C36110j) interfaceC36360eMo148465c0;
            if (c36110j.m146623f() == null) {
                return "";
            }
            return '$' + c36110j.m146625h().m147338b();
        }

        @NotNull
        /* renamed from: d */
        public final InterfaceC35272c m149176d() {
            return this.f136280d;
        }

        @NotNull
        /* renamed from: e */
        public final ProtoBuf.Property m149177e() {
            return this.f136278b;
        }

        @NotNull
        /* renamed from: f */
        public final JvmProtoBuf.JvmPropertySignature m149178f() {
            return this.f136279c;
        }

        @NotNull
        /* renamed from: g */
        public final C35276g m149179g() {
            return this.f136281e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.k$d */
    public static final class d extends AbstractC36558k {

        /* renamed from: a */
        @NotNull
        public final JvmFunctionSignature.C35748c f136283a;

        /* renamed from: b */
        @Nullable
        public final JvmFunctionSignature.C35748c f136284b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull JvmFunctionSignature.C35748c getterSignature, @Nullable JvmFunctionSignature.C35748c c35748c) {
            super(null);
            C35645f0.m144276p(getterSignature, "getterSignature");
            this.f136283a = getterSignature;
            this.f136284b = c35748c;
        }

        @Override // kotlin.reflect.jvm.internal.AbstractC36558k
        @NotNull
        /* renamed from: a */
        public String mo149170a() {
            return this.f136283a.mo144925a();
        }

        @NotNull
        /* renamed from: b */
        public final JvmFunctionSignature.C35748c m149180b() {
            return this.f136283a;
        }

        @Nullable
        /* renamed from: c */
        public final JvmFunctionSignature.C35748c m149181c() {
            return this.f136284b;
        }
    }

    public /* synthetic */ AbstractC36558k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract String mo149170a();

    public AbstractC36558k() {
    }
}
