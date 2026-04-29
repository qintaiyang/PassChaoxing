package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.InterfaceC36798c2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.future.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36997c<T> extends AbstractC36777a<T> implements BiFunction<T, Throwable, C35487h2> {

    /* renamed from: a */
    @NotNull
    public final CompletableFuture<T> f137154a;

    public C36997c(@NotNull InterfaceC35450i interfaceC35450i, @NotNull CompletableFuture<T> completableFuture) {
        super(interfaceC35450i, true, true);
        this.f137154a = completableFuture;
    }

    /* renamed from: k0 */
    public void m152326k0(@Nullable T t11, @Nullable Throwable th2) {
        InterfaceC36798c2.a.m151162b(this, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ C35487h2 apply(Object obj, Throwable th2) {
        m152326k0(obj, th2);
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        this.f137154a.completeExceptionally(th2);
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCompleted(T t11) {
        this.f137154a.complete(t11);
    }
}
