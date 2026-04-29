package androidx.activity.contextaware;

import android.content.Context;
import kotlin.C35328a1;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37109o;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {
    final /* synthetic */ InterfaceC37109o<R> $co;
    final /* synthetic */ InterfaceC39210l<Context, R> $onContextAvailable;

    public ContextAwareKt$withContextAvailable$2$listener$1(InterfaceC37109o<R> interfaceC37109o, InterfaceC39210l<Context, R> interfaceC39210l) {
        this.$co = interfaceC37109o;
        this.$onContextAvailable = interfaceC39210l;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(@NotNull Context context) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(context, "context");
        InterfaceC35446e interfaceC35446e = this.$co;
        InterfaceC39210l<Context, R> interfaceC39210l = this.$onContextAvailable;
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(interfaceC39210l.invoke(context));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        interfaceC35446e.resumeWith(objM170506constructorimpl);
    }
}
