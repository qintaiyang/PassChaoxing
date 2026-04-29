package com.networkbench.agent.impl.okhttp3.websocket;

import com.chaoxing.mobile.resource.ResSubjectFragment;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.ISpan;
import com.networkbench.agent.impl.session.SpanStatus;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import io.socket.engineio.client.transports.WebSocket;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import p864pu.C39135a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.websocket.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29549b implements InterfaceC29548a {

    /* renamed from: a */
    private static final InterfaceC29242e f111554a = C29243f.m117462a();

    /* renamed from: b */
    private ISpan f111555b = NBSAppAgent.startSpan("websocket invoke", WebSocket.NAME);

    /* renamed from: c */
    private int f111556c = 0;

    /* renamed from: d */
    private int f111557d = 0;

    /* renamed from: e */
    private int f111558e;

    /* renamed from: f */
    private int f111559f;

    /* renamed from: g */
    private int f111560g;

    /* renamed from: h */
    private long f111561h;

    /* renamed from: i */
    private long f111562i;

    /* renamed from: b */
    private String m118867b(String str) {
        return str.startsWith("wss://") ? "wss" : str.startsWith("ws://") ? "ws" : "";
    }

    /* renamed from: c */
    private String m118870c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: d */
    private int m118871d(int i11) {
        if (i11 == -1) {
            return 0;
        }
        return i11;
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: a */
    public void mo118859a(int i11, String str) throws Exception {
    }

    /* renamed from: e */
    private void m118872e(int i11) {
        f111554a.mo117454a("receiveSize:" + i11);
        this.f111556c = this.f111556c + 1;
        this.f111557d = this.f111557d + i11;
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: a */
    public void mo118860a(C29550c c29550c) throws Exception {
        if (!c29550c.f111564b) {
            this.f111555b.setTag(Constants.KEY_ERROR_CODE, String.valueOf(c29550c.f111565c));
            this.f111555b.setData("errorDesc", c29550c.f111566d);
            this.f111555b.finish(SpanStatus.SPAN_STATUS_ERROR);
            return;
        }
        if (c29550c.f111563a != null) {
            InterfaceC29242e interfaceC29242e = f111554a;
            interfaceC29242e.mo117454a("openInfo.transactionState :" + c29550c.f111563a.toString());
            String strM118866a = m118866a(c29550c.f111563a.getUrl());
            this.f111555b.setName(strM118866a);
            interfaceC29242e.mo117454a("openInfo.transactionState  url:" + strM118866a);
            this.f111555b.setTag(ResSubjectFragment.f76710J, m118867b(strM118866a));
            this.f111555b.setTag("host", m118870c(c29550c.f111563a.getUrl()));
            this.f111555b.setTag("host_ip", c29550c.f111563a.getIpAddress());
            this.f111555b.setMetric(BaseMonitor.COUNT_POINT_DNS, Integer.valueOf(m118871d(c29550c.f111563a.getDnsElapse())), NBSSpanMetricUnit.Millisecond);
            this.f111555b.setMetric("connect", Integer.valueOf(m118871d(c29550c.f111563a.getTcpHandShakeTime())), NBSSpanMetricUnit.Millisecond);
            if (strM118866a.startsWith("wss://")) {
                this.f111555b.setMetric("ssl", Integer.valueOf(m118871d(c29550c.f111563a.getSslHandShakeTime())), NBSSpanMetricUnit.Millisecond);
            }
            this.f111555b.setMetric("firstPackage", Integer.valueOf(m118871d(c29550c.f111563a.getFirstPacketPeriod())), NBSSpanMetricUnit.Millisecond);
            if (c29550c.f111563a.getStatusCode() != 101) {
                this.f111555b.setTag("status_code", String.valueOf(c29550c.f111563a.getStatusCode()));
            }
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: c */
    public void mo118864c(int i11) {
        this.f111560g++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f111562i;
        if (jCurrentTimeMillis < j11) {
            f111554a.mo117460d("onReadPong time is error");
        } else {
            this.f111561h += jCurrentTimeMillis - j11;
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: b */
    public void mo118862b(int i11) throws Exception {
        m118872e(i11);
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: b */
    public void mo118863b(int i11, String str) throws Exception {
        m118868b();
        this.f111555b.setTag("closeCode", String.valueOf(i11));
        this.f111555b.setData("closeReason", str);
        this.f111555b.finish(SpanStatus.SPAN_STATUS_OK);
    }

    /* renamed from: b */
    private void m118868b() {
        this.f111555b.setMetric("receiveCount", Integer.valueOf(this.f111556c));
        this.f111555b.setMetric("receiveSize", Integer.valueOf(this.f111557d), NBSSpanMetricUnit.Byte);
        this.f111555b.setMetric("sendCount", Integer.valueOf(this.f111558e));
        this.f111555b.setMetric("sendSize", Integer.valueOf(this.f111559f), NBSSpanMetricUnit.Byte);
        int i11 = this.f111560g;
        if (i11 != 0) {
            this.f111555b.setMetric("pingpongAvgTime", Long.valueOf(this.f111561h / i11), NBSSpanMetricUnit.Millisecond);
        } else {
            this.f111555b.setMetric("pingpongAvgTime", 0, NBSSpanMetricUnit.Millisecond);
        }
        this.f111555b.setMetric("pingpongCount", Integer.valueOf(this.f111560g));
    }

    /* renamed from: b */
    public static boolean m118869b(Throwable th2) {
        if (th2 != null) {
            try {
                if (th2 instanceof SocketException) {
                    if (th2.getMessage().contains("recvfrom failed: ECONNRESET (Connection reset by peer)")) {
                        return true;
                    }
                }
            } catch (Exception e11) {
                f111554a.mo117455a("isSocketECONNRESET error", e11);
            }
        }
        return false;
    }

    /* renamed from: a */
    private String m118866a(String str) {
        try {
            if (str.startsWith("https://")) {
                return "wss://" + str.split("https://")[1];
            }
            if (str.startsWith("http://")) {
                return "ws://" + str.split("http://")[1];
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: a */
    public void mo118857a(int i11) throws Exception {
        m118872e(i11);
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: a */
    public void mo118861a(C29550c c29550c, int i11, String str, Throwable th2) throws Exception {
        try {
            if (!c29550c.f111564b) {
                String strM118866a = m118866a(c29550c.f111563a.getUrl());
                this.f111555b.setName(strM118866a);
                f111554a.mo117454a("openInfo.transactionState  url:" + strM118866a);
                this.f111555b.setTag(ResSubjectFragment.f76710J, m118867b(strM118866a));
                this.f111555b.setTag("host", m118870c(c29550c.f111563a.getUrl()));
            }
            m118868b();
            if (i11 != -1) {
                this.f111555b.setTag("status_code", String.valueOf(i11));
            } else {
                this.f111555b.setTag("status_code", String.valueOf(m118865a(th2)));
            }
            this.f111555b.setData("error", str);
            this.f111555b.finish(SpanStatus.SPAN_STATUS_ERROR);
        } catch (Throwable th3) {
            f111554a.mo117454a("NBSWebSocketMetric  onFailure    error:" + th3.getMessage());
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: a */
    public void mo118858a(int i11, int i12) {
        f111554a.mo117454a("send length:" + i11 + ", formatOpcode:" + i12);
        this.f111558e = this.f111558e + 1;
        this.f111559f = this.f111559f + i11;
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.InterfaceC29548a
    /* renamed from: a */
    public void mo118856a() {
        this.f111562i = System.currentTimeMillis();
    }

    /* renamed from: a */
    public static int m118865a(Throwable th2) {
        if (th2 instanceof IOException) {
            if (m118869b(th2)) {
                return 411;
            }
            String message = th2.getMessage();
            if (message != null && message.contains("ftruncate failed: ENOENT (No such file or directory)")) {
                return 517;
            }
        }
        if (th2 instanceof UnknownHostException) {
            return 901;
        }
        if (th2 instanceof SocketTimeoutException) {
            return 903;
        }
        if (th2 instanceof ConnectException) {
            return 902;
        }
        if (th2 instanceof MalformedURLException) {
            return 900;
        }
        if (th2 instanceof SSLException) {
            return C39135a.f142297i;
        }
        return -1;
    }
}
