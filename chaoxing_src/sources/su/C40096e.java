package su;

import ae.C0133a;
import androidx.annotation.Nullable;
import com.chaoxing.xingyun.apm.bean.NetData;
import com.chaoxing.xingyun.apm.recorder.C25191a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Map;
import mu.C37817a;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import p864pu.C39135a;
import p898qu.C39325b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: su.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40096e extends EventListener {

    /* renamed from: l */
    public long f146125l;

    /* renamed from: m */
    public long f146126m;

    /* renamed from: n */
    public long f146127n;

    /* renamed from: o */
    public long f146128o;

    /* renamed from: p */
    public long f146129p;

    /* renamed from: q */
    public long f146130q;

    /* renamed from: r */
    public EventListener f146131r;

    public C40096e() {
    }

    public C40096e(EventListener eventListener) {
        this.f146131r = eventListener;
    }

    /* renamed from: b */
    public static int m162998b(String str) {
        return "post".equalsIgnoreCase(str) ? 1 : 0;
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.callEnd(call);
        }
        C37817a.m155575a("okhttp3::callEnd");
        m162999c(call);
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException ioe) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.callFailed(call, ioe);
        }
        C37817a.m155575a("okhttp3::callFailed::" + ioe.getMessage());
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setCode(C39135a.m159356a(ioe));
        }
        m162999c(call);
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.callStart(call);
        }
        this.f146125l = System.currentTimeMillis();
        C37817a.m155575a("okhttp3::callStart");
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
        }
        long jCurrentTimeMillis = this.f146127n;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j11 = jCurrentTimeMillis - this.f146128o;
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setTcp_time(j11);
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol, IOException ioe) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, ioe);
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.connectStart(call, inetSocketAddress, proxy);
        }
        this.f146128o = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.connectionAcquired(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.connectionReleased(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.dnsEnd(call, domainName, inetAddressList);
        }
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setDns_time(System.currentTimeMillis() - this.f146126m);
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String domainName) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.dnsStart(call, domainName);
        }
        this.f146126m = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long byteCount) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.requestBodyEnd(call, byteCount);
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.requestBodyStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.requestHeadersStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.requestHeadersStart(call);
        }
        this.f146129p = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long byteCount) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.responseBodyEnd(call, byteCount);
        }
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setResponse_time(System.currentTimeMillis() - this.f146130q);
            netData.setRb(byteCount);
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.responseBodyStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        String strM642g;
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.responseHeadersEnd(call, response);
        }
        int iCode = response.code();
        if (response.isSuccessful() || response.headers() == null) {
            strM642g = null;
        } else {
            Map<String, List<String>> multimap = response.headers().toMultimap();
            response.headers().byteCount();
            strM642g = C0133a.m642g(multimap);
        }
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setCode(iCode);
            if (strM642g != null) {
                netData.setHead(strM642g);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.responseHeadersStart(call);
        }
        this.f146130q = System.currentTimeMillis();
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setFp_time(this.f146130q - this.f146125l);
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, @Nullable Handshake handshake) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.secureConnectEnd(call, handshake);
        }
        NetData netData = C40094c.f146123a.get();
        if (netData != null) {
            netData.setSsl_time(System.currentTimeMillis() - this.f146127n);
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        EventListener eventListener = this.f146131r;
        if (eventListener != null) {
            eventListener.secureConnectStart(call);
        }
        this.f146127n = System.currentTimeMillis();
    }

    /* renamed from: c */
    public final void m162999c(Call call) {
        try {
            String strMethod = call.request().method();
            String string = call.request().url().url().toString();
            ThreadLocal<NetData> threadLocal = C40094c.f146123a;
            NetData netData = threadLocal.get();
            if (netData != null) {
                netData.setUrl(string);
                netData.setRequest_method(m162998b(strMethod));
                netData.setClient_time(System.currentTimeMillis() - this.f146125l);
                if (!C39325b.m160054b().m160056c(string)) {
                    C25191a.m102877b(netData);
                }
                C37817a.m155575a("okhttp3::data::" + netData.toString());
            }
            threadLocal.remove();
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } finally {
                C40094c.f146123a.remove();
            }
        }
    }
}
