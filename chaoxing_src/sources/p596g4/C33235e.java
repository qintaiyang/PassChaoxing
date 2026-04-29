package p596g4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33235e implements InterfaceC33232b {
    @Override // p596g4.InterfaceC33232b
    /* renamed from: a */
    public Animator[] mo134916a(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "translationX", -view.getRootView().getWidth(), 0.0f)};
    }
}
