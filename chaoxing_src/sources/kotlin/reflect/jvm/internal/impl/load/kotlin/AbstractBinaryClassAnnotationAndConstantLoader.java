package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k60.C35271b;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.C35805j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36119s;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36291o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36334a;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import z50.C41877a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, C36091a<? extends A, ? extends C>> implements InterfaceC36334a<A, C> {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36407f<InterfaceC36116p, C36091a<A, C>> f134931b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$a */
    public static final class C36091a<A, C> extends AbstractBinaryClassAnnotationLoader.AbstractC36095a<A> {

        /* renamed from: a */
        @NotNull
        public final Map<C36119s, List<A>> f134932a;

        /* renamed from: b */
        @NotNull
        public final Map<C36119s, C> f134933b;

        /* renamed from: c */
        @NotNull
        public final Map<C36119s, C> f134934c;

        /* JADX WARN: Multi-variable type inference failed */
        public C36091a(@NotNull Map<C36119s, ? extends List<? extends A>> memberAnnotations, @NotNull Map<C36119s, ? extends C> propertyConstants, @NotNull Map<C36119s, ? extends C> annotationParametersDefaultValues) {
            C35645f0.m144276p(memberAnnotations, "memberAnnotations");
            C35645f0.m144276p(propertyConstants, "propertyConstants");
            C35645f0.m144276p(annotationParametersDefaultValues, "annotationParametersDefaultValues");
            this.f134932a = memberAnnotations;
            this.f134933b = propertyConstants;
            this.f134934c = annotationParametersDefaultValues;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AbstractC36095a
        @NotNull
        /* renamed from: a */
        public Map<C36119s, List<A>> mo146479a() {
            return this.f134932a;
        }

        @NotNull
        /* renamed from: b */
        public final Map<C36119s, C> m146480b() {
            return this.f134934c;
        }

        @NotNull
        /* renamed from: c */
        public final Map<C36119s, C> m146481c() {
            return this.f134933b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$b */
    public static final class C36092b implements InterfaceC36116p.d {

        /* renamed from: a */
        public final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> f134935a;

        /* renamed from: b */
        public final /* synthetic */ HashMap<C36119s, List<A>> f134936b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC36116p f134937c;

        /* renamed from: d */
        public final /* synthetic */ HashMap<C36119s, C> f134938d;

        /* renamed from: e */
        public final /* synthetic */ HashMap<C36119s, C> f134939e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$b$a */
        public final class a extends b implements InterfaceC36116p.e {

            /* renamed from: d */
            public final /* synthetic */ C36092b f134940d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull C36092b c36092b, C36119s signature) {
                super(c36092b, signature);
                C35645f0.m144276p(signature, "signature");
                this.f134940d = c36092b;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.e
            @Nullable
            /* renamed from: b */
            public InterfaceC36116p.a mo146484b(int i11, @NotNull C36202b classId, @NotNull InterfaceC35957t0 source) {
                C35645f0.m144276p(classId, "classId");
                C35645f0.m144276p(source, "source");
                C36119s c36119sM146668e = C36119s.f135049b.m146668e(m146487d(), i11);
                List<A> arrayList = this.f134940d.f134936b.get(c36119sM146668e);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f134940d.f134936b.put(c36119sM146668e, arrayList);
                }
                return this.f134940d.f134935a.m146509x(classId, source, arrayList);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$b$b */
        public class b implements InterfaceC36116p.c {

            /* renamed from: a */
            @NotNull
            public final C36119s f134941a;

            /* renamed from: b */
            @NotNull
            public final ArrayList<A> f134942b;

            /* renamed from: c */
            public final /* synthetic */ C36092b f134943c;

            public b(@NotNull C36092b c36092b, C36119s signature) {
                C35645f0.m144276p(signature, "signature");
                this.f134943c = c36092b;
                this.f134941a = signature;
                this.f134942b = new ArrayList<>();
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
            /* renamed from: a */
            public void mo146485a() {
                if (this.f134942b.isEmpty()) {
                    return;
                }
                this.f134943c.f134936b.put(this.f134941a, this.f134942b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
            @Nullable
            /* renamed from: c */
            public InterfaceC36116p.a mo146486c(@NotNull C36202b classId, @NotNull InterfaceC35957t0 source) {
                C35645f0.m144276p(classId, "classId");
                C35645f0.m144276p(source, "source");
                return this.f134943c.f134935a.m146509x(classId, source, this.f134942b);
            }

            @NotNull
            /* renamed from: d */
            public final C36119s m146487d() {
                return this.f134941a;
            }
        }

        public C36092b(AbstractBinaryClassAnnotationAndConstantLoader<A, C> abstractBinaryClassAnnotationAndConstantLoader, HashMap<C36119s, List<A>> map, InterfaceC36116p interfaceC36116p, HashMap<C36119s, C> map2, HashMap<C36119s, C> map3) {
            this.f134935a = abstractBinaryClassAnnotationAndConstantLoader;
            this.f134936b = map;
            this.f134937c = interfaceC36116p;
            this.f134938d = map2;
            this.f134939e = map3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.d
        @Nullable
        /* renamed from: a */
        public InterfaceC36116p.e mo146482a(@NotNull C36206f name, @NotNull String desc) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(desc, "desc");
            C36119s.a aVar = C36119s.f135049b;
            String strM147338b = name.m147338b();
            C35645f0.m144275o(strM147338b, "name.asString()");
            return new a(this, aVar.m146667d(strM147338b, desc));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.d
        @Nullable
        /* renamed from: b */
        public InterfaceC36116p.c mo146483b(@NotNull C36206f name, @NotNull String desc, @Nullable Object obj) {
            C cMo146473F;
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(desc, "desc");
            C36119s.a aVar = C36119s.f135049b;
            String strM147338b = name.m147338b();
            C35645f0.m144275o(strM147338b, "name.asString()");
            C36119s c36119sM146664a = aVar.m146664a(strM147338b, desc);
            if (obj != null && (cMo146473F = this.f134935a.mo146473F(desc, obj)) != null) {
                this.f134939e.put(c36119sM146664a, cMo146473F);
            }
            return new b(this, c36119sM146664a);
        }
    }

    @Nullable
    /* renamed from: F */
    public abstract C mo146473F(@NotNull String str, @NotNull Object obj);

    @Nullable
    /* renamed from: H */
    public abstract C mo146475H(@NotNull C c11);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBinaryClassAnnotationAndConstantLoader(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC36114n kotlinClassFinder) {
        super(kotlinClassFinder);
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        this.f134931b = storageManager.mo148552a(new InterfaceC39210l<InterfaceC36116p, C36091a<? extends A, ? extends C>>(this) { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$storage$1
            final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final AbstractBinaryClassAnnotationAndConstantLoader.C36091a<A, C> invoke(@NotNull InterfaceC36116p kotlinClass) {
                C35645f0.m144276p(kotlinClass, "kotlinClass");
                return this.this$0.m146472E(kotlinClass);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @NotNull
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C36091a<A, C> mo146478p(@NotNull InterfaceC36116p binaryClass) {
        C35645f0.m144276p(binaryClass, "binaryClass");
        return this.f134931b.invoke(binaryClass);
    }

    /* renamed from: D */
    public final boolean m146471D(@NotNull C36202b annotationClassId, @NotNull Map<C36206f, ? extends AbstractC36283g<?>> arguments) {
        C35645f0.m144276p(annotationClassId, "annotationClassId");
        C35645f0.m144276p(arguments, "arguments");
        if (!C35645f0.m144267g(annotationClassId, C41877a.f151980a.m169321a())) {
            return false;
        }
        AbstractC36283g<?> abstractC36283g = arguments.get(C36206f.m147335h("value"));
        C36291o c36291o = abstractC36283g instanceof C36291o ? (C36291o) abstractC36283g : null;
        if (c36291o == null) {
            return false;
        }
        C36291o.b bVarMo148049b = c36291o.mo148049b();
        C36291o.b.C42264b c42264b = bVarMo148049b instanceof C36291o.b.C42264b ? (C36291o.b.C42264b) bVarMo148049b : null;
        if (c42264b == null) {
            return false;
        }
        return m146507v(c42264b.m148062b());
    }

    /* renamed from: E */
    public final C36091a<A, C> m146472E(InterfaceC36116p interfaceC36116p) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        interfaceC36116p.mo132032a(new C36092b(this, map, interfaceC36116p, map3, map2), m146503q(interfaceC36116p));
        return new C36091a<>(map, map2, map3);
    }

    /* renamed from: G */
    public final C m146474G(AbstractC36382t abstractC36382t, ProtoBuf.Property property, AnnotatedCallableKind annotatedCallableKind, AbstractC36466d0 abstractC36466d0, InterfaceC39214p<? super C36091a<? extends A, ? extends C>, ? super C36119s, ? extends C> interfaceC39214p) {
        C cInvoke;
        InterfaceC36116p interfaceC36116pM146502o = m146502o(abstractC36382t, m146506u(abstractC36382t, true, true, C35271b.f133204A.mo140383d(property.getFlags()), C37678i.m154775f(property)));
        if (interfaceC36116pM146502o == null) {
            return null;
        }
        C36119s c36119sM146504r = m146504r(property, abstractC36382t.m148531b(), abstractC36382t.m148533d(), annotatedCallableKind, interfaceC36116pM146502o.mo132033b().m146579d().m140376d(DeserializedDescriptorResolver.f134948b.m146526a()));
        if (c36119sM146504r == null || (cInvoke = interfaceC39214p.invoke(this.f134931b.invoke(interfaceC36116pM146502o), c36119sM146504r)) == null) {
            return null;
        }
        return C35805j.m145260d(abstractC36466d0) ? mo146475H(cInvoke) : cInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36334a
    @Nullable
    /* renamed from: d */
    public C mo146476d(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto, @NotNull AbstractC36466d0 expectedType) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(expectedType, "expectedType");
        return m146474G(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, new InterfaceC39214p<C36091a<? extends A, ? extends C>, C36119s, C>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadPropertyConstant$1
            @Override // q50.InterfaceC39214p
            @Nullable
            public final C invoke(@NotNull AbstractBinaryClassAnnotationAndConstantLoader.C36091a<? extends A, ? extends C> loadConstantFromProperty, @NotNull C36119s it) {
                C35645f0.m144276p(loadConstantFromProperty, "$this$loadConstantFromProperty");
                C35645f0.m144276p(it, "it");
                return loadConstantFromProperty.m146481c().get(it);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36334a
    @Nullable
    /* renamed from: h */
    public C mo146477h(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto, @NotNull AbstractC36466d0 expectedType) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(expectedType, "expectedType");
        return m146474G(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, new InterfaceC39214p<C36091a<? extends A, ? extends C>, C36119s, C>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationDefaultValue$1
            @Override // q50.InterfaceC39214p
            @Nullable
            public final C invoke(@NotNull AbstractBinaryClassAnnotationAndConstantLoader.C36091a<? extends A, ? extends C> loadConstantFromProperty, @NotNull C36119s it) {
                C35645f0.m144276p(loadConstantFromProperty, "$this$loadConstantFromProperty");
                C35645f0.m144276p(it, "it");
                return loadConstantFromProperty.m146480b().get(it);
            }
        });
    }
}
