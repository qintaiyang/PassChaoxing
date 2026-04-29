package com.airbnb.lottie;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3722z0 {

    /* renamed from: a */
    public final Map<String, String> f7344a;

    /* renamed from: b */
    @Nullable
    public final LottieAnimationView f7345b;

    /* renamed from: c */
    @Nullable
    public final LottieDrawable f7346c;

    /* renamed from: d */
    public boolean f7347d;

    @VisibleForTesting
    public C3722z0() {
        this.f7344a = new HashMap();
        this.f7347d = true;
        this.f7345b = null;
        this.f7346c = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public final String m9646c(String str, String str2) {
        if (this.f7347d && this.f7344a.containsKey(str2)) {
            return this.f7344a.get(str2);
        }
        String strM9645b = m9645b(str, str2);
        if (this.f7347d) {
            this.f7344a.put(str2, strM9645b);
        }
        return strM9645b;
    }

    /* renamed from: d */
    public final void m9647d() {
        LottieAnimationView lottieAnimationView = this.f7345b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        LottieDrawable lottieDrawable = this.f7346c;
        if (lottieDrawable != null) {
            lottieDrawable.invalidateSelf();
        }
    }

    /* renamed from: e */
    public void m9648e() {
        this.f7344a.clear();
        m9647d();
    }

    /* renamed from: f */
    public void m9649f(String str) {
        this.f7344a.remove(str);
        m9647d();
    }

    /* renamed from: g */
    public void m9650g(boolean z11) {
        this.f7347d = z11;
    }

    /* renamed from: h */
    public void m9651h(String str, String str2) {
        this.f7344a.put(str, str2);
        m9647d();
    }

    /* renamed from: b */
    public String m9645b(String str, String str2) {
        return m9644a(str2);
    }

    public C3722z0(LottieAnimationView lottieAnimationView) {
        this.f7344a = new HashMap();
        this.f7347d = true;
        this.f7345b = lottieAnimationView;
        this.f7346c = null;
    }

    public C3722z0(LottieDrawable lottieDrawable) {
        this.f7344a = new HashMap();
        this.f7347d = true;
        this.f7346c = lottieDrawable;
        this.f7345b = null;
    }

    /* renamed from: a */
    public String m9644a(String str) {
        return str;
    }
}
