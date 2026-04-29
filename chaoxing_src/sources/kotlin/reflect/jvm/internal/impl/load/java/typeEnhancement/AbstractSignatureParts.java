package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C36006l;
import kotlin.reflect.jvm.internal.impl.load.java.C36040r;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import v60.InterfaceC40667e;
import v60.InterfaceC40669g;
import v60.InterfaceC40674l;
import v60.InterfaceC40675m;
import v60.InterfaceC40676n;
import v60.InterfaceC40678p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractSignatureParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1#2:229\n1#2:252\n1#2:275\n766#3:230\n857#3,2:231\n1726#3,3:233\n1747#3,3:236\n1747#3,3:239\n1603#3,9:242\n1855#3:251\n1856#3:253\n1612#3:254\n1726#3,3:255\n1549#3:258\n1620#3,3:259\n1747#3,3:262\n1603#3,9:265\n1855#3:274\n1856#3:276\n1612#3:277\n1855#3,2:278\n*S KotlinDebug\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n*L\n156#1:252\n182#1:275\n89#1:230\n89#1:231,2\n153#1:233,3\n155#1:236,3\n156#1:239,3\n156#1:242,9\n156#1:251\n156#1:253\n156#1:254\n159#1:255,3\n169#1:258\n169#1:259,3\n177#1:262,3\n182#1:265,9\n182#1:274\n182#1:276\n182#1:277\n195#1:278,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractSignatureParts<TAnnotation> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$a */
    public static final class C36043a {

        /* renamed from: a */
        @Nullable
        public final InterfaceC40669g f134866a;

        /* renamed from: b */
        @Nullable
        public final C36040r f134867b;

        /* renamed from: c */
        @Nullable
        public final InterfaceC40676n f134868c;

        @Nullable
        /* renamed from: a */
        public final C36040r m146362a() {
            return this.f134867b;
        }

        @Nullable
        /* renamed from: b */
        public final InterfaceC40669g m146363b() {
            return this.f134866a;
        }

        @Nullable
        /* renamed from: c */
        public final InterfaceC40676n m146364c() {
            return this.f134868c;
        }

        public C36043a(@Nullable InterfaceC40669g interfaceC40669g, @Nullable C36040r c36040r, @Nullable InterfaceC40676n interfaceC40676n) {
            this.f134866a = interfaceC40669g;
            this.f134867b = c36040r;
            this.f134868c = interfaceC40676n;
        }
    }

    /* renamed from: h */
    public abstract boolean mo146343h(@NotNull TAnnotation tannotation, @Nullable InterfaceC40669g interfaceC40669g);

    @NotNull
    /* renamed from: i */
    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> mo146344i();

    @NotNull
    /* renamed from: j */
    public abstract Iterable<TAnnotation> mo146345j(@NotNull InterfaceC40669g interfaceC40669g);

    @NotNull
    /* renamed from: l */
    public abstract Iterable<TAnnotation> mo146347l();

    @NotNull
    /* renamed from: m */
    public abstract AnnotationQualifierApplicabilityType mo146348m();

    @Nullable
    /* renamed from: n */
    public abstract C36040r mo146349n();

    /* renamed from: o */
    public abstract boolean mo146350o();

    /* renamed from: p */
    public abstract boolean mo146351p();

    @Nullable
    /* renamed from: q */
    public abstract InterfaceC40669g mo146352q(@NotNull InterfaceC40669g interfaceC40669g);

    /* renamed from: r */
    public boolean m146353r() {
        return false;
    }

    @Nullable
    /* renamed from: s */
    public abstract C36204d mo146354s(@NotNull InterfaceC40669g interfaceC40669g);

    /* renamed from: u */
    public abstract boolean mo146356u();

    @NotNull
    /* renamed from: v */
    public abstract InterfaceC40678p mo146357v();

    /* renamed from: w */
    public abstract boolean mo146358w(@NotNull InterfaceC40669g interfaceC40669g);

    /* renamed from: x */
    public abstract boolean mo146359x();

    /* renamed from: y */
    public abstract boolean mo146360y(@NotNull InterfaceC40669g interfaceC40669g, @NotNull InterfaceC40669g interfaceC40669g2);

    /* renamed from: z */
    public abstract boolean mo146361z(@NotNull InterfaceC40676n interfaceC40676n);

    /* renamed from: A */
    public boolean mo146334A(@NotNull InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return false;
    }

    /* renamed from: B */
    public final C36079f m146335B(C36079f c36079f, C36079f c36079f2) {
        return c36079f == null ? c36079f2 : (c36079f2 != null && ((c36079f.m146411d() && !c36079f2.m146411d()) || ((c36079f.m146411d() || !c36079f2.m146411d()) && (c36079f.m146410c().compareTo(c36079f2.m146410c()) < 0 || c36079f.m146410c().compareTo(c36079f2.m146410c()) <= 0)))) ? c36079f2 : c36079f;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC39210l<Integer, C36077d> m146337b(@NotNull InterfaceC40669g interfaceC40669g, @NotNull Iterable<? extends InterfaceC40669g> overrides, @Nullable final C36084k c36084k, boolean z11) {
        int size;
        InterfaceC40669g interfaceC40669gM146363b;
        C35645f0.m144276p(interfaceC40669g, "<this>");
        C35645f0.m144276p(overrides, "overrides");
        List<C36043a> listM146336C = m146336C(interfaceC40669g);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(overrides, 10));
        Iterator<? extends InterfaceC40669g> it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(m146336C(it.next()));
        }
        if (m146353r()) {
            size = 1;
            break;
        }
        if (mo146359x() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
            Iterator<? extends InterfaceC40669g> it2 = overrides.iterator();
            while (it2.hasNext()) {
                if (!mo146360y(interfaceC40669g, it2.next())) {
                    size = 1;
                    break;
                }
            }
        }
        size = listM146336C.size();
        final C36077d[] c36077dArr = new C36077d[size];
        int i11 = 0;
        while (i11 < size) {
            C36077d c36077dM146340e = m146340e(listM146336C.get(i11));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C36043a c36043a = (C36043a) C35411r0.m143290b3((List) it3.next(), i11);
                C36077d c36077dM146339d = (c36043a == null || (interfaceC40669gM146363b = c36043a.m146363b()) == null) ? null : m146339d(interfaceC40669gM146363b);
                if (c36077dM146339d != null) {
                    arrayList2.add(c36077dM146339d);
                }
            }
            c36077dArr[i11] = C36086m.m146437a(c36077dM146340e, arrayList2, i11 == 0 && mo146359x(), i11 == 0 && mo146350o(), z11);
            i11++;
        }
        return new InterfaceC39210l<Integer, C36077d>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$computeIndexedQualifiers$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C36077d invoke(Integer num) {
                return invoke(num.intValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            public final C36077d invoke(int i12) {
                Map<Integer, C36077d> mapM146427a;
                C36077d c36077d;
                C36084k c36084k2 = c36084k;
                if (c36084k2 != null && (mapM146427a = c36084k2.m146427a()) != null && (c36077d = mapM146427a.get(Integer.valueOf(i12))) != null) {
                    return c36077d;
                }
                C36077d[] c36077dArr2 = c36077dArr;
                return (i12 < 0 || i12 > C35340a0.m140913Fe(c36077dArr2)) ? C36077d.f134883e.m146397a() : c36077dArr2[i12];
            }
        };
    }

    /* renamed from: f */
    public final <T> List<T> m146341f(T t11, InterfaceC39210l<? super T, ? extends Iterable<? extends T>> interfaceC39210l) {
        ArrayList arrayList = new ArrayList(1);
        m146342g(t11, arrayList, interfaceC39210l);
        return arrayList;
    }

    /* renamed from: C */
    public final List<C36043a> m146336C(InterfaceC40669g interfaceC40669g) {
        final InterfaceC40678p interfaceC40678pMo146357v = mo146357v();
        return m146341f(new C36043a(interfaceC40669g, m146338c(interfaceC40669g, mo146349n()), null), new InterfaceC39210l<C36043a, Iterable<? extends C36043a>>(this) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$toIndexed$1$1
            final /* synthetic */ AbstractSignatureParts<TAnnotation> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final Iterable<AbstractSignatureParts.C36043a> invoke(@NotNull AbstractSignatureParts.C36043a it) {
                InterfaceC40675m interfaceC40675mMo148170M;
                List<InterfaceC40676n> listMo148191d0;
                AbstractSignatureParts.C36043a c36043a;
                InterfaceC40667e interfaceC40667eMo148174Q;
                C35645f0.m144276p(it, "it");
                if (this.this$0.mo146356u()) {
                    InterfaceC40669g interfaceC40669gM146363b = it.m146363b();
                    if (((interfaceC40669gM146363b == null || (interfaceC40667eMo148174Q = interfaceC40678pMo146357v.mo148174Q(interfaceC40669gM146363b)) == null) ? null : interfaceC40678pMo146357v.mo148181X(interfaceC40667eMo148174Q)) != null) {
                        return null;
                    }
                }
                InterfaceC40669g interfaceC40669gM146363b2 = it.m146363b();
                if (interfaceC40669gM146363b2 == null || (interfaceC40675mMo148170M = interfaceC40678pMo146357v.mo148170M(interfaceC40669gM146363b2)) == null || (listMo148191d0 = interfaceC40678pMo146357v.mo148191d0(interfaceC40675mMo148170M)) == null) {
                    return null;
                }
                List<InterfaceC40676n> list = listMo148191d0;
                List<InterfaceC40674l> listMo148168K = interfaceC40678pMo146357v.mo148168K(it.m146363b());
                InterfaceC40678p interfaceC40678p = interfaceC40678pMo146357v;
                AbstractSignatureParts<TAnnotation> abstractSignatureParts = this.this$0;
                Iterator<T> it2 = list.iterator();
                Iterator<T> it3 = listMo148168K.iterator();
                ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(list, 10), C35384i0.m142570d0(listMo148168K, 10)));
                while (it2.hasNext() && it3.hasNext()) {
                    Object next = it2.next();
                    InterfaceC40674l interfaceC40674l = (InterfaceC40674l) it3.next();
                    InterfaceC40676n interfaceC40676n = (InterfaceC40676n) next;
                    if (interfaceC40678p.mo148215p0(interfaceC40674l)) {
                        c36043a = new AbstractSignatureParts.C36043a(null, it.m146362a(), interfaceC40676n);
                    } else {
                        InterfaceC40669g interfaceC40669gMo148198h = interfaceC40678p.mo148198h(interfaceC40674l);
                        c36043a = new AbstractSignatureParts.C36043a(interfaceC40669gMo148198h, abstractSignatureParts.m146338c(interfaceC40669gMo148198h, it.m146362a()), interfaceC40676n);
                    }
                    arrayList.add(c36043a);
                }
                return arrayList;
            }
        });
    }

    /* renamed from: c */
    public final C36040r m146338c(InterfaceC40669g interfaceC40669g, C36040r c36040r) {
        return mo146344i().m145865c(c36040r, mo146345j(interfaceC40669g));
    }

    /* renamed from: d */
    public final C36077d m146339d(InterfaceC40669g interfaceC40669g) {
        NullabilityQualifier nullabilityQualifierM146355t;
        boolean z11;
        NullabilityQualifier nullabilityQualifierM146355t2 = m146355t(interfaceC40669g);
        MutabilityQualifier mutabilityQualifier = null;
        if (nullabilityQualifierM146355t2 == null) {
            InterfaceC40669g interfaceC40669gMo146352q = mo146352q(interfaceC40669g);
            if (interfaceC40669gMo146352q != null) {
                nullabilityQualifierM146355t = m146355t(interfaceC40669gMo146352q);
            } else {
                nullabilityQualifierM146355t = null;
            }
        } else {
            nullabilityQualifierM146355t = nullabilityQualifierM146355t2;
        }
        InterfaceC40678p interfaceC40678pMo146357v = mo146357v();
        C35818c c35818c = C35818c.f134143a;
        if (c35818c.m145319l(mo146354s(interfaceC40678pMo146357v.mo148230x(interfaceC40669g)))) {
            mutabilityQualifier = MutabilityQualifier.READ_ONLY;
        } else if (c35818c.m145318k(mo146354s(interfaceC40678pMo146357v.mo148197g0(interfaceC40669g)))) {
            mutabilityQualifier = MutabilityQualifier.MUTABLE;
        }
        boolean z12 = true;
        if (!mo146357v().mo148172O(interfaceC40669g) && !mo146334A(interfaceC40669g)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (nullabilityQualifierM146355t == nullabilityQualifierM146355t2) {
            z12 = false;
        }
        return new C36077d(nullabilityQualifierM146355t, mutabilityQualifier, z11, z12);
    }

    /* renamed from: e */
    public final C36077d m146340e(final C36043a c36043a) {
        boolean z11;
        List listM142535J;
        InterfaceC40676n interfaceC40676nMo148158E;
        boolean z12;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityTypeMo146348m;
        C36006l c36006lM146325a;
        C36079f c36079fM146346k;
        C36079f c36079fM146026d;
        NullabilityQualifier nullabilityQualifierM146410c;
        boolean z13;
        C36079f c36079fM146346k2;
        InterfaceC40669g interfaceC40669gM146363b;
        InterfaceC40675m interfaceC40675mMo148170M;
        TypeVariance typeVarianceMo148154C;
        NullabilityQualifier nullabilityQualifierM146410c2 = null;
        if (c36043a.m146363b() == null) {
            InterfaceC40678p interfaceC40678pMo146357v = mo146357v();
            InterfaceC40676n interfaceC40676nM146364c = c36043a.m146364c();
            if (interfaceC40676nM146364c != null) {
                typeVarianceMo148154C = interfaceC40678pMo146357v.mo148154C(interfaceC40676nM146364c);
            } else {
                typeVarianceMo148154C = null;
            }
            if (typeVarianceMo148154C == TypeVariance.IN) {
                return C36077d.f134883e.m146397a();
            }
        }
        boolean z14 = false;
        if (c36043a.m146364c() == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        InterfaceC40669g interfaceC40669gM146363b2 = c36043a.m146363b();
        if (interfaceC40669gM146363b2 == null || (listM142535J = mo146345j(interfaceC40669gM146363b2)) == null) {
            listM142535J = C35381h0.m142535J();
        }
        InterfaceC40678p interfaceC40678pMo146357v2 = mo146357v();
        InterfaceC40669g interfaceC40669gM146363b3 = c36043a.m146363b();
        if (interfaceC40669gM146363b3 != null && (interfaceC40675mMo148170M = interfaceC40678pMo146357v2.mo148170M(interfaceC40669gM146363b3)) != null) {
            interfaceC40676nMo148158E = interfaceC40678pMo146357v2.mo148158E(interfaceC40675mMo148170M);
        } else {
            interfaceC40676nMo148158E = null;
        }
        if (mo146348m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z11) {
            if (!z12 && mo146351p() && (interfaceC40669gM146363b = c36043a.m146363b()) != null && mo146358w(interfaceC40669gM146363b)) {
                Iterable<TAnnotation> iterableMo146347l = mo146347l();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : iterableMo146347l) {
                    if (!mo146344i().m145875m(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                listM142535J = C35411r0.m143197I4(arrayList, listM142535J);
            } else {
                listM142535J = C35411r0.m143177E4(mo146347l(), listM142535J);
            }
        }
        MutabilityQualifier mutabilityQualifierM145867e = mo146344i().m145867e(listM142535J);
        C36079f c36079fM145868f = mo146344i().m145868f(listM142535J, new InterfaceC39210l<TAnnotation, Boolean>(this) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$extractQualifiersFromAnnotations$annotationsNullability$1
            final /* synthetic */ AbstractSignatureParts<TAnnotation> this$0;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull TAnnotation extractNullability) {
                C35645f0.m144276p(extractNullability, "$this$extractNullability");
                return Boolean.valueOf(this.this$0.mo146343h(extractNullability, c36043a.m146363b()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                return invoke((C36044xf9ff8566<TAnnotation>) obj);
            }
        });
        if (c36079fM145868f != null) {
            NullabilityQualifier nullabilityQualifierM146410c3 = c36079fM145868f.m146410c();
            if (c36079fM145868f.m146410c() == NullabilityQualifier.NOT_NULL && interfaceC40676nMo148158E != null) {
                z14 = true;
            }
            return new C36077d(nullabilityQualifierM146410c3, mutabilityQualifierM145867e, z14, c36079fM145868f.m146411d());
        }
        if (!z11 && !z12) {
            annotationQualifierApplicabilityTypeMo146348m = AnnotationQualifierApplicabilityType.TYPE_USE;
        } else {
            annotationQualifierApplicabilityTypeMo146348m = mo146348m();
        }
        C36040r c36040rM146362a = c36043a.m146362a();
        if (c36040rM146362a != null) {
            c36006lM146325a = c36040rM146362a.m146325a(annotationQualifierApplicabilityTypeMo146348m);
        } else {
            c36006lM146325a = null;
        }
        if (interfaceC40676nMo148158E != null) {
            c36079fM146346k = m146346k(interfaceC40676nMo148158E);
        } else {
            c36079fM146346k = null;
        }
        if (c36079fM146346k == null || (c36079fM146026d = C36079f.m146408b(c36079fM146346k, NullabilityQualifier.NOT_NULL, false, 2, null)) == null) {
            if (c36006lM146325a != null) {
                c36079fM146026d = c36006lM146325a.m146026d();
            } else {
                c36079fM146026d = null;
            }
        }
        if (c36079fM146346k != null) {
            nullabilityQualifierM146410c = c36079fM146346k.m146410c();
        } else {
            nullabilityQualifierM146410c = null;
        }
        if (nullabilityQualifierM146410c != NullabilityQualifier.NOT_NULL && (interfaceC40676nMo148158E == null || c36006lM146325a == null || !c36006lM146325a.m146025c())) {
            z13 = false;
        } else {
            z13 = true;
        }
        InterfaceC40676n interfaceC40676nM146364c2 = c36043a.m146364c();
        if (interfaceC40676nM146364c2 != null && (c36079fM146346k2 = m146346k(interfaceC40676nM146364c2)) != null) {
            if (c36079fM146346k2.m146410c() == NullabilityQualifier.NULLABLE) {
                c36079fM146346k2 = C36079f.m146408b(c36079fM146346k2, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
            }
        } else {
            c36079fM146346k2 = null;
        }
        C36079f c36079fM146335B = m146335B(c36079fM146346k2, c36079fM146026d);
        if (c36079fM146335B != null) {
            nullabilityQualifierM146410c2 = c36079fM146335B.m146410c();
        }
        if (c36079fM146335B != null && c36079fM146335B.m146411d()) {
            z14 = true;
        }
        return new C36077d(nullabilityQualifierM146410c2, mutabilityQualifierM145867e, z13, z14);
    }

    /* renamed from: g */
    public final <T> void m146342g(T t11, List<T> list, InterfaceC39210l<? super T, ? extends Iterable<? extends T>> interfaceC39210l) {
        list.add(t11);
        Iterable<? extends T> iterableInvoke = interfaceC39210l.invoke(t11);
        if (iterableInvoke != null) {
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                m146342g(it.next(), list, interfaceC39210l);
            }
        }
    }

    /* renamed from: k */
    public final C36079f m146346k(InterfaceC40676n interfaceC40676n) {
        List<InterfaceC40669g> arrayList;
        NullabilityQualifier nullabilityQualifier;
        boolean z11;
        InterfaceC40678p interfaceC40678pMo146357v = mo146357v();
        if (!mo146361z(interfaceC40676n)) {
            return null;
        }
        List<InterfaceC40669g> listMo148221s0 = interfaceC40678pMo146357v.mo148221s0(interfaceC40676n);
        List<InterfaceC40669g> list = listMo148221s0;
        boolean z12 = list instanceof Collection;
        if (!z12 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!interfaceC40678pMo146357v.mo148222t((InterfaceC40669g) it.next())) {
                    if (!z12 || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (m146355t((InterfaceC40669g) it2.next()) != null) {
                                arrayList = listMo148221s0;
                                break;
                            }
                        }
                    }
                    if (!z12 || !list.isEmpty()) {
                        Iterator<T> it3 = list.iterator();
                        while (it3.hasNext()) {
                            if (mo146352q((InterfaceC40669g) it3.next()) != null) {
                                arrayList = new ArrayList<>();
                                Iterator<T> it4 = list.iterator();
                                while (it4.hasNext()) {
                                    InterfaceC40669g interfaceC40669gMo146352q = mo146352q((InterfaceC40669g) it4.next());
                                    if (interfaceC40669gMo146352q != null) {
                                        arrayList.add(interfaceC40669gMo146352q);
                                    }
                                }
                                List<InterfaceC40669g> list2 = arrayList;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator<T> it5 = list2.iterator();
                                    while (it5.hasNext()) {
                                        if (!interfaceC40678pMo146357v.mo148208m((InterfaceC40669g) it5.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                } else {
                                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                }
                                if (arrayList != listMo148221s0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                return new C36079f(nullabilityQualifier, z11);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: t */
    public final NullabilityQualifier m146355t(InterfaceC40669g interfaceC40669g) {
        InterfaceC40678p interfaceC40678pMo146357v = mo146357v();
        if (interfaceC40678pMo146357v.mo148211n0(interfaceC40678pMo146357v.mo148230x(interfaceC40669g))) {
            return NullabilityQualifier.NULLABLE;
        }
        if (!interfaceC40678pMo146357v.mo148211n0(interfaceC40678pMo146357v.mo148197g0(interfaceC40669g))) {
            return NullabilityQualifier.NOT_NULL;
        }
        return null;
    }
}
