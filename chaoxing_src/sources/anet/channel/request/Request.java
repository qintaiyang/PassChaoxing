package anet.channel.request;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Request {
    public static final String DEFAULT_CHARSET = "UTF-8";

    /* renamed from: a */
    public final RequestStatistic f2186a;

    /* renamed from: b */
    private HttpUrl f2187b;

    /* renamed from: c */
    private HttpUrl f2188c;

    /* renamed from: d */
    private HttpUrl f2189d;

    /* renamed from: e */
    private URL f2190e;

    /* renamed from: f */
    private String f2191f;

    /* renamed from: g */
    private Map<String, String> f2192g;

    /* renamed from: h */
    private Map<String, String> f2193h;

    /* renamed from: i */
    private String f2194i;

    /* renamed from: j */
    private BodyEntry f2195j;

    /* renamed from: k */
    private boolean f2196k;

    /* renamed from: l */
    private String f2197l;

    /* renamed from: m */
    private String f2198m;

    /* renamed from: n */
    private int f2199n;

    /* renamed from: o */
    private int f2200o;

    /* renamed from: p */
    private int f2201p;

    /* renamed from: q */
    private HostnameVerifier f2202q;

    /* renamed from: r */
    private SSLSocketFactory f2203r;

    /* renamed from: s */
    private boolean f2204s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private HttpUrl f2205a;

        /* renamed from: b */
        private HttpUrl f2206b;

        /* renamed from: e */
        private Map<String, String> f2209e;

        /* renamed from: f */
        private String f2210f;

        /* renamed from: g */
        private BodyEntry f2211g;

        /* renamed from: j */
        private HostnameVerifier f2214j;

        /* renamed from: k */
        private SSLSocketFactory f2215k;

        /* renamed from: l */
        private String f2216l;

        /* renamed from: m */
        private String f2217m;

        /* renamed from: q */
        private boolean f2221q;

        /* renamed from: c */
        private String f2207c = "GET";

        /* renamed from: d */
        private Map<String, String> f2208d = new HashMap();

        /* renamed from: h */
        private boolean f2212h = true;

        /* renamed from: i */
        private int f2213i = 0;

        /* renamed from: n */
        private int f2218n = 10000;

        /* renamed from: o */
        private int f2219o = 10000;

        /* renamed from: p */
        private RequestStatistic f2220p = null;

        public Builder setUrl(HttpUrl httpUrl) {
            this.f2205a = httpUrl;
            this.f2206b = null;
            return this;
        }

        public Builder addHeader(String str, String str2) {
            this.f2208d.put(str, str2);
            return this;
        }

        public Builder addParam(String str, String str2) {
            if (this.f2209e == null) {
                this.f2209e = new HashMap();
            }
            this.f2209e.put(str, str2);
            this.f2206b = null;
            return this;
        }

        public Request build() {
            if (this.f2211g == null && this.f2209e == null && Method.m2516a(this.f2207c)) {
                ALog.m2654e("awcn.Request", "method " + this.f2207c + " must have a request body", null, new Object[0]);
            }
            if (this.f2211g != null && !Method.m2517b(this.f2207c)) {
                ALog.m2654e("awcn.Request", "method " + this.f2207c + " should not have a request body", null, new Object[0]);
                this.f2211g = null;
            }
            BodyEntry bodyEntry = this.f2211g;
            if (bodyEntry != null && bodyEntry.getContentType() != null) {
                addHeader("Content-Type", this.f2211g.getContentType());
            }
            return new Request(this);
        }

        public Builder setAllowRequestInBg(boolean z11) {
            this.f2221q = z11;
            return this;
        }

        public Builder setBizId(String str) {
            this.f2216l = str;
            return this;
        }

        public Builder setBody(BodyEntry bodyEntry) {
            this.f2211g = bodyEntry;
            return this;
        }

        public Builder setCharset(String str) {
            this.f2210f = str;
            this.f2206b = null;
            return this;
        }

        public Builder setConnectTimeout(int i11) {
            if (i11 > 0) {
                this.f2218n = i11;
            }
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.f2208d.clear();
            if (map != null) {
                this.f2208d.putAll(map);
            }
            return this;
        }

        public Builder setHostnameVerifier(HostnameVerifier hostnameVerifier) {
            this.f2214j = hostnameVerifier;
            return this;
        }

        public Builder setParams(Map<String, String> map) {
            this.f2209e = map;
            this.f2206b = null;
            return this;
        }

        public Builder setReadTimeout(int i11) {
            if (i11 > 0) {
                this.f2219o = i11;
            }
            return this;
        }

        public Builder setRedirectEnable(boolean z11) {
            this.f2212h = z11;
            return this;
        }

        public Builder setRedirectTimes(int i11) {
            this.f2213i = i11;
            return this;
        }

        public Builder setRequestStatistic(RequestStatistic requestStatistic) {
            this.f2220p = requestStatistic;
            return this;
        }

        public Builder setSeq(String str) {
            this.f2217m = str;
            return this;
        }

        public Builder setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.f2215k = sSLSocketFactory;
            return this;
        }

        public Builder setMethod(String str) {
            if (!TextUtils.isEmpty(str)) {
                if ("GET".equalsIgnoreCase(str)) {
                    this.f2207c = "GET";
                    return this;
                }
                if ("POST".equalsIgnoreCase(str)) {
                    this.f2207c = "POST";
                    return this;
                }
                if (Method.OPTION.equalsIgnoreCase(str)) {
                    this.f2207c = Method.OPTION;
                    return this;
                }
                if ("HEAD".equalsIgnoreCase(str)) {
                    this.f2207c = "HEAD";
                    return this;
                }
                if (Method.PUT.equalsIgnoreCase(str)) {
                    this.f2207c = Method.PUT;
                    return this;
                }
                if (Method.DELETE.equalsIgnoreCase(str)) {
                    this.f2207c = Method.DELETE;
                    return this;
                }
                this.f2207c = "GET";
                return this;
            }
            throw new IllegalArgumentException("method is null or empty");
        }

        public Builder setUrl(String str) {
            HttpUrl httpUrl = HttpUrl.parse(str);
            this.f2205a = httpUrl;
            this.f2206b = null;
            if (httpUrl != null) {
                return this;
            }
            throw new IllegalArgumentException("toURL is invalid! toURL = " + str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Method {
        public static final String DELETE = "DELETE";
        public static final String GET = "GET";
        public static final String HEAD = "HEAD";
        public static final String OPTION = "OPTIONS";
        public static final String POST = "POST";
        public static final String PUT = "PUT";

        /* renamed from: a */
        public static boolean m2516a(String str) {
            return str.equals("POST") || str.equals(PUT);
        }

        /* renamed from: b */
        public static boolean m2517b(String str) {
            if (!m2516a(str) && !str.equals(DELETE) && !str.equals(OPTION)) {
                return false;
            }
            return true;
        }
    }

    public void setDnsOptimize(String str, int i11) {
        if (str != null) {
            if (this.f2189d == null) {
                this.f2189d = new HttpUrl(this.f2188c);
            }
            this.f2189d.replaceIpAndPort(str, i11);
        } else {
            this.f2189d = null;
        }
        this.f2190e = null;
        this.f2186a.setIPAndPort(str, i11);
    }

    private Request(Builder builder) {
        this.f2191f = "GET";
        this.f2196k = true;
        this.f2199n = 0;
        this.f2200o = 10000;
        this.f2201p = 10000;
        this.f2191f = builder.f2207c;
        this.f2192g = builder.f2208d;
        this.f2193h = builder.f2209e;
        this.f2195j = builder.f2211g;
        this.f2194i = builder.f2210f;
        this.f2196k = builder.f2212h;
        this.f2199n = builder.f2213i;
        this.f2202q = builder.f2214j;
        this.f2203r = builder.f2215k;
        this.f2197l = builder.f2216l;
        this.f2198m = builder.f2217m;
        this.f2200o = builder.f2218n;
        this.f2201p = builder.f2219o;
        this.f2187b = builder.f2205a;
        HttpUrl httpUrl = builder.f2206b;
        this.f2188c = httpUrl;
        if (httpUrl == null) {
            m2481b();
        }
        this.f2186a = builder.f2220p != null ? builder.f2220p : new RequestStatistic(getHost(), this.f2197l);
        this.f2204s = builder.f2221q;
    }

    /* renamed from: b */
    private void m2481b() {
        String strM2645a = C2708d.m2645a(this.f2193h, getContentEncoding());
        if (!TextUtils.isEmpty(strM2645a)) {
            if (Method.m2516a(this.f2191f) && this.f2195j == null) {
                try {
                    this.f2195j = new ByteArrayEntry(strM2645a.getBytes(getContentEncoding()));
                    this.f2192g.put("Content-Type", "application/x-www-form-urlencoded; charset=" + getContentEncoding());
                } catch (UnsupportedEncodingException unused) {
                }
            } else {
                String strUrlString = this.f2187b.urlString();
                StringBuilder sb2 = new StringBuilder(strUrlString);
                if (sb2.indexOf("?") == -1) {
                    sb2.append('?');
                } else if (strUrlString.charAt(strUrlString.length() - 1) != '&') {
                    sb2.append(C36700v0.f136560d);
                }
                sb2.append(strM2645a);
                HttpUrl httpUrl = HttpUrl.parse(sb2.toString());
                if (httpUrl != null) {
                    this.f2188c = httpUrl;
                }
            }
        }
        if (this.f2188c == null) {
            this.f2188c = this.f2187b;
        }
    }

    public boolean containsBody() {
        return this.f2195j != null;
    }

    public String getBizId() {
        return this.f2197l;
    }

    public byte[] getBodyBytes() {
        if (this.f2195j == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        try {
            postBody(byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getConnectTimeout() {
        return this.f2200o;
    }

    public String getContentEncoding() {
        String str = this.f2194i;
        return str != null ? str : "UTF-8";
    }

    public Map<String, String> getHeaders() {
        return Collections.unmodifiableMap(this.f2192g);
    }

    public String getHost() {
        return this.f2188c.host();
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.f2202q;
    }

    public HttpUrl getHttpUrl() {
        return this.f2188c;
    }

    public String getMethod() {
        return this.f2191f;
    }

    public int getReadTimeout() {
        return this.f2201p;
    }

    public int getRedirectTimes() {
        return this.f2199n;
    }

    public String getSeq() {
        return this.f2198m;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.f2203r;
    }

    public URL getUrl() {
        if (this.f2190e == null) {
            HttpUrl httpUrl = this.f2189d;
            if (httpUrl == null) {
                httpUrl = this.f2188c;
            }
            this.f2190e = httpUrl.toURL();
        }
        return this.f2190e;
    }

    public String getUrlString() {
        return this.f2188c.urlString();
    }

    public boolean isAllowRequestInBg() {
        return this.f2204s;
    }

    public boolean isRedirectEnable() {
        return this.f2196k;
    }

    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.f2207c = this.f2191f;
        builder.f2208d = m2480a();
        builder.f2209e = this.f2193h;
        builder.f2211g = this.f2195j;
        builder.f2210f = this.f2194i;
        builder.f2212h = this.f2196k;
        builder.f2213i = this.f2199n;
        builder.f2214j = this.f2202q;
        builder.f2215k = this.f2203r;
        builder.f2205a = this.f2187b;
        builder.f2206b = this.f2188c;
        builder.f2216l = this.f2197l;
        builder.f2217m = this.f2198m;
        builder.f2218n = this.f2200o;
        builder.f2219o = this.f2201p;
        builder.f2220p = this.f2186a;
        builder.f2221q = this.f2204s;
        return builder;
    }

    public int postBody(OutputStream outputStream) throws IOException {
        BodyEntry bodyEntry = this.f2195j;
        if (bodyEntry != null) {
            return bodyEntry.writeTo(outputStream);
        }
        return 0;
    }

    public void setUrlScheme(boolean z11) {
        if (this.f2189d == null) {
            this.f2189d = new HttpUrl(this.f2188c);
        }
        this.f2189d.setScheme(z11 ? "https" : "http");
        this.f2190e = null;
    }

    /* renamed from: a */
    private Map<String, String> m2480a() {
        if (AwcnConfig.isCookieHeaderRedundantFix()) {
            return new HashMap(this.f2192g);
        }
        return this.f2192g;
    }
}
