package androidx.core.animation;

import android.animation.Animator;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,123:1\n91#1,14:124\n91#1,14:138\n91#1,14:152\n91#1,14:166\n*S KotlinDebug\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n30#1:124,14\n41#1:138,14\n52#1:152,14\n62#1:166,14\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AnimatorKt {
    @NotNull
    public static final Animator.AnimatorPauseListener doOnPause(@NotNull Animator animator, @NotNull InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l) {
        return addPauseListener$default(animator, null, interfaceC39210l, 1, null);
    }

    @NotNull
    public static final Animator.AnimatorPauseListener doOnResume(@NotNull Animator animator, @NotNull InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l) {
        return addPauseListener$default(animator, interfaceC39210l, null, 2, null);
    }

    @NotNull
    public static final Animator.AnimatorListener addListener(@NotNull Animator animator, @NotNull InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l, @NotNull InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l2, @NotNull InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l3, @NotNull InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l4) {
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(interfaceC39210l4, interfaceC39210l, interfaceC39210l3, interfaceC39210l2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static /* synthetic */ Animator.AnimatorListener addListener$default(Animator animator, InterfaceC39210l interfaceC39210l, InterfaceC39210l interfaceC39210l2, InterfaceC39210l interfaceC39210l3, InterfaceC39210l interfaceC39210l4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39210l = new InterfaceC39210l<Animator, C35487h2>() { // from class: androidx.core.animation.AnimatorKt.addListener.1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Animator animator2) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Animator animator2) {
                    invoke2(animator2);
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            interfaceC39210l2 = new InterfaceC39210l<Animator, C35487h2>() { // from class: androidx.core.animation.AnimatorKt.addListener.2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Animator animator2) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Animator animator2) {
                    invoke2(animator2);
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 4) != 0) {
            interfaceC39210l3 = new InterfaceC39210l<Animator, C35487h2>() { // from class: androidx.core.animation.AnimatorKt.addListener.3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Animator animator2) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Animator animator2) {
                    invoke2(animator2);
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 8) != 0) {
            interfaceC39210l4 = new InterfaceC39210l<Animator, C35487h2>() { // from class: androidx.core.animation.AnimatorKt.addListener.4
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Animator animator2) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Animator animator2) {
                    invoke2(animator2);
                    return C35487h2.f133515a;
                }
            };
        }
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(interfaceC39210l4, interfaceC39210l, interfaceC39210l3, interfaceC39210l2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    @NotNull
    public static final Animator.AnimatorPauseListener addPauseListener(@NotNull Animator animator, @NotNull final InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l, @NotNull final InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l2) {
        Animator.AnimatorPauseListener animatorPauseListener = new Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$addPauseListener$listener$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(@NotNull Animator animator2) {
                interfaceC39210l2.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(@NotNull Animator animator2) {
                interfaceC39210l.invoke(animator2);
            }
        };
        animator.addPauseListener(animatorPauseListener);
        return animatorPauseListener;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(Animator animator, InterfaceC39210l interfaceC39210l, InterfaceC39210l interfaceC39210l2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39210l = new InterfaceC39210l<Animator, C35487h2>() { // from class: androidx.core.animation.AnimatorKt.addPauseListener.1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Animator animator2) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Animator animator2) {
                    invoke2(animator2);
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            interfaceC39210l2 = new InterfaceC39210l<Animator, C35487h2>() { // from class: androidx.core.animation.AnimatorKt.addPauseListener.2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Animator animator2) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Animator animator2) {
                    invoke2(animator2);
                    return C35487h2.f133515a;
                }
            };
        }
        return addPauseListener(animator, interfaceC39210l, interfaceC39210l2);
    }

    @NotNull
    public static final Animator.AnimatorListener doOnCancel(@NotNull Animator animator, @NotNull final InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l) {
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator2) {
                interfaceC39210l.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @NotNull
    public static final Animator.AnimatorListener doOnEnd(@NotNull Animator animator, @NotNull final InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l) {
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator2) {
                interfaceC39210l.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @NotNull
    public static final Animator.AnimatorListener doOnRepeat(@NotNull Animator animator, @NotNull final InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l) {
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator2) {
                interfaceC39210l.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @NotNull
    public static final Animator.AnimatorListener doOnStart(@NotNull Animator animator, @NotNull final InterfaceC39210l<? super Animator, C35487h2> interfaceC39210l) {
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator2) {
                interfaceC39210l.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }
}
