package anetwork.channel.entity;

import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.utils.C2513d;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.Utils;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.HashMap;
import java.util.Map;
import p291o.C6301b;
import p347t.C7227a;
import p347t.C7228b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2568k {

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
        return !C7227a.f22671k.equalsIgnoreCase(this.f1907a.getExtProperty(C7227a.f22664d));
    }

    /* renamed from: o */
    public boolean m1884o() {
        return C7227a.f22670j.equals(this.f1907a.getExtProperty(C7227a.f22668h));
    }

    /* renamed from: p */
    public void m1885p() {
        int i9 = this.f1911e + 1;
        this.f1911e = i9;
        this.f1912f.retryTimes = i9;
    }

    /* renamed from: q */
    public final HttpUrl m1886q() {
        HttpUrl httpUrl = HttpUrl.parse(this.f1907a.url);
        if (httpUrl == null) {
            throw new IllegalArgumentException("url is invalid. url=" + this.f1907a.url);
        }
        if (C6301b.m21044t()) {
            if (C7227a.f22671k.equalsIgnoreCase(this.f1907a.getExtProperty(C7227a.f22666f))) {
                httpUrl.lockScheme();
            }
            return httpUrl;
        }
        ALog.m1719i("anet.RequestConfig", "request ssl disabled.", this.f1915i, new Object[0]);
        httpUrl.downgradeSchemeAndLock();
        return httpUrl;
    }

    public C2568k(ParcelableRequest parcelableRequest, int i9, boolean z9) {
        String str;
        this.f1908b = null;
        this.f1910d = 0;
        if (parcelableRequest != null) {
            this.f1907a = parcelableRequest;
            this.f1916j = i9;
            this.f1917k = z9;
            String str2 = parcelableRequest.seqNo;
            if (i9 == 0) {
                str = "HTTP";
            } else {
                str = "DGRD";
            }
            this.f1915i = C7228b.m24185a(str2, str);
            int i10 = parcelableRequest.connectTimeout;
            this.f1913g = i10 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : i10;
            int i11 = parcelableRequest.readTimeout;
            this.f1914h = i11 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : i11;
            int i12 = parcelableRequest.retryTime;
            this.f1910d = (i12 < 0 || i12 > 3) ? 2 : i12;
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
        boolean z9 = !C2513d.m1710a(strHost);
        if (strHost.length() > 2 && strHost.charAt(0) == '[' && strHost.charAt(strHost.length() - 1) == ']' && C2513d.m1711b(strHost.substring(1, strHost.length() - 1))) {
            z9 = false;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f1907a.headers;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!HttpConstant.HOST.equalsIgnoreCase(key) && !":host".equalsIgnoreCase(key)) {
                    boolean zEqualsIgnoreCase = C7227a.f22670j.equalsIgnoreCase(this.f1907a.getExtProperty(C7227a.f22665e));
                    if (!HttpConstant.COOKIE.equalsIgnoreCase(key) || zEqualsIgnoreCase) {
                        map.put(key, entry.getValue());
                    }
                } else if (!z9) {
                    map.put(HttpConstant.HOST, entry.getValue());
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    public boolean m1879j() {
        if (C6301b.m21039o() && !C7227a.f22671k.equalsIgnoreCase(this.f1907a.getExtProperty(C7227a.f22667g))) {
            if (C6301b.m21030f() || this.f1911e == 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
