package anetwork.channel.entity;

import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.utils.C2512d;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.Utils;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.HashMap;
import java.util.Map;
import p052o.C2896b;
import p057t.C2905a;
import p057t.C2906b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2567k {

    /* renamed from: a */
    public ParcelableRequest f1907a;

    /* renamed from: b */
    public Request f1908b;

    /* renamed from: d */
    public int f1910d;

    /* renamed from: f */
    public RequestStatistic f1912f;

    /* renamed from: g */
    public final int f1913g;

    /* renamed from: h */
    public final int f1914h;

    /* renamed from: i */
    public final String f1915i;

    /* renamed from: j */
    public final int f1916j;

    /* renamed from: k */
    public final boolean f1917k;

    /* renamed from: c */
    public int f1909c = 0;

    /* renamed from: e */
    public int f1911e = 0;

    /* renamed from: a */
    public Request m1870a() {
        return this.f1908b;
    }

    /* renamed from: b */
    public String m1871b(String str) {
        return this.f1907a.getExtProperty(str);
    }

    /* renamed from: c */
    public void m1872c(Request request) {
        this.f1908b = request;
    }

    /* renamed from: d */
    public void m1873d(HttpUrl httpUrl) {
        ALog.m1719i("anet.RequestConfig", "redirect", this.f1915i, "to url", httpUrl.toString());
        this.f1909c++;
        this.f1912f.url = httpUrl.simpleUrlString();
        this.f1908b = m1875f(httpUrl);
    }

    /* renamed from: e */
    public int m1874e() {
        return this.f1914h * (this.f1910d + 1);
    }

    /* renamed from: f */
    public final Request m1875f(HttpUrl httpUrl) {
        Request.Builder requestStatistic = new Request.Builder().setUrl(httpUrl).setMethod(this.f1907a.method).setBody(this.f1907a.bodyEntry).setReadTimeout(this.f1914h).setConnectTimeout(this.f1913g).setRedirectEnable(this.f1907a.allowRedirect).setRedirectTimes(this.f1909c).setBizId(this.f1907a.bizId).setSeq(this.f1915i).setRequestStatistic(this.f1912f);
        requestStatistic.setParams(this.f1907a.params);
        String str = this.f1907a.charset;
        if (str != null) {
            requestStatistic.setCharset(str);
        }
        requestStatistic.setHeaders(m1876g(httpUrl));
        return requestStatistic.build();
    }

    /* renamed from: h */
    public boolean m1877h() {
        return this.f1917k;
    }

    /* renamed from: i */
    public boolean m1878i() {
        return this.f1911e < this.f1910d;
    }

    /* renamed from: k */
    public HttpUrl m1880k() {
        return this.f1908b.getHttpUrl();
    }

    /* renamed from: l */
    public String m1881l() {
        return this.f1908b.getUrlString();
    }

    /* renamed from: m */
    public Map<String, String> m1882m() {
        return this.f1908b.getHeaders();
    }

    /* renamed from: n */
    public boolean m1883n() {
        return !C2905a.f3882k.equalsIgnoreCase(this.f1907a.getExtProperty(C2905a.f3875d));
    }

    /* renamed from: o */
    public boolean m1884o() {
        return C2905a.f3881j.equals(this.f1907a.getExtProperty(C2905a.f3879h));
    }

    /* renamed from: p */
    public void m1885p() {
        int i2 = this.f1911e + 1;
        this.f1911e = i2;
        this.f1912f.retryTimes = i2;
    }

    /* renamed from: q */
    public final HttpUrl m1886q() {
        HttpUrl httpUrl = HttpUrl.parse(this.f1907a.url);
        if (httpUrl == null) {
            throw new IllegalArgumentException("url is invalid. url=" + this.f1907a.url);
        }
        if (C2896b.m4210t()) {
            if (C2905a.f3882k.equalsIgnoreCase(this.f1907a.getExtProperty(C2905a.f3877f))) {
                httpUrl.lockScheme();
            }
            return httpUrl;
        }
        ALog.m1719i("anet.RequestConfig", "request ssl disabled.", this.f1915i, new Object[0]);
        httpUrl.downgradeSchemeAndLock();
        return httpUrl;
    }

    public C2567k(ParcelableRequest parcelableRequest, int i2, boolean z) {
        String str;
        this.f1908b = null;
        this.f1910d = 0;
        if (parcelableRequest != null) {
            this.f1907a = parcelableRequest;
            this.f1916j = i2;
            this.f1917k = z;
            String str2 = parcelableRequest.seqNo;
            if (i2 == 0) {
                str = "HTTP";
            } else {
                str = "DGRD";
            }
            this.f1915i = C2906b.m4233a(str2, str);
            int i3 = parcelableRequest.connectTimeout;
            this.f1913g = i3 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : i3;
            int i4 = parcelableRequest.readTimeout;
            this.f1914h = i4 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : i4;
            int i5 = parcelableRequest.retryTime;
            this.f1910d = (i5 < 0 || i5 > 3) ? 2 : i5;
            HttpUrl httpUrlM1886q = m1886q();
            RequestStatistic requestStatistic = new RequestStatistic(httpUrlM1886q.host(), String.valueOf(parcelableRequest.bizId));
            this.f1912f = requestStatistic;
            requestStatistic.url = httpUrlM1886q.simpleUrlString();
            this.f1908b = m1875f(httpUrlM1886q);
            return;
        }
        throw new IllegalArgumentException("request is null");
    }

    /* renamed from: g */
    public final Map<String, String> m1876g(HttpUrl httpUrl) {
        String strHost = httpUrl.host();
        boolean z = !C2512d.m1710a(strHost);
        if (strHost.length() > 2 && strHost.charAt(0) == '[' && strHost.charAt(strHost.length() - 1) == ']' && C2512d.m1711b(strHost.substring(1, strHost.length() - 1))) {
            z = false;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f1907a.headers;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!HttpConstant.HOST.equalsIgnoreCase(key) && !":host".equalsIgnoreCase(key)) {
                    boolean zEqualsIgnoreCase = C2905a.f3881j.equalsIgnoreCase(this.f1907a.getExtProperty(C2905a.f3876e));
                    if (!HttpConstant.COOKIE.equalsIgnoreCase(key) || zEqualsIgnoreCase) {
                        map.put(key, entry.getValue());
                    }
                } else if (!z) {
                    map.put(HttpConstant.HOST, entry.getValue());
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    public boolean m1879j() {
        if (C2896b.m4205o() && !C2905a.f3882k.equalsIgnoreCase(this.f1907a.getExtProperty(C2905a.f3878g))) {
            if (C2896b.m4196f() || this.f1911e == 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
