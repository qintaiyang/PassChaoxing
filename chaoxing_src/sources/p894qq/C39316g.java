package p894qq;

import com.chaoxing.reader.util.C23893r;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39316g implements CookieJar {

    /* renamed from: a */
    public final InterfaceC39310a f142979a;

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl url) {
        ArrayList arrayList = new ArrayList();
        InterfaceC39310a interfaceC39310a = this.f142979a;
        if (interfaceC39310a != null) {
            List<Cookie> listMo139542b = interfaceC39310a.mo139542b(url);
            if (!C23893r.m97227e(listMo139542b)) {
                arrayList.addAll(listMo139542b);
            }
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
        InterfaceC39310a interfaceC39310a = this.f142979a;
        if (interfaceC39310a == null) {
            return;
        }
        interfaceC39310a.mo139541a(url, cookies);
    }

    public C39316g(InterfaceC39310a cookieHandler) {
        this.f142979a = cookieHandler;
    }
}
