package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.C35271b;
import k60.C35275f;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35799f;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36357b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36495n;
import kotlin.reflect.jvm.internal.impl.types.C36496n0;
import kotlin.reflect.jvm.internal.impl.types.C36498o0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36518v0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1549#2:306\n1620#2,3:307\n1559#2:310\n1590#2,4:311\n1549#2:316\n1620#2,3:317\n1#3:315\n*S KotlinDebug\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n*L\n76#1:306\n76#1:307,3\n105#1:310\n105#1:311,4\n251#1:316\n251#1:317,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeDeserializer {

    /* renamed from: a */
    @NotNull
    public final C36372j f135761a;

    /* renamed from: b */
    @Nullable
    public final TypeDeserializer f135762b;

    /* renamed from: c */
    @NotNull
    public final String f135763c;

    /* renamed from: d */
    @NotNull
    public final String f135764d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC39210l<Integer, InterfaceC35860f> f135765e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC39210l<Integer, InterfaceC35860f> f135766f;

    /* renamed from: g */
    @NotNull
    public final Map<Integer, InterfaceC35967y0> f135767g;

    public TypeDeserializer(@NotNull C36372j c11, @Nullable TypeDeserializer typeDeserializer, @NotNull List<ProtoBuf.TypeParameter> typeParameterProtos, @NotNull String debugName, @NotNull String containerPresentableName) {
        Map<Integer, InterfaceC35967y0> linkedHashMap;
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(typeParameterProtos, "typeParameterProtos");
        C35645f0.m144276p(debugName, "debugName");
        C35645f0.m144276p(containerPresentableName, "containerPresentableName");
        this.f135761a = c11;
        this.f135762b = typeDeserializer;
        this.f135763c = debugName;
        this.f135764d = containerPresentableName;
        this.f135765e = c11.m148520h().mo148553b(new InterfaceC39210l<Integer, InterfaceC35860f>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$classifierDescriptors$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ InterfaceC35860f invoke(Integer num) {
                return invoke(num.intValue());
            }

            {
                super(1);
            }

            @Nullable
            public final InterfaceC35860f invoke(int i11) {
                return this.this$0.m148333d(i11);
            }
        });
        this.f135766f = c11.m148520h().mo148553b(new InterfaceC39210l<Integer, InterfaceC35860f>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeAliasDescriptors$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ InterfaceC35860f invoke(Integer num) {
                return invoke(num.intValue());
            }

            {
                super(1);
            }

            @Nullable
            public final InterfaceC35860f invoke(int i11) {
                return this.this$0.m148335f(i11);
            }
        });
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = C35391k1.m142667z();
        } else {
            linkedHashMap = new LinkedHashMap<>();
            int i11 = 0;
            for (ProtoBuf.TypeParameter typeParameter : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(typeParameter.getId()), new DeserializedTypeParameterDescriptor(this.f135761a, typeParameter, i11));
                i11++;
            }
        }
        this.f135767g = linkedHashMap;
    }

    /* renamed from: n */
    public static /* synthetic */ AbstractC36484j0 m148331n(TypeDeserializer typeDeserializer, ProtoBuf.Type type, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return typeDeserializer.m148341l(type, z11);
    }

    /* renamed from: t */
    public static final InterfaceC35854d m148332t(final TypeDeserializer typeDeserializer, ProtoBuf.Type type, int i11) {
        C36202b c36202bM148527a = C36380r.m148527a(typeDeserializer.f135761a.m148519g(), i11);
        List<Integer> listM149339J3 = SequencesKt___SequencesKt.m149339J3(SequencesKt___SequencesKt.m149353N1(SequencesKt__SequencesKt.m149293t(type, new InterfaceC39210l<ProtoBuf.Type, ProtoBuf.Type>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeConstructor$notFoundClass$typeParametersCount$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final ProtoBuf.Type invoke(@NotNull ProtoBuf.Type it) {
                C35645f0.m144276p(it, "it");
                return C35275f.m140408j(it, this.this$0.f135761a.m148522j());
            }
        }), new InterfaceC39210l<ProtoBuf.Type, Integer>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeConstructor$notFoundClass$typeParametersCount$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Integer invoke(@NotNull ProtoBuf.Type it) {
                C35645f0.m144276p(it, "it");
                return Integer.valueOf(it.getArgumentCount());
            }
        }));
        int iM149316E0 = SequencesKt___SequencesKt.m149316E0(SequencesKt__SequencesKt.m149293t(c36202bM148527a, C36331x1c22db09.INSTANCE));
        while (listM149339J3.size() < iM149316E0) {
            listM149339J3.add(0);
        }
        return typeDeserializer.f135761a.m148515c().m148500q().m145360d(c36202bM148527a, listM149339J3);
    }

    /* renamed from: d */
    public final InterfaceC35860f m148333d(int i11) {
        C36202b c36202bM148527a = C36380r.m148527a(this.f135761a.m148519g(), i11);
        return c36202bM148527a.m147299k() ? this.f135761a.m148515c().m148485b(c36202bM148527a) : FindClassInModuleKt.m145353b(this.f135761a.m148515c().m148499p(), c36202bM148527a);
    }

    /* renamed from: e */
    public final AbstractC36484j0 m148334e(int i11) {
        if (C36380r.m148527a(this.f135761a.m148519g(), i11).m147299k()) {
            return this.f135761a.m148515c().m148497n().mo148526a();
        }
        return null;
    }

    /* renamed from: f */
    public final InterfaceC35860f m148335f(int i11) {
        C36202b c36202bM148527a = C36380r.m148527a(this.f135761a.m148519g(), i11);
        if (c36202bM148527a.m147299k()) {
            return null;
        }
        return FindClassInModuleKt.m145355d(this.f135761a.m148515c().m148499p(), c36202bM148527a);
    }

    /* renamed from: i */
    public final AbstractC36484j0 m148338i(C36520w0 c36520w0, InterfaceC36526z0 interfaceC36526z0, List<? extends InterfaceC36437c1> list, boolean z11) {
        AbstractC36484j0 abstractC36484j0M148650l = KotlinTypeFactory.m148650l(c36520w0, interfaceC36526z0, list, z11, null, 16, null);
        if (C35799f.m145147p(abstractC36484j0M148650l)) {
            return m148343p(abstractC36484j0M148650l);
        }
        return null;
    }

    @NotNull
    /* renamed from: j */
    public final List<InterfaceC35967y0> m148339j() {
        return C35411r0.m143288a6(this.f135767g.values());
    }

    /* renamed from: k */
    public final InterfaceC35967y0 m148340k(int i11) {
        InterfaceC35967y0 interfaceC35967y0 = this.f135767g.get(Integer.valueOf(i11));
        if (interfaceC35967y0 != null) {
            return interfaceC35967y0;
        }
        TypeDeserializer typeDeserializer = this.f135762b;
        if (typeDeserializer != null) {
            return typeDeserializer.m148340k(i11);
        }
        return null;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC36484j0 m148341l(@NotNull final ProtoBuf.Type proto, boolean z11) {
        AbstractC36484j0 abstractC36484j0M148956c;
        AbstractC36484j0 abstractC36484j0M148969j;
        C35645f0.m144276p(proto, "proto");
        AbstractC36484j0 abstractC36484j0M148334e = proto.hasClassName() ? m148334e(proto.getClassName()) : proto.hasTypeAliasName() ? m148334e(proto.getTypeAliasName()) : null;
        if (abstractC36484j0M148334e != null) {
            return abstractC36484j0M148334e;
        }
        InterfaceC36526z0 interfaceC36526z0M148346s = m148346s(proto);
        if (C40218h.m163387m(interfaceC36526z0M148346s.mo486c())) {
            return C40218h.f146504a.m163389c(ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, interfaceC36526z0M148346s, interfaceC36526z0M148346s.toString());
        }
        C36357b c36357b = new C36357b(this.f135761a.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$simpleType$annotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35842c> invoke() {
                return this.this$0.f135761a.m148515c().m148487d().mo146499k(proto, this.this$0.f135761a.m148519g());
            }
        });
        C36520w0 c36520w0M148342o = m148342o(this.f135761a.m148515c().m148505v(), c36357b, interfaceC36526z0M148346s, this.f135761a.m148517e());
        List<ProtoBuf.Type.Argument> listM148330m = m148330m(proto, this);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM148330m, 10));
        int i11 = 0;
        for (Object obj : listM148330m) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            List<InterfaceC35967y0> parameters = interfaceC36526z0M148346s.getParameters();
            C35645f0.m144275o(parameters, "constructor.parameters");
            arrayList.add(m148345r((InterfaceC35967y0) C35411r0.m143290b3(parameters, i11), (ProtoBuf.Type.Argument) obj));
            i11 = i12;
        }
        List<? extends InterfaceC36437c1> listM143288a6 = C35411r0.m143288a6(arrayList);
        InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z0M148346s.mo486c();
        if (z11 && (interfaceC35860fMo486c instanceof InterfaceC35965x0)) {
            KotlinTypeFactory kotlinTypeFactory = KotlinTypeFactory.f136001a;
            AbstractC36484j0 abstractC36484j0M148642b = KotlinTypeFactory.m148642b((InterfaceC35965x0) interfaceC35860fMo486c, listM143288a6);
            abstractC36484j0M148956c = abstractC36484j0M148642b.mo146400Q0(C36469e0.m148893b(abstractC36484j0M148642b) || proto.getNullable()).mo146273P0(m148342o(this.f135761a.m148515c().m148505v(), InterfaceC35844e.f134204w0.m145395a(C35411r0.m143177E4(c36357b, abstractC36484j0M148642b.getAnnotations())), interfaceC36526z0M148346s, this.f135761a.m148517e()));
        } else {
            Boolean boolMo140383d = C35271b.f133219a.mo140383d(proto.getFlags());
            C35645f0.m144275o(boolMo140383d, "SUSPEND_TYPE.get(proto.flags)");
            if (boolMo140383d.booleanValue()) {
                abstractC36484j0M148956c = m148337h(c36520w0M148342o, interfaceC36526z0M148346s, listM143288a6, proto.getNullable());
            } else {
                AbstractC36484j0 abstractC36484j0M148650l = KotlinTypeFactory.m148650l(c36520w0M148342o, interfaceC36526z0M148346s, listM143288a6, proto.getNullable(), null, 16, null);
                Boolean boolMo140383d2 = C35271b.f133220b.mo140383d(proto.getFlags());
                C35645f0.m144275o(boolMo140383d2, "DEFINITELY_NOT_NULL_TYPE.get(proto.flags)");
                if (boolMo140383d2.booleanValue()) {
                    abstractC36484j0M148956c = C36495n.a.m148956c(C36495n.f136116d, abstractC36484j0M148650l, true, false, 4, null);
                    if (abstractC36484j0M148956c == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC36484j0M148650l + '\'').toString());
                    }
                } else {
                    abstractC36484j0M148956c = abstractC36484j0M148650l;
                }
            }
        }
        ProtoBuf.Type typeM140399a = C35275f.m140399a(proto, this.f135761a.m148522j());
        if (typeM140399a != null && (abstractC36484j0M148969j = C36496n0.m148969j(abstractC36484j0M148956c, m148341l(typeM140399a, false))) != null) {
            abstractC36484j0M148956c = abstractC36484j0M148969j;
        }
        return proto.hasClassName() ? this.f135761a.m148515c().m148503t().mo4006a(C36380r.m148527a(this.f135761a.m148519g(), proto.getClassName()), abstractC36484j0M148956c) : abstractC36484j0M148956c;
    }

    /* renamed from: o */
    public final C36520w0 m148342o(List<? extends InterfaceC36518v0> list, InterfaceC35844e interfaceC35844e, InterfaceC36526z0 interfaceC36526z0, InterfaceC35911k interfaceC35911k) {
        List<? extends InterfaceC36518v0> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC36518v0) it.next()).mo148950a(interfaceC35844e, interfaceC36526z0, interfaceC35911k));
        }
        return C36520w0.f136148b.m149061g(C35384i0.m142572f0(arrayList));
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC36466d0 m148344q(@NotNull ProtoBuf.Type proto) {
        C35645f0.m144276p(proto, "proto");
        if (!proto.hasFlexibleTypeCapabilitiesId()) {
            return m148341l(proto, true);
        }
        String string = this.f135761a.m148519g().getString(proto.getFlexibleTypeCapabilitiesId());
        AbstractC36484j0 abstractC36484j0M148331n = m148331n(this, proto, false, 2, null);
        ProtoBuf.Type typeM140404f = C35275f.m140404f(proto, this.f135761a.m148522j());
        C35645f0.m144273m(typeM140404f);
        return this.f135761a.m148515c().m148495l().mo146575a(proto, string, abstractC36484j0M148331n, m148331n(this, typeM140404f, false, 2, null));
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f135763c);
        if (this.f135762b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f135762b.f135763c;
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: m */
    public static final List<ProtoBuf.Type.Argument> m148330m(ProtoBuf.Type type, TypeDeserializer typeDeserializer) {
        List<ProtoBuf.Type.Argument> listM142535J;
        List<ProtoBuf.Type.Argument> argumentList = type.getArgumentList();
        C35645f0.m144275o(argumentList, "argumentList");
        List<ProtoBuf.Type.Argument> list = argumentList;
        ProtoBuf.Type typeM140408j = C35275f.m140408j(type, typeDeserializer.f135761a.m148522j());
        if (typeM140408j != null) {
            listM142535J = m148330m(typeM140408j, typeDeserializer);
        } else {
            listM142535J = null;
        }
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        return C35411r0.m143197I4(list, listM142535J);
    }

    /* renamed from: g */
    public final AbstractC36484j0 m148336g(AbstractC36466d0 abstractC36466d0, AbstractC36466d0 abstractC36466d02) {
        AbstractC35802g abstractC35802gM149014i = TypeUtilsKt.m149014i(abstractC36466d0);
        InterfaceC35844e annotations = abstractC36466d0.getAnnotations();
        AbstractC36466d0 abstractC36466d0M145141j = C35799f.m145141j(abstractC36466d0);
        List<AbstractC36466d0> listM145136e = C35799f.m145136e(abstractC36466d0);
        List listM143319h2 = C35411r0.m143319h2(C35799f.m145143l(abstractC36466d0), 1);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM143319h2, 10));
        Iterator it = listM143319h2.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC36437c1) it.next()).getType());
        }
        return C35799f.m145133b(abstractC35802gM149014i, annotations, abstractC36466d0M145141j, listM145136e, arrayList, null, abstractC36466d02, true).mo146400Q0(abstractC36466d0.mo146399K0());
    }

    /* renamed from: h */
    public final AbstractC36484j0 m148337h(C36520w0 c36520w0, InterfaceC36526z0 interfaceC36526z0, List<? extends InterfaceC36437c1> list, boolean z11) {
        List<? extends InterfaceC36437c1> list2;
        AbstractC36484j0 abstractC36484j0M148338i;
        int size;
        int size2 = interfaceC36526z0.getParameters().size() - list.size();
        if (size2 != 0) {
            abstractC36484j0M148338i = null;
            if (size2 != 1 || (size = list.size() - 1) < 0) {
                list2 = list;
            } else {
                InterfaceC36526z0 interfaceC36526z0Mo477q = interfaceC36526z0.mo145453s().m145218X(size).mo477q();
                C35645f0.m144275o(interfaceC36526z0Mo477q, "functionTypeConstructor.…on(arity).typeConstructor");
                list2 = list;
                abstractC36484j0M148338i = KotlinTypeFactory.m148650l(c36520w0, interfaceC36526z0Mo477q, list2, z11, null, 16, null);
            }
        } else {
            list2 = list;
            abstractC36484j0M148338i = m148338i(c36520w0, interfaceC36526z0, list2, z11);
        }
        if (abstractC36484j0M148338i == null) {
            return C40218h.f146504a.m163391f(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, list2, interfaceC36526z0, new String[0]);
        }
        return abstractC36484j0M148338i;
    }

    /* renamed from: p */
    public final AbstractC36484j0 m148343p(AbstractC36466d0 abstractC36466d0) {
        AbstractC36466d0 type;
        C36203c c36203cM148119l;
        InterfaceC35834a interfaceC35834a;
        InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) C35411r0.m143156A3(C35799f.m145143l(abstractC36466d0));
        C36203c c36203cM148115h = null;
        if (interfaceC36437c1 == null || (type = interfaceC36437c1.getType()) == null) {
            return null;
        }
        InterfaceC35860f interfaceC35860fMo486c = type.mo148013J0().mo486c();
        if (interfaceC35860fMo486c != null) {
            c36203cM148119l = DescriptorUtilsKt.m148119l(interfaceC35860fMo486c);
        } else {
            c36203cM148119l = null;
        }
        if (type.mo148011H0().size() == 1 && (C35645f0.m144267g(c36203cM148119l, C35803h.f134006q) || C35645f0.m144267g(c36203cM148119l, C36386x.f135949a))) {
            AbstractC36466d0 type2 = ((InterfaceC36437c1) C35411r0.m143347m5(type.mo148011H0())).getType();
            C35645f0.m144275o(type2, "continuationArgumentType.arguments.single().type");
            InterfaceC35911k interfaceC35911kM148517e = this.f135761a.m148517e();
            if (interfaceC35911kM148517e instanceof InterfaceC35834a) {
                interfaceC35834a = (InterfaceC35834a) interfaceC35911kM148517e;
            } else {
                interfaceC35834a = null;
            }
            if (interfaceC35834a != null) {
                c36203cM148115h = DescriptorUtilsKt.m148115h(interfaceC35834a);
            }
            if (C35645f0.m144267g(c36203cM148115h, C36385w.f135947a)) {
                return m148336g(abstractC36466d0, type2);
            }
            return m148336g(abstractC36466d0, type2);
        }
        return (AbstractC36484j0) abstractC36466d0;
    }

    /* renamed from: r */
    public final InterfaceC36437c1 m148345r(InterfaceC35967y0 interfaceC35967y0, ProtoBuf.Type.Argument argument) {
        if (argument.getProjection() == ProtoBuf.Type.Argument.Projection.STAR) {
            if (interfaceC35967y0 == null) {
                return new C36498o0(this.f135761a.m148515c().m148499p().mo145426s());
            }
            return new StarProjectionImpl(interfaceC35967y0);
        }
        C36383u c36383u = C36383u.f135935a;
        ProtoBuf.Type.Argument.Projection projection = argument.getProjection();
        C35645f0.m144275o(projection, "typeArgumentProto.projection");
        Variance varianceM148541c = c36383u.m148541c(projection);
        ProtoBuf.Type typeM140414p = C35275f.m140414p(argument, this.f135761a.m148522j());
        if (typeM140414p == null) {
            return new C36470e1(C40218h.m163386d(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
        }
        return new C36470e1(varianceM148541c, m148344q(typeM140414p));
    }

    /* renamed from: s */
    public final InterfaceC36526z0 m148346s(ProtoBuf.Type type) {
        InterfaceC35860f interfaceC35860fInvoke;
        Object next;
        if (type.hasClassName()) {
            interfaceC35860fInvoke = this.f135765e.invoke(Integer.valueOf(type.getClassName()));
            if (interfaceC35860fInvoke == null) {
                interfaceC35860fInvoke = m148332t(this, type, type.getClassName());
            }
        } else if (type.hasTypeParameter()) {
            interfaceC35860fInvoke = m148340k(type.getTypeParameter());
            if (interfaceC35860fInvoke == null) {
                return C40218h.f146504a.m163390e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(type.getTypeParameter()), this.f135764d);
            }
        } else if (type.hasTypeParameterName()) {
            String string = this.f135761a.m148519g().getString(type.getTypeParameterName());
            Iterator<T> it = m148339j().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C35645f0.m144267g(((InterfaceC35967y0) next).getName().m147338b(), string)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            interfaceC35860fInvoke = (InterfaceC35967y0) next;
            if (interfaceC35860fInvoke == null) {
                return C40218h.f146504a.m163390e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, this.f135761a.m148517e().toString());
            }
        } else if (type.hasTypeAliasName()) {
            interfaceC35860fInvoke = this.f135766f.invoke(Integer.valueOf(type.getTypeAliasName()));
            if (interfaceC35860fInvoke == null) {
                interfaceC35860fInvoke = m148332t(this, type, type.getTypeAliasName());
            }
        } else {
            return C40218h.f146504a.m163390e(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
        }
        InterfaceC36526z0 interfaceC36526z0Mo477q = interfaceC35860fInvoke.mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "classifier.typeConstructor");
        return interfaceC36526z0Mo477q;
    }
}
