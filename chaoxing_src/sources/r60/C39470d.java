package r60;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r60.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C39470d extends AbstractC39467a implements InterfaceC39473g {

    /* renamed from: c */
    public final InterfaceC35834a f143213c;

    /* renamed from: c */
    public static /* synthetic */ void m160262c(int i11) {
        String str = i11 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 2 ? 3 : 2];
        if (i11 == 1) {
            objArr[0] = "receiverType";
        } else if (i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else if (i11 != 3) {
            objArr[0] = "callableDescriptor";
        } else {
            objArr[0] = "newType";
        }
        if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else {
            objArr[1] = "getDeclarationDescriptor";
        }
        if (i11 != 2) {
            if (i11 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "replaceType";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39470d(@NotNull InterfaceC35834a interfaceC35834a, @NotNull AbstractC36466d0 abstractC36466d0, @Nullable InterfaceC39474h interfaceC39474h) {
        super(abstractC36466d0, interfaceC39474h);
        if (interfaceC35834a == null) {
            m160262c(0);
        }
        if (abstractC36466d0 == null) {
            m160262c(1);
        }
        this.f143213c = interfaceC35834a;
    }

    public String toString() {
        return getType() + ": Ext {" + this.f143213c + C37850f.f139769d;
    }
}
