package kotlin.reflect.jvm.internal.impl.load.java;

import c60.C3143a;
import com.google.gson.internal.bind.TypeAdapters;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35921p;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r60.InterfaceC39474h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36035m {

    /* renamed from: a */
    @NotNull
    public static final AbstractC35954s f134820a;

    /* renamed from: b */
    @NotNull
    public static final AbstractC35954s f134821b;

    /* renamed from: c */
    @NotNull
    public static final AbstractC35954s f134822c;

    /* renamed from: d */
    @NotNull
    public static final Map<AbstractC35865g1, AbstractC35954s> f134823d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.m$a */
    public static class a extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m146304g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m146304g(0);
            }
            if (interfaceC35911k == null) {
                m146304g(1);
            }
            return C36035m.m146300d(interfaceC35919o, interfaceC35911k);
        }

        public a(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.m$b */
    public static class b extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m146305g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m146305g(0);
            }
            if (interfaceC35911k == null) {
                m146305g(1);
            }
            return C36035m.m146301e(interfaceC39474h, interfaceC35919o, interfaceC35911k);
        }

        public b(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.m$c */
    public static class c extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m146306g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m146306g(0);
            }
            if (interfaceC35911k == null) {
                m146306g(1);
            }
            return C36035m.m146301e(interfaceC39474h, interfaceC35919o, interfaceC35911k);
        }

        public c(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m146297a(int i11) {
        String str = (i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = TypeAdapters.C2690526.f101425f;
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i11 == 5 || i11 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i11 == 2 || i11 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i11 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i11 != 5 && i11 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: e */
    public static boolean m146301e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35919o == null) {
            m146297a(0);
        }
        if (interfaceC35911k == null) {
            m146297a(1);
        }
        if (m146300d(C36302d.m148081M(interfaceC35919o), interfaceC35911k)) {
            return true;
        }
        return C35925r.f134477c.mo145781e(interfaceC39474h, interfaceC35919o, interfaceC35911k, false);
    }

    static {
        a aVar = new a(C3143a.a.f3773c);
        f134820a = aVar;
        b bVar = new b(C3143a.c.f3775c);
        f134821b = bVar;
        c cVar = new c(C3143a.b.f3774c);
        f134822c = cVar;
        f134823d = new HashMap();
        m146302f(aVar);
        m146302f(bVar);
        m146302f(cVar);
    }

    /* renamed from: d */
    public static boolean m146300d(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35911k interfaceC35911k2) {
        if (interfaceC35911k == null) {
            m146297a(2);
        }
        if (interfaceC35911k2 == null) {
            m146297a(3);
        }
        InterfaceC35864g0 interfaceC35864g0 = (InterfaceC35864g0) C36302d.m148099r(interfaceC35911k, InterfaceC35864g0.class, false);
        InterfaceC35864g0 interfaceC35864g02 = (InterfaceC35864g0) C36302d.m148099r(interfaceC35911k2, InterfaceC35864g0.class, false);
        return (interfaceC35864g02 == null || interfaceC35864g0 == null || !interfaceC35864g0.mo145436d().equals(interfaceC35864g02.mo145436d())) ? false : true;
    }

    /* renamed from: f */
    public static void m146302f(AbstractC35954s abstractC35954s) {
        f134823d.put(abstractC35954s.mo145763b(), abstractC35954s);
    }

    @NotNull
    /* renamed from: g */
    public static AbstractC35954s m146303g(@NotNull AbstractC35865g1 abstractC35865g1) {
        if (abstractC35865g1 == null) {
            m146297a(4);
        }
        AbstractC35954s abstractC35954s = f134823d.get(abstractC35865g1);
        if (abstractC35954s != null) {
            return abstractC35954s;
        }
        AbstractC35954s abstractC35954sM145779j = C35925r.m145779j(abstractC35865g1);
        if (abstractC35954sM145779j == null) {
            m146297a(5);
        }
        return abstractC35954sM145779j;
    }
}
