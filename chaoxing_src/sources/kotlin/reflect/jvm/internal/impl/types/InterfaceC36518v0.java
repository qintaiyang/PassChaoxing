package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36518v0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.v0$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ C36520w0 m149051a(InterfaceC36518v0 interfaceC36518v0, InterfaceC35844e interfaceC35844e, InterfaceC36526z0 interfaceC36526z0, InterfaceC35911k interfaceC35911k, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i11 & 2) != 0) {
                interfaceC36526z0 = null;
            }
            if ((i11 & 4) != 0) {
                interfaceC35911k = null;
            }
            return interfaceC36518v0.mo148950a(interfaceC35844e, interfaceC36526z0, interfaceC35911k);
        }
    }

    @NotNull
    /* renamed from: a */
    C36520w0 mo148950a(@NotNull InterfaceC35844e interfaceC35844e, @Nullable InterfaceC36526z0 interfaceC36526z0, @Nullable InterfaceC35911k interfaceC35911k);
}
