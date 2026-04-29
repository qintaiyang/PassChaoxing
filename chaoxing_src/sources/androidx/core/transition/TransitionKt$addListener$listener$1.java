package androidx.core.transition;

import android.transition.Transition;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n*L\n1#1,76:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    final /* synthetic */ InterfaceC39210l<Transition, C35487h2> $onCancel;
    final /* synthetic */ InterfaceC39210l<Transition, C35487h2> $onEnd;
    final /* synthetic */ InterfaceC39210l<Transition, C35487h2> $onPause;
    final /* synthetic */ InterfaceC39210l<Transition, C35487h2> $onResume;
    final /* synthetic */ InterfaceC39210l<Transition, C35487h2> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionKt$addListener$listener$1(InterfaceC39210l<? super Transition, C35487h2> interfaceC39210l, InterfaceC39210l<? super Transition, C35487h2> interfaceC39210l2, InterfaceC39210l<? super Transition, C35487h2> interfaceC39210l3, InterfaceC39210l<? super Transition, C35487h2> interfaceC39210l4, InterfaceC39210l<? super Transition, C35487h2> interfaceC39210l5) {
        this.$onEnd = interfaceC39210l;
        this.$onResume = interfaceC39210l2;
        this.$onPause = interfaceC39210l3;
        this.$onCancel = interfaceC39210l4;
        this.$onStart = interfaceC39210l5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(@NotNull Transition transition) {
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(@NotNull Transition transition) {
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(@NotNull Transition transition) {
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(@NotNull Transition transition) {
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(@NotNull Transition transition) {
        this.$onStart.invoke(transition);
    }
}
