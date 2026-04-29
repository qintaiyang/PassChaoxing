package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import r60.C39471e;
import r60.InterfaceC39474h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35898p extends AbstractC35878c {

    /* renamed from: c */
    public final InterfaceC35854d f134398c;

    /* renamed from: d */
    public final C39471e f134399d;

    /* renamed from: p */
    private static /* synthetic */ void m145683p(int i11) {
        String str = (i11 == 1 || i11 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2) ? 2 : 3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i11 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i11 == 1) {
            objArr[1] = "getValue";
        } else if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35898p(@NotNull InterfaceC35854d interfaceC35854d) {
        super(InterfaceC35844e.f134204w0.m145396b());
        if (interfaceC35854d == null) {
            m145683p(0);
        }
        this.f134398c = interfaceC35854d;
        this.f134399d = new C39471e(interfaceC35854d, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        InterfaceC35854d interfaceC35854d = this.f134398c;
        if (interfaceC35854d == null) {
            m145683p(2);
        }
        return interfaceC35854d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0
    @NotNull
    public InterfaceC39474h getValue() {
        C39471e c39471e = this.f134399d;
        if (c39471e == null) {
            m145683p(1);
        }
        return c39471e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    public String toString() {
        return "class " + this.f134398c.getName() + "::this";
    }
}
