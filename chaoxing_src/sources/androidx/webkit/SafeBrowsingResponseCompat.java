package androidx.webkit;

import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class SafeBrowsingResponseCompat {
    public abstract void backToSafety(boolean z11);

    public abstract void proceed(boolean z11);

    public abstract void showInterstitial(boolean z11);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public SafeBrowsingResponseCompat() {
    }
}
