package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.builtins.C35795b;
import kotlin.reflect.jvm.internal.impl.builtins.C35796c;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35960v;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36000f {
    /* renamed from: a */
    public static /* synthetic */ void m146012a(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "companionObject";
        } else if (i11 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i11 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i11 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i11 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: c */
    public static boolean m146014c(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m146012a(1);
        }
        return C36302d.m148105x(interfaceC35911k) && C36302d.m148104w(interfaceC35911k.mo468b()) && !m146015d((InterfaceC35854d) interfaceC35911k);
    }

    /* renamed from: e */
    public static boolean m146016e(@NotNull InterfaceC35920o0 interfaceC35920o0) {
        if (interfaceC35920o0 == null) {
            m146012a(0);
        }
        if (interfaceC35920o0.mo145351h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            return false;
        }
        if (m146014c(interfaceC35920o0.mo468b())) {
            return true;
        }
        return C36302d.m148105x(interfaceC35920o0.mo468b()) && m146013b(interfaceC35920o0);
    }

    /* renamed from: b */
    public static boolean m146013b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        InterfaceC35960v interfaceC35960vMo145727Q;
        if (callableMemberDescriptor == null) {
            m146012a(3);
        }
        if ((callableMemberDescriptor instanceof InterfaceC35920o0) && (interfaceC35960vMo145727Q = ((InterfaceC35920o0) callableMemberDescriptor).mo145727Q()) != null && interfaceC35960vMo145727Q.getAnnotations().mo145391f0(C36041s.f134840b)) {
            return true;
        }
        return callableMemberDescriptor.getAnnotations().mo145391f0(C36041s.f134840b);
    }

    /* renamed from: d */
    public static boolean m146015d(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m146012a(2);
        }
        return C35796c.m145129a(C35795b.f133963a, interfaceC35854d);
    }
}
