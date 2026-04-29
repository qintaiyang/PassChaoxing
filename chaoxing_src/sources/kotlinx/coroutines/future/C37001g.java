package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.future.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37001g<T> implements BiFunction<T, Throwable, C35487h2> {

    @InterfaceC38922g
    @Nullable
    public volatile InterfaceC35446e<? super T> cont;

    /* renamed from: a */
    public void m152330a(@Nullable T t11, @Nullable Throwable th2) {
        Throwable cause;
        InterfaceC35446e<? super T> interfaceC35446e = this.cont;
        if (interfaceC35446e == null) {
            return;
        }
        if (th2 == null) {
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(t11));
            return;
        }
        CompletionException completionExceptionM152328a = C36998d.m152327a(th2) ? C36999e.m152328a(th2) : null;
        if (completionExceptionM152328a != null && (cause = completionExceptionM152328a.getCause()) != null) {
            th2 = cause;
        }
        Result.C35324a c35324a2 = Result.Companion;
        interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ C35487h2 apply(Object obj, Throwable th2) {
        m152330a(obj, th2);
        return C35487h2.f133515a;
    }

    public C37001g(@Nullable InterfaceC35446e<? super T> interfaceC35446e) {
        this.cont = interfaceC35446e;
    }
}
