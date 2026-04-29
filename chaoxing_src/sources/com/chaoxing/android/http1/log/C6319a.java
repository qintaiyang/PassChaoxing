package com.chaoxing.android.http1.log;

import android.os.SystemClock;
import com.chaoxing.android.http1.log.HttpLog;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import p1078x9.C41342b;
import p1115y9.C41617a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.android.http1.log.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6319a extends EventListener {

    /* renamed from: l */
    public long f19450l;

    /* renamed from: m */
    public long f19451m;

    /* renamed from: n */
    public long f19452n;

    /* renamed from: o */
    public long f19453o;

    /* renamed from: p */
    public long f19454p;

    /* renamed from: q */
    public long f19455q;

    /* renamed from: r */
    public long f19456r;

    /* renamed from: a */
    public final HttpTime m22887a() {
        return C41617a.f151086c.get();
    }

    /* renamed from: b */
    public final void m22888b(Call call) {
        try {
            if (C41342b.m167343c().f150238b) {
                HttpRequest httpRequest = C41617a.f151084a.get();
                HttpResponse httpResponse = C41617a.f151085b.get();
                HttpTime httpTimeM22887a = m22887a();
                if (httpRequest != null && httpResponse != null) {
                    C6335d.m22919d().m23008u().m22986L().mo22952m(new HttpLog.C6314b().m22872e(call.request().url().toString()).m22870c(httpRequest).m22871d(httpResponse).m22869b(httpTimeM22887a).m22868a().string());
                }
            }
        } finally {
            C41617a.f151084a.remove();
            C41617a.f151085b.remove();
            C41617a.f151086c.remove();
        }
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setCallTime(SystemClock.elapsedRealtime() - httpTimeM22887a.getStartTimeL());
        }
        m22888b(call);
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException ioe) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setCallTime(SystemClock.elapsedRealtime() - httpTimeM22887a.getStartTimeL());
        }
        m22888b(call);
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setConnectTime(SystemClock.elapsedRealtime() - this.f19451m);
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setConnectTime(SystemClock.elapsedRealtime() - this.f19451m);
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        if (m22887a() != null) {
            this.f19451m = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        super.connectionAcquired(call, connection);
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        super.connectionReleased(call, connection);
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setDnsTime(SystemClock.elapsedRealtime() - this.f19450l);
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String domainName) {
        if (m22887a() != null) {
            this.f19450l = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long byteCount) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setRequestBodyTime(SystemClock.elapsedRealtime() - this.f19454p);
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        this.f19454p = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setRequestHeadersTime(SystemClock.elapsedRealtime() - this.f19453o);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        this.f19453o = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long byteCount) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setResponseBodyTime(SystemClock.elapsedRealtime() - this.f19456r);
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        this.f19456r = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setResponseHeadersTime(SystemClock.elapsedRealtime() - this.f19455q);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        this.f19455q = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        HttpTime httpTimeM22887a = m22887a();
        if (httpTimeM22887a != null) {
            httpTimeM22887a.setSecureConnectTime(SystemClock.elapsedRealtime() - this.f19452n);
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        if (m22887a() != null) {
            this.f19452n = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
    }
}
