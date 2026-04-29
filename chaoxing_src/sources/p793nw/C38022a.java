package p793nw;

import android.animation.Animator;
import android.animation.ValueAnimator;
import pw.AbstractC39145f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C38022a {
    /* renamed from: b */
    public static boolean m156609b(AbstractC39145f... sprites) {
        for (AbstractC39145f abstractC39145f : sprites) {
            if (abstractC39145f.isRunning()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static void m156612e(AbstractC39145f... sprites) {
        for (AbstractC39145f abstractC39145f : sprites) {
            abstractC39145f.start();
        }
    }

    /* renamed from: g */
    public static void m156614g(AbstractC39145f... sprites) {
        for (AbstractC39145f abstractC39145f : sprites) {
            abstractC39145f.stop();
        }
    }

    /* renamed from: a */
    public static boolean m156608a(ValueAnimator animator) {
        return animator != null && animator.isRunning();
    }

    /* renamed from: c */
    public static boolean m156610c(ValueAnimator animator) {
        return animator != null && animator.isStarted();
    }

    /* renamed from: d */
    public static void m156611d(Animator animator) {
        if (animator == null || animator.isStarted()) {
            return;
        }
        animator.start();
    }

    /* renamed from: f */
    public static void m156613f(Animator animator) {
        if (animator == null || animator.isRunning()) {
            return;
        }
        animator.end();
    }
}
