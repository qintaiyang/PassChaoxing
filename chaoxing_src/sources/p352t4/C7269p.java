package p352t4;

import androidx.annotation.NonNull;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7269p implements CookieJar {
    @NonNull
    public List<Cookie> loadForRequest(@NonNull HttpUrl url) {
        return C7259f.m24371b(url);
    }

    public void saveFromResponse(@NonNull HttpUrl url, @NonNull List<Cookie> cookies) {
        C7259f.m24374e(url, cookies);
    }
}
