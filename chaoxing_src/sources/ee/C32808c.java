package ee;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ee.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C32808c implements CookieJar {

    /* renamed from: a */
    public InterfaceC32806a f126457a;

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl url) {
        List<Cookie> listMo132364b;
        ArrayList arrayList = new ArrayList();
        InterfaceC32806a interfaceC32806a = this.f126457a;
        if (interfaceC32806a != null && (listMo132364b = interfaceC32806a.mo132364b(url)) != null && !listMo132364b.isEmpty()) {
            arrayList.addAll(listMo132364b);
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
        InterfaceC32806a interfaceC32806a = this.f126457a;
        if (interfaceC32806a == null) {
            return;
        }
        interfaceC32806a.mo132363a(url, cookies);
    }

    public C32808c(InterfaceC32806a cookieHandler) {
        this.f126457a = cookieHandler;
    }
}
