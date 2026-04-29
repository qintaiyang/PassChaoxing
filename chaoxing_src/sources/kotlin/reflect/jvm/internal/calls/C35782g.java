package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.C36569v;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInlineClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/InlineClassAwareCallerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1747#2,3:220\n*S KotlinDebug\n*F\n+ 1 InlineClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/InlineClassAwareCallerKt\n*L\n156#1:220,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.calls.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35782g {
    @Nullable
    /* renamed from: a */
    public static final Object m145098a(@Nullable Object obj, @NotNull CallableMemberDescriptor descriptor) {
        AbstractC36466d0 abstractC36466d0M145102e;
        Class<?> clsM145106i;
        Method methodM145103f;
        C35645f0.m144276p(descriptor, "descriptor");
        return (((descriptor instanceof InterfaceC35920o0) && C36306e.m148138e((InterfaceC35856d1) descriptor)) || (abstractC36466d0M145102e = m145102e(descriptor)) == null || (clsM145106i = m145106i(abstractC36466d0M145102e)) == null || (methodM145103f = m145103f(clsM145106i, descriptor)) == null) ? obj : methodM145103f.invoke(obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <M extends Member> InterfaceC35778c<M> m145099b(@NotNull InterfaceC35778c<? extends M> interfaceC35778c, @NotNull CallableMemberDescriptor descriptor, boolean z11) {
        AbstractC36466d0 returnType;
        C35645f0.m144276p(interfaceC35778c, "<this>");
        C35645f0.m144276p(descriptor, "descriptor");
        if (!C36306e.m148134a(descriptor)) {
            List<InterfaceC35850b1> listMo145382g = descriptor.mo145382g();
            C35645f0.m144275o(listMo145382g, "descriptor.valueParameters");
            List<InterfaceC35850b1> list = listMo145382g;
            if ((list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? interfaceC35778c : interfaceC35778c;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AbstractC36466d0 type = ((InterfaceC35850b1) it.next()).getType();
                C35645f0.m144275o(type, "it.type");
                if (C36306e.m148136c(type)) {
                    break;
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !C36306e.m148136c(returnType)) && ((interfaceC35778c instanceof InterfaceC35777b) || !m145104g(descriptor))) {
            }
        }
        return new C35781f(descriptor, interfaceC35778c, z11);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC35778c m145100c(InterfaceC35778c interfaceC35778c, CallableMemberDescriptor callableMemberDescriptor, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m145099b(interfaceC35778c, callableMemberDescriptor, z11);
    }

    @NotNull
    /* renamed from: d */
    public static final Method m145101d(@NotNull Class<?> cls, @NotNull CallableMemberDescriptor descriptor) throws NoSuchMethodException, SecurityException {
        C35645f0.m144276p(cls, "<this>");
        C35645f0.m144276p(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m145103f(cls, descriptor).getReturnType());
            C35645f0.m144275o(declaredMethod, "{\n        getDeclaredMet…riptor).returnType)\n    }");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    @NotNull
    /* renamed from: f */
    public static final Method m145103f(@NotNull Class<?> cls, @NotNull CallableMemberDescriptor descriptor) throws NoSuchMethodException, SecurityException {
        C35645f0.m144276p(cls, "<this>");
        C35645f0.m144276p(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            C35645f0.m144275o(declaredMethod, "{\n        getDeclaredMet…LINE_CLASS_MEMBERS)\n    }");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    @Nullable
    /* renamed from: h */
    public static final Class<?> m145105h(@Nullable InterfaceC35911k interfaceC35911k) {
        if (!(interfaceC35911k instanceof InterfaceC35854d) || !C36306e.m148135b(interfaceC35911k)) {
            return null;
        }
        InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC35911k;
        Class<?> clsM149229p = C36569v.m149229p(interfaceC35854d);
        if (clsM149229p != null) {
            return clsM149229p;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + interfaceC35854d.getName() + " cannot be found (classId=" + DescriptorUtilsKt.m148118k((InterfaceC35860f) interfaceC35911k) + ')');
    }

    @Nullable
    /* renamed from: i */
    public static final Class<?> m145106i(@NotNull AbstractC36466d0 abstractC36466d0) {
        AbstractC36466d0 abstractC36466d0M148140g;
        C35645f0.m144276p(abstractC36466d0, "<this>");
        Class<?> clsM145105h = m145105h(abstractC36466d0.mo148013J0().mo486c());
        if (clsM145105h == null) {
            return null;
        }
        if (C36482i1.m148927l(abstractC36466d0) && ((abstractC36466d0M148140g = C36306e.m148140g(abstractC36466d0)) == null || C36482i1.m148927l(abstractC36466d0M148140g) || AbstractC35802g.m145190s0(abstractC36466d0M148140g))) {
            return null;
        }
        return clsM145105h;
    }

    /* renamed from: e */
    public static final AbstractC36466d0 m145102e(CallableMemberDescriptor callableMemberDescriptor) {
        InterfaceC35854d interfaceC35854d;
        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = callableMemberDescriptor.mo145383g0();
        InterfaceC35926r0 interfaceC35926r0Mo145381d0 = callableMemberDescriptor.mo145381d0();
        if (interfaceC35926r0Mo145383g0 != null) {
            return interfaceC35926r0Mo145383g0.getType();
        }
        if (interfaceC35926r0Mo145381d0 == null) {
            return null;
        }
        if (callableMemberDescriptor instanceof InterfaceC35909j) {
            return interfaceC35926r0Mo145381d0.getType();
        }
        InterfaceC35911k interfaceC35911kMo468b = callableMemberDescriptor.mo468b();
        if (interfaceC35911kMo468b instanceof InterfaceC35854d) {
            interfaceC35854d = (InterfaceC35854d) interfaceC35911kMo468b;
        } else {
            interfaceC35854d = null;
        }
        if (interfaceC35854d == null) {
            return null;
        }
        return interfaceC35854d.mo145407u();
    }

    /* renamed from: g */
    public static final boolean m145104g(CallableMemberDescriptor callableMemberDescriptor) {
        AbstractC36466d0 abstractC36466d0M145102e = m145102e(callableMemberDescriptor);
        if (abstractC36466d0M145102e == null || !C36306e.m148136c(abstractC36466d0M145102e)) {
            return false;
        }
        return true;
    }
}
