package jp.wasabeef.blurry;

import android.view.View;
import android.view.animation.AlphaAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class Helper {
    public static boolean hasZero(int... iArr) {
        for (int i11 : iArr) {
            if (i11 == 0) {
                return true;
            }
        }
        return false;
    }

    public static void animate(View view, int i11) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(i11);
        view.startAnimation(alphaAnimation);
    }
}
