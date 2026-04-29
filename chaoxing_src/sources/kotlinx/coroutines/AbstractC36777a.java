package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36777a<T> extends JobSupport implements InterfaceC36798c2, InterfaceC35446e<T>, InterfaceC37110o0 {

    @NotNull
    private final InterfaceC35450i context;

    @Override // kotlin.coroutines.InterfaceC35446e
    public final void resumeWith(@NotNull Object obj) {
        Object objMakeCompletingOnce$kotlinx_coroutines_core = makeCompletingOnce$kotlinx_coroutines_core(C37018h0.m152354d(obj, null, 1, null));
        if (objMakeCompletingOnce$kotlinx_coroutines_core == C37087j2.f137270b) {
            return;
        }
        afterResume(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    @Override // kotlinx.coroutines.JobSupport
    @NotNull
    public String cancellationExceptionMessage() {
        return C37125r0.m152748a(this) + " was cancelled";
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public final InterfaceC35450i getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.InterfaceC37110o0
    @NotNull
    public InterfaceC35450i getCoroutineContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void handleOnCompletionException$kotlinx_coroutines_core(@NotNull Throwable th2) {
        C37095l0.m152673b(this.context, th2);
    }

    @Override // kotlinx.coroutines.JobSupport
    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        String strM151009b = CoroutineContextKt.m151009b(this.context);
        if (strM151009b == null) {
            return super.nameString$kotlinx_coroutines_core();
        }
        return C36700v0.f136558b + strM151009b + "\":" + super.nameString$kotlinx_coroutines_core();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.JobSupport
    public final void onCompletionInternal(@Nullable Object obj) {
        if (!(obj instanceof C36796c0)) {
            onCompleted(obj);
        } else {
            C36796c0 c36796c0 = (C36796c0) obj;
            onCancelled(c36796c0.f136713a, c36796c0.m151159a());
        }
    }

    public AbstractC36777a(@NotNull InterfaceC35450i interfaceC35450i, boolean z11, boolean z12) {
        super(z12);
        if (z11) {
            initParentJob((InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0));
        }
        this.context = interfaceC35450i.plus(this);
    }

    public void afterResume(@Nullable Object obj) {
        afterCompletion(obj);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public boolean isActive() {
        return super.isActive();
    }

    public final <R> void start(@NotNull CoroutineStart coroutineStart, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        coroutineStart.invoke(interfaceC39214p, r11, this);
    }

    public static /* synthetic */ void getContext$annotations() {
    }

    public void onCompleted(T t11) {
    }

    public void onCancelled(@NotNull Throwable th2, boolean z11) {
    }
}
