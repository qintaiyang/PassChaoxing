package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC35892j extends AbstractC35890i implements InterfaceC35913l {

    /* renamed from: c */
    @NotNull
    public final InterfaceC35911k f134324c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC35957t0 f134325d;

    /* renamed from: p */
    private static /* synthetic */ void m145570p(int i11) {
        String str = (i11 == 4 || i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getOriginal";
        } else if (i11 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i11 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 4 && i11 != 5 && i11 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35892j(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35844e, c36206f);
        if (interfaceC35911k == null) {
            m145570p(0);
        }
        if (interfaceC35844e == null) {
            m145570p(1);
        }
        if (c36206f == null) {
            m145570p(2);
        }
        if (interfaceC35957t0 == null) {
            m145570p(3);
        }
        this.f134324c = interfaceC35911k;
        this.f134325d = interfaceC35957t0;
    }

    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        InterfaceC35911k interfaceC35911k = this.f134324c;
        if (interfaceC35911k == null) {
            m145570p(5);
        }
        return interfaceC35911k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 interfaceC35957t0 = this.f134325d;
        if (interfaceC35957t0 == null) {
            m145570p(6);
        }
        return interfaceC35957t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35917n mo145348a() {
        InterfaceC35917n interfaceC35917n = (InterfaceC35917n) super.mo145348a();
        if (interfaceC35917n == null) {
            m145570p(4);
        }
        return interfaceC35917n;
    }
}
