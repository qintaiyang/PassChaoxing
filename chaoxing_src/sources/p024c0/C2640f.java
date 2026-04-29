package p024c0;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import com.airbnb.lottie.C3152k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2640f {

    /* renamed from: b */
    public static final C2640f f2052b = new C2640f();

    /* renamed from: a */
    public final LruCache<String, C3152k> f2053a = new LruCache<>(20);

    /* renamed from: c */
    public static C2640f m2050c() {
        return f2052b;
    }

    /* renamed from: a */
    public void m2051a() {
        this.f2053a.evictAll();
    }

    @Nullable
    /* renamed from: b */
    public C3152k m2052b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f2053a.get(str);
    }

    /* renamed from: d */
    public void m2053d(@Nullable String str, C3152k c3152k) {
        if (str == null) {
            return;
        }
        this.f2053a.put(str, c3152k);
    }

    /* renamed from: e */
    public void m2054e(int i9) {
        this.f2053a.resize(i9);
    }

    @VisibleForTesting
    public C2640f() {
    }
}
