package p596g4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33233c implements InterfaceC33232b {

    /* renamed from: b */
    public static final float f127650b = 0.5f;

    /* renamed from: a */
    public final float f127651a;

    public C33233c() {
        this(0.5f);
    }

    public C33233c(float f11) {
        this.f127651a = f11;
    }

    @Override // p596g4.InterfaceC33232b
    /* renamed from: a */
    public Animator[] mo134916a(View view) {
        return new ObjectAnimator[]{ObjectAnimator.ofFloat(view, "scaleX", this.f127651a, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", this.f127651a, 1.0f)};
    }
}
