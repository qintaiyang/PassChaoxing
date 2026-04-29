package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35841b;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC35890i extends C35841b implements InterfaceC35911k {

    /* renamed from: b */
    @NotNull
    public final C36206f f134319b;

    /* renamed from: p */
    private static /* synthetic */ void m145565p(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 5 || i11 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i11 != 2 && i11 != 3) {
            if (i11 == 4) {
                objArr[2] = "toString";
            } else if (i11 != 5 && i11 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35890i(@NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f) {
        super(interfaceC35844e);
        if (interfaceC35844e == null) {
            m145565p(0);
        }
        if (c36206f == null) {
            m145565p(1);
        }
        this.f134319b = c36206f;
    }

    @NotNull
    /* renamed from: p0 */
    public static String m145566p0(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m145565p(4);
        }
        try {
            String str = DescriptorRenderer.f135542j.mo147683s(interfaceC35911k) + "[" + interfaceC35911k.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC35911k)) + "]";
            if (str == null) {
                m145565p(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = interfaceC35911k.getClass().getSimpleName() + " " + interfaceC35911k.getName();
            if (str2 == null) {
                m145565p(6);
            }
            return str2;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35861f0
    @NotNull
    public C36206f getName() {
        C36206f c36206f = this.f134319b;
        if (c36206f == null) {
            m145565p(2);
        }
        return c36206f;
    }

    public String toString() {
        return m145566p0(this);
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC35911k mo145348a() {
        return this;
    }
}
