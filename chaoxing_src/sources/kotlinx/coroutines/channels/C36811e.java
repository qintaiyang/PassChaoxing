package kotlinx.coroutines.channels;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36811e {

    /* renamed from: a */
    @NotNull
    public static final C37063p0 f136780a = new C37063p0("NO_ELEMENT");

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and StateFlow, and is no longer supported")
    @InterfaceC37127r2
    @NotNull
    /* renamed from: a */
    public static final <E> InterfaceC36810d<E> m151481a(int i11) {
        if (i11 == -2) {
            return new BroadcastChannelImpl(InterfaceC36813g.f136788z0.m151491a());
        }
        if (i11 == -1) {
            return new C36819m();
        }
        if (i11 == 0) {
            throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
        }
        if (i11 != Integer.MAX_VALUE) {
            return new BroadcastChannelImpl(i11);
        }
        throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
    }
}
