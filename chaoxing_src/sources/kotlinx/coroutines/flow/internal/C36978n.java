package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33545c;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.internal.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36978n<T> implements InterfaceC35446e<T>, InterfaceC33545c {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35446e<T> f137132a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35450i f137133b;

    @Override // h50.InterfaceC33545c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<T> interfaceC35446e = this.f137132a;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return this.f137133b;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) {
        this.f137132a.resumeWith(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36978n(@NotNull InterfaceC35446e<? super T> interfaceC35446e, @NotNull InterfaceC35450i interfaceC35450i) {
        this.f137132a = interfaceC35446e;
        this.f137133b = interfaceC35450i;
    }
}
