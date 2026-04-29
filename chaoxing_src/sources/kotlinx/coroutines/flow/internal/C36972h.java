package kotlinx.coroutines.flow.internal;

import kotlin.InterfaceC36762y0;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.internal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36972h {
    @InterfaceC36762y0
    /* renamed from: a */
    public static final int m152279a(int i11) {
        if (i11 >= 0) {
            return i11;
        }
        throw new ArithmeticException("Index overflow has happened");
    }

    /* renamed from: b */
    public static final void m152280b(@NotNull AbortFlowException abortFlowException, @NotNull InterfaceC36952f<?> interfaceC36952f) {
        if (abortFlowException.owner != interfaceC36952f) {
            throw abortFlowException;
        }
    }
}
