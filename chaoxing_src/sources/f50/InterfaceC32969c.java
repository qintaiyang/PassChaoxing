package f50;

import j50.InterfaceC35059b;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36764z;
import kotlin.contracts.InvocationKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC32972f
@InterfaceC35059b
/* renamed from: f50.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC32969c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f50.c$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC32967a m134032a(InterfaceC32969c interfaceC32969c, InterfaceC36764z interfaceC36764z, InvocationKind invocationKind, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
            }
            if ((i11 & 2) != 0) {
                invocationKind = InvocationKind.UNKNOWN;
            }
            return interfaceC32969c.m134031d(interfaceC36764z, invocationKind);
        }
    }

    @InterfaceC35059b
    @NotNull
    /* renamed from: a */
    InterfaceC32973g m134028a();

    @InterfaceC35059b
    @NotNull
    /* renamed from: b */
    InterfaceC32973g m134029b(@Nullable Object obj);

    @InterfaceC35059b
    @NotNull
    /* renamed from: c */
    InterfaceC32974h m134030c();

    @InterfaceC35059b
    @NotNull
    /* renamed from: d */
    <R> InterfaceC32967a m134031d(@NotNull InterfaceC36764z<? extends R> interfaceC36764z, @NotNull InvocationKind invocationKind);
}
