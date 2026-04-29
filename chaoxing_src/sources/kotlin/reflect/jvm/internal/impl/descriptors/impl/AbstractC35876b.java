package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35876b extends AbstractC35880d {
    /* renamed from: p */
    public static /* synthetic */ void m145509p(int i11) {
        Object[] objArr = new Object[3];
        switch (i11) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35876b(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull Variance variance, boolean z11, int i11, @NotNull InterfaceC35957t0 interfaceC35957t0, @NotNull InterfaceC35963w0 interfaceC35963w0) {
        super(interfaceC36414m, interfaceC35911k, interfaceC35844e, c36206f, variance, z11, i11, interfaceC35957t0, interfaceC35963w0);
        if (interfaceC36414m == null) {
            m145509p(0);
        }
        if (interfaceC35911k == null) {
            m145509p(1);
        }
        if (interfaceC35844e == null) {
            m145509p(2);
        }
        if (c36206f == null) {
            m145509p(3);
        }
        if (variance == null) {
            m145509p(4);
        }
        if (interfaceC35957t0 == null) {
            m145509p(5);
        }
        if (interfaceC35963w0 == null) {
            m145509p(6);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    public String toString() {
        String str;
        String str2 = "";
        if (!mo145405j()) {
            str = "";
        } else {
            str = "reified ";
        }
        if (mo145406l() != Variance.INVARIANT) {
            str2 = mo145406l() + " ";
        }
        return String.format("%s%s%s", str, str2, getName());
    }
}
