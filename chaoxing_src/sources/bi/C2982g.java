package bi;

import androidx.webkit.WebViewFeature;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2982g {
    /* renamed from: a */
    public static boolean m4431a(String feature) {
        try {
            return WebViewFeature.isFeatureSupported(feature);
        } catch (Exception unused) {
            return false;
        }
    }
}
