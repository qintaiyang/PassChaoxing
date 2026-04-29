package p556ew;

import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ew.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32909a {
    /* renamed from: a */
    public static Animation m133775a() {
        return m133783i(0.0f, 0.0f, -1.0f, 0.0f);
    }

    /* renamed from: d */
    public static Animation m133778d() {
        return m133783i(0.0f, 0.0f, -1.0f, 0.0f);
    }

    /* renamed from: e */
    public static Animation m133779e() {
        return m133783i(0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* renamed from: f */
    public static Animation m133780f() {
        return m133783i(0.0f, -1.0f, 0.0f, 0.0f);
    }

    /* renamed from: g */
    public static Animation m133781g() {
        return m133783i(0.0f, 1.0f, 0.0f, 0.0f);
    }

    /* renamed from: h */
    public static Animation m133782h() {
        return m133783i(0.0f, 0.0f, 0.0f, -1.0f);
    }

    /* renamed from: b */
    public static Animation m133776b() {
        return m133783i(-1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: c */
    public static Animation m133777c() {
        return m133783i(1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: i */
    public static Animation m133783i(float fromValueX, float toValueX, float fromeValueY, float toValueY) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, fromValueX, 1, toValueX, 1, fromeValueY, 1, toValueY);
        translateAnimation.setDuration(800L);
        return translateAnimation;
    }
}
