package r60;

import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC39467a implements InterfaceC39474h {

    /* renamed from: a */
    public final AbstractC36466d0 f143207a;

    /* renamed from: b */
    public final InterfaceC39474h f143208b;

    /* renamed from: c */
    private static /* synthetic */ void m160259c(int i11) {
        String str = (i11 == 1 || i11 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2) ? 2 : 3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i11 == 1) {
            objArr[1] = "getType";
        } else if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i11 != 1 && i11 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public AbstractC39467a(@NotNull AbstractC36466d0 abstractC36466d0, @Nullable InterfaceC39474h interfaceC39474h) {
        if (abstractC36466d0 == null) {
            m160259c(0);
        }
        this.f143207a = abstractC36466d0;
        this.f143208b = interfaceC39474h == null ? this : interfaceC39474h;
    }

    @Override // r60.InterfaceC39474h
    @NotNull
    public AbstractC36466d0 getType() {
        AbstractC36466d0 abstractC36466d0 = this.f143207a;
        if (abstractC36466d0 == null) {
            m160259c(1);
        }
        return abstractC36466d0;
    }
}
