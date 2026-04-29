package kotlinx.coroutines.debug.internal;

import h50.InterfaceC33545c;
import kotlin.InterfaceC36762y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.debug.internal.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36850i implements InterfaceC33545c {

    /* renamed from: a */
    @Nullable
    public final InterfaceC33545c f136877a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public final StackTraceElement f136878b;

    @Override // h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        return this.f136877a;
    }

    @Override // h50.InterfaceC33545c
    @NotNull
    public StackTraceElement getStackTraceElement() {
        return this.f136878b;
    }

    public C36850i(@Nullable InterfaceC33545c interfaceC33545c, @NotNull StackTraceElement stackTraceElement) {
        this.f136877a = interfaceC33545c;
        this.f136878b = stackTraceElement;
    }
}
