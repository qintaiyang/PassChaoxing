package androidx.core.animation;

import android.animation.Animator;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n*L\n1#1,123:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    final /* synthetic */ InterfaceC39210l<Animator, C35487h2> $onCancel;
    final /* synthetic */ InterfaceC39210l<Animator, C35487h2> $onEnd;
    final /* synthetic */ InterfaceC39210l<Animator, C35487h2> $onRepeat;
    final /* synthetic */ InterfaceC39210l<Animator, C35487h2> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addListener$listener$1(InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l, InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l2, InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l3, InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l4) {
        this.$onRepeat = interfaceC39210l;
        this.$onEnd = interfaceC39210l2;
        this.$onCancel = interfaceC39210l3;
        this.$onStart = interfaceC39210l4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@NotNull Animator animator) {
        this.$onCancel.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animator) {
        this.$onEnd.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@NotNull Animator animator) {
        this.$onRepeat.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NotNull Animator animator) {
        this.$onStart.invoke(animator);
    }
}
