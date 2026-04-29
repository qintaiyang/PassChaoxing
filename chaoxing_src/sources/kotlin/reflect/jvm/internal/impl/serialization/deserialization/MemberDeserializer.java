package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k60.C35271b;
import k60.C35275f;
import k60.C35277h;
import kotlin.Pair;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35875a0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35877b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35896n;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36357b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36359d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36363h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36364i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36365j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36366k;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMemberDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n1#2:372\n1#2:391\n1559#3:373\n1590#3,4:374\n1569#3,11:378\n1864#3,2:389\n1866#3:392\n1580#3:393\n1549#3:394\n1620#3,3:395\n1559#3:398\n1590#3,4:399\n*S KotlinDebug\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n*L\n215#1:391\n63#1:373\n63#1:374,4\n215#1:378,11\n215#1:389,2\n215#1:392\n215#1:393\n243#1:394\n243#1:395,3\n327#1:398\n327#1:399,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MemberDeserializer {

    /* renamed from: a */
    @NotNull
    public final C36372j f135758a;

    /* renamed from: b */
    @NotNull
    public final C36339c f135759b;

    public MemberDeserializer(@NotNull C36372j c11) {
        C35645f0.m144276p(c11, "c");
        this.f135758a = c11;
        this.f135759b = new C36339c(c11.m148515c().m148499p(), c11.m148515c().m148500q());
    }

    /* renamed from: c */
    public final AbstractC36382t m148314c(InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k instanceof InterfaceC35864g0) {
            return new AbstractC36382t.b(((InterfaceC35864g0) interfaceC35911k).mo145436d(), this.f135758a.m148519g(), this.f135758a.m148522j(), this.f135758a.m148516d());
        }
        if (interfaceC35911k instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) interfaceC35911k).m148383a1();
        }
        return null;
    }

    /* renamed from: d */
    public final InterfaceC35844e m148315d(final InterfaceC36236n interfaceC36236n, int i11, final AnnotatedCallableKind annotatedCallableKind) {
        return !C35271b.f133221c.mo140383d(i11).booleanValue() ? InterfaceC35844e.f134204w0.m145396b() : new C36366k(this.f135758a.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$getAnnotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35842c> invoke() {
                List<? extends InterfaceC35842c> listM143288a6;
                MemberDeserializer memberDeserializer = this.this$0;
                AbstractC36382t abstractC36382tM148314c = memberDeserializer.m148314c(memberDeserializer.f135758a.m148517e());
                if (abstractC36382tM148314c != null) {
                    listM143288a6 = C35411r0.m143288a6(this.this$0.f135758a.m148515c().m148487d().mo146496g(abstractC36382tM148314c, interfaceC36236n, annotatedCallableKind));
                } else {
                    listM143288a6 = null;
                }
                return listM143288a6 == null ? C35381h0.m142535J() : listM143288a6;
            }
        });
    }

    /* renamed from: e */
    public final InterfaceC35926r0 m148316e() {
        InterfaceC35911k interfaceC35911kM148517e = this.f135758a.m148517e();
        InterfaceC35854d interfaceC35854d = interfaceC35911kM148517e instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kM148517e : null;
        if (interfaceC35854d != null) {
            return interfaceC35854d.mo145418W();
        }
        return null;
    }

    /* renamed from: f */
    public final InterfaceC35844e m148317f(final ProtoBuf.Property property, final boolean z11) {
        return !C35271b.f133221c.mo140383d(property.getFlags()).booleanValue() ? InterfaceC35844e.f134204w0.m145396b() : new C36366k(this.f135758a.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$getPropertyFieldAnnotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35842c> invoke() {
                List<? extends InterfaceC35842c> listM143288a6;
                MemberDeserializer memberDeserializer = this.this$0;
                AbstractC36382t abstractC36382tM148314c = memberDeserializer.m148314c(memberDeserializer.f135758a.m148517e());
                if (abstractC36382tM148314c != null) {
                    boolean z12 = z11;
                    MemberDeserializer memberDeserializer2 = this.this$0;
                    ProtoBuf.Property property2 = property;
                    listM143288a6 = z12 ? C35411r0.m143288a6(memberDeserializer2.f135758a.m148515c().m148487d().mo146498j(abstractC36382tM148314c, property2)) : C35411r0.m143288a6(memberDeserializer2.f135758a.m148515c().m148487d().mo146494e(abstractC36382tM148314c, property2));
                } else {
                    listM143288a6 = null;
                }
                return listM143288a6 == null ? C35381h0.m142535J() : listM143288a6;
            }
        });
    }

    /* renamed from: g */
    public final InterfaceC35844e m148318g(final InterfaceC36236n interfaceC36236n, final AnnotatedCallableKind annotatedCallableKind) {
        return new C36357b(this.f135758a.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$getReceiverParameterAnnotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35842c> invoke() {
                List<InterfaceC35842c> listMo146495f;
                MemberDeserializer memberDeserializer = this.this$0;
                AbstractC36382t abstractC36382tM148314c = memberDeserializer.m148314c(memberDeserializer.f135758a.m148517e());
                if (abstractC36382tM148314c != null) {
                    listMo146495f = this.this$0.f135758a.m148515c().m148487d().mo146495f(abstractC36382tM148314c, interfaceC36236n, annotatedCallableKind);
                } else {
                    listMo146495f = null;
                }
                return listMo146495f == null ? C35381h0.m142535J() : listMo146495f;
            }
        });
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC35851c m148320i(@NotNull ProtoBuf.Constructor proto, boolean z11) {
        C35645f0.m144276p(proto, "proto");
        InterfaceC35911k interfaceC35911kM148517e = this.f135758a.m148517e();
        C35645f0.m144274n(interfaceC35911kM148517e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC35911kM148517e;
        int flags = proto.getFlags();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        C36359d c36359d = new C36359d(interfaceC35854d, null, m148315d(proto, flags, annotatedCallableKind), z11, CallableMemberDescriptor.Kind.DECLARATION, proto, this.f135758a.m148519g(), this.f135758a.m148522j(), this.f135758a.m148523k(), this.f135758a.m148516d(), null, 1024, null);
        MemberDeserializer memberDeserializerM148518f = C36372j.m148513b(this.f135758a, c36359d, C35381h0.m142535J(), null, null, null, null, 60, null).m148518f();
        List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        C35645f0.m144275o(valueParameterList, "proto.valueParameterList");
        c36359d.m145544m1(memberDeserializerM148518f.m148326o(valueParameterList, proto, annotatedCallableKind), C36384v.m148543a(C36383u.f135935a, C35271b.f133222d.mo140383d(proto.getFlags())));
        c36359d.m145628c1(interfaceC35854d.mo145407u());
        c36359d.m145618S0(interfaceC35854d.mo479r0());
        c36359d.mo145621U0(!C35271b.f133232n.mo140383d(proto.getFlags()).booleanValue());
        return c36359d;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC35955s0 m148321j(@NotNull ProtoBuf.Function proto) {
        AbstractC36466d0 abstractC36466d0M148344q;
        C35645f0.m144276p(proto, "proto");
        int flags = proto.hasFlags() ? proto.getFlags() : m148322k(proto.getOldFlags());
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        InterfaceC35844e interfaceC35844eM148315d = m148315d(proto, flags, annotatedCallableKind);
        InterfaceC35844e interfaceC35844eM148318g = C35275f.m140405g(proto) ? m148318g(proto, annotatedCallableKind) : InterfaceC35844e.f134204w0.m145396b();
        C36364i c36364i = new C36364i(this.f135758a.m148517e(), null, interfaceC35844eM148315d, C36380r.m148528b(this.f135758a.m148519g(), proto.getName()), C36384v.m148544b(C36383u.f135935a, C35271b.f133233o.mo140383d(flags)), proto, this.f135758a.m148519g(), this.f135758a.m148522j(), C35645f0.m144267g(DescriptorUtilsKt.m148119l(this.f135758a.m148517e()).m147304c(C36380r.m148528b(this.f135758a.m148519g(), proto.getName())), C36385w.f135947a) ? C35277h.f133252b.m140422b() : this.f135758a.m148523k(), this.f135758a.m148516d(), null, 1024, null);
        C36372j c36372j = this.f135758a;
        List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        C35645f0.m144275o(typeParameterList, "proto.typeParameterList");
        C36372j c36372jM148513b = C36372j.m148513b(c36372j, c36364i, typeParameterList, null, null, null, null, 60, null);
        ProtoBuf.Type typeM140409k = C35275f.m140409k(proto, this.f135758a.m148522j());
        InterfaceC35926r0 interfaceC35926r0M147994i = (typeM140409k == null || (abstractC36466d0M148344q = c36372jM148513b.m148521i().m148344q(typeM140409k)) == null) ? null : C36270c.m147994i(c36364i, abstractC36466d0M148344q, interfaceC35844eM148318g);
        InterfaceC35926r0 interfaceC35926r0M148316e = m148316e();
        List<ProtoBuf.Type> listM140401c = C35275f.m140401c(proto, this.f135758a.m148522j());
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : listM140401c) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            InterfaceC35926r0 interfaceC35926r0M148325n = m148325n((ProtoBuf.Type) obj, c36372jM148513b, c36364i, i11);
            if (interfaceC35926r0M148325n != null) {
                arrayList.add(interfaceC35926r0M148325n);
            }
            i11 = i12;
        }
        List<InterfaceC35967y0> listM148339j = c36372jM148513b.m148521i().m148339j();
        MemberDeserializer memberDeserializerM148518f = c36372jM148513b.m148518f();
        List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        C35645f0.m144275o(valueParameterList, "proto.valueParameterList");
        List<InterfaceC35850b1> listM148326o = memberDeserializerM148518f.m148326o(valueParameterList, proto, AnnotatedCallableKind.FUNCTION);
        AbstractC36466d0 abstractC36466d0M148344q2 = c36372jM148513b.m148521i().m148344q(C35275f.m140411m(proto, this.f135758a.m148522j()));
        C36383u c36383u = C36383u.f135935a;
        m148319h(c36364i, interfaceC35926r0M147994i, interfaceC35926r0M148316e, arrayList, listM148339j, listM148326o, abstractC36466d0M148344q2, c36383u.m148540b(C35271b.f133223e.mo140383d(flags)), C36384v.m148543a(c36383u, C35271b.f133222d.mo140383d(flags)), C35391k1.m142667z());
        Boolean boolMo140383d = C35271b.f133234p.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d, "IS_OPERATOR.get(flags)");
        c36364i.m145627b1(boolMo140383d.booleanValue());
        Boolean boolMo140383d2 = C35271b.f133235q.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d2, "IS_INFIX.get(flags)");
        c36364i.m145625Y0(boolMo140383d2.booleanValue());
        Boolean boolMo140383d3 = C35271b.f133238t.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d3, "IS_EXTERNAL_FUNCTION.get(flags)");
        c36364i.m145619T0(boolMo140383d3.booleanValue());
        Boolean boolMo140383d4 = C35271b.f133236r.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d4, "IS_INLINE.get(flags)");
        c36364i.m145626a1(boolMo140383d4.booleanValue());
        Boolean boolMo140383d5 = C35271b.f133237s.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d5, "IS_TAILREC.get(flags)");
        c36364i.m145630e1(boolMo140383d5.booleanValue());
        Boolean boolMo140383d6 = C35271b.f133239u.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d6, "IS_SUSPEND.get(flags)");
        c36364i.m145629d1(boolMo140383d6.booleanValue());
        Boolean boolMo140383d7 = C35271b.f133240v.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d7, "IS_EXPECT_FUNCTION.get(flags)");
        c36364i.m145618S0(boolMo140383d7.booleanValue());
        c36364i.mo145621U0(!C35271b.f133241w.mo140383d(flags).booleanValue());
        Pair<InterfaceC35834a.a<?>, Object> pairMo148482a = this.f135758a.m148515c().m148491h().mo148482a(proto, c36364i, this.f135758a.m148522j(), c36372jM148513b.m148521i());
        if (pairMo148482a != null) {
            c36364i.m145616Q0(pairMo148482a.getFirst(), pairMo148482a.getSecond());
        }
        return c36364i;
    }

    /* renamed from: k */
    public final int m148322k(int i11) {
        return (i11 & 63) + ((i11 >> 8) << 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: l */
    public final InterfaceC35920o0 m148323l(@NotNull final ProtoBuf.Property proto) {
        C36372j c36372j;
        C35271b.d<ProtoBuf.Visibility> dVar;
        C35271b.d<ProtoBuf.Modality> dVar2;
        C35875a0 c35875a0M147989d;
        C35875a0 c35875a0;
        C35877b0 c35877b0M147990e;
        AbstractC36466d0 abstractC36466d0M148344q;
        C35645f0.m144276p(proto, "proto");
        int flags = proto.hasFlags() ? proto.getFlags() : m148322k(proto.getOldFlags());
        InterfaceC35911k interfaceC35911kM148517e = this.f135758a.m148517e();
        InterfaceC35844e interfaceC35844eM148315d = m148315d(proto, flags, AnnotatedCallableKind.PROPERTY);
        C36383u c36383u = C36383u.f135935a;
        Modality modalityM148540b = c36383u.m148540b(C35271b.f133223e.mo140383d(flags));
        AbstractC35954s abstractC35954sM148543a = C36384v.m148543a(c36383u, C35271b.f133222d.mo140383d(flags));
        Boolean boolMo140383d = C35271b.f133242x.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d, "IS_VAR.get(flags)");
        boolean zBooleanValue = boolMo140383d.booleanValue();
        C36206f c36206fM148528b = C36380r.m148528b(this.f135758a.m148519g(), proto.getName());
        CallableMemberDescriptor.Kind kindM148544b = C36384v.m148544b(c36383u, C35271b.f133233o.mo140383d(flags));
        Boolean boolMo140383d2 = C35271b.f133205B.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d2, "IS_LATEINIT.get(flags)");
        boolean zBooleanValue2 = boolMo140383d2.booleanValue();
        Boolean boolMo140383d3 = C35271b.f133204A.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d3, "IS_CONST.get(flags)");
        boolean zBooleanValue3 = boolMo140383d3.booleanValue();
        Boolean boolMo140383d4 = C35271b.f133207D.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d4, "IS_EXTERNAL_PROPERTY.get(flags)");
        boolean zBooleanValue4 = boolMo140383d4.booleanValue();
        Boolean boolMo140383d5 = C35271b.f133208E.mo140383d(flags);
        C35645f0.m144275o(boolMo140383d5, "IS_DELEGATED.get(flags)");
        boolean zBooleanValue5 = boolMo140383d5.booleanValue();
        Boolean boolMo140383d6 = C35271b.f133209F.mo140383d(flags);
        int i11 = flags;
        C35645f0.m144275o(boolMo140383d6, "IS_EXPECT_PROPERTY.get(flags)");
        final C36363h c36363h = new C36363h(interfaceC35911kM148517e, null, interfaceC35844eM148315d, modalityM148540b, abstractC35954sM148543a, zBooleanValue, c36206fM148528b, kindM148544b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolMo140383d6.booleanValue(), proto, this.f135758a.m148519g(), this.f135758a.m148522j(), this.f135758a.m148523k(), this.f135758a.m148516d());
        C36372j c36372j2 = this.f135758a;
        List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        C35645f0.m144275o(typeParameterList, "proto.typeParameterList");
        C36372j c36372jM148513b = C36372j.m148513b(c36372j2, c36363h, typeParameterList, null, null, null, null, 60, null);
        Boolean boolMo140383d7 = C35271b.f133243y.mo140383d(i11);
        C35645f0.m144275o(boolMo140383d7, "HAS_GETTER.get(flags)");
        boolean zBooleanValue6 = boolMo140383d7.booleanValue();
        InterfaceC35844e interfaceC35844eM148318g = (zBooleanValue6 && C35275f.m140406h(proto)) ? m148318g(proto, AnnotatedCallableKind.PROPERTY_GETTER) : InterfaceC35844e.f134204w0.m145396b();
        AbstractC36466d0 abstractC36466d0M148344q2 = c36372jM148513b.m148521i().m148344q(C35275f.m140412n(proto, this.f135758a.m148522j()));
        List<InterfaceC35967y0> listM148339j = c36372jM148513b.m148521i().m148339j();
        InterfaceC35926r0 interfaceC35926r0M148316e = m148316e();
        ProtoBuf.Type typeM140410l = C35275f.m140410l(proto, this.f135758a.m148522j());
        InterfaceC35926r0 interfaceC35926r0M147994i = (typeM140410l == null || (abstractC36466d0M148344q = c36372jM148513b.m148521i().m148344q(typeM140410l)) == null) ? null : C36270c.m147994i(c36363h, abstractC36466d0M148344q, interfaceC35844eM148318g);
        List<ProtoBuf.Type> listM140402d = C35275f.m140402d(proto, this.f135758a.m148522j());
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM140402d, 10));
        int i12 = 0;
        for (Object obj : listM140402d) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            arrayList.add(m148325n((ProtoBuf.Type) obj, c36372jM148513b, c36363h, i12));
            i12 = i13;
        }
        c36363h.m145734Y0(abstractC36466d0M148344q2, listM148339j, interfaceC35926r0M148316e, interfaceC35926r0M147994i, arrayList);
        Boolean boolMo140383d8 = C35271b.f133221c.mo140383d(i11);
        C35645f0.m144275o(boolMo140383d8, "HAS_ANNOTATIONS.get(flags)");
        boolean zBooleanValue7 = boolMo140383d8.booleanValue();
        C35271b.d<ProtoBuf.Visibility> dVar3 = C35271b.f133222d;
        ProtoBuf.Visibility visibilityMo140383d = dVar3.mo140383d(i11);
        C35271b.d<ProtoBuf.Modality> dVar4 = C35271b.f133223e;
        int iM140381b = C35271b.m140381b(zBooleanValue7, visibilityMo140383d, dVar4.mo140383d(i11), false, false, false);
        if (zBooleanValue6) {
            int getterFlags = proto.hasGetterFlags() ? proto.getGetterFlags() : iM140381b;
            Boolean boolMo140383d9 = C35271b.f133213J.mo140383d(getterFlags);
            C35645f0.m144275o(boolMo140383d9, "IS_NOT_DEFAULT.get(getterFlags)");
            boolean zBooleanValue8 = boolMo140383d9.booleanValue();
            Boolean boolMo140383d10 = C35271b.f133214K.mo140383d(getterFlags);
            C35645f0.m144275o(boolMo140383d10, "IS_EXTERNAL_ACCESSOR.get(getterFlags)");
            boolean zBooleanValue9 = boolMo140383d10.booleanValue();
            Boolean boolMo140383d11 = C35271b.f133215L.mo140383d(getterFlags);
            C35645f0.m144275o(boolMo140383d11, "IS_INLINE_ACCESSOR.get(getterFlags)");
            boolean zBooleanValue10 = boolMo140383d11.booleanValue();
            InterfaceC35844e interfaceC35844eM148315d2 = m148315d(proto, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue8) {
                C36383u c36383u2 = C36383u.f135935a;
                c36372j = c36372jM148513b;
                dVar2 = dVar4;
                dVar = dVar3;
                c35875a0M147989d = new C35875a0(c36363h, interfaceC35844eM148315d2, c36383u2.m148540b(dVar4.mo140383d(getterFlags)), C36384v.m148543a(c36383u2, dVar3.mo140383d(getterFlags)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, c36363h.mo145351h(), null, InterfaceC35957t0.f134543a);
            } else {
                c36372j = c36372jM148513b;
                dVar = dVar3;
                dVar2 = dVar4;
                c35875a0M147989d = C36270c.m147989d(c36363h, interfaceC35844eM148315d2);
                C35645f0.m144275o(c35875a0M147989d, "{\n                Descri…nnotations)\n            }");
            }
            c35875a0M147989d.m145508M0(c36363h.getReturnType());
        } else {
            c36372j = c36372jM148513b;
            dVar = dVar3;
            dVar2 = dVar4;
            c35875a0M147989d = null;
        }
        Boolean boolMo140383d12 = C35271b.f133244z.mo140383d(i11);
        C35645f0.m144275o(boolMo140383d12, "HAS_SETTER.get(flags)");
        if (boolMo140383d12.booleanValue()) {
            if (proto.hasSetterFlags()) {
                iM140381b = proto.getSetterFlags();
            }
            int i14 = iM140381b;
            Boolean boolMo140383d13 = C35271b.f133213J.mo140383d(i14);
            C35645f0.m144275o(boolMo140383d13, "IS_NOT_DEFAULT.get(setterFlags)");
            boolean zBooleanValue11 = boolMo140383d13.booleanValue();
            Boolean boolMo140383d14 = C35271b.f133214K.mo140383d(i14);
            C35645f0.m144275o(boolMo140383d14, "IS_EXTERNAL_ACCESSOR.get(setterFlags)");
            boolean zBooleanValue12 = boolMo140383d14.booleanValue();
            Boolean boolMo140383d15 = C35271b.f133215L.mo140383d(i14);
            C35645f0.m144275o(boolMo140383d15, "IS_INLINE_ACCESSOR.get(setterFlags)");
            boolean zBooleanValue13 = boolMo140383d15.booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            InterfaceC35844e interfaceC35844eM148315d3 = m148315d(proto, i14, annotatedCallableKind);
            if (zBooleanValue11) {
                C36383u c36383u3 = C36383u.f135935a;
                c35875a0 = c35875a0M147989d;
                C35877b0 c35877b0 = new C35877b0(c36363h, interfaceC35844eM148315d3, c36383u3.m148540b(dVar2.mo140383d(i14)), C36384v.m148543a(c36383u3, dVar.mo140383d(i14)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, c36363h.mo145351h(), null, InterfaceC35957t0.f134543a);
                c35877b0.m145513N0((InterfaceC35850b1) C35411r0.m143347m5(C36372j.m148513b(c36372j, c35877b0, C35381h0.m142535J(), null, null, null, null, 60, null).m148518f().m148326o(C35378g0.m142517l(proto.getSetterValueParameter()), proto, annotatedCallableKind)));
                c35877b0M147990e = c35877b0;
            } else {
                c35875a0 = c35875a0M147989d;
                c35877b0M147990e = C36270c.m147990e(c36363h, interfaceC35844eM148315d3, InterfaceC35844e.f134204w0.m145396b());
                C35645f0.m144275o(c35877b0M147990e, "{\n                Descri…          )\n            }");
            }
        } else {
            c35875a0 = c35875a0M147989d;
            c35877b0M147990e = null;
        }
        Boolean boolMo140383d16 = C35271b.f133206C.mo140383d(i11);
        C35645f0.m144275o(boolMo140383d16, "HAS_CONSTANT.get(flags)");
        if (boolMo140383d16.booleanValue()) {
            c36363h.m145569I0(new InterfaceC39199a<InterfaceC36410i<? extends AbstractC36283g<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final InterfaceC36410i<? extends AbstractC36283g<?>> invoke() {
                    InterfaceC36414m interfaceC36414mM148520h = this.this$0.f135758a.m148520h();
                    final MemberDeserializer memberDeserializer = this.this$0;
                    final ProtoBuf.Property property = proto;
                    final C36363h c36363h2 = c36363h;
                    return interfaceC36414mM148520h.mo148556e(new InterfaceC39199a<AbstractC36283g<?>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$4.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // q50.InterfaceC39199a
                        @Nullable
                        public final AbstractC36283g<?> invoke() {
                            MemberDeserializer memberDeserializer2 = memberDeserializer;
                            AbstractC36382t abstractC36382tM148314c = memberDeserializer2.m148314c(memberDeserializer2.f135758a.m148517e());
                            C35645f0.m144273m(abstractC36382tM148314c);
                            InterfaceC36334a<InterfaceC35842c, AbstractC36283g<?>> interfaceC36334aM148487d = memberDeserializer.f135758a.m148515c().m148487d();
                            ProtoBuf.Property property2 = property;
                            AbstractC36466d0 returnType = c36363h2.getReturnType();
                            C35645f0.m144275o(returnType, "property.returnType");
                            return interfaceC36334aM148487d.mo146476d(abstractC36382tM148314c, property2, returnType);
                        }
                    });
                }
            });
        }
        InterfaceC35911k interfaceC35911kM148517e2 = this.f135758a.m148517e();
        InterfaceC35854d interfaceC35854d = interfaceC35911kM148517e2 instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kM148517e2 : null;
        if ((interfaceC35854d != null ? interfaceC35854d.mo470h() : null) == ClassKind.ANNOTATION_CLASS) {
            c36363h.m145569I0(new InterfaceC39199a<InterfaceC36410i<? extends AbstractC36283g<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final InterfaceC36410i<? extends AbstractC36283g<?>> invoke() {
                    InterfaceC36414m interfaceC36414mM148520h = this.this$0.f135758a.m148520h();
                    final MemberDeserializer memberDeserializer = this.this$0;
                    final ProtoBuf.Property property = proto;
                    final C36363h c36363h2 = c36363h;
                    return interfaceC36414mM148520h.mo148556e(new InterfaceC39199a<AbstractC36283g<?>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // q50.InterfaceC39199a
                        @Nullable
                        public final AbstractC36283g<?> invoke() {
                            MemberDeserializer memberDeserializer2 = memberDeserializer;
                            AbstractC36382t abstractC36382tM148314c = memberDeserializer2.m148314c(memberDeserializer2.f135758a.m148517e());
                            C35645f0.m144273m(abstractC36382tM148314c);
                            InterfaceC36334a<InterfaceC35842c, AbstractC36283g<?>> interfaceC36334aM148487d = memberDeserializer.f135758a.m148515c().m148487d();
                            ProtoBuf.Property property2 = property;
                            AbstractC36466d0 returnType = c36363h2.getReturnType();
                            C35645f0.m144275o(returnType, "property.returnType");
                            return interfaceC36334aM148487d.mo146477h(abstractC36382tM148314c, property2, returnType);
                        }
                    });
                }
            });
        }
        c36363h.m145729S0(c35875a0, c35877b0M147990e, new C35896n(m148317f(proto, false), c36363h), new C35896n(m148317f(proto, true), c36363h));
        return c36363h;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC35965x0 m148324m(@NotNull ProtoBuf.TypeAlias proto) {
        C35645f0.m144276p(proto, "proto");
        InterfaceC35844e.a aVar = InterfaceC35844e.f134204w0;
        List<ProtoBuf.Annotation> annotationList = proto.getAnnotationList();
        C35645f0.m144275o(annotationList, "proto.annotationList");
        List<ProtoBuf.Annotation> list = annotationList;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        for (ProtoBuf.Annotation it : list) {
            C36339c c36339c = this.f135759b;
            C35645f0.m144275o(it, "it");
            arrayList.add(c36339c.m148356a(it, this.f135758a.m148519g()));
        }
        C36365j c36365j = new C36365j(this.f135758a.m148520h(), this.f135758a.m148517e(), aVar.m145395a(arrayList), C36380r.m148528b(this.f135758a.m148519g(), proto.getName()), C36384v.m148543a(C36383u.f135935a, C35271b.f133222d.mo140383d(proto.getFlags())), proto, this.f135758a.m148519g(), this.f135758a.m148522j(), this.f135758a.m148523k(), this.f135758a.m148516d());
        C36372j c36372j = this.f135758a;
        List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        C35645f0.m144275o(typeParameterList, "proto.typeParameterList");
        C36372j c36372jM148513b = C36372j.m148513b(c36372j, c36365j, typeParameterList, null, null, null, null, 60, null);
        c36365j.m148476M0(c36372jM148513b.m148521i().m148339j(), c36372jM148513b.m148521i().m148341l(C35275f.m140416r(proto, this.f135758a.m148522j()), false), c36372jM148513b.m148521i().m148341l(C35275f.m140403e(proto, this.f135758a.m148522j()), false));
        return c36365j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<InterfaceC35850b1> m148326o(List<ProtoBuf.ValueParameter> list, final InterfaceC36236n interfaceC36236n, final AnnotatedCallableKind annotatedCallableKind) {
        InterfaceC35844e c36366k;
        InterfaceC35911k interfaceC35911kM148517e = this.f135758a.m148517e();
        C35645f0.m144274n(interfaceC35911kM148517e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC35834a interfaceC35834a = (InterfaceC35834a) interfaceC35911kM148517e;
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35834a.mo468b();
        C35645f0.m144275o(interfaceC35911kMo468b, "callableDescriptor.containingDeclaration");
        final AbstractC36382t abstractC36382tM148314c = m148314c(interfaceC35911kMo468b);
        List<ProtoBuf.ValueParameter> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        final int i11 = 0;
        for (Object obj : list2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            final ProtoBuf.ValueParameter valueParameter = (ProtoBuf.ValueParameter) obj;
            int flags = valueParameter.hasFlags() ? valueParameter.getFlags() : 0;
            if (abstractC36382tM148314c != null) {
                Boolean boolMo140383d = C35271b.f133221c.mo140383d(flags);
                C35645f0.m144275o(boolMo140383d, "HAS_ANNOTATIONS.get(flags)");
                c36366k = boolMo140383d.booleanValue() ? new C36366k(this.f135758a.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$valueParameters$1$annotations$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // q50.InterfaceC39199a
                    @NotNull
                    public final List<? extends InterfaceC35842c> invoke() {
                        return C35411r0.m143288a6(this.this$0.f135758a.m148515c().m148487d().mo146491a(abstractC36382tM148314c, interfaceC36236n, annotatedCallableKind, i11, valueParameter));
                    }
                }) : InterfaceC35844e.f134204w0.m145396b();
            }
            C36206f c36206fM148528b = C36380r.m148528b(this.f135758a.m148519g(), valueParameter.getName());
            AbstractC36466d0 abstractC36466d0M148344q = this.f135758a.m148521i().m148344q(C35275f.m140415q(valueParameter, this.f135758a.m148522j()));
            Boolean boolMo140383d2 = C35271b.f133210G.mo140383d(flags);
            C35645f0.m144275o(boolMo140383d2, "DECLARES_DEFAULT_VALUE.get(flags)");
            boolean zBooleanValue = boolMo140383d2.booleanValue();
            Boolean boolMo140383d3 = C35271b.f133211H.mo140383d(flags);
            C35645f0.m144275o(boolMo140383d3, "IS_CROSSINLINE.get(flags)");
            boolean zBooleanValue2 = boolMo140383d3.booleanValue();
            Boolean boolMo140383d4 = C35271b.f133212I.mo140383d(flags);
            C35645f0.m144275o(boolMo140383d4, "IS_NOINLINE.get(flags)");
            boolean zBooleanValue3 = boolMo140383d4.booleanValue();
            ProtoBuf.Type typeM140418t = C35275f.m140418t(valueParameter, this.f135758a.m148522j());
            AbstractC36466d0 abstractC36466d0M148344q2 = typeM140418t != null ? this.f135758a.m148521i().m148344q(typeM140418t) : null;
            InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
            C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
            InterfaceC35834a interfaceC35834a2 = interfaceC35834a;
            arrayList.add(new ValueParameterDescriptorImpl(interfaceC35834a2, null, i11, c36366k, c36206fM148528b, abstractC36466d0M148344q, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC36466d0M148344q2, NO_SOURCE));
            interfaceC35834a = interfaceC35834a2;
            i11 = i12;
        }
        return C35411r0.m143288a6(arrayList);
    }

    /* renamed from: h */
    public final void m148319h(C36364i c36364i, InterfaceC35926r0 interfaceC35926r0, InterfaceC35926r0 interfaceC35926r02, List<? extends InterfaceC35926r0> list, List<? extends InterfaceC35967y0> list2, List<? extends InterfaceC35850b1> list3, AbstractC36466d0 abstractC36466d0, Modality modality, AbstractC35954s abstractC35954s, Map<? extends InterfaceC35834a.a<?>, ?> map) {
        c36364i.mo145535k1(interfaceC35926r0, interfaceC35926r02, list, list2, list3, abstractC36466d0, modality, abstractC35954s, map);
    }

    /* renamed from: n */
    public final InterfaceC35926r0 m148325n(ProtoBuf.Type type, C36372j c36372j, InterfaceC35834a interfaceC35834a, int i11) {
        return C36270c.m147987b(interfaceC35834a, c36372j.m148521i().m148344q(type), null, InterfaceC35844e.f134204w0.m145396b(), i11);
    }
}
