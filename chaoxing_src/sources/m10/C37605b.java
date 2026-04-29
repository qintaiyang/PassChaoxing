package m10;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import com.rkcloud.common.C29932a;
import com.rkcloud.rtcengine.protoo.ConnectState;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import l00.InterfaceC37290b;
import n10.AbstractC37844a;
import o10.C38048a;
import o10.C38049b;
import o10.C38050c;
import o10.C38051d;
import o10.C38052e;
import o10.C38055h;
import o10.C38056i;
import o10.C38058k;
import o10.C38059l;
import o10.C38060m;
import o10.C38061n;
import o10.C38063p;
import o10.C38064q;
import o10.C38065r;
import o10.C38066s;
import o10.InterfaceC38067t;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;
import p10.C38858b;
import p10.C38866j;
import p10.C38867k;
import q10.C39167e;
import q10.C39168f;
import q10.C39169g;
import q10.C39170h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: m10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C37605b extends NBSWebSocketListener implements InterfaceC37604a {

    /* renamed from: d */
    public final InterfaceC37290b f138604d;

    /* renamed from: e */
    public final InterfaceC37606c f138605e;

    /* renamed from: f */
    public ConnectState f138606f;

    /* renamed from: g */
    public boolean f138607g;

    /* renamed from: h */
    public boolean f138608h;

    /* renamed from: i */
    public String f138609i;

    /* renamed from: j */
    public String f138610j;

    /* renamed from: k */
    public final ConcurrentHashMap f138611k;

    /* renamed from: l */
    public WebSocket f138612l;

    /* renamed from: m */
    public final AtomicBoolean f138613m;

    @Override // m10.InterfaceC37604a
    /* renamed from: a */
    public int mo154552a(boolean z11, boolean z12) {
        return m154562f(new C38056i(z11, z12));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: b */
    public int mo154553b() {
        return m154562f(C38058k.f140566a);
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: c */
    public int mo154557c(String connectUrl, String userId, String roomId, boolean z11, boolean z12) {
        C35645f0.m144276p(connectUrl, "connectUrl");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(roomId, "roomId");
        this.f138604d.mo153259d("OkHttpProtocol", "init: connectUrl = " + connectUrl);
        this.f138613m.set(true);
        this.f138609i = userId;
        this.f138610j = roomId;
        this.f138607g = z11;
        this.f138608h = z12;
        Request requestBuild = new Request.Builder().url(connectUrl).header("Sec-WebSocket-Protocol", "protoo").build();
        this.f138606f = ConnectState.CONNECTING;
        C29932a.f113466a.m121111d(requestBuild, this);
        return 0;
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: d */
    public int mo154558d(String consumerId) {
        C35645f0.m144276p(consumerId, "consumerId");
        return m154562f(new C38064q(consumerId));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: e */
    public int mo154560e(String consumerId) {
        C35645f0.m144276p(consumerId, "consumerId");
        return m154562f(new C38048a(consumerId));
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String text) {
        JSONObject jSONObject;
        InterfaceC38067t interfaceC38067tM156745b;
        InterfaceC38067t interfaceC38067tM156745b2;
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(text, "text");
        super.onMessage(webSocket, text);
        if (this.f138613m.get()) {
            try {
                JSONObject jSONObject2 = new JSONObject(text);
                int iOptInt = jSONObject2.optInt("id", 0);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                if (jSONObject2.has(SocialConstants.TYPE_REQUEST)) {
                    String strOptString = jSONObject2.optString("method");
                    C35645f0.m144275o(strOptString, "optString(...)");
                    C39169g c39169g = new C39169g(strOptString, Integer.valueOf(iOptInt), jSONObjectOptJSONObject);
                    this.f138605e.mo4924h(c39169g);
                    this.f138604d.mo153259d("OkHttpProtocol", "onRequest: " + c39169g);
                    if (this.f138608h) {
                        String strM159544c = c39169g.m159544c();
                        C35645f0.m144275o(strM159544c, "getKind(...)");
                        JSONObject jSONObjectM159542a = c39169g.m159542a();
                        C35645f0.m144275o(jSONObjectM159542a, "getAppData(...)");
                        if (jSONObjectM159542a.optBoolean("share")) {
                            strM159544c = "share";
                        }
                        String strOptString2 = jSONObjectM159542a.optString("peerId");
                        String str = this.f138609i;
                        String str2 = this.f138610j;
                        C35645f0.m144273m(strOptString2);
                        C38866j.m158672d(new C38858b(str, str2, iOptInt, new C38867k(strM159544c, strOptString2), "server", 0L, 0L, 96, null));
                        return;
                    }
                    return;
                }
                if (!jSONObject2.has("response")) {
                    if (!jSONObject2.has("notification")) {
                        this.f138604d.mo153258c("OkHttpProtocol", "onMessage--received unvalid message " + text + " ");
                        return;
                    }
                    String strOptString3 = jSONObject2.optString("method");
                    C35645f0.m144275o(strOptString3, "optString(...)");
                    C39168f c39168f = new C39168f(strOptString3, jSONObject2);
                    this.f138604d.mo153259d("OkHttpProtocol", "onNotification: " + c39168f);
                    this.f138605e.mo4918e(c39168f);
                    return;
                }
                C38065r c38065r = (C38065r) this.f138611k.get(Integer.valueOf(iOptInt));
                JSONObject jSONObject3 = new JSONObject();
                String strMo156740a = null;
                String strMo156741b = (c38065r == null || (interfaceC38067tM156745b2 = c38065r.m156745b()) == null) ? null : interfaceC38067tM156745b2.mo156741b();
                if (strMo156741b == null || strMo156741b.length() <= 0) {
                    jSONObject = jSONObject3;
                } else {
                    try {
                        jSONObject = new JSONObject(strMo156741b);
                    } catch (JSONException unused) {
                        this.f138604d.mo153258c("OkHttpProtocol", "onMessage--parse requestData to json exception " + strMo156741b);
                    }
                }
                if (c38065r != null && (interfaceC38067tM156745b = c38065r.m156745b()) != null) {
                    strMo156740a = interfaceC38067tM156745b.mo156740a();
                }
                String str3 = strMo156740a;
                if (!jSONObject2.has(Constants.KEY_ERROR_CODE)) {
                    C39170h c39170h = new C39170h(str3, Integer.valueOf(iOptInt), jSONObjectOptJSONObject, jSONObject);
                    this.f138604d.mo153259d("OkHttpProtocol", "onResponse: " + c39170h);
                    this.f138605e.mo4922g(c39170h);
                    return;
                }
                int iOptInt2 = jSONObject2.optInt(Constants.KEY_ERROR_CODE);
                String strOptString4 = jSONObject2.optString(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
                C35645f0.m144275o(strOptString4, "optString(...)");
                C39167e c39167e = new C39167e(str3, Integer.valueOf(iOptInt), iOptInt2, strOptString4, jSONObject);
                this.f138604d.mo153259d("OkHttpProtocol", "onError: " + c39167e);
                this.f138605e.mo4920f(c39167e);
            } catch (JSONException unused2) {
                this.f138604d.mo153256b("OkHttpProtocol", "onMessage--parse received msg  object exception " + text);
            }
        }
    }

    public C37605b(InterfaceC37290b sdkLog, InterfaceC37606c event) {
        C35645f0.m144276p(sdkLog, "sdkLog");
        C35645f0.m144276p(event, "event");
        this.f138604d = sdkLog;
        this.f138605e = event;
        this.f138606f = ConnectState.IDLE;
        this.f138609i = "";
        this.f138610j = "";
        this.f138611k = new ConcurrentHashMap();
        this.f138613m = new AtomicBoolean(false);
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: a */
    public int mo154551a(String transportId, String dtlsParameters, String type) {
        C35645f0.m144276p(transportId, "transportId");
        C35645f0.m144276p(dtlsParameters, "dtlsParameters");
        C35645f0.m144276p(type, "type");
        return m154562f(new C38050c(transportId, dtlsParameters, type));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: b */
    public int mo154554b(String transportId) {
        C35645f0.m144276p(transportId, "transportId");
        return m154562f(new C38063p(transportId));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: d */
    public int mo154559d(String userId, String deviceName, String str, String rtpCapabilities) {
        String strM149948z2;
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(deviceName, "deviceName");
        C35645f0.m144276p(rtpCapabilities, "rtpCapabilities");
        if (str == null || (strM149948z2 = C36670g0.m149948z2(str, "\"", "\\\"", false, 4, null)) == null) {
            strM149948z2 = "";
        }
        return m154562f(new C38059l(userId, strM149948z2, rtpCapabilities, deviceName));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: e */
    public int mo154561e(String transportId, String produceKind, String rtpParameters, String appData) {
        C35645f0.m144276p(transportId, "transportId");
        C35645f0.m144276p(produceKind, "produceKind");
        C35645f0.m144276p(rtpParameters, "rtpParameters");
        C35645f0.m144276p(appData, "appData");
        return m154562f(new C38061n(transportId, produceKind, rtpParameters, appData));
    }

    /* renamed from: f */
    public final int m154562f(InterfaceC38067t interfaceC38067t) {
        C38065r c38065r = new C38065r(interfaceC38067t, 0, false, 6, null);
        this.f138611k.put(Integer.valueOf(c38065r.m156744a()), c38065r);
        String strM156746c = c38065r.m156746c();
        WebSocket webSocket = this.f138612l;
        if (webSocket == null) {
            return AbstractC37844a.f139740b;
        }
        if (!webSocket.send(strM156746c)) {
            this.f138604d.mo153258c("OkHttpProtocol", "sendRequest: fail request " + strM156746c);
            return AbstractC37844a.f139740b;
        }
        this.f138604d.mo153259d("OkHttpProtocol", "sendRequest: " + interfaceC38067t.mo156740a() + " " + strM156746c);
        return AbstractC37844a.f139739a;
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: a */
    public int mo154549a(String consumerId) {
        C35645f0.m144276p(consumerId, "consumerId");
        return m154562f(new C38060m(consumerId));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: b */
    public int mo154555b(C38052e bean) {
        C35645f0.m144276p(bean, "bean");
        return m154562f(new C38051d(bean));
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i11, String reason) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(reason, "reason");
        super.onClosed(webSocket, i11, reason);
        this.f138604d.mo153258c("OkHttpProtocol", "onClosed: code " + i11 + " reason:" + reason);
        if (this.f138607g) {
            C38866j.m158671c(this.f138610j, this.f138609i, i11, 0, 0);
        }
        this.f138605e.mo4907a(i11);
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i11, String reason) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(reason, "reason");
        super.onClosing(webSocket, i11, reason);
        this.f138604d.mo153259d("OkHttpProtocol", "onClosing: code " + i11 + " reason:" + reason);
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable t11, Response response) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(t11, "t");
        super.onFailure(webSocket, t11, response);
        this.f138604d.mo153256b("OkHttpProtocol", "onFailure:   " + t11.getMessage() + " ");
        if (this.f138613m.get()) {
            this.f138605e.mo4907a(1006);
            if (this.f138607g) {
                C38866j.m158671c(this.f138610j, this.f138609i, 1006, 0, 0);
            }
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        boolean z11;
        super.onOpen(webSocket, response);
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(response, "response");
        this.f138604d.mo153259d("OkHttpProtocol", "onOpen: response " + response + "  ");
        this.f138612l = webSocket;
        if (this.f138606f == ConnectState.RECONNECTING) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f138606f = ConnectState.CONNECTED;
        this.f138605e.mo4909a(z11);
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: a */
    public int mo154548a(int i11, int i12, String str) {
        String strM156747a = new C38066s(i11, i12, str, false, null, false, 56, null).m156747a();
        if (this.f138612l == null) {
            return AbstractC37844a.f139740b;
        }
        if (this.f138608h) {
            C38866j.m158670b(this.f138610j, this.f138609i, i11);
        }
        WebSocket webSocket = this.f138612l;
        if (webSocket != null) {
            this.f138604d.mo153259d("OkHttpProtocol", "sendNewConsumerResponse: response " + strM156747a);
            webSocket.send(strM156747a);
        }
        return AbstractC37844a.f139739a;
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: c */
    public int mo154556c(String producerId) {
        C35645f0.m144276p(producerId, "producerId");
        return m154562f(new C38049b(producerId));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: a */
    public int mo154550a(String consumerId, int i11, int i12) {
        C35645f0.m144276p(consumerId, "consumerId");
        return m154562f(new C38055h(consumerId, i11, i12));
    }

    @Override // m10.InterfaceC37604a
    /* renamed from: a */
    public int mo154547a() {
        this.f138604d.mo153259d("OkHttpProtocol", "disconnectWebsocket");
        this.f138613m.set(false);
        WebSocket webSocket = this.f138612l;
        if (webSocket != null) {
            webSocket.close(1000, "disconnectWebsocket");
        }
        this.f138612l = null;
        return 0;
    }

    @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString bytes) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(bytes, "bytes");
        super.onMessage(webSocket, bytes);
        this.f138604d.mo153259d("OkHttpProtocol", "onMessage: bytes.size " + bytes.size() + "  ");
    }
}
