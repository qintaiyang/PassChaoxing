package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import org.jetbrains.annotations.NotNull;
import r60.InterfaceC39474h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35879c0 extends AbstractC35878c {

    /* renamed from: e */
    public static final /* synthetic */ boolean f134281e = false;

    /* renamed from: c */
    public final InterfaceC35911k f134282c;

    /* renamed from: d */
    public InterfaceC39474h f134283d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C35879c0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35844e interfaceC35844e) {
        this(interfaceC35911k, interfaceC39474h, interfaceC35844e, C36208h.f135314i);
        if (interfaceC35911k == null) {
            m145516p(0);
        }
        if (interfaceC39474h == null) {
            m145516p(1);
        }
        if (interfaceC35844e == null) {
            m145516p(2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35879c0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f) {
        super(interfaceC35844e, c36206f);
        if (interfaceC35911k == null) {
            m145516p(3);
        }
        if (interfaceC39474h == null) {
            m145516p(4);
        }
        if (interfaceC35844e == null) {
            m145516p(5);
        }
        if (c36206f == null) {
            m145516p(6);
        }
        this.f134282c = interfaceC35911k;
        this.f134283d = interfaceC39474h;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145516p(int i11) {
        String str = (i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i11 == 7) {
            objArr[1] = "getValue";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i11) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        InterfaceC35911k interfaceC35911k = this.f134282c;
        if (interfaceC35911k == null) {
            m145516p(8);
        }
        return interfaceC35911k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0
    @NotNull
    public InterfaceC39474h getValue() {
        InterfaceC39474h interfaceC39474h = this.f134283d;
        if (interfaceC39474h == null) {
            m145516p(7);
        }
        return interfaceC39474h;
    }
}
