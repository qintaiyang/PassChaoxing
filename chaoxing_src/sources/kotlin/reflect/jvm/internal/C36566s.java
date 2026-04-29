package kotlin.reflect.jvm.internal;

import g60.InterfaceC33260a;
import h60.InterfaceC33573l;
import java.lang.reflect.Method;
import k60.C35274e;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.AbstractC36558k;
import kotlin.reflect.jvm.internal.JvmFunctionSignature;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35816a;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C35940m;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C35943p;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C35946s;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.C36041s;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35993b;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35996e;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36363h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36358c;
import m60.AbstractC37673d;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/RuntimeTypeMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36566s {

    /* renamed from: a */
    @NotNull
    public static final C36566s f136292a = new C36566s();

    /* renamed from: b */
    @NotNull
    public static final C36202b f136293b;

    static {
        C36202b c36202bM147291m = C36202b.m147291m(new C36203c("java.lang.Void"));
        C35645f0.m144275o(c36202bM147291m, "topLevel(FqName(\"java.lang.Void\"))");
        f136293b = c36202bM147291m;
    }

    @NotNull
    /* renamed from: c */
    public final C36202b m149204c(@NotNull Class<?> klass) {
        C35645f0.m144276p(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            C35645f0.m144275o(componentType, "klass.componentType");
            PrimitiveType primitiveTypeM149202a = m149202a(componentType);
            if (primitiveTypeM149202a != null) {
                return new C36202b(C35803h.f134011v, primitiveTypeM149202a.getArrayTypeName());
            }
            C36202b c36202bM147291m = C36202b.m147291m(C35803h.a.f134069i.m147324l());
            C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.FqNames.array.toSafe())");
            return c36202bM147291m;
        }
        if (C35645f0.m144267g(klass, Void.TYPE)) {
            return f136293b;
        }
        PrimitiveType primitiveTypeM149202a2 = m149202a(klass);
        if (primitiveTypeM149202a2 != null) {
            return new C36202b(C35803h.f134011v, primitiveTypeM149202a2.getTypeName());
        }
        C36202b c36202bM145792a = ReflectClassUtilKt.m145792a(klass);
        if (!c36202bM145792a.m147299k()) {
            C35818c c35818c = C35818c.f134143a;
            C36203c c36203cM147292b = c36202bM145792a.m147292b();
            C35645f0.m144275o(c36203cM147292b, "classId.asSingleFqName()");
            C36202b c36202bM145320m = c35818c.m145320m(c36203cM147292b);
            if (c36202bM145320m != null) {
                return c36202bM145320m;
            }
        }
        return c36202bM145792a;
    }

    /* renamed from: d */
    public final JvmFunctionSignature.C35748c m149205d(InterfaceC35962w interfaceC35962w) {
        return new JvmFunctionSignature.C35748c(new AbstractC37673d.b(m149206e(interfaceC35962w), C36121u.m146672c(interfaceC35962w, false, false, 1, null)));
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC36558k m149207f(@NotNull InterfaceC35920o0 possiblyOverriddenProperty) {
        C35645f0.m144276p(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        InterfaceC35920o0 interfaceC35920o0Mo145348a = ((InterfaceC35920o0) C36302d.m148080L(possiblyOverriddenProperty)).mo145348a();
        C35645f0.m144275o(interfaceC35920o0Mo145348a, "unwrapFakeOverride(possi…rriddenProperty).original");
        if (interfaceC35920o0Mo145348a instanceof C36363h) {
            C36363h c36363h = (C36363h) interfaceC35920o0Mo145348a;
            ProtoBuf.Property propertyM148470c1 = c36363h.mo148463M();
            GeneratedMessageLite.C36217f<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f135247d;
            C35645f0.m144275o(propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) C35274e.m140397a(propertyM148470c1, propertySignature);
            if (jvmPropertySignature != null) {
                return new AbstractC36558k.c(interfaceC35920o0Mo145348a, propertyM148470c1, jvmPropertySignature, c36363h.mo148464b0(), c36363h.mo148462C());
            }
        } else if (interfaceC35920o0Mo145348a instanceof C35996e) {
            InterfaceC35957t0 source = ((C35996e) interfaceC35920o0Mo145348a).getSource();
            InterfaceC33260a interfaceC33260a = source instanceof InterfaceC33260a ? (InterfaceC33260a) source : null;
            InterfaceC33573l interfaceC33573lMo132052c = interfaceC33260a != null ? interfaceC33260a.mo132052c() : null;
            if (interfaceC33573lMo132052c instanceof C35943p) {
                return new AbstractC36558k.a(((C35943p) interfaceC33573lMo132052c).mo145838P());
            }
            if (interfaceC33573lMo132052c instanceof C35946s) {
                Method methodM145844R = ((C35946s) interfaceC33573lMo132052c).mo145838P();
                InterfaceC35924q0 setter = interfaceC35920o0Mo145348a.getSetter();
                InterfaceC35957t0 source2 = setter != null ? setter.getSource() : null;
                InterfaceC33260a interfaceC33260a2 = source2 instanceof InterfaceC33260a ? (InterfaceC33260a) source2 : null;
                InterfaceC33573l interfaceC33573lMo132052c2 = interfaceC33260a2 != null ? interfaceC33260a2.mo132052c() : null;
                C35946s c35946s = interfaceC33573lMo132052c2 instanceof C35946s ? (C35946s) interfaceC33573lMo132052c2 : null;
                return new AbstractC36558k.b(methodM145844R, c35946s != null ? c35946s.mo145838P() : null);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + interfaceC35920o0Mo145348a + " (source = " + interfaceC33573lMo132052c + ')');
        }
        InterfaceC35922p0 getter = interfaceC35920o0Mo145348a.getGetter();
        C35645f0.m144273m(getter);
        JvmFunctionSignature.C35748c c35748cM149205d = m149205d(getter);
        InterfaceC35924q0 setter2 = interfaceC35920o0Mo145348a.getSetter();
        return new AbstractC36558k.d(c35748cM149205d, setter2 != null ? m149205d(setter2) : null);
    }

    @NotNull
    /* renamed from: g */
    public final JvmFunctionSignature m149208g(@NotNull InterfaceC35962w possiblySubstitutedFunction) {
        Method methodM145844R;
        AbstractC37673d.b bVarM154782b;
        AbstractC37673d.b bVarM154784e;
        C35645f0.m144276p(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC35962w interfaceC35962wMo145348a = ((InterfaceC35962w) C36302d.m148080L(possiblySubstitutedFunction)).mo145348a();
        C35645f0.m144275o(interfaceC35962wMo145348a, "unwrapFakeOverride(possi…titutedFunction).original");
        if (interfaceC35962wMo145348a instanceof InterfaceC36358c) {
            InterfaceC36358c interfaceC36358c = (InterfaceC36358c) interfaceC35962wMo145348a;
            InterfaceC36236n interfaceC36236nMo148463M = interfaceC36358c.mo148463M();
            if ((interfaceC36236nMo148463M instanceof ProtoBuf.Function) && (bVarM154784e = C37678i.f138769a.m154784e((ProtoBuf.Function) interfaceC36236nMo148463M, interfaceC36358c.mo148464b0(), interfaceC36358c.mo148462C())) != null) {
                return new JvmFunctionSignature.C35748c(bVarM154784e);
            }
            if (!(interfaceC36236nMo148463M instanceof ProtoBuf.Constructor) || (bVarM154782b = C37678i.f138769a.m154782b((ProtoBuf.Constructor) interfaceC36236nMo148463M, interfaceC36358c.mo148464b0(), interfaceC36358c.mo148462C())) == null) {
                return m149205d(interfaceC35962wMo145348a);
            }
            InterfaceC35911k interfaceC35911kMo468b = possiblySubstitutedFunction.mo468b();
            C35645f0.m144275o(interfaceC35911kMo468b, "possiblySubstitutedFunction.containingDeclaration");
            return C36306e.m148135b(interfaceC35911kMo468b) ? new JvmFunctionSignature.C35748c(bVarM154782b) : new JvmFunctionSignature.C35747b(bVarM154782b);
        }
        if (interfaceC35962wMo145348a instanceof JavaMethodDescriptor) {
            InterfaceC35957t0 source = ((JavaMethodDescriptor) interfaceC35962wMo145348a).getSource();
            InterfaceC33260a interfaceC33260a = source instanceof InterfaceC33260a ? (InterfaceC33260a) source : null;
            InterfaceC33573l interfaceC33573lMo132052c = interfaceC33260a != null ? interfaceC33260a.mo132052c() : null;
            C35946s c35946s = interfaceC33573lMo132052c instanceof C35946s ? (C35946s) interfaceC33573lMo132052c : null;
            if (c35946s != null && (methodM145844R = c35946s.mo145838P()) != null) {
                return new JvmFunctionSignature.C35746a(methodM145844R);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + interfaceC35962wMo145348a);
        }
        if (!(interfaceC35962wMo145348a instanceof C35993b)) {
            if (m149203b(interfaceC35962wMo145348a)) {
                return m149205d(interfaceC35962wMo145348a);
            }
            throw new KotlinReflectionInternalError("Unknown origin of " + interfaceC35962wMo145348a + " (" + interfaceC35962wMo145348a.getClass() + ')');
        }
        InterfaceC35957t0 source2 = ((C35993b) interfaceC35962wMo145348a).getSource();
        InterfaceC33260a interfaceC33260a2 = source2 instanceof InterfaceC33260a ? (InterfaceC33260a) source2 : null;
        InterfaceC33573l interfaceC33573lMo132052c2 = interfaceC33260a2 != null ? interfaceC33260a2.mo132052c() : null;
        if (interfaceC33573lMo132052c2 instanceof C35940m) {
            return new JvmFunctionSignature.JavaConstructor(((C35940m) interfaceC33573lMo132052c2).mo145838P());
        }
        if (interfaceC33573lMo132052c2 instanceof ReflectJavaClass) {
            ReflectJavaClass reflectJavaClass = (ReflectJavaClass) interfaceC33573lMo132052c2;
            if (reflectJavaClass.mo135861p()) {
                return new JvmFunctionSignature.FakeJavaAnnotationConstructor(reflectJavaClass.mo145808k());
            }
        }
        throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + interfaceC35962wMo145348a + " (" + interfaceC33573lMo132052c2 + ')');
    }

    /* renamed from: a */
    public final PrimitiveType m149202a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return JvmPrimitiveType.get(cls.getSimpleName()).getPrimitiveType();
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m149203b(InterfaceC35962w interfaceC35962w) {
        if (C36270c.m148001p(interfaceC35962w) || C36270c.m148002q(interfaceC35962w)) {
            return true;
        }
        if (C35645f0.m144267g(interfaceC35962w.getName(), C35816a.f134139e.m145304a()) && interfaceC35962w.mo145382g().isEmpty()) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public final String m149206e(CallableMemberDescriptor callableMemberDescriptor) {
        String strM145908b = SpecialBuiltinMembers.m145908b(callableMemberDescriptor);
        if (strM145908b == null) {
            if (callableMemberDescriptor instanceof InterfaceC35922p0) {
                String strM147338b = DescriptorUtilsKt.m148126s(callableMemberDescriptor).getName().m147338b();
                C35645f0.m144275o(strM147338b, "descriptor.propertyIfAccessor.name.asString()");
                return C36041s.m146327b(strM147338b);
            }
            if (callableMemberDescriptor instanceof InterfaceC35924q0) {
                String strM147338b2 = DescriptorUtilsKt.m148126s(callableMemberDescriptor).getName().m147338b();
                C35645f0.m144275o(strM147338b2, "descriptor.propertyIfAccessor.name.asString()");
                return C36041s.m146330e(strM147338b2);
            }
            String strM147338b3 = callableMemberDescriptor.getName().m147338b();
            C35645f0.m144275o(strM147338b3, "descriptor.name.asString()");
            return strM147338b3;
        }
        return strM145908b;
    }
}
