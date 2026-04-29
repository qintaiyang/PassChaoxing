package p624he;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import ie.InterfaceC33966l;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: he.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33625a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.a$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ ValueCallback f128452a;

        public a(final ValueCallback val$callback) {
            this.f128452a = val$callback;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            CookieManager.getInstance().removeAllCookies(this.f128452a);
            CookieManager.getInstance();
            CookieManager.getInstance().flush();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.a$b */
    public class b implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ String f128453a;

        /* renamed from: b */
        public final /* synthetic */ String f128454b;

        public b(final String val$url, final String val$cookie) {
            this.f128453a = val$url;
            this.f128454b = val$cookie;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setCookie(this.f128453a, this.f128454b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.a$c */
    public class c implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ List f128455a;

        /* renamed from: b */
        public final /* synthetic */ String f128456b;

        public c(final List val$cookies, final String val$url) {
            this.f128455a = val$cookies;
            this.f128456b = val$url;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            for (String str : this.f128455a) {
                if (str != null) {
                    cookieManager.setCookie(this.f128456b, str);
                }
            }
            cookieManager.flush();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.a$d */
    public class d implements InterfaceC33966l<String> {

        /* renamed from: a */
        public final /* synthetic */ String f128457a;

        public d(final String val$url) {
            this.f128457a = val$url;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String run() {
            return CookieManager.getInstance().getCookie(this.f128457a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.a$e */
    public class e implements InterfaceC33966l<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f128458a;

        public e(final String val$url) {
            this.f128458a = val$url;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> run() throws Throwable {
            ArrayList arrayList = new ArrayList();
            String strM135943a = C33625a.m135943a(this.f128458a);
            if (C33960f.m137137m(strM135943a)) {
                for (String str : strM135943a.split(";")) {
                    Cookie cookie = Cookie.parse(HttpUrl.parse(this.f128458a), str);
                    if (cookie != null) {
                        String string = cookie.toString();
                        if (C33960f.m137137m(string)) {
                            arrayList.add(string);
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    /* renamed from: a */
    public static String m135943a(final String url) {
        if (url == null) {
            return null;
        }
        return (String) C33968n.m137220a(null, new d(url));
    }

    /* renamed from: b */
    public static List<String> m135944b(final String url) {
        return (List) C33968n.m137220a(new ArrayList(), new e(url));
    }

    /* renamed from: c */
    public static void m135945c(ValueCallback<Boolean> callback) {
        C33968n.m137221b(new a(callback));
    }

    /* renamed from: d */
    public static void m135946d(final String url, final String cookie) {
        if (url == null || cookie == null) {
            return;
        }
        C33968n.m137221b(new b(url, cookie));
    }

    /* renamed from: e */
    public static void m135947e(final String url, final List<String> cookies) {
        if (url == null || cookies == null) {
            return;
        }
        C33968n.m137221b(new c(cookies, url));
    }
}
