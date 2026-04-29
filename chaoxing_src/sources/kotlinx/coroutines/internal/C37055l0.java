package kotlinx.coroutines.internal;

import h50.InterfaceC33545c;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.C37018h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37055l0<T> extends AbstractC36777a<T> implements InterfaceC33545c {

    @InterfaceC38922g
    @NotNull
    public final InterfaceC35446e<T> uCont;

    /* JADX WARN: Multi-variable type inference failed */
    public C37055l0(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        super(interfaceC35450i, true, true);
        this.uCont = interfaceC35446e;
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean isScopedCoroutine() {
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void afterCompletion(@Nullable Object obj) {
        C37056m.m152501e(IntrinsicsKt__IntrinsicsJvmKt.m143537e(this.uCont), C37018h0.m152351a(obj, this.uCont), null, 2, null);
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void afterResume(@Nullable Object obj) {
        InterfaceC35446e<T> interfaceC35446e = this.uCont;
        interfaceC35446e.resumeWith(C37018h0.m152351a(obj, interfaceC35446e));
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public final InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<T> interfaceC35446e = this.uCont;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }
}
