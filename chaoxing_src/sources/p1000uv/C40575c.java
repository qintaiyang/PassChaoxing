package p1000uv;

import android.os.Handler;
import android.os.Message;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecFactory;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.cookie.BrowserCompatSpec;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import p584ft.AbstractC33148h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: uv.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40575c extends C40574b {

    /* renamed from: l */
    public static final int f148000l = 1;

    /* renamed from: m */
    public static final int f148001m = 2;

    /* renamed from: h */
    public Handler f148002h;

    /* renamed from: i */
    public String f148003i;

    /* renamed from: j */
    public String f148004j;

    /* renamed from: k */
    public String f148005k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uv.c$a */
    public class a implements CookieSpecFactory {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: uv.c$a$a, reason: collision with other inner class name */
        public class C42324a extends BrowserCompatSpec {
            public C42324a() {
            }

            @Override // org.apache.http.impl.cookie.CookieSpecBase, org.apache.http.cookie.CookieSpec
            public void validate(Cookie cookie, CookieOrigin origin) throws MalformedCookieException {
            }
        }

        public a() {
        }

        @Override // org.apache.http.cookie.CookieSpecFactory
        public CookieSpec newInstance(HttpParams params) {
            return new C42324a();
        }
    }

    /* renamed from: r */
    public InputStream m165093r(String url) {
        InputStream content = null;
        try {
            String str = C40574b.f147993g;
            if (str == null) {
                return null;
            }
            C40574b.f147993g = m165099x(str);
            DefaultHttpClient defaultHttpClientM165098w = m165098w();
            m165091p(defaultHttpClientM165098w);
            m165090o(defaultHttpClientM165098w);
            HttpGet httpGet = new HttpGet(C40574b.f147993g);
            HttpResponse httpResponseExecute = !C0264s.m968a(defaultHttpClientM165098w) ? defaultHttpClientM165098w.execute(httpGet) : NBSInstrumentationHttpClient.execute(defaultHttpClientM165098w, httpGet);
            content = httpResponseExecute.getEntity().getContent();
            m165097v(httpResponseExecute);
            return content;
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            return content;
        } catch (Exception e12) {
            m165100y(e12);
            e12.printStackTrace();
            return content;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return content;
        }
    }

    /* renamed from: A */
    public void m165087A(Handler loginHandler) {
        this.f148002h = loginHandler;
    }

    /* renamed from: B */
    public void m165088B(String passwd) {
        this.f148005k = passwd;
    }

    /* renamed from: C */
    public void m165089C(String username) {
        this.f148004j = username;
    }

    /* renamed from: o */
    public final void m165090o(DefaultHttpClient httpClient) {
        httpClient.setCookieStore(new BasicCookieStore());
        httpClient.getCookieSpecs().register("easy", new a());
        httpClient.getParams().setParameter(HttpMethodParams.COOKIE_POLICY, "easy");
    }

    /* renamed from: p */
    public final void m165091p(DefaultHttpClient httpClient) {
        if (this.f148004j == null || this.f148005k == null) {
            return;
        }
        httpClient.getCredentialsProvider().setCredentials(new AuthScope(null, -1, null), new UsernamePasswordCredentials(this.f148004j, this.f148005k));
    }

    /* renamed from: q */
    public String m165092q() {
        return this.f148003i;
    }

    /* renamed from: s */
    public Handler m165094s() {
        return this.f148002h;
    }

    /* renamed from: t */
    public String m165095t() {
        return this.f148005k;
    }

    /* renamed from: u */
    public String m165096u() {
        return this.f148004j;
    }

    /* renamed from: w */
    public DefaultHttpClient m165098w() {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 10000);
        HttpProtocolParams.setUserAgent(basicHttpParams, AbstractC33148h.f127434e);
        return new DefaultHttpClient(basicHttpParams);
    }

    /* renamed from: x */
    public final String m165099x(String path) throws UnsupportedEncodingException {
        String strEncode;
        Matcher matcher = Pattern.compile("\"[^\"]*\"").matcher(path);
        while (matcher.find()) {
            String strGroup = matcher.group();
            try {
                strEncode = URLEncoder.encode(strGroup, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                strEncode = "";
            }
            path = path.replace(strGroup, strEncode);
        }
        return path;
    }

    /* renamed from: y */
    public final void m165100y(Exception e11) {
        Handler handler = this.f148002h;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(2);
            messageObtainMessage.obj = e11.getMessage();
            this.f148002h.sendMessage(messageObtainMessage);
        }
    }

    /* renamed from: z */
    public void m165101z(String initPath) {
        this.f148003i = initPath;
    }

    /* renamed from: v */
    public final void m165097v(HttpResponse httpResponse) {
        Handler handler;
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if ((statusCode == 401 || statusCode == 403) && (handler = this.f148002h) != null) {
            Message messageObtainMessage = handler.obtainMessage(1);
            HashMap map = new HashMap();
            map.put("message", httpResponse.getStatusLine().getReasonPhrase());
            map.put("path", C40574b.f147993g);
            messageObtainMessage.obj = map;
            this.f148002h.sendMessage(messageObtainMessage);
        }
    }
}
