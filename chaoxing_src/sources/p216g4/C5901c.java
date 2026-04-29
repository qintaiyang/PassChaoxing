package p216g4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5901c implements InterfaceC5900b {

    /* renamed from: b */
    public static final float f18522b = 0.5f;

    /* renamed from: a */
    public final float f18523a;

    public C5901c() {
        this(0.5f);
    }

    public C5901c(float f10) {
        this.f18523a = f10;
    }

    @Override // p216g4.InterfaceC5900b
    /* renamed from: a */
    public Animator[] mo19905a(View view) {
        return new ObjectAnimator[]{ObjectAnimator.ofFloat(view, "scaleX", this.f18523a, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", this.f18523a, 1.0f)};
    }
}
