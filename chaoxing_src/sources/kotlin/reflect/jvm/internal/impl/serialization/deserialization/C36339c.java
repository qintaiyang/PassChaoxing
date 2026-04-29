package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.C35271b;
import k60.InterfaceC35272c;
import kotlin.Pair;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35843d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36286j;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36277a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36278b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36279c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36280d;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36281e;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36284h;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36287k;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36288l;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36291o;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36292p;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36295s;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36296t;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36297u;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36298v;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36299w;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36300x;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotationDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n121#1:147\n121#1:148\n121#1:149\n121#1:150\n1194#2,2:128\n1222#2,4:130\n1603#2,9:134\n1855#2:143\n1856#2:145\n1612#2:146\n1549#2:151\n1620#2,3:152\n1726#2,3:155\n1#3:144\n*S KotlinDebug\n*F\n+ 1 AnnotationDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationDeserializer\n*L\n74#1:147\n76#1:148\n77#1:149\n78#1:150\n47#1:128,2\n47#1:130,4\n48#1:134,9\n48#1:143\n48#1:145\n48#1:146\n87#1:151\n87#1:152,3\n112#1:155,3\n48#1:144\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36339c {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35855d0 f135775a;

    /* renamed from: b */
    @NotNull
    public final NotFoundClasses f135776b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135777a;

        static {
            int[] iArr = new int[ProtoBuf.Annotation.Argument.Value.Type.values().length];
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f135777a = iArr;
        }
    }

    public C36339c(@NotNull InterfaceC35855d0 module, @NotNull NotFoundClasses notFoundClasses) {
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        this.f135775a = module;
        this.f135776b = notFoundClasses;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC35842c m148356a(@NotNull ProtoBuf.Annotation proto, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        InterfaceC35854d interfaceC35854dM148360e = m148360e(C36380r.m148527a(nameResolver, proto.getId()));
        Map mapM142667z = C35391k1.m142667z();
        if (proto.getArgumentCount() != 0 && !C40218h.m163387m(interfaceC35854dM148360e) && C36302d.m148101t(interfaceC35854dM148360e)) {
            Collection<InterfaceC35851c> collectionMo469f = interfaceC35854dM148360e.mo469f();
            C35645f0.m144275o(collectionMo469f, "annotationClass.constructors");
            InterfaceC35851c interfaceC35851c = (InterfaceC35851c) C35411r0.m143352n5(collectionMo469f);
            if (interfaceC35851c != null) {
                List<InterfaceC35850b1> listMo145382g = interfaceC35851c.mo145382g();
                C35645f0.m144275o(listMo145382g, "constructor.valueParameters");
                List<InterfaceC35850b1> list = listMo145382g;
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(((InterfaceC35850b1) obj).getName(), obj);
                }
                List<ProtoBuf.Annotation.Argument> argumentList = proto.getArgumentList();
                C35645f0.m144275o(argumentList, "proto.argumentList");
                ArrayList arrayList = new ArrayList();
                for (ProtoBuf.Annotation.Argument it : argumentList) {
                    C35645f0.m144275o(it, "it");
                    Pair<C36206f, AbstractC36283g<?>> pairM148359d = m148359d(it, linkedHashMap, nameResolver);
                    if (pairM148359d != null) {
                        arrayList.add(pairM148359d);
                    }
                }
                mapM142667z = C35391k1.m142601B0(arrayList);
            }
        }
        return new C35843d(interfaceC35854dM148360e.mo145407u(), mapM142667z, InterfaceC35957t0.f134543a);
    }

    /* renamed from: c */
    public final AbstractC35802g m148358c() {
        return this.f135775a.mo145426s();
    }

    /* renamed from: e */
    public final InterfaceC35854d m148360e(C36202b c36202b) {
        return FindClassInModuleKt.m145354c(this.f135775a, c36202b, this.f135776b);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC36283g<?> m148361f(@NotNull AbstractC36466d0 expectedType, @NotNull ProtoBuf.Annotation.Argument.Value value, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(expectedType, "expectedType");
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(nameResolver, "nameResolver");
        Boolean boolMo140383d = C35271b.f133218O.mo140383d(value.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_UNSIGNED.get(value.flags)");
        boolean zBooleanValue = boolMo140383d.booleanValue();
        ProtoBuf.Annotation.Argument.Value.Type type = value.getType();
        switch (type == null ? -1 : a.f135777a[type.ordinal()]) {
            case 1:
                byte intValue = (byte) value.getIntValue();
                return zBooleanValue ? new C36297u(intValue) : new C36280d(intValue);
            case 2:
                return new C36281e((char) value.getIntValue());
            case 3:
                short intValue2 = (short) value.getIntValue();
                return zBooleanValue ? new C36300x(intValue2) : new C36295s(intValue2);
            case 4:
                int intValue3 = (int) value.getIntValue();
                return zBooleanValue ? new C36298v(intValue3) : new C36288l(intValue3);
            case 5:
                long intValue4 = value.getIntValue();
                return zBooleanValue ? new C36299w(intValue4) : new C36292p(intValue4);
            case 6:
                return new C36287k(value.getFloatValue());
            case 7:
                return new C36284h(value.getDoubleValue());
            case 8:
                return new C36279c(value.getIntValue() != 0);
            case 9:
                return new C36296t(nameResolver.getString(value.getStringValue()));
            case 10:
                return new C36291o(C36380r.m148527a(nameResolver, value.getClassId()), value.getArrayDimensionCount());
            case 11:
                return new C36285i(C36380r.m148527a(nameResolver, value.getClassId()), C36380r.m148528b(nameResolver, value.getEnumValueId()));
            case 12:
                ProtoBuf.Annotation annotation = value.getAnnotation();
                C35645f0.m144275o(annotation, "value.annotation");
                return new C36277a(m148356a(annotation, nameResolver));
            case 13:
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f135641a;
                List<ProtoBuf.Annotation.Argument.Value> arrayElementList = value.getArrayElementList();
                C35645f0.m144275o(arrayElementList, "value.arrayElementList");
                List<ProtoBuf.Annotation.Argument.Value> list = arrayElementList;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                for (ProtoBuf.Annotation.Argument.Value it : list) {
                    AbstractC36484j0 abstractC36484j0M145224i = m148358c().m145224i();
                    C35645f0.m144275o(abstractC36484j0M145224i, "builtIns.anyType");
                    C35645f0.m144275o(it, "it");
                    arrayList.add(m148361f(abstractC36484j0M145224i, it, nameResolver));
                }
                return constantValueFactory.m148023b(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.getType() + " (expected " + expectedType + ')').toString());
        }
    }

    /* renamed from: b */
    public final boolean m148357b(AbstractC36283g<?> abstractC36283g, AbstractC36466d0 abstractC36466d0, ProtoBuf.Annotation.Argument.Value value) {
        int i11;
        InterfaceC35854d interfaceC35854d;
        ProtoBuf.Annotation.Argument.Value.Type type = value.getType();
        if (type == null) {
            i11 = -1;
        } else {
            i11 = a.f135777a[type.ordinal()];
        }
        if (i11 != 10) {
            if (i11 != 13) {
                return C35645f0.m144267g(abstractC36283g.mo148039a(this.f135775a), abstractC36466d0);
            }
            if ((abstractC36283g instanceof C36278b) && ((C36278b) abstractC36283g).mo148049b().size() == value.getArrayElementList().size()) {
                AbstractC36466d0 abstractC36466d0M145226k = m148358c().m145226k(abstractC36466d0);
                C35645f0.m144275o(abstractC36466d0M145226k, "builtIns.getArrayElementType(expectedType)");
                C36278b c36278b = (C36278b) abstractC36283g;
                Iterable iterableM142536K = C35381h0.m142536K(c36278b.mo148049b());
                if ((iterableM142536K instanceof Collection) && ((Collection) iterableM142536K).isEmpty()) {
                    return true;
                }
                Iterator it = iterableM142536K.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((AbstractC35366c1) it).nextInt();
                    AbstractC36283g<?> abstractC36283g2 = c36278b.mo148049b().get(iNextInt);
                    ProtoBuf.Annotation.Argument.Value arrayElement = value.getArrayElement(iNextInt);
                    C35645f0.m144275o(arrayElement, "value.getArrayElement(i)");
                    if (!m148357b(abstractC36283g2, abstractC36466d0M145226k, arrayElement)) {
                        return false;
                    }
                }
                return true;
            }
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC36283g).toString());
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            interfaceC35854d = (InterfaceC35854d) interfaceC35860fMo486c;
        } else {
            interfaceC35854d = null;
        }
        if (interfaceC35854d != null && !AbstractC35802g.m145183l0(interfaceC35854d)) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public final Pair<C36206f, AbstractC36283g<?>> m148359d(ProtoBuf.Annotation.Argument argument, Map<C36206f, ? extends InterfaceC35850b1> map, InterfaceC35272c interfaceC35272c) {
        InterfaceC35850b1 interfaceC35850b1 = map.get(C36380r.m148528b(interfaceC35272c, argument.getNameId()));
        if (interfaceC35850b1 == null) {
            return null;
        }
        C36206f c36206fM148528b = C36380r.m148528b(interfaceC35272c, argument.getNameId());
        AbstractC36466d0 type = interfaceC35850b1.getType();
        C35645f0.m144275o(type, "parameter.type");
        ProtoBuf.Annotation.Argument.Value value = argument.getValue();
        C35645f0.m144275o(value, "proto.value");
        return new Pair<>(c36206fM148528b, m148362g(type, value, interfaceC35272c));
    }

    /* renamed from: g */
    public final AbstractC36283g<?> m148362g(AbstractC36466d0 abstractC36466d0, ProtoBuf.Annotation.Argument.Value value, InterfaceC35272c interfaceC35272c) {
        AbstractC36283g<?> abstractC36283gM148361f = m148361f(abstractC36466d0, value, interfaceC35272c);
        if (!m148357b(abstractC36283gM148361f, abstractC36466d0, value)) {
            abstractC36283gM148361f = null;
        }
        if (abstractC36283gM148361f == null) {
            return AbstractC36286j.f135656b.m148053a("Unexpected argument value: actual type " + value.getType() + " != expected type " + abstractC36466d0);
        }
        return abstractC36283gM148361f;
    }
}
