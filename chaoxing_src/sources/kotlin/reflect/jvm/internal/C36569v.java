package kotlin.reflect.jvm.internal;

import androidx.activity.C0264s;
import d60.C32402b;
import d60.C32405e;
import d60.C32406f;
import d60.C32411k;
import d60.C32412l;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.AbstractC35270a;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.InterfaceC35665p0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35941n;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C35931d;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36118r;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36286j;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36277a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36278b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36291o;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36293q;
import kotlin.reflect.jvm.internal.impl.resolve.constants.TypedArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36372j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1603#2,9:312\n1855#2:321\n1856#2:323\n1612#2:324\n1747#2,3:325\n1360#2:328\n1446#2,5:329\n1603#2,9:334\n1855#2:343\n1856#2:346\n1612#2:347\n1549#2:348\n1620#2,3:349\n1#3:322\n1#3:344\n1#3:345\n1#3:352\n*S KotlinDebug\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n*L\n131#1:312,9\n131#1:321\n131#1:323\n131#1:324\n140#1:325,3\n141#1:328\n141#1:329,5\n161#1:334,9\n161#1:343\n161#1:346\n161#1:347\n191#1:348\n191#1:349,3\n131#1:322\n161#1:345\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36569v {

    /* renamed from: a */
    @NotNull
    public static final C36203c f136294a = new C36203c("kotlin.jvm.JvmStatic");

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final Object m149214a(C36278b c36278b, ClassLoader classLoader) throws NegativeArraySizeException {
        AbstractC36466d0 abstractC36466d0M148038c;
        Class clsM149227n;
        TypedArrayValue typedArrayValue = c36278b instanceof TypedArrayValue ? (TypedArrayValue) c36278b : null;
        if (typedArrayValue == null || (abstractC36466d0M148038c = typedArrayValue.m148038c()) == null) {
            return null;
        }
        List<? extends AbstractC36283g<?>> listMo148049b = c36278b.mo148049b();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo148049b, 10));
        Iterator<T> it = listMo148049b.iterator();
        while (it.hasNext()) {
            arrayList.add(m149231r((AbstractC36283g) it.next(), classLoader));
        }
        PrimitiveType primitiveTypeM145164N = AbstractC35802g.m145164N(abstractC36466d0M148038c);
        int i11 = 0;
        switch (primitiveTypeM145164N == null ? -1 : a.f136295a[primitiveTypeM145164N.ordinal()]) {
            case -1:
                if (!AbstractC35802g.m145172c0(abstractC36466d0M148038c)) {
                    throw new IllegalStateException(("Not an array type: " + abstractC36466d0M148038c).toString());
                }
                AbstractC36466d0 type = ((InterfaceC36437c1) C35411r0.m143347m5(abstractC36466d0M148038c.mo148011H0())).getType();
                C35645f0.m144275o(type, "type.arguments.single().type");
                InterfaceC35860f interfaceC35860fMo486c = type.mo148013J0().mo486c();
                InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
                if (interfaceC35854d == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (AbstractC35802g.m145193v0(type)) {
                    int size = c36278b.mo148049b().size();
                    String[] strArr = new String[size];
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.String");
                        strArr[i11] = obj;
                        i11++;
                    }
                    return strArr;
                }
                if (AbstractC35802g.m145183l0(interfaceC35854d)) {
                    int size2 = c36278b.mo148049b().size();
                    Class[] clsArr = new Class[size2];
                    while (i11 < size2) {
                        Object obj2 = arrayList.get(i11);
                        C35645f0.m144274n(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        clsArr[i11] = obj2;
                        i11++;
                    }
                    return clsArr;
                }
                C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(interfaceC35854d);
                if (c36202bM148118k == null || (clsM149227n = m149227n(classLoader, c36202bM148118k, 0, 4, null)) == null) {
                    return null;
                }
                Object objNewInstance = Array.newInstance((Class<?>) clsM149227n, c36278b.mo148049b().size());
                C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                Object[] objArr = (Object[]) objNewInstance;
                int size3 = arrayList.size();
                while (i11 < size3) {
                    objArr[i11] = arrayList.get(i11);
                    i11++;
                }
                return objArr;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                int size4 = c36278b.mo148049b().size();
                boolean[] zArr = new boolean[size4];
                while (i11 < size4) {
                    Object obj3 = arrayList.get(i11);
                    C35645f0.m144274n(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    zArr[i11] = ((Boolean) obj3).booleanValue();
                    i11++;
                }
                return zArr;
            case 2:
                int size5 = c36278b.mo148049b().size();
                char[] cArr = new char[size5];
                while (i11 < size5) {
                    Object obj4 = arrayList.get(i11);
                    C35645f0.m144274n(obj4, "null cannot be cast to non-null type kotlin.Char");
                    cArr[i11] = ((Character) obj4).charValue();
                    i11++;
                }
                return cArr;
            case 3:
                int size6 = c36278b.mo148049b().size();
                byte[] bArr = new byte[size6];
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    C35645f0.m144274n(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    bArr[i11] = ((Byte) obj5).byteValue();
                    i11++;
                }
                return bArr;
            case 4:
                int size7 = c36278b.mo148049b().size();
                short[] sArr = new short[size7];
                while (i11 < size7) {
                    Object obj6 = arrayList.get(i11);
                    C35645f0.m144274n(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i11] = ((Short) obj6).shortValue();
                    i11++;
                }
                return sArr;
            case 5:
                int size8 = c36278b.mo148049b().size();
                int[] iArr = new int[size8];
                while (i11 < size8) {
                    Object obj7 = arrayList.get(i11);
                    C35645f0.m144274n(obj7, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i11] = ((Integer) obj7).intValue();
                    i11++;
                }
                return iArr;
            case 6:
                int size9 = c36278b.mo148049b().size();
                float[] fArr = new float[size9];
                while (i11 < size9) {
                    Object obj8 = arrayList.get(i11);
                    C35645f0.m144274n(obj8, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i11] = ((Float) obj8).floatValue();
                    i11++;
                }
                return fArr;
            case 7:
                int size10 = c36278b.mo148049b().size();
                long[] jArr = new long[size10];
                while (i11 < size10) {
                    Object obj9 = arrayList.get(i11);
                    C35645f0.m144274n(obj9, "null cannot be cast to non-null type kotlin.Long");
                    jArr[i11] = ((Long) obj9).longValue();
                    i11++;
                }
                return jArr;
            case 8:
                int size11 = c36278b.mo148049b().size();
                double[] dArr = new double[size11];
                while (i11 < size11) {
                    Object obj10 = arrayList.get(i11);
                    C35645f0.m144274n(obj10, "null cannot be cast to non-null type kotlin.Double");
                    dArr[i11] = ((Double) obj10).doubleValue();
                    i11++;
                }
                return dArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List<? extends java.lang.annotation.Annotation>, java.util.List<java.lang.annotation.Annotation>] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List<java.lang.annotation.Annotation>] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList, java.util.Collection] */
    /* renamed from: s */
    public static final List<Annotation> m149232s(List<? extends Annotation> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List listM142517l;
        Iterable<Annotation> iterable = (Iterable) list;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return list;
        }
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (C35645f0.m144267g(C38917b.m158879e(C38917b.m158875a((Annotation) it.next())).getSimpleName(), "Container")) {
                list = new ArrayList<>();
                for (Annotation annotation : iterable) {
                    Class clsM158879e = C38917b.m158879e(C38917b.m158875a(annotation));
                    if (!C35645f0.m144267g(clsM158879e.getSimpleName(), "Container") || clsM158879e.getAnnotation(InterfaceC35665p0.class) == null) {
                        listM142517l = C35378g0.m142517l(annotation);
                    } else {
                        Object objInvoke = clsM158879e.getDeclaredMethod("value", null).invoke(annotation, null);
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listM142517l = C35407q.m143078t((Annotation[]) objInvoke);
                    }
                    C35396m0.m142729s0(list, listM142517l);
                }
            }
        }
        return list;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.v$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136295a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f136295a = iArr;
        }
    }

    @Nullable
    /* renamed from: b */
    public static final KCallableImpl<?> m149215b(@Nullable Object obj) {
        KCallableImpl<?> kCallableImpl = obj instanceof KCallableImpl ? (KCallableImpl) obj : null;
        if (kCallableImpl != null) {
            return kCallableImpl;
        }
        KFunctionImpl kFunctionImplM149216c = m149216c(obj);
        return kFunctionImplM149216c != null ? kFunctionImplM149216c : m149217d(obj);
    }

    @Nullable
    /* renamed from: c */
    public static final KFunctionImpl m149216c(@Nullable Object obj) {
        KFunctionImpl kFunctionImpl = obj instanceof KFunctionImpl ? (KFunctionImpl) obj : null;
        if (kFunctionImpl != null) {
            return kFunctionImpl;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        InterfaceC35724c interfaceC35724cCompute = functionReference != null ? functionReference.compute() : null;
        if (interfaceC35724cCompute instanceof KFunctionImpl) {
            return (KFunctionImpl) interfaceC35724cCompute;
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public static final KPropertyImpl<?> m149217d(@Nullable Object obj) {
        KPropertyImpl<?> kPropertyImpl = obj instanceof KPropertyImpl ? (KPropertyImpl) obj : null;
        if (kPropertyImpl != null) {
            return kPropertyImpl;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        InterfaceC35724c interfaceC35724cCompute = propertyReference != null ? propertyReference.compute() : null;
        if (interfaceC35724cCompute instanceof KPropertyImpl) {
            return (KPropertyImpl) interfaceC35724cCompute;
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final List<Annotation> m149218e(@NotNull InterfaceC35840a interfaceC35840a) {
        Annotation annotationM149228o;
        C35645f0.m144276p(interfaceC35840a, "<this>");
        InterfaceC35844e annotations = interfaceC35840a.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC35842c interfaceC35842c : annotations) {
            InterfaceC35957t0 source = interfaceC35842c.getSource();
            if (source instanceof C32402b) {
                annotationM149228o = ((C32402b) source).m132018d();
            } else if (source instanceof C32412l.a) {
                AbstractC35941n abstractC35941nMo132052c = ((C32412l.a) source).mo132052c();
                C35931d c35931d = abstractC35941nMo132052c instanceof C35931d ? (C35931d) abstractC35941nMo132052c : null;
                annotationM149228o = c35931d != null ? c35931d.m145832O() : null;
            } else {
                annotationM149228o = m149228o(interfaceC35842c);
            }
            if (annotationM149228o != null) {
                arrayList.add(annotationM149228o);
            }
        }
        return m149232s(arrayList);
    }

    @NotNull
    /* renamed from: f */
    public static final Class<?> m149219f(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        return Array.newInstance(cls, 0).getClass();
    }

    @Nullable
    /* renamed from: g */
    public static final Object m149220g(@NotNull Type type) {
        C35645f0.m144276p(type, "type");
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (C35645f0.m144267g(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (C35645f0.m144267g(type, Character.TYPE)) {
            return (char) 0;
        }
        if (C35645f0.m144267g(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (C35645f0.m144267g(type, Short.TYPE)) {
            return (short) 0;
        }
        if (C35645f0.m144267g(type, Integer.TYPE)) {
            return 0;
        }
        if (C35645f0.m144267g(type, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (C35645f0.m144267g(type, Long.TYPE)) {
            return 0L;
        }
        if (C35645f0.m144267g(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (C35645f0.m144267g(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    @NotNull
    /* renamed from: h */
    public static final <M extends InterfaceC36236n, D extends InterfaceC35834a> D m149221h(@NotNull Class<?> moduleAnchor, @NotNull M proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull AbstractC35270a metadataVersion, @NotNull InterfaceC39214p<? super MemberDeserializer, ? super M, ? extends D> createDescriptor) {
        List<ProtoBuf.TypeParameter> typeParameterList;
        C35645f0.m144276p(moduleAnchor, "moduleAnchor");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        C35645f0.m144276p(createDescriptor, "createDescriptor");
        C32411k c32411kM149190b = C36563p.m149190b(moduleAnchor);
        if (proto instanceof ProtoBuf.Function) {
            typeParameterList = ((ProtoBuf.Function) proto).getTypeParameterList();
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            typeParameterList = ((ProtoBuf.Property) proto).getTypeParameterList();
        }
        List<ProtoBuf.TypeParameter> typeParameters = typeParameterList;
        C36370h c36370hM132047a = c32411kM149190b.m132047a();
        InterfaceC35855d0 interfaceC35855d0M132048b = c32411kM149190b.m132048b();
        C35277h c35277hM140422b = C35277h.f133252b.m140422b();
        C35645f0.m144275o(typeParameters, "typeParameters");
        return createDescriptor.invoke(new MemberDeserializer(new C36372j(c36370hM132047a, nameResolver, interfaceC35855d0M132048b, typeTable, c35277hM140422b, metadataVersion, null, null, typeParameters)), proto);
    }

    @Nullable
    /* renamed from: i */
    public static final InterfaceC35926r0 m149222i(@NotNull InterfaceC35834a interfaceC35834a) {
        C35645f0.m144276p(interfaceC35834a, "<this>");
        if (interfaceC35834a.mo145381d0() == null) {
            return null;
        }
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35834a.mo468b();
        C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC35854d) interfaceC35911kMo468b).mo145418W();
    }

    @NotNull
    /* renamed from: j */
    public static final C36203c m149223j() {
        return f136294a;
    }

    /* renamed from: k */
    public static final boolean m149224k(@NotNull InterfaceC36578r interfaceC36578r) {
        AbstractC36466d0 abstractC36466d0M145055g;
        C35645f0.m144276p(interfaceC36578r, "<this>");
        KTypeImpl kTypeImpl = interfaceC36578r instanceof KTypeImpl ? (KTypeImpl) interfaceC36578r : null;
        return (kTypeImpl == null || (abstractC36466d0M145055g = kTypeImpl.m145055g()) == null || !C36306e.m148136c(abstractC36466d0M145055g)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: l */
    public static final Class<?> m149225l(ClassLoader classLoader, String str, String str2, int i11) {
        if (C35645f0.m144267g(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            sb2.append(str + '.');
        }
        sb2.append(C36670g0.m149946y2(str2, '.', '$', false, 4, null));
        if (i11 > 0) {
            sb2.append(";");
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return C32405e.m132031a(classLoader, string);
    }

    /* renamed from: m */
    public static final Class<?> m149226m(ClassLoader classLoader, C36202b c36202b, int i11) {
        C35818c c35818c = C35818c.f134143a;
        C36204d c36204dM147311j = c36202b.m147292b().m147311j();
        C35645f0.m144275o(c36204dM147311j, "kotlinClassId.asSingleFqName().toUnsafe()");
        C36202b c36202bM145321n = c35818c.m145321n(c36204dM147311j);
        if (c36202bM145321n != null) {
            c36202b = c36202bM145321n;
        }
        String strM147303b = c36202b.m147296h().m147303b();
        C35645f0.m144275o(strM147303b, "javaClassId.packageFqName.asString()");
        String strM147303b2 = c36202b.m147297i().m147303b();
        C35645f0.m144275o(strM147303b2, "javaClassId.relativeClassName.asString()");
        return m149225l(classLoader, strM147303b, strM147303b2, i11);
    }

    /* renamed from: n */
    public static /* synthetic */ Class m149227n(ClassLoader classLoader, C36202b c36202b, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m149226m(classLoader, c36202b, i11);
    }

    @Nullable
    /* renamed from: p */
    public static final Class<?> m149229p(@NotNull InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        InterfaceC35957t0 source = interfaceC35854d.getSource();
        C35645f0.m144275o(source, "source");
        if (source instanceof C36118r) {
            InterfaceC36116p interfaceC36116pM146662d = ((C36118r) source).m146662d();
            C35645f0.m144274n(interfaceC36116pM146662d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((C32406f) interfaceC36116pM146662d).m132036e();
        }
        if (source instanceof C32412l.a) {
            AbstractC35941n abstractC35941nMo132052c = ((C32412l.a) source).mo132052c();
            C35645f0.m144274n(abstractC35941nMo132052c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((ReflectJavaClass) abstractC35941nMo132052c).mo145808k();
        }
        C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(interfaceC35854d);
        if (c36202bM148118k == null) {
            return null;
        }
        return m149226m(ReflectClassUtilKt.m145797f(interfaceC35854d.getClass()), c36202bM148118k, 0);
    }

    @Nullable
    /* renamed from: q */
    public static final KVisibility m149230q(@NotNull AbstractC35954s abstractC35954s) {
        C35645f0.m144276p(abstractC35954s, "<this>");
        if (C35645f0.m144267g(abstractC35954s, C35925r.f134479e)) {
            return KVisibility.PUBLIC;
        }
        if (C35645f0.m144267g(abstractC35954s, C35925r.f134477c)) {
            return KVisibility.PROTECTED;
        }
        if (C35645f0.m144267g(abstractC35954s, C35925r.f134478d)) {
            return KVisibility.INTERNAL;
        }
        if (C35645f0.m144267g(abstractC35954s, C35925r.f134475a) ? true : C35645f0.m144267g(abstractC35954s, C35925r.f134476b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    /* renamed from: r */
    public static final Object m149231r(AbstractC36283g<?> abstractC36283g, ClassLoader classLoader) {
        if (abstractC36283g instanceof C36277a) {
            return m149228o(((C36277a) abstractC36283g).mo148049b());
        }
        if (abstractC36283g instanceof C36278b) {
            return m149214a((C36278b) abstractC36283g, classLoader);
        }
        if (abstractC36283g instanceof C36285i) {
            Pair<? extends C36202b, ? extends C36206f> pairMo148049b = ((C36285i) abstractC36283g).mo148049b();
            C36202b c36202bComponent1 = pairMo148049b.component1();
            C36206f c36206fComponent2 = pairMo148049b.component2();
            Class clsM149227n = m149227n(classLoader, c36202bComponent1, 0, 4, null);
            if (clsM149227n != null) {
                return C36568u.m149213a(clsM149227n, c36206fComponent2.m147338b());
            }
            return null;
        }
        if (!(abstractC36283g instanceof C36291o)) {
            if (abstractC36283g instanceof AbstractC36286j ? true : abstractC36283g instanceof C36293q) {
                return null;
            }
            return abstractC36283g.mo148049b();
        }
        C36291o.b bVarMo148049b = ((C36291o) abstractC36283g).mo148049b();
        if (bVarMo148049b instanceof C36291o.b.C42264b) {
            C36291o.b.C42264b c42264b = (C36291o.b.C42264b) bVarMo148049b;
            return m149226m(classLoader, c42264b.m148062b(), c42264b.m148061a());
        }
        if (!(bVarMo148049b instanceof C36291o.b.a)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC35860f interfaceC35860fMo486c = ((C36291o.b.a) bVarMo148049b).m148060a().mo148013J0().mo486c();
        InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
        if (interfaceC35854d != null) {
            return m149229p(interfaceC35854d);
        }
        return null;
    }

    /* renamed from: o */
    public static final Annotation m149228o(InterfaceC35842c interfaceC35842c) {
        Class<?> clsM149229p;
        Pair pairM144207a;
        InterfaceC35854d interfaceC35854dM148116i = DescriptorUtilsKt.m148116i(interfaceC35842c);
        if (interfaceC35854dM148116i != null) {
            clsM149229p = m149229p(interfaceC35854dM148116i);
        } else {
            clsM149229p = null;
        }
        if (!C0264s.m968a(clsM149229p)) {
            clsM149229p = null;
        }
        if (clsM149229p == null) {
            return null;
        }
        Set<Map.Entry<C36206f, AbstractC36283g<?>>> setEntrySet = interfaceC35842c.mo145388a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C36206f c36206f = (C36206f) entry.getKey();
            AbstractC36283g abstractC36283g = (AbstractC36283g) entry.getValue();
            ClassLoader classLoader = clsM149229p.getClassLoader();
            C35645f0.m144275o(classLoader, "annotationClass.classLoader");
            Object objM149231r = m149231r(abstractC36283g, classLoader);
            if (objM149231r != null) {
                pairM144207a = C35632j1.m144207a(c36206f.m147338b(), objM149231r);
            } else {
                pairM144207a = null;
            }
            if (pairM144207a != null) {
                arrayList.add(pairM144207a);
            }
        }
        return (Annotation) AnnotationConstructorCallerKt.m145082e(clsM149229p, C35391k1.m142601B0(arrayList), null, 4, null);
    }
}
