package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36079f;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,213:1\n1#2:214\n1#2:220\n1#2:225\n1#2:247\n1747#3,3:215\n288#3,2:221\n1611#3:223\n1855#3:224\n1856#3:226\n1612#3:227\n1747#3,3:228\n1789#3,3:231\n1789#3,3:234\n1603#3,9:237\n1855#3:246\n1856#3:248\n1612#3:249\n73#4,2:218\n361#5,7:250\n*S KotlinDebug\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n*L\n40#1:220\n81#1:225\n162#1:247\n30#1:215,3\n79#1:221,2\n81#1:223\n81#1:224\n81#1:226\n81#1:227\n88#1:228,3\n124#1:231,3\n136#1:234,3\n162#1:237,9\n162#1:246\n162#1:248\n162#1:249\n40#1:218,2\n208#1:250,7\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {

    /* renamed from: c */
    @NotNull
    public static final C35971a f134549c = new C35971a(null);

    /* renamed from: d */
    @NotNull
    public static final Map<String, AnnotationQualifierApplicabilityType> f134550d;

    /* renamed from: a */
    @NotNull
    public final JavaTypeEnhancementState f134551a;

    /* renamed from: b */
    @NotNull
    public final ConcurrentHashMap<Object, TAnnotation> f134552b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver$a */
    public static final class C35971a {
        public /* synthetic */ C35971a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35971a() {
        }
    }

    @NotNull
    /* renamed from: b */
    public abstract Iterable<String> mo145864b(@NotNull TAnnotation tannotation, boolean z11);

    @Nullable
    /* renamed from: i */
    public abstract C36203c mo145871i(@NotNull TAnnotation tannotation);

    @NotNull
    /* renamed from: j */
    public abstract Object mo145872j(@NotNull TAnnotation tannotation);

    @NotNull
    /* renamed from: k */
    public abstract Iterable<TAnnotation> mo145873k(@NotNull TAnnotation tannotation);

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String javaTarget = annotationQualifierApplicabilityType.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, annotationQualifierApplicabilityType);
            }
        }
        f134550d = linkedHashMap;
    }

    public AbstractAnnotationTypeQualifierResolver(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        C35645f0.m144276p(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f134551a = javaTypeEnhancementState;
        this.f134552b = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final Set<AnnotationQualifierApplicabilityType> m145863a(Set<? extends AnnotationQualifierApplicabilityType> set) {
        return set.contains(AnnotationQualifierApplicabilityType.TYPE_USE) ? C35427w1.m143451C(C35427w1.m143457y(C35340a0.m142313wz(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    @Nullable
    /* renamed from: c */
    public final C36040r m145865c(@Nullable C36040r c36040r, @NotNull Iterable<? extends TAnnotation> annotations) {
        EnumMap<AnnotationQualifierApplicabilityType, C36006l> enumMapM146326b;
        C35645f0.m144276p(annotations, "annotations");
        if (!this.f134551a.m145897b()) {
            ArrayList<C36006l> arrayList = new ArrayList();
            Iterator<? extends TAnnotation> it = annotations.iterator();
            while (it.hasNext()) {
                C36006l c36006lM145866d = m145866d(it.next());
                if (c36006lM145866d != null) {
                    arrayList.add(c36006lM145866d);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = (c36040r == null || (enumMapM146326b = c36040r.m146326b()) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap((EnumMap) enumMapM146326b);
                boolean z11 = false;
                for (C36006l c36006l : arrayList) {
                    Iterator<AnnotationQualifierApplicabilityType> it2 = c36006l.m146027e().iterator();
                    while (it2.hasNext()) {
                        enumMap.put((EnumMap) it2.next(), (AnnotationQualifierApplicabilityType) c36006l);
                        z11 = true;
                    }
                }
                if (z11) {
                    return new C36040r(enumMap);
                }
            }
        }
        return c36040r;
    }

    @Nullable
    /* renamed from: e */
    public final MutabilityQualifier m145867e(@NotNull Iterable<? extends TAnnotation> annotations) {
        MutabilityQualifier mutabilityQualifier;
        C35645f0.m144276p(annotations, "annotations");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        MutabilityQualifier mutabilityQualifier2 = null;
        while (it.hasNext()) {
            C36203c c36203cMo145871i = mo145871i(it.next());
            if (C36087u.m146457p().contains(c36203cMo145871i)) {
                mutabilityQualifier = MutabilityQualifier.READ_ONLY;
            } else if (C36087u.m146454m().contains(c36203cMo145871i)) {
                mutabilityQualifier = MutabilityQualifier.MUTABLE;
            } else {
                continue;
            }
            if (mutabilityQualifier2 != null && mutabilityQualifier2 != mutabilityQualifier) {
                return null;
            }
            mutabilityQualifier2 = mutabilityQualifier;
        }
        return mutabilityQualifier2;
    }

    @Nullable
    /* renamed from: f */
    public final C36079f m145868f(@NotNull Iterable<? extends TAnnotation> annotations, @NotNull InterfaceC39210l<? super TAnnotation, Boolean> forceWarning) {
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(forceWarning, "forceWarning");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        C36079f c36079f = null;
        while (it.hasNext()) {
            C36079f c36079fM145869g = m145869g(it.next(), forceWarning);
            if (c36079f != null) {
                if (c36079fM145869g != null && !C35645f0.m144267g(c36079fM145869g, c36079f) && (!c36079fM145869g.m146411d() || c36079f.m146411d())) {
                    if (c36079fM145869g.m146411d() || !c36079f.m146411d()) {
                        return null;
                    }
                }
            }
            c36079f = c36079fM145869g;
        }
        return c36079f;
    }

    /* renamed from: m */
    public final boolean m145875m(@NotNull TAnnotation annotation) {
        C35645f0.m144276p(annotation, "annotation");
        TAnnotation tannotationM145870h = m145870h(annotation, C35803h.a.f134030H);
        if (tannotationM145870h == null) {
            return false;
        }
        Iterable<String> iterableMo145864b = mo145864b(tannotationM145870h, false);
        if ((iterableMo145864b instanceof Collection) && ((Collection) iterableMo145864b).isEmpty()) {
            return false;
        }
        Iterator<String> it = iterableMo145864b.iterator();
        while (it.hasNext()) {
            if (C35645f0.m144267g(it.next(), KotlinTarget.TYPE.name())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public final ReportLevel m145879q(TAnnotation tannotation) {
        Iterable<String> iterableMo145864b;
        String str;
        ReportLevel reportLevel = this.f134551a.m145899d().m145903c().get(mo145871i(tannotation));
        if (reportLevel != null) {
            return reportLevel;
        }
        TAnnotation tannotationM145870h = m145870h(tannotation, C35981a.m145941d());
        if (tannotationM145870h == null || (iterableMo145864b = mo145864b(tannotationM145870h, false)) == null || (str = (String) C35411r0.m143200J2(iterableMo145864b)) == null) {
            return null;
        }
        ReportLevel reportLevelM145902b = this.f134551a.m145899d().m145902b();
        if (reportLevelM145902b != null) {
            return reportLevelM145902b;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2137067054) {
            if (iHashCode != -1838656823) {
                if (iHashCode == 2656902 && str.equals("WARN")) {
                    return ReportLevel.WARN;
                }
            } else if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
        } else if (str.equals("IGNORE")) {
            return ReportLevel.IGNORE;
        }
        return null;
    }

    /* renamed from: r */
    public final C36006l m145880r(TAnnotation tannotation) {
        C36006l c36006l;
        if (this.f134551a.m145897b() || (c36006l = C35981a.m145938a().get(mo145871i(tannotation))) == null) {
            return null;
        }
        ReportLevel reportLevelM145877o = m145877o(tannotation);
        if (reportLevelM145877o == ReportLevel.IGNORE) {
            reportLevelM145877o = null;
        }
        if (reportLevelM145877o == null) {
            return null;
        }
        return C36006l.m146023b(c36006l, C36079f.m146408b(c36006l.m146026d(), null, reportLevelM145877o.isWarning(), 1, null), null, false, 6, null);
    }

    @Nullable
    /* renamed from: s */
    public final TAnnotation m145881s(@NotNull TAnnotation annotation) {
        TAnnotation tannotationM145881s;
        C35645f0.m144276p(annotation, "annotation");
        if (this.f134551a.m145899d().m145904d()) {
            return null;
        }
        if (C35411r0.m143284a2(C35981a.m145939b(), mo145871i(annotation)) || m145874l(annotation, C35981a.m145943f())) {
            return annotation;
        }
        if (!m145874l(annotation, C35981a.m145944g())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f134552b;
        Object objMo145872j = mo145872j(annotation);
        TAnnotation tannotation = concurrentHashMap.get(objMo145872j);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = mo145873k(annotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                tannotationM145881s = null;
                break;
            }
            tannotationM145881s = m145881s(it.next());
            if (tannotationM145881s != null) {
                break;
            }
        }
        if (tannotationM145881s == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(objMo145872j, tannotationM145881s);
        return tannotationPutIfAbsent == null ? tannotationM145881s : tannotationPutIfAbsent;
    }

    /* renamed from: t */
    public final Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> m145882t(TAnnotation tannotation) {
        TAnnotation tannotationM145870h;
        TAnnotation next;
        if (this.f134551a.m145899d().m145904d() || (tannotationM145870h = m145870h(tannotation, C35981a.m145942e())) == null) {
            return null;
        }
        Iterator<TAnnotation> it = mo145873k(tannotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (m145881s(next) != null) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        Iterable<String> iterableMo145864b = mo145864b(tannotationM145870h, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it2 = iterableMo145864b.iterator();
        while (it2.hasNext()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = f134550d.get(it2.next());
            if (annotationQualifierApplicabilityType != null) {
                linkedHashSet.add(annotationQualifierApplicabilityType);
            }
        }
        return new Pair<>(next, m145863a(linkedHashSet));
    }

    /* renamed from: d */
    public final C36006l m145866d(TAnnotation tannotation) {
        C36079f c36079fM145869g;
        C36006l c36006lM145880r = m145880r(tannotation);
        if (c36006lM145880r != null) {
            return c36006lM145880r;
        }
        Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> pairM145882t = m145882t(tannotation);
        if (pairM145882t == null) {
            return null;
        }
        TAnnotation tannotationComponent1 = pairM145882t.component1();
        Set<AnnotationQualifierApplicabilityType> setComponent2 = pairM145882t.component2();
        ReportLevel reportLevelM145879q = m145879q(tannotation);
        if (reportLevelM145879q == null) {
            reportLevelM145879q = m145878p(tannotationComponent1);
        }
        if (reportLevelM145879q.isIgnore() || (c36079fM145869g = m145869g(tannotationComponent1, new InterfaceC39210l<TAnnotation, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver$extractDefaultQualifiers$nullabilityQualifier$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull TAnnotation extractNullability) {
                C35645f0.m144276p(extractNullability, "$this$extractNullability");
                return Boolean.FALSE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                return invoke((C35972xba7ba3d0<TAnnotation>) obj);
            }
        })) == null) {
            return null;
        }
        return new C36006l(C36079f.m146408b(c36079fM145869g, null, reportLevelM145879q.isWarning(), 1, null), setComponent2, false, 4, null);
    }

    /* renamed from: g */
    public final C36079f m145869g(TAnnotation tannotation, InterfaceC39210l<? super TAnnotation, Boolean> interfaceC39210l) {
        C36079f c36079fM145876n;
        C36079f c36079fM145876n2 = m145876n(tannotation, interfaceC39210l.invoke(tannotation).booleanValue());
        if (c36079fM145876n2 != null) {
            return c36079fM145876n2;
        }
        TAnnotation tannotationM145881s = m145881s(tannotation);
        if (tannotationM145881s == null) {
            return null;
        }
        ReportLevel reportLevelM145878p = m145878p(tannotation);
        if (reportLevelM145878p.isIgnore() || (c36079fM145876n = m145876n(tannotationM145881s, interfaceC39210l.invoke(tannotationM145881s).booleanValue())) == null) {
            return null;
        }
        return C36079f.m146408b(c36079fM145876n, null, reportLevelM145878p.isWarning(), 1, null);
    }

    /* renamed from: h */
    public final TAnnotation m145870h(TAnnotation tannotation, C36203c c36203c) {
        for (TAnnotation tannotation2 : mo145873k(tannotation)) {
            if (C35645f0.m144267g(mo145871i(tannotation2), c36203c)) {
                return tannotation2;
            }
        }
        return null;
    }

    /* renamed from: l */
    public final boolean m145874l(TAnnotation tannotation, C36203c c36203c) {
        Iterable<TAnnotation> iterableMo145873k = mo145873k(tannotation);
        if ((iterableMo145873k instanceof Collection) && ((Collection) iterableMo145873k).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableMo145873k.iterator();
        while (it.hasNext()) {
            if (C35645f0.m144267g(mo145871i(it.next()), c36203c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
    
        if (r7.equals("ALWAYS") != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        if (r7.equals("NEVER") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b3, code lost:
    
        if (r7.equals("MAYBE") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b6, code lost:
    
        r7 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C36079f m145876n(TAnnotation tannotation, boolean z11) {
        boolean zM144267g;
        boolean zM144267g2;
        NullabilityQualifier nullabilityQualifier;
        C36203c c36203cMo145871i = mo145871i(tannotation);
        if (c36203cMo145871i == null) {
            return null;
        }
        ReportLevel reportLevelInvoke = this.f134551a.m145898c().invoke(c36203cMo145871i);
        if (reportLevelInvoke.isIgnore()) {
            return null;
        }
        boolean z12 = false;
        if (C36087u.m146456o().contains(c36203cMo145871i)) {
            nullabilityQualifier = NullabilityQualifier.NULLABLE;
        } else if (C36087u.m146455n().contains(c36203cMo145871i)) {
            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        } else {
            if (C35645f0.m144267g(c36203cMo145871i, C36087u.m146451j())) {
                zM144267g = true;
            } else {
                zM144267g = C35645f0.m144267g(c36203cMo145871i, C36087u.m146448g());
            }
            if (zM144267g) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            } else {
                if (C35645f0.m144267g(c36203cMo145871i, C36087u.m146452k())) {
                    zM144267g2 = true;
                } else {
                    zM144267g2 = C35645f0.m144267g(c36203cMo145871i, C36087u.m146449h());
                }
                if (zM144267g2) {
                    nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                } else if (C35645f0.m144267g(c36203cMo145871i, C36087u.m146447f())) {
                    String str = (String) C35411r0.m143200J2(mo145864b(tannotation, false));
                    if (str != null) {
                        switch (str.hashCode()) {
                            case 73135176:
                                break;
                            case 74175084:
                                break;
                            case 433141802:
                                if (str.equals("UNKNOWN")) {
                                    nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                                    break;
                                }
                                break;
                            case 1933739535:
                                break;
                        }
                        return null;
                    }
                    nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                } else if (C35645f0.m144267g(c36203cMo145871i, C36087u.m146445d())) {
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                } else if (C35645f0.m144267g(c36203cMo145871i, C36087u.m146444c()) || C35645f0.m144267g(c36203cMo145871i, C36087u.m146442a())) {
                    nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                } else {
                    if (!C35645f0.m144267g(c36203cMo145871i, C36087u.m146443b())) {
                        return null;
                    }
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                }
            }
        }
        if (reportLevelInvoke.isWarning() || z11) {
            z12 = true;
        }
        return new C36079f(nullabilityQualifier, z12);
    }

    /* renamed from: o */
    public final ReportLevel m145877o(TAnnotation tannotation) {
        C36203c c36203cMo145871i = mo145871i(tannotation);
        if (c36203cMo145871i != null && C35981a.m145940c().containsKey(c36203cMo145871i)) {
            return this.f134551a.m145898c().invoke(c36203cMo145871i);
        }
        return m145878p(tannotation);
    }

    /* renamed from: p */
    public final ReportLevel m145878p(TAnnotation tannotation) {
        ReportLevel reportLevelM145879q = m145879q(tannotation);
        if (reportLevelM145879q != null) {
            return reportLevelM145879q;
        }
        return this.f134551a.m145899d().m145901a();
    }
}
