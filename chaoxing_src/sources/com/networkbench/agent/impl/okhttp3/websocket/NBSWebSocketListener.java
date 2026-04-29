package com.networkbench.agent.impl.okhttp3.websocket;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.networkbench.agent.impl.crash.C29224d;
import com.networkbench.agent.impl.crash.InterfaceC29226f;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebSocketListener extends WebSocketListener implements InterfaceC29226f {

    /* renamed from: b */
    private static final InterfaceC29242e f111551b = C29243f.m117462a();

    /* renamed from: a */
    C29550c f111552a;

    /* renamed from: c */
    private List<InterfaceC29548a> f111553c = new CopyOnWriteArrayList();

    /* renamed from: a */
    private boolean m118855a() {
        return C29705p.m119822v().m119846X();
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29226f
    public boolean isSpan() {
        return true;
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(@NotNull WebSocket webSocket, @NotNull String str) {
        try {
            if (m118855a()) {
                Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                while (it.hasNext()) {
                    it.next().mo118857a(str == null ? 0 : str.length());
                }
            }
        } catch (Exception e11) {
            f111551b.mo117455a("websocket error", e11);
        }
    }

    public boolean send(ByteString byteString, int i11) {
        try {
            f111551b.mo117454a("send data length:" + byteString.size() + ", formatOpcode:" + i11);
        } catch (Throwable th2) {
            f111551b.mo117455a("websocket send", th2);
        }
        if (!m118855a()) {
            return false;
        }
        Iterator<InterfaceC29548a> it = this.f111553c.iterator();
        while (it.hasNext()) {
            it.next().mo118858a(byteString.size(), i11);
        }
        return false;
    }

    /* renamed from: a */
    private C29550c m118854a(NBSTransactionState nBSTransactionState) {
        C29550c c29550c = new C29550c();
        c29550c.f111563a = nBSTransactionState;
        c29550c.f111564b = true;
        c29550c.f111565c = -1;
        c29550c.f111566d = "";
        return c29550c;
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
        try {
            InterfaceC29242e interfaceC29242e = f111551b;
            interfaceC29242e.mo117454a("onOpen happened");
            if (!m118855a()) {
                interfaceC29242e.mo117454a("onOpen failed, Http_network_enabled is false");
                return;
            }
            this.f111552a = m118854a(m118853a(webSocket.request()));
            Iterator<InterfaceC29548a> it = this.f111553c.iterator();
            while (it.hasNext()) {
                it.next().mo118860a(this.f111552a);
            }
        } catch (Exception e11) {
            f111551b.mo117455a("websocket error", e11);
        }
    }

    public void onReadPong(ByteString byteString) {
        try {
            f111551b.mo117454a("onReadPong payload length:" + byteString.size());
            if (m118855a()) {
                Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                while (it.hasNext()) {
                    it.next().mo118864c(byteString.size());
                }
            }
        } catch (Throwable th2) {
            f111551b.mo117455a("websocket onReadPong", th2);
        }
    }

    public void writePingFrame() {
        try {
            f111551b.mo117454a("writePingFrame happened");
            if (m118855a()) {
                Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                while (it.hasNext()) {
                    it.next().mo118856a();
                }
            }
        } catch (Throwable th2) {
            f111551b.mo117455a("websocket writePingFrame", th2);
        }
    }

    public NBSWebSocketListener() {
        this.f111553c.add(new C29549b());
        C29224d.f110239a.add(this);
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29226f
    public void notifyCrash(Thread thread, Throwable th2, long j11) {
        try {
            if (m118855a()) {
                Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                while (it.hasNext()) {
                    it.next().mo118863b(-1, CrashHianalyticsData.EVENT_ID_CRASH);
                }
            }
        } catch (Exception e11) {
            f111551b.mo117455a("websocket error", e11);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(@NotNull WebSocket webSocket, int i11, @NotNull String str) {
        try {
            try {
                if (m118855a()) {
                    Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                    while (it.hasNext()) {
                        it.next().mo118863b(i11, str);
                    }
                }
            } catch (Exception e11) {
                f111551b.mo117455a("websocket error", e11);
            }
        } finally {
            C29224d.f110239a.remove(this);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(@NotNull WebSocket webSocket, int i11, @NotNull String str) {
        try {
            if (m118855a()) {
                Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                while (it.hasNext()) {
                    it.next().mo118859a(i11, str);
                }
            }
        } catch (Exception e11) {
            f111551b.mo117455a("websocket error", e11);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable th2, @Nullable Response response) {
        int iCode;
        try {
            try {
                if (m118855a()) {
                    if (response != null) {
                        iCode = response.code();
                    } else {
                        iCode = -1;
                    }
                    if (this.f111552a == null) {
                        C29550c c29550cM118854a = m118854a(m118853a(webSocket.request()));
                        this.f111552a = c29550cM118854a;
                        c29550cM118854a.f111564b = false;
                    }
                    Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                    while (it.hasNext()) {
                        it.next().mo118861a(this.f111552a, iCode, th2.getMessage(), th2);
                    }
                }
            } catch (Exception e11) {
                f111551b.mo117455a("websocket error", e11);
            }
            C29224d.f110239a.remove(this);
        } catch (Throwable th3) {
            C29224d.f110239a.remove(this);
            throw th3;
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(@NotNull WebSocket webSocket, @NotNull ByteString byteString) {
        try {
            if (m118855a()) {
                Iterator<InterfaceC29548a> it = this.f111553c.iterator();
                while (it.hasNext()) {
                    it.next().mo118862b(byteString == null ? 0 : byteString.size());
                }
            }
        } catch (Exception e11) {
            f111551b.mo117455a("websocket error", e11);
        }
    }

    /* renamed from: a */
    private NBSTransactionState m118853a(Request request) {
        Object th2;
        NBSTransactionState nBSTransactionState;
        if (request == null) {
            return null;
        }
        try {
            nBSTransactionState = (NBSTransactionState) request.tag(NBSTransactionState.class);
        } catch (Throwable th3) {
            th2 = th3;
            nBSTransactionState = null;
        }
        try {
            if (nBSTransactionState != null) {
                f111551b.mo117454a("retrive transaction from reqeust transaction obj:" + nBSTransactionState.toString());
                return nBSTransactionState;
            }
            f111551b.mo117454a("retrive transaction from reqeust failed");
            return nBSTransactionState;
        } catch (Throwable th4) {
            th2 = th4;
            f111551b.mo117461e("error retriveRequestTransaction:" + th2);
            return nBSTransactionState;
        }
    }
}
