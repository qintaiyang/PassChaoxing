package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import h60.InterfaceC33568g;
import h60.InterfaceC33582u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35905w;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36009c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36115o;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36117q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36122v;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.utils.C36553c;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38944d;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaPackageFragment extends AbstractC35905w {

    /* renamed from: o */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134751o = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* renamed from: g */
    @NotNull
    public final InterfaceC33582u f134752g;

    /* renamed from: h */
    @NotNull
    public final C36010d f134753h;

    /* renamed from: i */
    @NotNull
    public final C37674e f134754i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC36409h f134755j;

    /* renamed from: k */
    @NotNull
    public final JvmPackageScope f134756k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC36409h<List<C36203c>> f134757l;

    /* renamed from: m */
    @NotNull
    public final InterfaceC35844e f134758m;

    /* renamed from: n */
    @NotNull
    public final InterfaceC36409h f134759n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageFragment(@NotNull C36010d outerContext, @NotNull InterfaceC33582u jPackage) {
        super(outerContext.m146079d(), jPackage.mo135883d());
        C35645f0.m144276p(outerContext, "outerContext");
        C35645f0.m144276p(jPackage, "jPackage");
        this.f134752g = jPackage;
        C36010d c36010dM146031d = ContextKt.m146031d(outerContext, this, null, 0, 6, null);
        this.f134753h = c36010dM146031d;
        this.f134754i = C36553c.m149129a(outerContext.m146076a().m146048b().m146515d().m148490g());
        this.f134755j = c36010dM146031d.m146080e().mo148555d(new InterfaceC39199a<Map<String, ? extends InterfaceC36116p>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$binaryClasses$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Map<String, ? extends InterfaceC36116p> invoke() {
                InterfaceC36122v interfaceC36122vM146061o = this.this$0.f134753h.m146076a().m146061o();
                String strM147303b = this.this$0.mo145436d().m147303b();
                C35645f0.m144275o(strM147303b, "fqName.asString()");
                List<String> listMo146677a = interfaceC36122vM146061o.mo146677a(strM147303b);
                LazyJavaPackageFragment lazyJavaPackageFragment = this.this$0;
                ArrayList arrayList = new ArrayList();
                for (String str : listMo146677a) {
                    C36202b c36202bM147291m = C36202b.m147291m(C38944d.m158907d(str).m158908e());
                    C35645f0.m144275o(c36202bM147291m, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
                    InterfaceC36116p interfaceC36116pM146661b = C36115o.m146661b(lazyJavaPackageFragment.f134753h.m146076a().m146056j(), c36202bM147291m, lazyJavaPackageFragment.f134754i);
                    Pair pairM144207a = interfaceC36116pM146661b != null ? C35632j1.m144207a(str, interfaceC36116pM146661b) : null;
                    if (pairM144207a != null) {
                        arrayList.add(pairM144207a);
                    }
                }
                return C35391k1.m142601B0(arrayList);
            }
        });
        this.f134756k = new JvmPackageScope(c36010dM146031d, jPackage, this);
        this.f134757l = c36010dM146031d.m146080e().mo148554c(new InterfaceC39199a<List<? extends C36203c>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$subPackages$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends C36203c> invoke() {
                Collection<InterfaceC33582u> collectionMo135884l = this.this$0.f134752g.mo135884l();
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo135884l, 10));
                Iterator<T> it = collectionMo135884l.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC33582u) it.next()).mo135883d());
                }
                return arrayList;
            }
        }, C35381h0.m142535J());
        this.f134758m = c36010dM146031d.m146076a().m146055i().m145897b() ? InterfaceC35844e.f134204w0.m145396b() : C36009c.m146075a(c36010dM146031d, jPackage);
        this.f134759n = c36010dM146031d.m146080e().mo148555d(new InterfaceC39199a<HashMap<C38944d, C38944d>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$partToFacade$2

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$partToFacade$2$a */
            public /* synthetic */ class C36014a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f134760a;

                static {
                    int[] iArr = new int[KotlinClassHeader.Kind.values().length];
                    try {
                        iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f134760a = iArr;
                }
            }

            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final HashMap<C38944d, C38944d> invoke() {
                HashMap<C38944d, C38944d> map = new HashMap<>();
                for (Map.Entry<String, InterfaceC36116p> entry : this.this$0.m146187J0().entrySet()) {
                    String key = entry.getKey();
                    InterfaceC36116p value = entry.getValue();
                    C38944d c38944dM158907d = C38944d.m158907d(key);
                    C35645f0.m144275o(c38944dM158907d, "byInternalName(partInternalName)");
                    KotlinClassHeader kotlinClassHeaderMo132033b = value.mo132033b();
                    int i11 = C36014a.f134760a[kotlinClassHeaderMo132033b.m146578c().ordinal()];
                    if (i11 == 1) {
                        String strM146580e = kotlinClassHeaderMo132033b.m146580e();
                        if (strM146580e != null) {
                            C38944d c38944dM158907d2 = C38944d.m158907d(strM146580e);
                            C35645f0.m144275o(c38944dM158907d2, "byInternalName(header.mu…: continue@kotlinClasses)");
                            map.put(c38944dM158907d, c38944dM158907d2);
                        }
                    } else if (i11 == 2) {
                        map.put(c38944dM158907d, c38944dM158907d);
                    }
                }
                return map;
            }
        });
    }

    @Nullable
    /* renamed from: I0 */
    public final InterfaceC35854d m146186I0(@NotNull InterfaceC33568g jClass) {
        C35645f0.m144276p(jClass, "jClass");
        return this.f134756k.m146094k().m146193Q(jClass);
    }

    @NotNull
    /* renamed from: J0 */
    public final Map<String, InterfaceC36116p> m146187J0() {
        return (Map) C36413l.m148597a(this.f134755j, this, f134751o[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0
    @NotNull
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public JvmPackageScope mo145299t() {
        return this.f134756k;
    }

    @NotNull
    /* renamed from: L0 */
    public final List<C36203c> m146189L0() {
        return this.f134757l.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35841b, kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return this.f134758m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35905w, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        return new C36117q(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35905w, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    @NotNull
    public String toString() {
        return "Lazy Java package fragment: " + mo145436d() + " of module " + this.f134753h.m146076a().m146059m();
    }
}
