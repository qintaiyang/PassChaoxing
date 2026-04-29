package p216g4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5899a implements InterfaceC5900b {

    /* renamed from: b */
    public static final float f18520b = 0.0f;

    /* renamed from: a */
    public final float f18521a;

    public C5899a() {
        this(0.0f);
    }

    public C5899a(float f10) {
        this.f18521a = f10;
    }

    @Override // p216g4.InterfaceC5900b
    /* renamed from: a */
    public Animator[] mo19905a(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f18521a, 1.0f)};
    }
}
