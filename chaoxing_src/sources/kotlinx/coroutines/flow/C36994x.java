package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36994x implements InterfaceC36952f<Object> {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final Throwable f137153a;

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(@Nullable Object obj, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        throw this.f137153a;
    }

    public C36994x(@NotNull Throwable th2) {
        this.f137153a = th2;
    }
}
