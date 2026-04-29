package androidx.core.util;

import androidx.annotation.RequiresApi;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ConsumerKt")
@RequiresApi(24)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ConsumerKt {
    @RequiresApi(24)
    @NotNull
    public static final <T> java.util.function.Consumer<T> asConsumer(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return C1341a.m1793a(new ContinuationConsumer(interfaceC35446e));
    }
}
