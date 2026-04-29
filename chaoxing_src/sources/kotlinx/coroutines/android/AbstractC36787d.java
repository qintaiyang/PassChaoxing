package kotlinx.coroutines.android;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC37102m2;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37230w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.android.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36787d extends AbstractC37102m2 implements InterfaceC37230w0 {
    public /* synthetic */ AbstractC36787d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: n0 */
    public abstract AbstractC36787d mo151095n0();

    public AbstractC36787d() {
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    public Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return InterfaceC37230w0.a.m153174a(this, j11, interfaceC35446e);
    }

    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC37230w0.a.m153175b(this, j11, runnable, interfaceC35450i);
    }
}
