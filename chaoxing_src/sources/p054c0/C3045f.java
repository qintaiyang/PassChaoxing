package p054c0;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import com.airbnb.lottie.C3677k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3045f {

    /* renamed from: b */
    public static final C3045f f3412b = new C3045f();

    /* renamed from: a */
    public final LruCache<String, C3677k> f3413a = new LruCache<>(20);

    /* renamed from: c */
    public static C3045f m4854c() {
        return f3412b;
    }

    /* renamed from: a */
    public void m4855a() {
        this.f3413a.evictAll();
    }

    @Nullable
    /* renamed from: b */
    public C3677k m4856b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f3413a.get(str);
    }

    /* renamed from: d */
    public void m4857d(@Nullable String str, C3677k c3677k) {
        if (str == null) {
            return;
        }
        this.f3413a.put(str, c3677k);
    }

    /* renamed from: e */
    public void m4858e(int i11) {
        this.f3413a.resize(i11);
    }

    @VisibleForTesting
    public C3045f() {
    }
}
