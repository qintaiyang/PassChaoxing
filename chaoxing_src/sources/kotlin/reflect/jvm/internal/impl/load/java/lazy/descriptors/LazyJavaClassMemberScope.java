package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import androidx.activity.C0264s;
import e60.C32734a;
import f60.InterfaceC32981b;
import h60.InterfaceC33567f;
import h60.InterfaceC33568g;
import h60.InterfaceC33572k;
import h60.InterfaceC33575n;
import h60.InterfaceC33578q;
import h60.InterfaceC33579r;
import h60.InterfaceC33584w;
import h60.InterfaceC33585x;
import h60.InterfaceC33586y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35875a0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35877b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35895m;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.C36035m;
import kotlin.reflect.jvm.internal.impl.load.java.C36036n;
import kotlin.reflect.jvm.internal.impl.load.java.C36041s;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.load.java.C36089w;
import kotlin.reflect.jvm.internal.impl.load.java.C36090x;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.components.C35984a;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35988e;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35993b;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35995d;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35996e;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35998g;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36009c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36031a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36032b;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaClassMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,890:1\n1446#2,5:891\n1747#2,2:897\n1747#2,3:899\n1749#2:902\n1603#2,9:903\n1855#2:912\n1856#2:914\n1612#2:915\n1747#2,3:916\n1549#2:919\n1620#2,3:920\n819#2:923\n847#2,2:924\n766#2:926\n857#2,2:927\n1747#2,3:929\n1747#2,3:932\n2624#2,3:935\n766#2:938\n857#2,2:939\n766#2:941\n857#2,2:942\n1549#2:944\n1620#2,3:945\n2624#2,3:948\n288#2,2:951\n1549#2:953\n1620#2,3:954\n1446#2,5:957\n2624#2,3:962\n1360#2:965\n1446#2,2:966\n1549#2:968\n1620#2,3:969\n1448#2,3:972\n1549#2:975\n1620#2,3:976\n3190#2,10:979\n1446#2,5:989\n1#3:896\n1#3:913\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n*L\n74#1:891,5\n160#1:897,2\n161#1:899,3\n160#1:902\n189#1:903,9\n189#1:912\n189#1:914\n189#1:915\n193#1:916,3\n199#1:919\n199#1:920,3\n202#1:923\n202#1:924,2\n211#1:926\n211#1:927,2\n216#1:929,3\n222#1:932,3\n322#1:935,3\n327#1:938\n327#1:939,2\n354#1:941\n354#1:942,2\n376#1:944\n376#1:945,3\n461#1:948,3\n470#1:951,2\n476#1:953\n476#1:954,3\n489#1:957,5\n495#1:962,3\n649#1:965\n649#1:966,2\n650#1:968\n650#1:969,3\n649#1:972,3\n698#1:975\n698#1:976,3\n749#1:979,10\n879#1:989,5\n189#1:913\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaClassMemberScope extends LazyJavaScope {

    /* renamed from: n */
    @NotNull
    public final InterfaceC35854d f134740n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC33568g f134741o;

    /* renamed from: p */
    public final boolean f134742p;

    /* renamed from: q */
    @NotNull
    public final InterfaceC36409h<List<InterfaceC35851c>> f134743q;

    /* renamed from: r */
    @NotNull
    public final InterfaceC36409h<Set<C36206f>> f134744r;

    /* renamed from: s */
    @NotNull
    public final InterfaceC36409h<Set<C36206f>> f134745s;

    /* renamed from: t */
    @NotNull
    public final InterfaceC36409h<Map<C36206f, InterfaceC33575n>> f134746t;

    /* renamed from: u */
    @NotNull
    public final InterfaceC36408g<C36206f, InterfaceC35854d> f134747u;

    public /* synthetic */ LazyJavaClassMemberScope(C36010d c36010d, InterfaceC35854d interfaceC35854d, InterfaceC33568g interfaceC33568g, boolean z11, LazyJavaClassMemberScope lazyJavaClassMemberScope, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36010d, interfaceC35854d, interfaceC33568g, z11, (i11 & 16) != 0 ? null : lazyJavaClassMemberScope);
    }

    /* renamed from: C0 */
    public final boolean m146134C0(InterfaceC35955s0 interfaceC35955s0, InterfaceC35962w interfaceC35962w) {
        String strM146672c = C36121u.m146672c(interfaceC35955s0, false, false, 2, null);
        InterfaceC35962w interfaceC35962wMo145348a = interfaceC35962w.mo145348a();
        C35645f0.m144275o(interfaceC35962wMo145348a, "builtinWithErasedParameters.original");
        return C35645f0.m144267g(strM146672c, C36121u.m146672c(interfaceC35962wMo145348a, false, false, 2, null)) && !m146170q0(interfaceC35955s0, interfaceC35962w);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassMemberScope(@NotNull final C36010d c11, @NotNull InterfaceC35854d ownerDescriptor, @NotNull InterfaceC33568g jClass, boolean z11, @Nullable LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        super(c11, lazyJavaClassMemberScope);
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(ownerDescriptor, "ownerDescriptor");
        C35645f0.m144276p(jClass, "jClass");
        this.f134740n = ownerDescriptor;
        this.f134741o = jClass;
        this.f134742p = z11;
        this.f134743q = c11.m146080e().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35851c>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$constructors$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection] */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35851c> invoke() {
                Collection<InterfaceC33572k> collectionMo135857f = this.this$0.f134741o.mo135857f();
                ArrayList arrayList = new ArrayList(collectionMo135857f.size());
                Iterator<InterfaceC33572k> it = collectionMo135857f.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.this$0.m146141H0(it.next()));
                }
                if (this.this$0.f134741o.mo135851E()) {
                    InterfaceC35851c interfaceC35851cM146157g0 = this.this$0.m146157g0();
                    String strM146672c = C36121u.m146672c(interfaceC35851cM146157g0, false, false, 2, null);
                    if (arrayList.isEmpty()) {
                        arrayList.add(interfaceC35851cM146157g0);
                        c11.m146076a().m146054h().mo145978c(this.this$0.f134741o, interfaceC35851cM146157g0);
                    } else {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (C35645f0.m144267g(C36121u.m146672c((InterfaceC35851c) it2.next(), false, false, 2, null), strM146672c)) {
                                break;
                            }
                        }
                        arrayList.add(interfaceC35851cM146157g0);
                        c11.m146076a().m146054h().mo145978c(this.this$0.f134741o, interfaceC35851cM146157g0);
                    }
                }
                C36010d c36010d = c11;
                c36010d.m146076a().m146069w().mo158889a(c36010d, this.this$0.mo146135D(), arrayList);
                SignatureEnhancement signatureEnhancementM146064r = c11.m146076a().m146064r();
                C36010d c36010d2 = c11;
                LazyJavaClassMemberScope lazyJavaClassMemberScope2 = this.this$0;
                boolean zIsEmpty = arrayList.isEmpty();
                ArrayList arrayListM142543R = arrayList;
                if (zIsEmpty) {
                    arrayListM142543R = C35381h0.m142543R(lazyJavaClassMemberScope2.m146156f0());
                }
                return C35411r0.m143288a6(signatureEnhancementM146064r.m146375g(c36010d2, arrayListM142543R));
            }
        });
        this.f134744r = c11.m146080e().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$nestedClassIndex$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Set<? extends C36206f> invoke() {
                return C35411r0.m143313f6(this.this$0.f134741o.mo135862s());
            }
        });
        this.f134745s = c11.m146080e().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$generatedNestedClassNames$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Set<? extends C36206f> invoke() {
                C36010d c36010d = c11;
                return C35411r0.m143313f6(c36010d.m146076a().m146069w().mo158895g(c36010d, this.mo146135D()));
            }
        });
        this.f134746t = c11.m146080e().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends InterfaceC33575n>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$enumEntryIndex$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Map<C36206f, ? extends InterfaceC33575n> invoke() {
                Collection<InterfaceC33575n> collectionMo135854J = this.this$0.f134741o.mo135854J();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionMo135854J) {
                    if (((InterfaceC33575n) obj).mo135875K()) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(arrayList, 10)), 16));
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((InterfaceC33575n) obj2).getName(), obj2);
                }
                return linkedHashMap;
            }
        });
        this.f134747u = c11.m146080e().mo148553b(new InterfaceC39210l<C36206f, InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$nestedClasses$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35854d invoke(@NotNull C36206f name) {
                C35645f0.m144276p(name, "name");
                if (((Set) this.this$0.f134744r.invoke()).contains(name)) {
                    InterfaceC36004j interfaceC36004jM146050d = c11.m146076a().m146050d();
                    C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(this.this$0.mo146135D());
                    C35645f0.m144273m(c36202bM148118k);
                    C36202b c36202bM147294d = c36202bM148118k.m147294d(name);
                    C35645f0.m144275o(c36202bM147294d, "ownerDescriptor.classId!…createNestedClassId(name)");
                    InterfaceC33568g interfaceC33568gMo132029b = interfaceC36004jM146050d.mo132029b(new InterfaceC36004j.a(c36202bM147294d, null, this.this$0.f134741o, 2, null));
                    if (interfaceC33568gMo132029b == null) {
                        return null;
                    }
                    C36010d c36010d = c11;
                    LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(c36010d, this.this$0.mo146135D(), interfaceC33568gMo132029b, null, 8, null);
                    c36010d.m146076a().m146051e().mo146022a(lazyJavaClassDescriptor);
                    return lazyJavaClassDescriptor;
                }
                if (!((Set) this.this$0.f134745s.invoke()).contains(name)) {
                    InterfaceC33575n interfaceC33575n = (InterfaceC33575n) ((Map) this.this$0.f134746t.invoke()).get(name);
                    if (interfaceC33575n == null) {
                        return null;
                    }
                    InterfaceC36414m interfaceC36414mM146080e = c11.m146080e();
                    final LazyJavaClassMemberScope lazyJavaClassMemberScope2 = this.this$0;
                    return C35895m.m145585H0(c11.m146080e(), this.this$0.mo146135D(), name, interfaceC36414mM146080e.mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$nestedClasses$1$enumMemberNames$1
                        {
                            super(0);
                        }

                        @Override // q50.InterfaceC39199a
                        @NotNull
                        public final Set<? extends C36206f> invoke() {
                            return C35427w1.m143451C(lazyJavaClassMemberScope2.mo145592b(), lazyJavaClassMemberScope2.mo145594d());
                        }
                    }), C36009c.m146075a(c11, interfaceC33575n), c11.m146076a().m146066t().mo132051a(interfaceC33575n));
                }
                C36010d c36010d2 = c11;
                LazyJavaClassMemberScope lazyJavaClassMemberScope3 = this.this$0;
                List<InterfaceC35854d> listM142515j = C35378g0.m142515j();
                c36010d2.m146076a().m146069w().mo158894f(c36010d2, lazyJavaClassMemberScope3.mo146135D(), name, listM142515j);
                List listM142507b = C35378g0.m142507b(listM142515j);
                int size = listM142507b.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (InterfaceC35854d) C35411r0.m143347m5(listM142507b);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + listM142507b).toString());
            }
        });
    }

    /* renamed from: l0 */
    public static /* synthetic */ C35996e m146130l0(LazyJavaClassMemberScope lazyJavaClassMemberScope, InterfaceC33579r interfaceC33579r, AbstractC36466d0 abstractC36466d0, Modality modality, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            abstractC36466d0 = null;
        }
        return lazyJavaClassMemberScope.m146161k0(interfaceC33579r, abstractC36466d0, modality);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35854d mo146135D() {
        return this.f134740n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: H */
    public boolean mo146140H(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        C35645f0.m144276p(javaMethodDescriptor, "<this>");
        if (this.f134741o.mo135861p()) {
            return false;
        }
        return m146136D0(javaMethodDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: I */
    public LazyJavaScope.C36017a mo146142I(@NotNull InterfaceC33579r method, @NotNull List<? extends InterfaceC35967y0> methodTypeParameters, @NotNull AbstractC36466d0 returnType, @NotNull List<? extends InterfaceC35850b1> valueParameters) {
        C35645f0.m144276p(method, "method");
        C35645f0.m144276p(methodTypeParameters, "methodTypeParameters");
        C35645f0.m144276p(returnType, "returnType");
        C35645f0.m144276p(valueParameters, "valueParameters");
        InterfaceC35988e.b bVarMo145983b = m146218x().m146076a().m146065s().mo145983b(method, mo146135D(), returnType, null, valueParameters, methodTypeParameters);
        C35645f0.m144275o(bVarMo145983b, "c.components.signaturePr…dTypeParameters\n        )");
        AbstractC36466d0 abstractC36466d0M145988d = bVarMo145983b.m145988d();
        C35645f0.m144275o(abstractC36466d0M145988d, "propagated.returnType");
        AbstractC36466d0 abstractC36466d0M145987c = bVarMo145983b.m145987c();
        List<InterfaceC35850b1> listM145990f = bVarMo145983b.m145990f();
        C35645f0.m144275o(listM145990f, "propagated.valueParameters");
        List<InterfaceC35967y0> listM145989e = bVarMo145983b.m145989e();
        C35645f0.m144275o(listM145989e, "propagated.typeParameters");
        boolean zM145991g = bVarMo145983b.m145991g();
        List<String> listM145986b = bVarMo145983b.m145986b();
        C35645f0.m144275o(listM145986b, "propagated.errors");
        return new LazyJavaScope.C36017a(abstractC36466d0M145988d, abstractC36466d0M145987c, listM145990f, listM145989e, zM145991g, listM145986b);
    }

    /* renamed from: I0 */
    public final JavaMethodDescriptor m146143I0(InterfaceC33584w interfaceC33584w) {
        JavaMethodDescriptor javaMethodDescriptorM145996l1 = JavaMethodDescriptor.m145996l1(mo146135D(), C36009c.m146075a(m146218x(), interfaceC33584w), interfaceC33584w.getName(), m146218x().m146076a().m146066t().mo132051a(interfaceC33584w), true);
        C35645f0.m144275o(javaMethodDescriptorM145996l1, "createJavaMethod(\n      …omponent), true\n        )");
        javaMethodDescriptorM145996l1.mo145535k1(null, mo146131A(), C35381h0.m142535J(), C35381h0.m142535J(), C35381h0.m142535J(), m146218x().m146082g().m146258o(interfaceC33584w.getType(), C36032b.m146294b(TypeUsage.COMMON, false, false, null, 6, null)), Modality.Companion.m145356a(false, false, true), C35925r.f134479e, null);
        javaMethodDescriptorM145996l1.m146001o1(false, false);
        m146218x().m146076a().m146054h().mo145980e(interfaceC33584w, javaMethodDescriptorM145996l1);
        return javaMethodDescriptorM145996l1;
    }

    /* renamed from: L0 */
    public final boolean m146146L0(InterfaceC35955s0 interfaceC35955s0) {
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f134554n;
        C36206f name = interfaceC35955s0.getName();
        C35645f0.m144275o(name, "name");
        if (!builtinMethodsWithSpecialGenericSignature.m145890l(name)) {
            return false;
        }
        C36206f name2 = interfaceC35955s0.getName();
        C35645f0.m144275o(name2, "name");
        Set<InterfaceC35955s0> setM146182z0 = m146182z0(name2);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setM146182z0.iterator();
        while (it.hasNext()) {
            InterfaceC35962w interfaceC35962wM145887k = BuiltinMethodsWithSpecialGenericSignature.m145887k((InterfaceC35955s0) it.next());
            if (interfaceC35962wM145887k != null) {
                arrayList.add(interfaceC35962wM145887k);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (m146134C0(interfaceC35955s0, (InterfaceC35962w) it2.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: W */
    public final void m146147W(List<InterfaceC35850b1> list, InterfaceC35909j interfaceC35909j, int i11, InterfaceC33579r interfaceC33579r, AbstractC36466d0 abstractC36466d0, AbstractC36466d0 abstractC36466d02) {
        InterfaceC35844e interfaceC35844eM145396b = InterfaceC35844e.f134204w0.m145396b();
        C36206f name = interfaceC33579r.getName();
        AbstractC36466d0 abstractC36466d0M148929n = C36482i1.m148929n(abstractC36466d0);
        C35645f0.m144275o(abstractC36466d0M148929n, "makeNotNullable(returnType)");
        list.add(new ValueParameterDescriptorImpl(interfaceC35909j, null, i11, interfaceC35844eM145396b, name, abstractC36466d0M148929n, interfaceC33579r.mo135880N(), false, false, abstractC36466d02 != null ? C36482i1.m148929n(abstractC36466d02) : null, m146218x().m146076a().m146066t().mo132051a(interfaceC33579r)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        return super.mo145591a(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<C36206f> mo146165o(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        Collection<AbstractC36466d0> collectionMo145452i = mo146135D().mo477q().mo145452i();
        C35645f0.m144275o(collectionMo145452i, "ownerDescriptor.typeConstructor.supertypes");
        LinkedHashSet<C36206f> linkedHashSet = new LinkedHashSet<>();
        Iterator<T> it = collectionMo145452i.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(linkedHashSet, ((AbstractC36466d0) it.next()).mo146279t().mo145592b());
        }
        linkedHashSet.addAll(m146220z().invoke().mo146084a());
        linkedHashSet.addAll(m146220z().invoke().mo146085b());
        linkedHashSet.addAll(mo146162m(kindFilter, interfaceC39210l));
        linkedHashSet.addAll(m146218x().m146076a().m146069w().mo158891c(m146218x(), mo146135D()));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        return super.mo145593c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex mo146169q() {
        return new ClassDeclaredMemberIndex(this.f134741o, new InterfaceC39210l<InterfaceC33578q, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$computeMemberIndex$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull InterfaceC33578q it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(!it.isStatic());
            }
        });
    }

    /* renamed from: d0 */
    public final Collection<AbstractC36466d0> m146154d0() {
        if (!this.f134742p) {
            return m146218x().m146076a().m146057k().mo148861c().mo148845g(mo146135D());
        }
        Collection<AbstractC36466d0> collectionMo145452i = mo146135D().mo477q().mo145452i();
        C35645f0.m144275o(collectionMo145452i, "ownerDescriptor.typeConstructor.supertypes");
        return collectionMo145452i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: e */
    public void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        C32734a.m133119a(m146218x().m146076a().m146058l(), location, mo146135D(), name);
    }

    /* renamed from: e0 */
    public final List<InterfaceC35850b1> m146155e0(C35882e c35882e) {
        C35882e c35882e2;
        Pair pair;
        Collection<InterfaceC33579r> collectionMo135863t = this.f134741o.mo135863t();
        ArrayList arrayList = new ArrayList(collectionMo135863t.size());
        C36031a c36031aM146294b = C36032b.m146294b(TypeUsage.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionMo135863t) {
            if (C35645f0.m144267g(((InterfaceC33579r) obj).getName(), C36042t.f134846c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.component1();
        List<InterfaceC33579r> list2 = (List) pair2.component2();
        list.size();
        InterfaceC33579r interfaceC33579r = (InterfaceC33579r) C35411r0.m143210L2(list);
        if (interfaceC33579r != null) {
            InterfaceC33585x returnType = interfaceC33579r.getReturnType();
            if (returnType instanceof InterfaceC33567f) {
                InterfaceC33567f interfaceC33567f = (InterfaceC33567f) returnType;
                pair = new Pair(m146218x().m146082g().m146256k(interfaceC33567f, c36031aM146294b, true), m146218x().m146082g().m146258o(interfaceC33567f.mo135848h(), c36031aM146294b));
            } else {
                pair = new Pair(m146218x().m146082g().m146258o(returnType, c36031aM146294b), null);
            }
            AbstractC36466d0 abstractC36466d0 = (AbstractC36466d0) pair.component1();
            AbstractC36466d0 abstractC36466d02 = (AbstractC36466d0) pair.component2();
            c35882e2 = c35882e;
            m146147W(arrayList, c35882e2, 0, interfaceC33579r, abstractC36466d0, abstractC36466d02);
        } else {
            c35882e2 = c35882e;
        }
        int i11 = 0;
        int i12 = interfaceC33579r == null ? 0 : 1;
        for (InterfaceC33579r interfaceC33579r2 : list2) {
            m146147W(arrayList, c35882e2, i11 + i12, interfaceC33579r2, m146218x().m146082g().m146258o(interfaceC33579r2.getReturnType(), c36031aM146294b), null);
            i11++;
        }
        return arrayList;
    }

    /* renamed from: f0 */
    public final InterfaceC35851c m146156f0() {
        boolean zMo135861p = this.f134741o.mo135861p();
        if ((this.f134741o.mo135855L() || !this.f134741o.mo135852F()) && !zMo135861p) {
            return null;
        }
        InterfaceC35854d interfaceC35854dMo146135D = mo146135D();
        C35993b c35993bM146003p1 = C35993b.m146003p1(interfaceC35854dMo146135D, InterfaceC35844e.f134204w0.m145396b(), true, m146218x().m146076a().m146066t().mo132051a(this.f134741o));
        C35645f0.m144275o(c35993bM146003p1, "createJavaConstructor(\n ….source(jClass)\n        )");
        List<InterfaceC35850b1> listM146155e0 = zMo135861p ? m146155e0(c35993bM146003p1) : Collections.EMPTY_LIST;
        c35993bM146003p1.mo145622V0(false);
        c35993bM146003p1.m145544m1(listM146155e0, m146180x0(interfaceC35854dMo146135D));
        c35993bM146003p1.mo145621U0(true);
        c35993bM146003p1.m145628c1(interfaceC35854dMo146135D.mo145407u());
        m146218x().m146076a().m146054h().mo145978c(this.f134741o, c35993bM146003p1);
        return c35993bM146003p1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        InterfaceC36408g<C36206f, InterfaceC35854d> interfaceC36408g;
        InterfaceC35854d interfaceC35854dInvoke;
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope) m146206C();
        return (lazyJavaClassMemberScope == null || (interfaceC36408g = lazyJavaClassMemberScope.f134747u) == null || (interfaceC35854dInvoke = interfaceC36408g.invoke(name)) == null) ? this.f134747u.invoke(name) : interfaceC35854dInvoke;
    }

    /* renamed from: h0 */
    public final InterfaceC35955s0 m146158h0(InterfaceC35955s0 interfaceC35955s0, InterfaceC35834a interfaceC35834a, Collection<? extends InterfaceC35955s0> collection) {
        Collection<? extends InterfaceC35955s0> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return interfaceC35955s0;
        }
        for (InterfaceC35955s0 interfaceC35955s02 : collection2) {
            if (!C35645f0.m144267g(interfaceC35955s0, interfaceC35955s02) && interfaceC35955s02.mo145632y0() == null && m146170q0(interfaceC35955s02, interfaceC35834a)) {
                InterfaceC35962w interfaceC35962wBuild = interfaceC35955s0.mo145536o().mo145667e().build();
                C35645f0.m144273m(interfaceC35962wBuild);
                return (InterfaceC35955s0) interfaceC35962wBuild;
            }
        }
        return interfaceC35955s0;
    }

    /* renamed from: k0 */
    public final C35996e m146161k0(InterfaceC33579r interfaceC33579r, AbstractC36466d0 abstractC36466d0, Modality modality) {
        C35996e c35996e;
        LazyJavaClassMemberScope lazyJavaClassMemberScope;
        AbstractC36466d0 abstractC36466d0M146215r;
        C35996e c35996eM146007c1 = C35996e.m146007c1(mo146135D(), C36009c.m146075a(m146218x(), interfaceC33579r), modality, C36090x.m146468d(interfaceC33579r.getVisibility()), false, interfaceC33579r.getName(), m146218x().m146076a().m146066t().mo132051a(interfaceC33579r), false);
        C35645f0.m144275o(c35996eM146007c1, "create(\n            owne…inal = */ false\n        )");
        C35875a0 c35875a0M147989d = C36270c.m147989d(c35996eM146007c1, InterfaceC35844e.f134204w0.m145396b());
        C35645f0.m144275o(c35875a0M147989d, "createDefaultGetter(prop…iptor, Annotations.EMPTY)");
        c35996eM146007c1.m145728R0(c35875a0M147989d, null);
        if (abstractC36466d0 == null) {
            C36010d c36010dM146033f = ContextKt.m146033f(m146218x(), c35996eM146007c1, interfaceC33579r, 0, 4, null);
            c35996e = c35996eM146007c1;
            lazyJavaClassMemberScope = this;
            abstractC36466d0M146215r = lazyJavaClassMemberScope.m146215r(interfaceC33579r, c36010dM146033f);
        } else {
            c35996e = c35996eM146007c1;
            lazyJavaClassMemberScope = this;
            abstractC36466d0M146215r = abstractC36466d0;
        }
        c35996e.m145734Y0(abstractC36466d0M146215r, C35381h0.m142535J(), lazyJavaClassMemberScope.mo146131A(), null, C35381h0.m142535J());
        c35875a0M147989d.m145508M0(abstractC36466d0M146215r);
        return c35996e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: m */
    public Set<C36206f> mo146162m(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        return C35427w1.m143451C(this.f134744r.invoke(), this.f134746t.invoke().keySet());
    }

    /* renamed from: m0 */
    public final List<InterfaceC35850b1> m146163m0(C35882e c35882e) {
        Collection<InterfaceC33584w> collectionMo135850D = this.f134741o.mo135850D();
        ArrayList arrayList = new ArrayList(collectionMo135850D.size());
        C36031a c36031aM146294b = C36032b.m146294b(TypeUsage.COMMON, false, false, null, 6, null);
        int i11 = 0;
        for (InterfaceC33584w interfaceC33584w : collectionMo135850D) {
            int i12 = i11 + 1;
            AbstractC36466d0 abstractC36466d0M146258o = m146218x().m146082g().m146258o(interfaceC33584w.getType(), c36031aM146294b);
            arrayList.add(new ValueParameterDescriptorImpl(c35882e, null, i11, InterfaceC35844e.f134204w0.m145396b(), interfaceC33584w.getName(), abstractC36466d0M146258o, false, false, false, interfaceC33584w.mo135886a() ? m146218x().m146076a().m146059m().mo145426s().m145226k(abstractC36466d0M146258o) : null, m146218x().m146076a().m146066t().mo132051a(interfaceC33584w)));
            i11 = i12;
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: p */
    public void mo146167p(@NotNull Collection<InterfaceC35955s0> result, @NotNull C36206f name) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(name, "name");
        if (this.f134741o.mo135851E() && m146220z().invoke().mo146089f(name) != null) {
            Collection<InterfaceC35955s0> collection = result;
            if (collection.isEmpty()) {
                InterfaceC33584w interfaceC33584wMo146089f = m146220z().invoke().mo146089f(name);
                C35645f0.m144273m(interfaceC33584wMo146089f);
                result.add(m146143I0(interfaceC33584wMo146089f));
            } else {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC35955s0) it.next()).mo145382g().isEmpty()) {
                        break;
                    }
                }
                InterfaceC33584w interfaceC33584wMo146089f2 = m146220z().invoke().mo146089f(name);
                C35645f0.m144273m(interfaceC33584wMo146089f2);
                result.add(m146143I0(interfaceC33584wMo146089f2));
            }
        }
        m146218x().m146076a().m146069w().mo158890b(m146218x(), mo146135D(), name, result);
    }

    /* renamed from: q0 */
    public final boolean m146170q0(InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2) {
        OverridingUtil.OverrideCompatibilityInfo.Result resultM147974c = OverridingUtil.f135613f.m147966F(interfaceC35834a2, interfaceC35834a, true).m147974c();
        C35645f0.m144275o(resultM147974c, "DEFAULT.isOverridableByW…iptor, this, true).result");
        return resultM147974c == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !C36036n.f134824a.m146308a(interfaceC35834a2, interfaceC35834a);
    }

    /* renamed from: r0 */
    public final boolean m146171r0(InterfaceC35955s0 interfaceC35955s0) {
        SpecialGenericSignatures.C35980a c35980a = SpecialGenericSignatures.f134570a;
        C36206f name = interfaceC35955s0.getName();
        C35645f0.m144275o(name, "name");
        C36206f c36206fM145924b = c35980a.m145924b(name);
        if (c36206fM145924b == null) {
            return false;
        }
        Set<InterfaceC35955s0> setM146182z0 = m146182z0(c36206fM145924b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM146182z0) {
            if (SpecialBuiltinMembers.m145907a((InterfaceC35955s0) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        InterfaceC35955s0 interfaceC35955s0M146164n0 = m146164n0(interfaceC35955s0, c36206fM145924b);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m146173s0((InterfaceC35955s0) it.next(), interfaceC35955s0M146164n0)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: s */
    public void mo146172s(@NotNull Collection<InterfaceC35955s0> result, @NotNull C36206f name) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(name, "name");
        Set<InterfaceC35955s0> setM146182z0 = m146182z0(name);
        if (!SpecialGenericSignatures.f134570a.m145933k(name) && !BuiltinMethodsWithSpecialGenericSignature.f134554n.m145890l(name)) {
            if (!C0264s.m968a(setM146182z0) || !setM146182z0.isEmpty()) {
                Iterator<T> it = setM146182z0.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC35962w) it.next()).isSuspend()) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setM146182z0) {
                if (m146136D0((InterfaceC35955s0) obj)) {
                    arrayList.add(obj);
                }
            }
            m146148X(result, name, arrayList, false);
            return;
        }
        C36556f c36556fM149144a = C36556f.f136268c.m149144a();
        Collection<? extends InterfaceC35955s0> collectionM145963d = C35984a.m145963d(name, setM146182z0, C35381h0.m142535J(), mo146135D(), InterfaceC36375m.f135913a, m146218x().m146076a().m146057k().mo148860b());
        C35645f0.m144275o(collectionM145963d, "resolveOverridesForNonSt….overridingUtil\n        )");
        m146149Y(name, result, collectionM145963d, result, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$3(this));
        m146149Y(name, result, collectionM145963d, c36556fM149144a, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$4(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setM146182z0) {
            if (m146136D0((InterfaceC35955s0) obj2)) {
                arrayList2.add(obj2);
            }
        }
        m146148X(result, name, C35411r0.m143197I4(arrayList2, c36556fM149144a), true);
    }

    /* renamed from: s0 */
    public final boolean m146173s0(InterfaceC35955s0 interfaceC35955s0, InterfaceC35962w interfaceC35962w) {
        if (BuiltinMethodsWithDifferentJvmName.f134553n.m145885k(interfaceC35955s0)) {
            interfaceC35962w = interfaceC35962w.mo145348a();
        }
        C35645f0.m144275o(interfaceC35962w, "if (superDescriptor.isRe…iginal else subDescriptor");
        return m146170q0(interfaceC35962w, interfaceC35955s0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: t */
    public void mo146174t(@NotNull C36206f name, @NotNull Collection<InterfaceC35920o0> result) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(result, "result");
        if (this.f134741o.mo135861p()) {
            m146151a0(name, result);
        }
        Set<InterfaceC35920o0> setM146133B0 = m146133B0(name);
        if (setM146133B0.isEmpty()) {
            return;
        }
        C36556f.b bVar = C36556f.f136268c;
        C36556f c36556fM149144a = bVar.m149144a();
        C36556f c36556fM149144a2 = bVar.m149144a();
        m146150Z(setM146133B0, result, c36556fM149144a, new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$computeNonDeclaredProperties$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<InterfaceC35955s0> invoke(@NotNull C36206f it) {
                C35645f0.m144276p(it, "it");
                return this.this$0.m146144J0(it);
            }
        });
        m146150Z(C35427w1.m143456x(setM146133B0, c36556fM149144a), c36556fM149144a2, null, new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$computeNonDeclaredProperties$2
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<InterfaceC35955s0> invoke(@NotNull C36206f it) {
                C35645f0.m144276p(it, "it");
                return this.this$0.m146145K0(it);
            }
        });
        Collection<? extends InterfaceC35920o0> collectionM145963d = C35984a.m145963d(name, C35427w1.m143451C(setM146133B0, c36556fM149144a2), result, mo146135D(), m146218x().m146076a().m146049c(), m146218x().m146076a().m146057k().mo148860b());
        C35645f0.m144275o(collectionM145963d, "resolveOverridesForNonSt…rridingUtil\n            )");
        result.addAll(collectionM145963d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    public String toString() {
        return "Lazy Java member scope for " + this.f134741o.mo135856d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: u */
    public Set<C36206f> mo146176u(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        if (this.f134741o.mo135861p()) {
            return mo145592b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(m146220z().invoke().mo146087d());
        Collection<AbstractC36466d0> collectionMo145452i = mo146135D().mo477q().mo145452i();
        C35645f0.m144275o(collectionMo145452i, "ownerDescriptor.typeConstructor.supertypes");
        Iterator<T> it = collectionMo145452i.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(linkedHashSet, ((AbstractC36466d0) it.next()).mo146279t().mo145594d());
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: y0 */
    public final InterfaceC36409h<List<InterfaceC35851c>> m146181y0() {
        return this.f134743q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @Nullable
    /* renamed from: A */
    public InterfaceC35926r0 mo146131A() {
        return C36302d.m148093l(mo146135D());
    }

    /* renamed from: B0 */
    public final Set<InterfaceC35920o0> m146133B0(C36206f c36206f) {
        Collection<AbstractC36466d0> collectionM146154d0 = m146154d0();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM146154d0.iterator();
        while (it.hasNext()) {
            Collection<? extends InterfaceC35920o0> collectionMo145593c = ((AbstractC36466d0) it.next()).mo146279t().mo145593c(c36206f, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(collectionMo145593c, 10));
            Iterator<T> it2 = collectionMo145593c.iterator();
            while (it2.hasNext()) {
                arrayList2.add((InterfaceC35920o0) it2.next());
            }
            C35396m0.m142729s0(arrayList, arrayList2);
        }
        return C35411r0.m143313f6(arrayList);
    }

    /* renamed from: D0 */
    public final boolean m146136D0(final InterfaceC35955s0 interfaceC35955s0) {
        C36206f name = interfaceC35955s0.getName();
        C35645f0.m144275o(name, "function.name");
        List<C36206f> listM146459a = C36089w.m146459a(name);
        if (!(listM146459a instanceof Collection) || !listM146459a.isEmpty()) {
            Iterator<T> it = listM146459a.iterator();
            while (it.hasNext()) {
                Set<InterfaceC35920o0> setM146133B0 = m146133B0((C36206f) it.next());
                if (!C0264s.m968a(setM146133B0) || !setM146133B0.isEmpty()) {
                    for (InterfaceC35920o0 interfaceC35920o0 : setM146133B0) {
                        if (m146168p0(interfaceC35920o0, new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$isVisibleAsFunctionInCurrentClass$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // q50.InterfaceC39210l
                            @NotNull
                            public final Collection<InterfaceC35955s0> invoke(@NotNull C36206f accessorName) {
                                C35645f0.m144276p(accessorName, "accessorName");
                                return C35645f0.m144267g(interfaceC35955s0.getName(), accessorName) ? C35378g0.m142517l(interfaceC35955s0) : C35411r0.m143197I4(this.m146144J0(accessorName), this.m146145K0(accessorName));
                            }
                        })) {
                            if (!interfaceC35920o0.mo145430E()) {
                                String strM147338b = interfaceC35955s0.getName().m147338b();
                                C35645f0.m144275o(strM147338b, "function.name.asString()");
                                if (!C36041s.m146329d(strM147338b)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        if (m146171r0(interfaceC35955s0) || m146146L0(interfaceC35955s0) || m146175t0(interfaceC35955s0)) {
            return false;
        }
        return true;
    }

    /* renamed from: E0 */
    public final InterfaceC35955s0 m146137E0(InterfaceC35955s0 interfaceC35955s0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l, Collection<? extends InterfaceC35955s0> collection) {
        InterfaceC35955s0 interfaceC35955s0M146159i0;
        InterfaceC35962w interfaceC35962wM145887k = BuiltinMethodsWithSpecialGenericSignature.m145887k(interfaceC35955s0);
        if (interfaceC35962wM145887k != null && (interfaceC35955s0M146159i0 = m146159i0(interfaceC35962wM145887k, interfaceC39210l)) != null) {
            if (!m146136D0(interfaceC35955s0M146159i0)) {
                interfaceC35955s0M146159i0 = null;
            }
            if (interfaceC35955s0M146159i0 != null) {
                return m146158h0(interfaceC35955s0M146159i0, interfaceC35962wM145887k, collection);
            }
        }
        return null;
    }

    /* renamed from: F0 */
    public final InterfaceC35955s0 m146138F0(InterfaceC35955s0 interfaceC35955s0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l, C36206f c36206f, Collection<? extends InterfaceC35955s0> collection) {
        InterfaceC35955s0 interfaceC35955s02 = (InterfaceC35955s0) SpecialBuiltinMembers.m145910d(interfaceC35955s0);
        if (interfaceC35955s02 == null) {
            return null;
        }
        String strM145908b = SpecialBuiltinMembers.m145908b(interfaceC35955s02);
        C35645f0.m144273m(strM145908b);
        C36206f c36206fM147335h = C36206f.m147335h(strM145908b);
        C35645f0.m144275o(c36206fM147335h, "identifier(nameInJava)");
        Iterator<? extends InterfaceC35955s0> it = interfaceC39210l.invoke(c36206fM147335h).iterator();
        while (it.hasNext()) {
            InterfaceC35955s0 interfaceC35955s0M146164n0 = m146164n0(it.next(), c36206f);
            if (m146173s0(interfaceC35955s02, interfaceC35955s0M146164n0)) {
                return m146158h0(interfaceC35955s0M146164n0, interfaceC35955s02, collection);
            }
        }
        return null;
    }

    /* renamed from: G0 */
    public final InterfaceC35955s0 m146139G0(InterfaceC35955s0 interfaceC35955s0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        if (!interfaceC35955s0.isSuspend()) {
            return null;
        }
        C36206f name = interfaceC35955s0.getName();
        C35645f0.m144275o(name, "descriptor.name");
        Iterator<T> it = interfaceC39210l.invoke(name).iterator();
        while (it.hasNext()) {
            InterfaceC35955s0 interfaceC35955s0M146166o0 = m146166o0((InterfaceC35955s0) it.next());
            if (interfaceC35955s0M146166o0 == null || !m146170q0(interfaceC35955s0M146166o0, interfaceC35955s0)) {
                interfaceC35955s0M146166o0 = null;
            }
            if (interfaceC35955s0M146166o0 != null) {
                return interfaceC35955s0M146166o0;
            }
        }
        return null;
    }

    /* renamed from: H0 */
    public final C35993b m146141H0(InterfaceC33572k interfaceC33572k) {
        InterfaceC35854d interfaceC35854dMo146135D = mo146135D();
        C35993b c35993bM146003p1 = C35993b.m146003p1(interfaceC35854dMo146135D, C36009c.m146075a(m146218x(), interfaceC33572k), false, m146218x().m146076a().m146066t().mo132051a(interfaceC33572k));
        C35645f0.m144275o(c35993bM146003p1, "createJavaConstructor(\n …ce(constructor)\n        )");
        C36010d c36010dM146032e = ContextKt.m146032e(m146218x(), c35993bM146003p1, interfaceC33572k, interfaceC35854dMo146135D.mo482v().size());
        LazyJavaScope.C36018b c36018bM146212L = m146212L(c36010dM146032e, c35993bM146003p1, interfaceC33572k.mo135871g());
        List<InterfaceC35967y0> listMo482v = interfaceC35854dMo146135D.mo482v();
        C35645f0.m144275o(listMo482v, "classDescriptor.declaredTypeParameters");
        List<InterfaceC35967y0> list = listMo482v;
        List<InterfaceC33586y> typeParameters = interfaceC33572k.getTypeParameters();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC35967y0 interfaceC35967y0Mo146046a = c36010dM146032e.m146081f().mo146046a((InterfaceC33586y) it.next());
            C35645f0.m144273m(interfaceC35967y0Mo146046a);
            arrayList.add(interfaceC35967y0Mo146046a);
        }
        c35993bM146003p1.m145545n1(c36018bM146212L.m146227a(), C36090x.m146468d(interfaceC33572k.getVisibility()), C35411r0.m143197I4(list, arrayList));
        c35993bM146003p1.mo145621U0(false);
        c35993bM146003p1.mo145622V0(c36018bM146212L.m146228b());
        c35993bM146003p1.m145628c1(interfaceC35854dMo146135D.mo145407u());
        c36010dM146032e.m146076a().m146054h().mo145978c(interfaceC33572k, c35993bM146003p1);
        return c35993bM146003p1;
    }

    /* renamed from: J0 */
    public final Collection<InterfaceC35955s0> m146144J0(C36206f c36206f) {
        Collection<InterfaceC33579r> collectionMo146088e = m146220z().invoke().mo146088e(c36206f);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo146088e, 10));
        Iterator<T> it = collectionMo146088e.iterator();
        while (it.hasNext()) {
            arrayList.add(m146210J((InterfaceC33579r) it.next()));
        }
        return arrayList;
    }

    /* renamed from: K0 */
    public final Collection<InterfaceC35955s0> m146145K0(C36206f c36206f) {
        Set<InterfaceC35955s0> setM146182z0 = m146182z0(c36206f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM146182z0) {
            InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) obj;
            if (!SpecialBuiltinMembers.m145907a(interfaceC35955s0) && BuiltinMethodsWithSpecialGenericSignature.m145887k(interfaceC35955s0) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: X */
    public final void m146148X(Collection<InterfaceC35955s0> collection, C36206f c36206f, Collection<? extends InterfaceC35955s0> collection2, boolean z11) {
        Collection<? extends InterfaceC35955s0> collectionM145963d = C35984a.m145963d(c36206f, collection2, collection, mo146135D(), m146218x().m146076a().m146049c(), m146218x().m146076a().m146057k().mo148860b());
        C35645f0.m144275o(collectionM145963d, "resolveOverridesForNonSt….overridingUtil\n        )");
        if (!z11) {
            collection.addAll(collectionM145963d);
            return;
        }
        Collection<? extends InterfaceC35955s0> collection3 = collectionM145963d;
        List listM143197I4 = C35411r0.m143197I4(collection, collection3);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection3, 10));
        for (InterfaceC35955s0 resolvedOverride : collection3) {
            InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) SpecialBuiltinMembers.m145911e(resolvedOverride);
            if (interfaceC35955s0 == null) {
                C35645f0.m144275o(resolvedOverride, "resolvedOverride");
            } else {
                C35645f0.m144275o(resolvedOverride, "resolvedOverride");
                resolvedOverride = m146158h0(resolvedOverride, interfaceC35955s0, listM143197I4);
            }
            arrayList.add(resolvedOverride);
        }
        collection.addAll(arrayList);
    }

    /* renamed from: Y */
    public final void m146149Y(C36206f c36206f, Collection<? extends InterfaceC35955s0> collection, Collection<? extends InterfaceC35955s0> collection2, Collection<InterfaceC35955s0> collection3, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        for (InterfaceC35955s0 interfaceC35955s0 : collection2) {
            C36551a.m149112a(collection3, m146138F0(interfaceC35955s0, interfaceC39210l, c36206f, collection));
            C36551a.m149112a(collection3, m146137E0(interfaceC35955s0, interfaceC39210l, collection));
            C36551a.m149112a(collection3, m146139G0(interfaceC35955s0, interfaceC39210l));
        }
    }

    /* renamed from: Z */
    public final void m146150Z(Set<? extends InterfaceC35920o0> set, Collection<InterfaceC35920o0> collection, Set<InterfaceC35920o0> set2, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        for (InterfaceC35920o0 interfaceC35920o0 : set) {
            C35996e c35996eM146160j0 = m146160j0(interfaceC35920o0, interfaceC39210l);
            if (c35996eM146160j0 != null) {
                collection.add(c35996eM146160j0);
                if (set2 != null) {
                    set2.add(interfaceC35920o0);
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: a0 */
    public final void m146151a0(C36206f c36206f, Collection<InterfaceC35920o0> collection) {
        InterfaceC33579r interfaceC33579r = (InterfaceC33579r) C35411r0.m143352n5(m146220z().invoke().mo146088e(c36206f));
        if (interfaceC33579r == null) {
            return;
        }
        collection.add(m146130l0(this, interfaceC33579r, null, Modality.FINAL, 2, null));
    }

    /* renamed from: g0 */
    public final InterfaceC35851c m146157g0() {
        InterfaceC35854d interfaceC35854dMo146135D = mo146135D();
        C35993b c35993bM146003p1 = C35993b.m146003p1(interfaceC35854dMo146135D, InterfaceC35844e.f134204w0.m145396b(), true, m146218x().m146076a().m146066t().mo132051a(this.f134741o));
        C35645f0.m144275o(c35993bM146003p1, "createJavaConstructor(\n ….source(jClass)\n        )");
        List<InterfaceC35850b1> listM146163m0 = m146163m0(c35993bM146003p1);
        c35993bM146003p1.mo145622V0(false);
        c35993bM146003p1.m145544m1(listM146163m0, m146180x0(interfaceC35854dMo146135D));
        c35993bM146003p1.mo145621U0(false);
        c35993bM146003p1.m145628c1(interfaceC35854dMo146135D.mo145407u());
        return c35993bM146003p1;
    }

    /* renamed from: i0 */
    public final InterfaceC35955s0 m146159i0(InterfaceC35962w interfaceC35962w, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        Object next;
        C36206f name = interfaceC35962w.getName();
        C35645f0.m144275o(name, "overridden.name");
        Iterator<T> it = interfaceC39210l.invoke(name).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (m146134C0((InterfaceC35955s0) next, interfaceC35962w)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) next;
        if (interfaceC35955s0 == null) {
            return null;
        }
        InterfaceC35962w.a<? extends InterfaceC35955s0> aVarMo145536o = interfaceC35955s0.mo145536o();
        List<InterfaceC35850b1> listMo145382g = interfaceC35962w.mo145382g();
        C35645f0.m144275o(listMo145382g, "overridden.valueParameters");
        List<InterfaceC35850b1> list = listMo145382g;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((InterfaceC35850b1) it2.next()).getType());
        }
        List<InterfaceC35850b1> listMo145382g2 = interfaceC35955s0.mo145382g();
        C35645f0.m144275o(listMo145382g2, "override.valueParameters");
        aVarMo145536o.mo145676n(C35998g.m146009a(arrayList, listMo145382g2, interfaceC35962w));
        aVarMo145536o.mo145682t();
        aVarMo145536o.mo145669g();
        aVarMo145536o.mo145666d(JavaMethodDescriptor.f134633H, Boolean.TRUE);
        return (InterfaceC35955s0) aVarMo145536o.build();
    }

    /* renamed from: j0 */
    public final C35996e m146160j0(InterfaceC35920o0 interfaceC35920o0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        InterfaceC35955s0 interfaceC35955s0M146179w0;
        C35877b0 c35877b0M147998m = null;
        if (!m146168p0(interfaceC35920o0, interfaceC39210l)) {
            return null;
        }
        InterfaceC35955s0 interfaceC35955s0M146178v0 = m146178v0(interfaceC35920o0, interfaceC39210l);
        C35645f0.m144273m(interfaceC35955s0M146178v0);
        if (interfaceC35920o0.mo145430E()) {
            interfaceC35955s0M146179w0 = m146179w0(interfaceC35920o0, interfaceC39210l);
            C35645f0.m144273m(interfaceC35955s0M146179w0);
        } else {
            interfaceC35955s0M146179w0 = null;
        }
        if (interfaceC35955s0M146179w0 != null) {
            interfaceC35955s0M146179w0.mo472i();
            interfaceC35955s0M146178v0.mo472i();
        }
        C35995d c35995d = new C35995d(mo146135D(), interfaceC35955s0M146178v0, interfaceC35955s0M146179w0, interfaceC35920o0);
        AbstractC36466d0 returnType = interfaceC35955s0M146178v0.getReturnType();
        C35645f0.m144273m(returnType);
        c35995d.m145734Y0(returnType, C35381h0.m142535J(), mo146131A(), null, C35381h0.m142535J());
        C35875a0 c35875a0M147996k = C36270c.m147996k(c35995d, interfaceC35955s0M146178v0.getAnnotations(), false, false, false, interfaceC35955s0M146178v0.getSource());
        c35875a0M147996k.m145710J0(interfaceC35955s0M146178v0);
        c35875a0M147996k.m145508M0(c35995d.getType());
        C35645f0.m144275o(c35875a0M147996k, "createGetter(\n          …escriptor.type)\n        }");
        if (interfaceC35955s0M146179w0 != null) {
            List<InterfaceC35850b1> listMo145382g = interfaceC35955s0M146179w0.mo145382g();
            C35645f0.m144275o(listMo145382g, "setterMethod.valueParameters");
            InterfaceC35850b1 interfaceC35850b1 = (InterfaceC35850b1) C35411r0.m143210L2(listMo145382g);
            if (interfaceC35850b1 != null) {
                c35877b0M147998m = C36270c.m147998m(c35995d, interfaceC35955s0M146179w0.getAnnotations(), interfaceC35850b1.getAnnotations(), false, false, false, interfaceC35955s0M146179w0.getVisibility(), interfaceC35955s0M146179w0.getSource());
                c35877b0M147998m.m145710J0(interfaceC35955s0M146179w0);
            } else {
                throw new AssertionError("No parameter found for " + interfaceC35955s0M146179w0);
            }
        }
        c35995d.m145728R0(c35875a0M147996k, c35877b0M147998m);
        return c35995d;
    }

    /* renamed from: n0 */
    public final InterfaceC35955s0 m146164n0(InterfaceC35955s0 interfaceC35955s0, C36206f c36206f) {
        InterfaceC35962w.a<? extends InterfaceC35955s0> aVarMo145536o = interfaceC35955s0.mo145536o();
        aVarMo145536o.mo145668f(c36206f);
        aVarMo145536o.mo145682t();
        aVarMo145536o.mo145669g();
        InterfaceC35962w interfaceC35962wBuild = aVarMo145536o.build();
        C35645f0.m144273m(interfaceC35962wBuild);
        return (InterfaceC35955s0) interfaceC35962wBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC35955s0 m146166o0(InterfaceC35955s0 interfaceC35955s0) {
        C36203c c36203cM147324l;
        C36204d c36204dM148120m;
        List<InterfaceC35850b1> valueParameters = interfaceC35955s0.mo145382g();
        C35645f0.m144275o(valueParameters, "valueParameters");
        InterfaceC35850b1 interfaceC35850b1 = (InterfaceC35850b1) C35411r0.m143156A3(valueParameters);
        if (interfaceC35850b1 != null) {
            InterfaceC35860f interfaceC35860fMo486c = interfaceC35850b1.getType().mo148013J0().mo486c();
            if (interfaceC35860fMo486c != null && (c36204dM148120m = DescriptorUtilsKt.m148120m(interfaceC35860fMo486c)) != null) {
                if (!c36204dM148120m.m147318f()) {
                    c36204dM148120m = null;
                }
                if (c36204dM148120m != null) {
                    c36203cM147324l = c36204dM148120m.m147324l();
                }
                if (!C35645f0.m144267g(c36203cM147324l, C35803h.f134006q)) {
                }
                if (interfaceC35850b1 != null) {
                }
            } else {
                c36203cM147324l = null;
                if (!C35645f0.m144267g(c36203cM147324l, C35803h.f134006q)) {
                    interfaceC35850b1 = null;
                }
                if (interfaceC35850b1 != null) {
                    InterfaceC35962w.a<? extends InterfaceC35955s0> aVarMo145536o = interfaceC35955s0.mo145536o();
                    List<InterfaceC35850b1> valueParameters2 = interfaceC35955s0.mo145382g();
                    C35645f0.m144275o(valueParameters2, "valueParameters");
                    InterfaceC35955s0 interfaceC35955s02 = (InterfaceC35955s0) aVarMo145536o.mo145676n(C35411r0.m143319h2(valueParameters2, 1)).mo145670h(interfaceC35850b1.getType().mo148011H0().get(0).getType()).build();
                    C35881d0 c35881d0 = (C35881d0) interfaceC35955s02;
                    if (c35881d0 == null) {
                        return interfaceC35955s02;
                    }
                    c35881d0.m145629d1(true);
                    return interfaceC35955s02;
                }
            }
        }
        return null;
    }

    /* renamed from: p0 */
    public final boolean m146168p0(InterfaceC35920o0 interfaceC35920o0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        if (C36023b.m146239a(interfaceC35920o0)) {
            return false;
        }
        InterfaceC35955s0 interfaceC35955s0M146178v0 = m146178v0(interfaceC35920o0, interfaceC39210l);
        InterfaceC35955s0 interfaceC35955s0M146179w0 = m146179w0(interfaceC35920o0, interfaceC39210l);
        if (interfaceC35955s0M146178v0 == null) {
            return false;
        }
        if (!interfaceC35920o0.mo145430E()) {
            return true;
        }
        if (interfaceC35955s0M146179w0 == null || interfaceC35955s0M146179w0.mo472i() != interfaceC35955s0M146178v0.mo472i()) {
            return false;
        }
        return true;
    }

    /* renamed from: t0 */
    public final boolean m146175t0(InterfaceC35955s0 interfaceC35955s0) {
        InterfaceC35955s0 interfaceC35955s0M146166o0 = m146166o0(interfaceC35955s0);
        if (interfaceC35955s0M146166o0 == null) {
            return false;
        }
        C36206f name = interfaceC35955s0.getName();
        C35645f0.m144275o(name, "name");
        Set<InterfaceC35955s0> setM146182z0 = m146182z0(name);
        if (C0264s.m968a(setM146182z0) && setM146182z0.isEmpty()) {
            return false;
        }
        for (InterfaceC35955s0 interfaceC35955s02 : setM146182z0) {
            if (interfaceC35955s02.isSuspend() && m146170q0(interfaceC35955s0M146166o0, interfaceC35955s02)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u0 */
    public final InterfaceC35955s0 m146177u0(InterfaceC35920o0 interfaceC35920o0, String str, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        InterfaceC35955s0 interfaceC35955s0;
        boolean zMo148839d;
        C36206f c36206fM147335h = C36206f.m147335h(str);
        C35645f0.m144275o(c36206fM147335h, "identifier(getterName)");
        Iterator<T> it = interfaceC39210l.invoke(c36206fM147335h).iterator();
        do {
            interfaceC35955s0 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC35955s0 interfaceC35955s02 = (InterfaceC35955s0) it.next();
            if (interfaceC35955s02.mo145382g().size() == 0) {
                InterfaceC36447e interfaceC36447e = InterfaceC36447e.f136058a;
                AbstractC36466d0 returnType = interfaceC35955s02.getReturnType();
                if (returnType == null) {
                    zMo148839d = false;
                } else {
                    zMo148839d = interfaceC36447e.mo148839d(returnType, interfaceC35920o0.getType());
                }
                if (zMo148839d) {
                    interfaceC35955s0 = interfaceC35955s02;
                }
            }
        } while (interfaceC35955s0 == null);
        return interfaceC35955s0;
    }

    /* renamed from: v0 */
    public final InterfaceC35955s0 m146178v0(InterfaceC35920o0 interfaceC35920o0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        InterfaceC35922p0 interfaceC35922p0;
        InterfaceC35922p0 getter = interfaceC35920o0.getGetter();
        String strM145891a = null;
        if (getter != null) {
            interfaceC35922p0 = (InterfaceC35922p0) SpecialBuiltinMembers.m145910d(getter);
        } else {
            interfaceC35922p0 = null;
        }
        if (interfaceC35922p0 != null) {
            strM145891a = ClassicBuiltinSpecialProperties.f134555a.m145891a(interfaceC35922p0);
        }
        if (strM145891a != null && !SpecialBuiltinMembers.m145912f(mo146135D(), interfaceC35922p0)) {
            return m146177u0(interfaceC35920o0, strM145891a, interfaceC39210l);
        }
        String strM147338b = interfaceC35920o0.getName().m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        return m146177u0(interfaceC35920o0, C36041s.m146327b(strM147338b), interfaceC39210l);
    }

    /* renamed from: w0 */
    public final InterfaceC35955s0 m146179w0(InterfaceC35920o0 interfaceC35920o0, InterfaceC39210l<? super C36206f, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        InterfaceC35955s0 interfaceC35955s0;
        AbstractC36466d0 returnType;
        String strM147338b = interfaceC35920o0.getName().m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        C36206f c36206fM147335h = C36206f.m147335h(C36041s.m146330e(strM147338b));
        C35645f0.m144275o(c36206fM147335h, "identifier(JvmAbi.setterName(name.asString()))");
        Iterator<T> it = interfaceC39210l.invoke(c36206fM147335h).iterator();
        do {
            interfaceC35955s0 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC35955s0 interfaceC35955s02 = (InterfaceC35955s0) it.next();
            if (interfaceC35955s02.mo145382g().size() == 1 && (returnType = interfaceC35955s02.getReturnType()) != null && AbstractC35802g.m145162C0(returnType)) {
                InterfaceC36447e interfaceC36447e = InterfaceC36447e.f136058a;
                List<InterfaceC35850b1> listMo145382g = interfaceC35955s02.mo145382g();
                C35645f0.m144275o(listMo145382g, "descriptor.valueParameters");
                if (interfaceC36447e.mo148838a(((InterfaceC35850b1) C35411r0.m143347m5(listMo145382g)).getType(), interfaceC35920o0.getType())) {
                    interfaceC35955s0 = interfaceC35955s02;
                }
            }
        } while (interfaceC35955s0 == null);
        return interfaceC35955s0;
    }

    /* renamed from: x0 */
    public final AbstractC35954s m146180x0(InterfaceC35854d interfaceC35854d) {
        AbstractC35954s visibility = interfaceC35854d.getVisibility();
        C35645f0.m144275o(visibility, "classDescriptor.visibility");
        if (C35645f0.m144267g(visibility, C36035m.f134821b)) {
            AbstractC35954s PROTECTED_AND_PACKAGE = C36035m.f134822c;
            C35645f0.m144275o(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
            return PROTECTED_AND_PACKAGE;
        }
        return visibility;
    }

    /* renamed from: z0 */
    public final Set<InterfaceC35955s0> m146182z0(C36206f c36206f) {
        Collection<AbstractC36466d0> collectionM146154d0 = m146154d0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionM146154d0.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(linkedHashSet, ((AbstractC36466d0) it.next()).mo146279t().mo145591a(c36206f, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }
}
