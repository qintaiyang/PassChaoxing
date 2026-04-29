package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k60.C35271b;
import k60.C35274e;
import k60.C35275f;
import k60.C35276g;
import k60.InterfaceC35272c;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AbstractC36095a;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36119s;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import m60.AbstractC37673d;
import m60.C37671b;
import m60.C37674e;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38944d;
import z50.C41877a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1549#2:330\n1620#2,3:331\n1549#2:334\n1620#2,3:335\n1#3:338\n*S KotlinDebug\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n*L\n196#1:330\n196#1:331,3\n200#1:334\n200#1:335,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends AbstractC36095a<? extends A>> implements InterfaceC36340d<A> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36114n f134944a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PropertyRelatedElement {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$a */
    public static abstract class AbstractC36095a<A> {
        @NotNull
        /* renamed from: a */
        public abstract Map<C36119s, List<A>> mo146479a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$c */
    public static final class C36097c implements InterfaceC36116p.c {

        /* renamed from: a */
        public final /* synthetic */ AbstractBinaryClassAnnotationLoader<A, S> f134946a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList<A> f134947b;

        public C36097c(AbstractBinaryClassAnnotationLoader<A, S> abstractBinaryClassAnnotationLoader, ArrayList<A> arrayList) {
            this.f134946a = abstractBinaryClassAnnotationLoader;
            this.f134947b = arrayList;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146486c(@NotNull C36202b classId, @NotNull InterfaceC35957t0 source) {
            C35645f0.m144276p(classId, "classId");
            C35645f0.m144276p(source, "source");
            return this.f134946a.m146509x(classId, source, this.f134947b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
        /* renamed from: a */
        public void mo146485a() {
        }
    }

    /* renamed from: m */
    public final List<A> m146501m(AbstractC36382t abstractC36382t, C36119s c36119s, boolean z11, boolean z12, Boolean bool, boolean z13) {
        InterfaceC36116p interfaceC36116pM146502o = m146502o(abstractC36382t, m146506u(abstractC36382t, z11, z12, bool, z13));
        if (interfaceC36116pM146502o == null) {
            return C35381h0.m142535J();
        }
        List<A> list = mo146478p(interfaceC36116pM146502o).mo146479a().get(c36119s);
        return list == null ? C35381h0.m142535J() : list;
    }

    @NotNull
    /* renamed from: p */
    public abstract S mo146478p(@NotNull InterfaceC36116p interfaceC36116p);

    @NotNull
    /* renamed from: t */
    public abstract C37674e mo146505t();

    @Nullable
    /* renamed from: w */
    public abstract InterfaceC36116p.a mo146508w(@NotNull C36202b c36202b, @NotNull InterfaceC35957t0 interfaceC35957t0, @NotNull List<A> list);

    @NotNull
    /* renamed from: z */
    public abstract A mo146511z(@NotNull ProtoBuf.Annotation annotation, @NotNull InterfaceC35272c interfaceC35272c);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$b */
    public /* synthetic */ class C36096b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f134945a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f134945a = iArr;
        }
    }

    public AbstractBinaryClassAnnotationLoader(@NotNull InterfaceC36114n kotlinClassFinder) {
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        this.f134944a = kotlinClassFinder;
    }

    /* renamed from: n */
    public static /* synthetic */ List m146488n(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, AbstractC36382t abstractC36382t, C36119s c36119s, boolean z11, boolean z12, Boolean bool, boolean z13, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        if ((i11 & 16) != 0) {
            bool = null;
        }
        if ((i11 & 32) != 0) {
            z13 = false;
        }
        return abstractBinaryClassAnnotationLoader.m146501m(abstractC36382t, c36119s, z11, z12, bool, z13);
    }

    /* renamed from: s */
    public static /* synthetic */ C36119s m146489s(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, InterfaceC36236n interfaceC36236n, InterfaceC35272c interfaceC35272c, C35276g c35276g, AnnotatedCallableKind annotatedCallableKind, boolean z11, int i11, Object obj) {
        if (obj == null) {
            return abstractBinaryClassAnnotationLoader.m146504r(interfaceC36236n, interfaceC35272c, c35276g, annotatedCallableKind, (i11 & 16) != 0 ? false : z11);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: a */
    public List<A> mo146491a(@NotNull AbstractC36382t container, @NotNull InterfaceC36236n callableProto, @NotNull AnnotatedCallableKind kind, int i11, @NotNull ProtoBuf.ValueParameter proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(callableProto, "callableProto");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(proto, "proto");
        C36119s c36119sM146489s = m146489s(this, callableProto, container.m148531b(), container.m148533d(), kind, false, 16, null);
        if (c36119sM146489s == null) {
            return C35381h0.m142535J();
        }
        return m146488n(this, container, C36119s.f135049b.m146668e(c36119sM146489s, i11 + m146500l(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: b */
    public List<A> mo146492b(@NotNull AbstractC36382t.a container) {
        C35645f0.m144276p(container, "container");
        InterfaceC36116p interfaceC36116pM146490A = m146490A(container);
        if (interfaceC36116pM146490A != null) {
            ArrayList arrayList = new ArrayList(1);
            interfaceC36116pM146490A.mo132035d(new C36097c(this, arrayList), m146503q(interfaceC36116pM146490A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.mo148530a()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: c */
    public List<A> mo146493c(@NotNull AbstractC36382t container, @NotNull ProtoBuf.EnumEntry proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C36119s.a aVar = C36119s.f135049b;
        String string = container.m148531b().getString(proto.getName());
        String strM147293c = ((AbstractC36382t.a) container).m148534e().m147293c();
        C35645f0.m144275o(strM147293c, "container as ProtoContai…Class).classId.asString()");
        return m146488n(this, container, aVar.m146664a(string, C37671b.m154760b(strM147293c)), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: e */
    public List<A> mo146494e(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        return m146510y(container, proto, PropertyRelatedElement.BACKING_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: f */
    public List<A> mo146495f(@NotNull AbstractC36382t container, @NotNull InterfaceC36236n proto, @NotNull AnnotatedCallableKind kind) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(kind, "kind");
        C36119s c36119sM146489s = m146489s(this, proto, container.m148531b(), container.m148533d(), kind, false, 16, null);
        return c36119sM146489s != null ? m146488n(this, container, C36119s.f135049b.m146668e(c36119sM146489s, 0), false, false, null, false, 60, null) : C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: g */
    public List<A> mo146496g(@NotNull AbstractC36382t container, @NotNull InterfaceC36236n proto, @NotNull AnnotatedCallableKind kind) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return m146510y(container, (ProtoBuf.Property) proto, PropertyRelatedElement.PROPERTY);
        }
        C36119s c36119sM146489s = m146489s(this, proto, container.m148531b(), container.m148533d(), kind, false, 16, null);
        return c36119sM146489s == null ? C35381h0.m142535J() : m146488n(this, container, c36119sM146489s, false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: i */
    public List<A> mo146497i(@NotNull ProtoBuf.TypeParameter proto, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        Object extension = proto.getExtension(JvmProtoBuf.f135251h);
        C35645f0.m144275o(extension, "proto.getExtension(JvmPr….typeParameterAnnotation)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) extension;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        for (ProtoBuf.Annotation it : iterable) {
            C35645f0.m144275o(it, "it");
            arrayList.add(mo146511z(it, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: j */
    public List<A> mo146498j(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        return m146510y(container, proto, PropertyRelatedElement.DELEGATE_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: k */
    public List<A> mo146499k(@NotNull ProtoBuf.Type proto, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        Object extension = proto.getExtension(JvmProtoBuf.f135249f);
        C35645f0.m144275o(extension, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) extension;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        for (ProtoBuf.Annotation it : iterable) {
            C35645f0.m144275o(it, "it");
            arrayList.add(mo146511z(it, nameResolver));
        }
        return arrayList;
    }

    /* renamed from: l */
    public final int m146500l(AbstractC36382t abstractC36382t, InterfaceC36236n interfaceC36236n) {
        if (interfaceC36236n instanceof ProtoBuf.Function) {
            return C35275f.m140405g((ProtoBuf.Function) interfaceC36236n) ? 1 : 0;
        }
        if (interfaceC36236n instanceof ProtoBuf.Property) {
            return C35275f.m140406h((ProtoBuf.Property) interfaceC36236n) ? 1 : 0;
        }
        if (!(interfaceC36236n instanceof ProtoBuf.Constructor)) {
            throw new UnsupportedOperationException("Unsupported message: " + interfaceC36236n.getClass());
        }
        C35645f0.m144274n(abstractC36382t, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
        AbstractC36382t.a aVar = (AbstractC36382t.a) abstractC36382t;
        if (aVar.m148536g() == ProtoBuf.Class.Kind.ENUM_CLASS) {
            return 2;
        }
        return aVar.m148538i() ? 1 : 0;
    }

    @Nullable
    /* renamed from: o */
    public final InterfaceC36116p m146502o(@NotNull AbstractC36382t container, @Nullable InterfaceC36116p interfaceC36116p) {
        C35645f0.m144276p(container, "container");
        if (interfaceC36116p != null) {
            return interfaceC36116p;
        }
        if (container instanceof AbstractC36382t.a) {
            return m146490A((AbstractC36382t.a) container);
        }
        return null;
    }

    @Nullable
    /* renamed from: q */
    public byte[] m146503q(@NotNull InterfaceC36116p kotlinClass) {
        C35645f0.m144276p(kotlinClass, "kotlinClass");
        return null;
    }

    @Nullable
    /* renamed from: r */
    public final C36119s m146504r(@NotNull InterfaceC36236n proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull AnnotatedCallableKind kind, boolean z11) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            C36119s.a aVar = C36119s.f135049b;
            AbstractC37673d.b bVarM154782b = C37678i.f138769a.m154782b((ProtoBuf.Constructor) proto, nameResolver, typeTable);
            if (bVarM154782b == null) {
                return null;
            }
            return aVar.m146665b(bVarM154782b);
        }
        if (proto instanceof ProtoBuf.Function) {
            C36119s.a aVar2 = C36119s.f135049b;
            AbstractC37673d.b bVarM154784e = C37678i.f138769a.m154784e((ProtoBuf.Function) proto, nameResolver, typeTable);
            if (bVarM154784e == null) {
                return null;
            }
            return aVar2.m146665b(bVarM154784e);
        }
        if (proto instanceof ProtoBuf.Property) {
            GeneratedMessageLite.C36217f<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f135247d;
            C35645f0.m144275o(propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) C35274e.m140397a((GeneratedMessageLite.ExtendableMessage) proto, propertySignature);
            if (jvmPropertySignature == null) {
                return null;
            }
            int i11 = C36096b.f134945a[kind.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return null;
                    }
                    return C36099a.m146538a((ProtoBuf.Property) proto, nameResolver, typeTable, true, true, z11);
                }
                if (!jvmPropertySignature.hasSetter()) {
                    return null;
                }
                C36119s.a aVar3 = C36119s.f135049b;
                JvmProtoBuf.JvmMethodSignature setter = jvmPropertySignature.getSetter();
                C35645f0.m144275o(setter, "signature.setter");
                return aVar3.m146666c(nameResolver, setter);
            }
            if (jvmPropertySignature.hasGetter()) {
                C36119s.a aVar4 = C36119s.f135049b;
                JvmProtoBuf.JvmMethodSignature getter = jvmPropertySignature.getGetter();
                C35645f0.m144275o(getter, "signature.getter");
                return aVar4.m146666c(nameResolver, getter);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: u */
    public final InterfaceC36116p m146506u(@NotNull AbstractC36382t container, boolean z11, boolean z12, @Nullable Boolean bool, boolean z13) {
        AbstractC36382t.a aVarM148537h;
        C35645f0.m144276p(container, "container");
        if (z11) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof AbstractC36382t.a) {
                AbstractC36382t.a aVar = (AbstractC36382t.a) container;
                if (aVar.m148536g() == ProtoBuf.Class.Kind.INTERFACE) {
                    InterfaceC36114n interfaceC36114n = this.f134944a;
                    C36202b c36202bM147294d = aVar.m148534e().m147294d(C36206f.m147335h("DefaultImpls"));
                    C35645f0.m144275o(c36202bM147294d, "container.classId.create…EFAULT_IMPLS_CLASS_NAME))");
                    return C36115o.m146661b(interfaceC36114n, c36202bM147294d, mo146505t());
                }
            }
            if (bool.booleanValue() && (container instanceof AbstractC36382t.b)) {
                InterfaceC35957t0 interfaceC35957t0M148532c = container.m148532c();
                C36110j c36110j = interfaceC35957t0M148532c instanceof C36110j ? (C36110j) interfaceC35957t0M148532c : null;
                C38944d c38944dM146623f = c36110j != null ? c36110j.m146623f() : null;
                if (c38944dM146623f != null) {
                    InterfaceC36114n interfaceC36114n2 = this.f134944a;
                    String strM158909f = c38944dM146623f.m158909f();
                    C35645f0.m144275o(strM158909f, "facadeClassName.internalName");
                    C36202b c36202bM147291m = C36202b.m147291m(new C36203c(C36670g0.m149946y2(strM158909f, '/', '.', false, 4, null)));
                    C35645f0.m144275o(c36202bM147291m, "topLevel(FqName(facadeCl…lName.replace('/', '.')))");
                    return C36115o.m146661b(interfaceC36114n2, c36202bM147291m, mo146505t());
                }
            }
        }
        if (z12 && (container instanceof AbstractC36382t.a)) {
            AbstractC36382t.a aVar2 = (AbstractC36382t.a) container;
            if (aVar2.m148536g() == ProtoBuf.Class.Kind.COMPANION_OBJECT && (aVarM148537h = aVar2.m148537h()) != null && (aVarM148537h.m148536g() == ProtoBuf.Class.Kind.CLASS || aVarM148537h.m148536g() == ProtoBuf.Class.Kind.ENUM_CLASS || (z13 && (aVarM148537h.m148536g() == ProtoBuf.Class.Kind.INTERFACE || aVarM148537h.m148536g() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)))) {
                return m146490A(aVarM148537h);
            }
        }
        if (!(container instanceof AbstractC36382t.b) || !(container.m148532c() instanceof C36110j)) {
            return null;
        }
        InterfaceC35957t0 interfaceC35957t0M148532c2 = container.m148532c();
        C35645f0.m144274n(interfaceC35957t0M148532c2, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
        C36110j c36110j2 = (C36110j) interfaceC35957t0M148532c2;
        InterfaceC36116p interfaceC36116pM146624g = c36110j2.m146624g();
        return interfaceC36116pM146624g == null ? C36115o.m146661b(this.f134944a, c36110j2.m146621d(), mo146505t()) : interfaceC36116pM146624g;
    }

    /* renamed from: v */
    public final boolean m146507v(@NotNull C36202b classId) {
        InterfaceC36116p interfaceC36116pM146661b;
        C35645f0.m144276p(classId, "classId");
        return classId.m147295g() != null && C35645f0.m144267g(classId.m147298j().m147338b(), "Container") && (interfaceC36116pM146661b = C36115o.m146661b(this.f134944a, classId, mo146505t())) != null && C41877a.f151980a.m169323c(interfaceC36116pM146661b);
    }

    @Nullable
    /* renamed from: x */
    public final InterfaceC36116p.a m146509x(@NotNull C36202b annotationClassId, @NotNull InterfaceC35957t0 source, @NotNull List<A> result) {
        C35645f0.m144276p(annotationClassId, "annotationClassId");
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(result, "result");
        if (C41877a.f151980a.m169322b().contains(annotationClassId)) {
            return null;
        }
        return mo146508w(annotationClassId, source, result);
    }

    /* renamed from: y */
    public final List<A> m146510y(AbstractC36382t abstractC36382t, ProtoBuf.Property property, PropertyRelatedElement propertyRelatedElement) {
        Boolean boolMo140383d = C35271b.f133204A.mo140383d(property.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_CONST.get(proto.flags)");
        boolMo140383d.booleanValue();
        boolean zM154775f = C37678i.m154775f(property);
        if (propertyRelatedElement == PropertyRelatedElement.PROPERTY) {
            C36119s c36119sM146539b = C36099a.m146539b(property, abstractC36382t.m148531b(), abstractC36382t.m148533d(), false, true, false, 40, null);
            return c36119sM146539b == null ? C35381h0.m142535J() : m146488n(this, abstractC36382t, c36119sM146539b, true, false, boolMo140383d, zM154775f, 8, null);
        }
        C36119s c36119sM146539b2 = C36099a.m146539b(property, abstractC36382t.m148531b(), abstractC36382t.m148533d(), true, false, false, 48, null);
        if (c36119sM146539b2 == null) {
            return C35381h0.m142535J();
        }
        return C36680l0.m150209n3(c36119sM146539b2.m146663a(), "$delegate", false, 2, null) != (propertyRelatedElement == PropertyRelatedElement.DELEGATE_FIELD) ? C35381h0.m142535J() : m146501m(abstractC36382t, c36119sM146539b2, true, true, boolMo140383d, zM154775f);
    }

    /* renamed from: A */
    public final InterfaceC36116p m146490A(AbstractC36382t.a aVar) {
        C36118r c36118r;
        InterfaceC35957t0 interfaceC35957t0M148532c = aVar.m148532c();
        if (interfaceC35957t0M148532c instanceof C36118r) {
            c36118r = (C36118r) interfaceC35957t0M148532c;
        } else {
            c36118r = null;
        }
        if (c36118r == null) {
            return null;
        }
        return c36118r.m146662d();
    }
}
