package anetwork.channel.entity;

import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.Utils;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpVersion;
import p796o.C38032b;
import p951t.C40111a;
import p951t.C40112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2763k {

    /* renamed from: a */
    public ParcelableRequest f2637a;

    /* renamed from: b */
    public Request f2638b;

    /* renamed from: d */
    public int f2640d;

    /* renamed from: f */
    public RequestStatistic f2642f;

    /* renamed from: g */
    public final int f2643g;

    /* renamed from: h */
    public final int f2644h;

    /* renamed from: i */
    public final String f2645i;

    /* renamed from: j */
    public final int f2646j;

    /* renamed from: k */
    public final boolean f2647k;

    /* renamed from: c */
    public int f2639c = 0;

    /* renamed from: e */
    public int f2641e = 0;

    /* renamed from: a */
    public Request m2806a() {
        return this.f2638b;
    }

    /* renamed from: b */
    public String m2807b(String str) {
        return this.f2637a.getExtProperty(str);
    }

    /* renamed from: c */
    public void m2808c(Request request) {
        this.f2638b = request;
    }

    /* renamed from: d */
    public void m2809d(HttpUrl httpUrl) {
        ALog.m2655i("anet.RequestConfig", "redirect", this.f2645i, "to url", httpUrl.toString());
        this.f2639c++;
        this.f2642f.url = httpUrl.simpleUrlString();
        this.f2638b = m2811f(httpUrl);
    }

    /* renamed from: e */
    public int m2810e() {
        return this.f2644h * (this.f2640d + 1);
    }

    /* renamed from: f */
    public final Request m2811f(HttpUrl httpUrl) {
        Request.Builder requestStatistic = new Request.Builder().setUrl(httpUrl).setMethod(this.f2637a.method).setBody(this.f2637a.bodyEntry).setReadTimeout(this.f2644h).setConnectTimeout(this.f2643g).setRedirectEnable(this.f2637a.allowRedirect).setRedirectTimes(this.f2639c).setBizId(this.f2637a.bizId).setSeq(this.f2645i).setRequestStatistic(this.f2642f);
        requestStatistic.setParams(this.f2637a.params);
        String str = this.f2637a.charset;
        if (str != null) {
            requestStatistic.setCharset(str);
        }
        requestStatistic.setHeaders(m2812g(httpUrl));
        return requestStatistic.build();
    }

    /* renamed from: h */
    public boolean m2813h() {
        return this.f2647k;
    }

    /* renamed from: i */
    public boolean m2814i() {
        return this.f2641e < this.f2640d;
    }

    /* renamed from: k */
    public HttpUrl m2816k() {
        return this.f2638b.getHttpUrl();
    }

    /* renamed from: l */
    public String m2817l() {
        return this.f2638b.getUrlString();
    }

    /* renamed from: m */
    public Map<String, String> m2818m() {
        return this.f2638b.getHeaders();
    }

    /* renamed from: n */
    public boolean m2819n() {
        return !"false".equalsIgnoreCase(this.f2637a.getExtProperty(C40111a.f146194d));
    }

    /* renamed from: o */
    public boolean m2820o() {
        return C40111a.f146200j.equals(this.f2637a.getExtProperty(C40111a.f146198h));
    }

    /* renamed from: p */
    public void m2821p() {
        int i11 = this.f2641e + 1;
        this.f2641e = i11;
        this.f2642f.retryTimes = i11;
    }

    /* renamed from: q */
    public final HttpUrl m2822q() {
        HttpUrl httpUrl = HttpUrl.parse(this.f2637a.url);
        if (httpUrl == null) {
            throw new IllegalArgumentException("url is invalid. url=" + this.f2637a.url);
        }
        if (C38032b.m156693t()) {
            if ("false".equalsIgnoreCase(this.f2637a.getExtProperty(C40111a.f146196f))) {
                httpUrl.lockScheme();
            }
            return httpUrl;
        }
        ALog.m2655i("anet.RequestConfig", "request ssl disabled.", this.f2645i, new Object[0]);
        httpUrl.downgradeSchemeAndLock();
        return httpUrl;
    }

    public C2763k(ParcelableRequest parcelableRequest, int i11, boolean z11) {
        String str;
        this.f2638b = null;
        this.f2640d = 0;
        if (parcelableRequest != null) {
            this.f2637a = parcelableRequest;
            this.f2646j = i11;
            this.f2647k = z11;
            String str2 = parcelableRequest.seqNo;
            if (i11 == 0) {
                str = HttpVersion.HTTP;
            } else {
                str = "DGRD";
            }
            this.f2645i = C40112b.m163068a(str2, str);
            int i12 = parcelableRequest.connectTimeout;
            this.f2643g = i12 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : i12;
            int i13 = parcelableRequest.readTimeout;
            this.f2644h = i13 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : i13;
            int i14 = parcelableRequest.retryTime;
            this.f2640d = (i14 < 0 || i14 > 3) ? 2 : i14;
            HttpUrl httpUrlM2822q = m2822q();
            RequestStatistic requestStatistic = new RequestStatistic(httpUrlM2822q.host(), String.valueOf(parcelableRequest.bizId));
            this.f2642f = requestStatistic;
            requestStatistic.url = httpUrlM2822q.simpleUrlString();
            this.f2638b = m2811f(httpUrlM2822q);
            return;
        }
        throw new IllegalArgumentException("request is null");
    }

    /* renamed from: g */
    public final Map<String, String> m2812g(HttpUrl httpUrl) {
        String strHost = httpUrl.host();
        boolean z11 = !C2708d.m2646a(strHost);
        if (strHost.length() > 2 && strHost.charAt(0) == '[' && strHost.charAt(strHost.length() - 1) == ']' && C2708d.m2647b(strHost.substring(1, strHost.length() - 1))) {
            z11 = false;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f2637a.headers;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!"Host".equalsIgnoreCase(key) && !":host".equalsIgnoreCase(key)) {
                    boolean zEqualsIgnoreCase = C40111a.f146200j.equalsIgnoreCase(this.f2637a.getExtProperty(C40111a.f146195e));
                    if (!HttpConstant.COOKIE.equalsIgnoreCase(key) || zEqualsIgnoreCase) {
                        map.put(key, entry.getValue());
                    }
                } else if (!z11) {
                    map.put("Host", entry.getValue());
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    public boolean m2815j() {
        if (C38032b.m156688o() && !"false".equalsIgnoreCase(this.f2637a.getExtProperty(C40111a.f146197g))) {
            if (C38032b.m156679f() || this.f2641e == 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
