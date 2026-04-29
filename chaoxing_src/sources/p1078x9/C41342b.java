package p1078x9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: x9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41342b {

    /* renamed from: a */
    public static final List<HttpUrl> f150235a = new ArrayList();

    /* renamed from: b */
    public static b f150236b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x9.b$b */
    public static class b {

        /* renamed from: a */
        public final AbstractC41343c f150237a;

        /* renamed from: b */
        public final boolean f150238b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: x9.b$b$a */
        public static class a {

            /* renamed from: a */
            public AbstractC41343c f150239a;

            /* renamed from: b */
            public boolean f150240b;

            /* renamed from: a */
            public a m167349a(AbstractC41343c factory) {
                this.f150239a = factory;
                return this;
            }

            /* renamed from: b */
            public a m167350b(boolean debug) {
                this.f150240b = debug;
                return this;
            }

            /* renamed from: c */
            public void m167351c() {
                b unused = C41342b.f150236b = new b(this);
            }
        }

        public b(a builder) {
            this.f150237a = builder.f150239a;
            this.f150238b = builder.f150240b;
        }
    }

    /* renamed from: b */
    public static void m167342b(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.parse(url)) == null || m167345e(httpUrl)) {
            return;
        }
        f150235a.add(httpUrl);
    }

    /* renamed from: c */
    public static b m167343c() {
        return f150236b;
    }

    /* renamed from: d */
    public static boolean m167344d(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.parse(url)) == null) {
            return false;
        }
        return m167345e(httpUrl);
    }

    /* renamed from: e */
    public static boolean m167345e(HttpUrl httpUrl) {
        if (httpUrl == null) {
            return false;
        }
        Iterator<HttpUrl> it = f150235a.iterator();
        while (it.hasNext()) {
            if (m167346f(httpUrl, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m167346f(HttpUrl url, HttpUrl url2) {
        if (url != url2) {
            return Objects.equals(url.host(), url2.host()) && Objects.equals(url.encodedPath(), url2.encodedPath());
        }
        return true;
    }

    /* renamed from: g */
    public static b.a m167347g() {
        return new b.a();
    }

    /* renamed from: h */
    public static void m167348h(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.parse(url)) == null) {
            return;
        }
        Iterator<HttpUrl> it = f150235a.iterator();
        while (it.hasNext()) {
            if (m167346f(it.next(), httpUrl)) {
                it.remove();
                return;
            }
        }
    }
}
