package com.networkbench.agent.impl.okhttp3.tcp;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.okhttp3.C29544d;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.socket.C29649r;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSHttpTcpListener extends EventListener {
    public static final NBSHttpTcpFactory FACTORY = new NBSHttpTcpFactory();

    /* renamed from: a */
    EventListener f111540a;

    /* renamed from: b */
    long f111541b;

    /* renamed from: c */
    private String f111542c;

    /* renamed from: e */
    private String f111544e;

    /* renamed from: f */
    private int f111545f;

    /* renamed from: g */
    private long f111546g;

    /* renamed from: h */
    private long f111547h;

    /* renamed from: i */
    private long f111548i;

    /* renamed from: j */
    private boolean f111549j;

    /* renamed from: d */
    private long f111543d = 0;

    /* renamed from: k */
    private boolean f111550k = false;

    public NBSHttpTcpListener(HttpUrl httpUrl, EventListener eventListener) {
        this.f111542c = httpUrl.host();
        this.f111549j = httpUrl.isHttps();
        this.f111545f = httpUrl.port();
        this.f111540a = eventListener;
    }

    private void reset() {
        this.f111543d = 0L;
        this.f111546g = 0L;
        this.f111547h = 0L;
        this.f111548i = 0L;
        this.f111550k = true;
    }

    @Override // okhttp3.EventListener
    public void cacheConditionalHit(Call call, Response response) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.cacheConditionalHit(call, response);
        }
    }

    @Override // okhttp3.EventListener
    public void cacheHit(Call call, Response response) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.cacheHit(call, response);
        }
    }

    @Override // okhttp3.EventListener
    public void cacheMiss(Call call) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.cacheMiss(call);
        }
    }

    @Override // okhttp3.EventListener
    public void canceled(Call call) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.canceled(call);
        }
    }

    public int getConnectTime() {
        long j11;
        long jCurrentTimeMillis = this.f111546g;
        if (jCurrentTimeMillis > 0) {
            j11 = this.f111543d;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            j11 = this.f111543d;
        }
        return (int) (jCurrentTimeMillis - j11);
    }

    public int getFirstPackageTime() {
        int i11 = (int) (this.f111548i - this.f111547h);
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public EventListener getListener() {
        return this.f111540a;
    }

    @Override // okhttp3.EventListener
    public void proxySelectEnd(Call call, HttpUrl httpUrl, List<Proxy> list) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.proxySelectEnd(call, httpUrl, list);
        }
    }

    @Override // okhttp3.EventListener
    public void proxySelectStart(Call call, HttpUrl httpUrl) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.proxySelectStart(call, httpUrl);
        }
    }

    @Override // okhttp3.EventListener
    public void requestFailed(Call call, IOException iOException) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.requestFailed(call, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public void responseFailed(Call call, IOException iOException) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.responseFailed(call, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public void satisfactionFailure(Call call, Response response) {
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.satisfactionFailure(call, response);
        }
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        super.callEnd(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.callEnd(call);
        }
        NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
        C29245h.m117495v("callEnd   " + nBSTransactionState);
        if (nBSTransactionState != null) {
            nBSTransactionState.endOkTcpData();
        }
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException iOException) {
        super.callFailed(call, iOException);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.callFailed(call, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        super.callStart(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.callStart(call);
        }
        C29245h.m117495v("callStart   thread name : " + Thread.currentThread().getName());
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        String hostAddress;
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
        }
        if (!this.f111550k) {
            C29245h.m117495v("connectEnd : hostAddress : " + this.f111544e);
            C29245h.m117495v("connectEnd : hostName : " + this.f111542c);
            C29245h.m117495v("connectEnd : getConnectTime() : " + getConnectTime());
            try {
                hostAddress = inetSocketAddress.getAddress().getHostAddress();
            } catch (Throwable unused) {
                hostAddress = null;
            }
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                nBSTransactionState.setTcpHandShakeTime(getConnectTime());
                nBSTransactionState.setIpAddress(hostAddress);
            }
            if (nBSTransactionState != null) {
                C29245h.m117495v("connectEnd  nbsTransactionState :  " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(call, inetSocketAddress, proxy);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.connectStart(call, inetSocketAddress, proxy);
        }
        if (!this.f111550k) {
            this.f111543d = System.currentTimeMillis();
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                C29245h.m117495v("connectStart  " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        super.connectionAcquired(call, connection);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.connectionAcquired(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        super.connectionReleased(call, connection);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.connectionReleased(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        super.dnsEnd(call, str, list);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.dnsEnd(call, str, list);
        }
        if (!this.f111550k) {
            this.f111544e = list.get(0).getHostAddress();
            C29245h.m117495v("hostAddress  " + this.f111544e);
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                nBSTransactionState.setIpAddress(this.f111544e);
                nBSTransactionState.setDnsElapse((int) (System.currentTimeMillis() - this.f111541b));
                C29649r.f112018b.put(str, this.f111544e);
                C29245h.m117495v("dnsEnd  " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String str) {
        this.f111541b = System.currentTimeMillis();
        super.dnsStart(call, str);
        if (this.f111550k) {
            reset();
        }
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.dnsStart(call, str);
        }
        NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
        if (nBSTransactionState != null) {
            C29245h.m117495v("dnsStart   " + nBSTransactionState);
        }
    }

    public int getSSlTime() {
        return (int) (System.currentTimeMillis() - this.f111546g);
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long j11) {
        super.requestBodyEnd(call, j11);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.requestBodyEnd(call, j11);
        }
        if (!this.f111550k) {
            this.f111547h = System.currentTimeMillis();
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                C29245h.m117495v("requestBodyEnd  " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        super.requestBodyStart(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.requestBodyStart(call);
        }
        NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
        if (nBSTransactionState != null) {
            C29245h.m117495v("requestBodyStart   " + nBSTransactionState);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        super.requestHeadersEnd(call, request);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.requestHeadersEnd(call, request);
        }
        if (!this.f111550k) {
            if (this.f111547h <= 0) {
                this.f111547h = System.currentTimeMillis();
            }
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                C29245h.m117495v("requestHeadersEnd   " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        super.requestHeadersStart(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.requestHeadersStart(call);
        }
        NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
        if (nBSTransactionState != null) {
            C29245h.m117495v("requestHeadersStart  " + nBSTransactionState);
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long j11) {
        super.responseBodyEnd(call, j11);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.responseBodyEnd(call, j11);
        }
        if (this.f111550k) {
            return;
        }
        try {
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                nBSTransactionState.setFirstPacketPeriod(getFirstPackageTime());
                long jCurrentTimeMillis = System.currentTimeMillis();
                nBSTransactionState.setRemainPackage((int) (jCurrentTimeMillis - this.f111548i));
                nBSTransactionState.setokhttp3(true);
                nBSTransactionState.setEndTime(jCurrentTimeMillis);
            }
        } catch (Throwable unused) {
        }
        this.f111550k = true;
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        super.responseBodyStart(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.responseBodyStart(call);
        }
        NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
        if (nBSTransactionState != null) {
            C29245h.m117495v("responseBodyStart  " + nBSTransactionState);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        super.responseHeadersEnd(call, response);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.responseHeadersEnd(call, response);
        }
        NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
        if (nBSTransactionState != null) {
            C29245h.m117495v("responseHeadersEnd   " + nBSTransactionState);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        super.responseHeadersStart(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.responseHeadersStart(call);
        }
        if (!this.f111550k) {
            if (this.f111548i <= 0) {
                this.f111548i = System.currentTimeMillis();
            }
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                nBSTransactionState.setFirstPacketPeriod(getFirstPackageTime());
                C29245h.m117495v("responseHeadersStart   " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        super.secureConnectEnd(call, handshake);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.secureConnectEnd(call, handshake);
        }
        if (!this.f111550k) {
            C29245h.m117495v("secureConnectEnd : hostName : " + this.f111542c);
            C29245h.m117495v("secureConnectEnd : getSSlTime() : " + getSSlTime());
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                nBSTransactionState.setSslHandShakeTime(getSSlTime());
            }
            if (nBSTransactionState != null) {
                C29245h.m117495v("secureConnectEnd   " + nBSTransactionState);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        super.secureConnectStart(call);
        EventListener eventListener = this.f111540a;
        if (eventListener != null) {
            eventListener.secureConnectStart(call);
        }
        if (!this.f111550k) {
            this.f111546g = System.currentTimeMillis();
            NBSTransactionState nBSTransactionState = C29544d.f111526a.get();
            if (nBSTransactionState != null) {
                C29245h.m117495v("secureConnectStart  " + nBSTransactionState);
            }
        }
    }

    public NBSHttpTcpListener(HttpUrl httpUrl) {
        this.f111542c = httpUrl.host();
        this.f111545f = httpUrl.port();
    }
}
