package com.chaoxing.mobile.http.log;

import android.os.SystemClock;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.http.log.HttpLog;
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
import p546ei.C32817a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.http.log.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16070a extends EventListener {

    /* renamed from: l */
    public final boolean f57511l;

    /* renamed from: m */
    public long f57512m;

    /* renamed from: n */
    public long f57513n;

    /* renamed from: o */
    public long f57514o;

    /* renamed from: p */
    public long f57515p;

    /* renamed from: q */
    public long f57516q;

    /* renamed from: r */
    public long f57517r;

    /* renamed from: s */
    public long f57518s;

    /* renamed from: b */
    private void m62222b(Call call) {
        try {
            if (this.f57511l) {
                HttpRequest httpRequest = C32817a.f126485b.get();
                HttpResponse httpResponse = C32817a.f126486c.get();
                HttpTime httpTimeM62223a = m62223a();
                if (httpRequest != null && httpResponse != null) {
                    C6335d.m22919d().m23008u().m22986L().mo22952m(new HttpLog.C16065b().m62207e(call.request().url().toString()).m62205c(httpRequest).m62206d(httpResponse).m62204b(httpTimeM62223a).m62203a().string());
                }
            }
        } finally {
            C32817a.f126485b.remove();
            C32817a.f126486c.remove();
            C32817a.f126487d.remove();
        }
    }

    /* renamed from: a */
    public final HttpTime m62223a() {
        return C32817a.f126487d.get();
    }

    public C16070a(boolean debug) {
        this.f57511l = debug;
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setCallTime(SystemClock.elapsedRealtime() - httpTimeM62223a.getStartTime());
        }
        m62222b(call);
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException ioe) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setCallTime(SystemClock.elapsedRealtime() - httpTimeM62223a.getStartTime());
        }
        m62222b(call);
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setConnectTime(SystemClock.elapsedRealtime() - this.f57513n);
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setConnectTime(SystemClock.elapsedRealtime() - this.f57513n);
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        if (m62223a() != null) {
            this.f57513n = SystemClock.elapsedRealtime();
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
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setDnsTime(SystemClock.elapsedRealtime() - this.f57512m);
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String domainName) {
        if (m62223a() != null) {
            this.f57512m = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long byteCount) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setRequestBodyTime(SystemClock.elapsedRealtime() - this.f57516q);
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        this.f57516q = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setRequestHeadersTime(SystemClock.elapsedRealtime() - this.f57515p);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        this.f57515p = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long byteCount) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setResponseBodyTime(SystemClock.elapsedRealtime() - this.f57518s);
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        this.f57518s = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setResponseHeadersTime(SystemClock.elapsedRealtime() - this.f57517r);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        this.f57517r = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        HttpTime httpTimeM62223a = m62223a();
        if (httpTimeM62223a != null) {
            httpTimeM62223a.setSecureConnectTime(SystemClock.elapsedRealtime() - this.f57514o);
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        if (m62223a() != null) {
            this.f57514o = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
    }
}
