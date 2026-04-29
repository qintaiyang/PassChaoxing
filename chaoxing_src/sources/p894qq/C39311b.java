package p894qq;

import android.webkit.CookieManager;
import com.chaoxing.reader.util.C23893r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39311b implements InterfaceC39310a {
    @Override // p894qq.InterfaceC39310a
    /* renamed from: b */
    public List<Cookie> mo139542b(HttpUrl url) {
        ArrayList arrayList = new ArrayList();
        String cookie = CookieManager.getInstance().getCookie(url.url().toString());
        if (!C23893r.m97225c(cookie)) {
            for (String str : cookie.split(";")) {
                Cookie cookie2 = Cookie.parse(url, str);
                if (cookie2 != null) {
                    arrayList.add(cookie2);
                }
            }
        }
        return arrayList;
    }

    @Override // p894qq.InterfaceC39310a
    /* renamed from: a */
    public void mo139541a(HttpUrl url, List<Cookie> cookies) {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        Iterator<Cookie> it = cookies.iterator();
        while (it.hasNext()) {
            cookieManager.setCookie(url.url().toString(), it.next().toString());
        }
    }
}
