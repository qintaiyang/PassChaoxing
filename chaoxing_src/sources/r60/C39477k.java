package r60;

import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r60.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C39477k extends AbstractC39467a {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C39477k(@NotNull AbstractC36466d0 abstractC36466d0) {
        this(abstractC36466d0, null);
        if (abstractC36466d0 == null) {
            m160266c(0);
        }
    }

    /* renamed from: c */
    private static /* synthetic */ void m160266c(int i11) {
        Object[] objArr = new Object[3];
        if (i11 != 2) {
            objArr[0] = "type";
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i11 != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "replaceType";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39477k(@NotNull AbstractC36466d0 abstractC36466d0, @Nullable InterfaceC39474h interfaceC39474h) {
        super(abstractC36466d0, interfaceC39474h);
        if (abstractC36466d0 == null) {
            m160266c(1);
        }
    }

    public String toString() {
        return "{Transient} : " + getType();
    }
}
