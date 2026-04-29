package p956t4;

import androidx.annotation.NonNull;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40173p implements CookieJar {
    @Override // okhttp3.CookieJar
    @NonNull
    public List<Cookie> loadForRequest(@NonNull HttpUrl url) {
        return C40163f.m163271b(url);
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(@NonNull HttpUrl url, @NonNull List<Cookie> cookies) {
        C40163f.m163274e(url, cookies);
    }
}
