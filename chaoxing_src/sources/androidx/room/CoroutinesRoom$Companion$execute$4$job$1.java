package androidx.room;

import h50.InterfaceC33546d;
import java.util.concurrent.Callable;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37110o0;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", m135786f = "CoroutinesRoom.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CoroutinesRoom$Companion$execute$4$job$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ Callable<R> $callable;
    final /* synthetic */ InterfaceC37109o<R> $continuation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesRoom$Companion$execute$4$job$1(Callable<R> callable, InterfaceC37109o<? super R> interfaceC37109o, InterfaceC35446e<? super CoroutinesRoom$Companion$execute$4$job$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$callable = callable;
        this.$continuation = interfaceC37109o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        return new CoroutinesRoom$Companion$execute$4$job$1(this.$callable, this.$continuation, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((CoroutinesRoom$Companion$execute$4$job$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        C35460b.m143544l();
        if (this.label == 0) {
            C35328a1.m140697n(obj);
            try {
                Object objCall = this.$callable.call();
                InterfaceC35446e interfaceC35446e = this.$continuation;
                Result.C35324a c35324a = Result.Companion;
                interfaceC35446e.resumeWith(Result.m170506constructorimpl(objCall));
            } catch (Throwable th2) {
                InterfaceC35446e interfaceC35446e2 = this.$continuation;
                Result.C35324a c35324a2 = Result.Companion;
                interfaceC35446e2.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
            }
            return C35487h2.f133515a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
