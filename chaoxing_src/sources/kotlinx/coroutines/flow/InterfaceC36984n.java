package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36984n<T> extends InterfaceC36951e<T> {
    @NotNull
    /* renamed from: a */
    List<T> mo152049a();

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e);
}
