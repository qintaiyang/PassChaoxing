package com.airbnb.lottie;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3197z0 {

    /* renamed from: a */
    public final Map<String, String> f5617a;

    /* renamed from: b */
    @Nullable
    public final LottieAnimationView f5618b;

    /* renamed from: c */
    @Nullable
    public final LottieDrawable f5619c;

    /* renamed from: d */
    public boolean f5620d;

    @VisibleForTesting
    public C3197z0() {
        this.f5617a = new HashMap();
        this.f5620d = true;
        this.f5618b = null;
        this.f5619c = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public final String m6358c(String str, String str2) {
        if (this.f5620d && this.f5617a.containsKey(str2)) {
            return this.f5617a.get(str2);
        }
        String strM6357b = m6357b(str, str2);
        if (this.f5620d) {
            this.f5617a.put(str2, strM6357b);
        }
        return strM6357b;
    }

    /* renamed from: d */
    public final void m6359d() {
        LottieAnimationView lottieAnimationView = this.f5618b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        LottieDrawable lottieDrawable = this.f5619c;
        if (lottieDrawable != null) {
            lottieDrawable.invalidateSelf();
        }
    }

    /* renamed from: e */
    public void m6360e() {
        this.f5617a.clear();
        m6359d();
    }

    /* renamed from: f */
    public void m6361f(String str) {
        this.f5617a.remove(str);
        m6359d();
    }

    /* renamed from: g */
    public void m6362g(boolean z9) {
        this.f5620d = z9;
    }

    /* renamed from: h */
    public void m6363h(String str, String str2) {
        this.f5617a.put(str, str2);
        m6359d();
    }

    /* renamed from: b */
    public String m6357b(String str, String str2) {
        return m6356a(str2);
    }

    public C3197z0(LottieAnimationView lottieAnimationView) {
        this.f5617a = new HashMap();
        this.f5620d = true;
        this.f5618b = lottieAnimationView;
        this.f5619c = null;
    }

    public C3197z0(LottieDrawable lottieDrawable) {
        this.f5617a = new HashMap();
        this.f5620d = true;
        this.f5619c = lottieDrawable;
        this.f5618b = null;
    }

    /* renamed from: a */
    public String m6356a(String str) {
        return str;
    }
}
