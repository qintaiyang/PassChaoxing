package o00;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.rkcloud.conferenceengine.common.lps.constants.ConnectState;
import com.rkcloud.conferenceengine.common.lps.entity.RKLPSNotification;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import l00.InterfaceC37290b;
import m00.C37590a;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;
import org.json.JSONObject;
import p00.C38854b;
import p00.C38855c;
import q00.InterfaceC39158a;
import r00.AbstractC39372b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C38041c implements MqttCallback {

    /* renamed from: f */
    public final Context f140510f;

    /* renamed from: g */
    public final InterfaceC37290b f140511g;

    /* renamed from: h */
    public final RKLPSNotification f140512h;

    /* renamed from: k */
    public String f140515k;

    /* renamed from: l */
    public String f140516l;

    /* renamed from: n */
    public final InterfaceC39158a f140518n;

    /* renamed from: q */
    public volatile Handler f140521q;

    /* renamed from: a */
    public final int f140505a = 5000;

    /* renamed from: b */
    public final int f140506b = 1;

    /* renamed from: c */
    public final int f140507c = 2;

    /* renamed from: d */
    public MqttClient f140508d = null;

    /* renamed from: e */
    public MqttConnectOptions f140509e = null;

    /* renamed from: i */
    public String f140513i = null;

    /* renamed from: j */
    public String f140514j = null;

    /* renamed from: m */
    public ConnectState f140517m = ConnectState.DISCONNECT;

    /* renamed from: o */
    public final AtomicBoolean f140519o = new AtomicBoolean(false);

    /* renamed from: p */
    public final Object f140520p = new Object();

    /* renamed from: r */
    public final AtomicInteger f140522r = new AtomicInteger(0);

    /* renamed from: a */
    public final String m156709a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "UnknownHostException";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: b */
    public final void m156710b() {
        synchronized (this.f140520p) {
            try {
                if (this.f140519o.get()) {
                    this.f140511g.mo153259d("LPSConnect", "directReconnect--begin");
                    m156722n();
                    this.f140511g.mo153259d("LPSConnect", "directReconnect--end");
                } else {
                    this.f140511g.mo153259d("LPSConnect", "directReconnect--do nothing, because working = " + this.f140519o.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public final void m156711c(ConnectState connectState) {
        this.f140511g.mo153259d("LPSConnect", "notifyConnectionChange--enter, state=" + connectState);
        InterfaceC39158a interfaceC39158a = this.f140518n;
        if (interfaceC39158a != null) {
            interfaceC39158a.mo159510l(connectState);
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void connectionLost(Throwable th2) {
        this.f140511g.mo153258c("LPSConnect", String.format("connectionLost--enter, cause info=%s", m156709a(th2)));
        ConnectState connectState = ConnectState.DISCONNECT;
        this.f140517m = connectState;
        m156711c(connectState);
        m156710b();
    }

    /* renamed from: d */
    public final void m156712d(String str, String str2, String str3) {
        this.f140511g.mo153259d("LPSConnect", "connectLPS--begin");
        this.f140511g.mo153259d("LPSConnect", "connectLPS--do disconnect first before connect.");
        this.f140511g.mo153259d("LPSConnect", String.format("connectLPS--url=%s,  clientId=%s, topic=%s", str, str2, str3));
        this.f140514j = str2;
        this.f140516l = str3;
        String str4 = String.format("tcp://%s", str);
        this.f140513i = str4;
        try {
            MqttClient mqttClient = new MqttClient(str4, this.f140514j, null);
            this.f140508d = mqttClient;
            mqttClient.setCallback(this);
            InterfaceC37290b interfaceC37290b = this.f140511g;
            String str5 = this.f140513i;
            String str6 = this.f140514j;
            interfaceC37290b.mo153254a("LPSConnect", String.format("connectLPS--set connect options. host = %s, username = %s, topic = %s", str5, str6, str6));
            this.f140509e.setUserName(this.f140514j);
            if (!TextUtils.isEmpty(this.f140515k)) {
                this.f140509e.setPassword(this.f140515k.toCharArray());
            }
            ConnectState connectState = ConnectState.CONNECTING;
            this.f140517m = connectState;
            m156711c(connectState);
            this.f140511g.mo153254a("LPSConnect", "connectLPS--1. execute connect");
            this.f140508d.connect(this.f140509e);
            this.f140511g.mo153254a("LPSConnect", "connectLPS--2. execute subscribe");
            this.f140508d.subscribe(new String[]{str3, str2}, new int[]{2, 2});
            this.f140511g.mo153254a("LPSConnect", "connectLPS--3. success .");
            ConnectState connectState2 = ConnectState.CONNECTED;
            this.f140517m = connectState2;
            m156711c(connectState2);
            m156714f(true);
        } catch (MqttSecurityException e11) {
            ConnectState connectState3 = ConnectState.DISCONNECT;
            this.f140517m = connectState3;
            m156711c(connectState3);
            this.f140511g.mo153258c("LPSConnect", "connectLPS--MqttSecurityException info=" + m156709a(e11));
            m156721m();
            return;
        } catch (Exception e12) {
            ConnectState connectState4 = ConnectState.DISCONNECT;
            this.f140517m = connectState4;
            m156711c(connectState4);
            this.f140511g.mo153258c("LPSConnect", "connectLPS--MqttException info=" + m156709a(e12));
            this.f140511g.mo153258c("LPSConnect", "connectLPS--LPS connect failed, then start lps reconnect.");
            if (this.f140521q != null) {
                this.f140521q.sendEmptyMessageDelayed(256, 5000L);
            }
        }
        this.f140511g.mo153259d("LPSConnect", "connectLPS--end");
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
        this.f140511g.mo153254a("LPSConnect", "deliveryComplete--enter , token = " + iMqttDeliveryToken);
        if (iMqttDeliveryToken == null) {
            return;
        }
        try {
            MqttMessage message = iMqttDeliveryToken.getMessage();
            this.f140511g.mo153254a("LPSConnect", "deliveryComplete message " + message);
        } catch (MqttException e11) {
            this.f140511g.mo153258c("LPSConnect", "deliveryComplete-- e " + e11.getMessage());
        }
    }

    /* renamed from: e */
    public void m156713e(String str, String str2, String str3, String str4) {
        this.f140511g.mo153259d("LPSConnect", String.format("connect--url=%s, clientId=%s, topic=%s", str, str2, str4));
        synchronized (this.f140520p) {
            this.f140519o.set(true);
            this.f140517m = ConnectState.CONNECTING;
            this.f140515k = str3;
            this.f140516l = str4;
            this.f140514j = str2;
            m156712d(str, str2, str4);
        }
    }

    /* renamed from: f */
    public final void m156714f(boolean z11) {
        this.f140511g.mo153259d("LPSConnect", String.format("notifyAuthResult--enter, result=%s", z11 ? "1" : "0"));
        InterfaceC39158a interfaceC39158a = this.f140518n;
        if (interfaceC39158a != null) {
            interfaceC39158a.mo159506b(z11);
        }
    }

    /* renamed from: g */
    public final /* synthetic */ boolean m156715g(Message message) {
        if (message.what != 256) {
            return false;
        }
        m156723o();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m156716h(String str, String str2) {
        char c11;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString("type");
            String string2 = jSONObject.has("dst") ? jSONObject.getString("dst") : null;
            int iHashCode = string.hashCode();
            if (iHashCode != 76641) {
                if (iHashCode != 66353786) {
                    c11 = (iHashCode == 1999208305 && string.equals("CUSTOM")) ? (char) 1 : (char) 65535;
                } else if (string.equals("EVENT")) {
                    c11 = 0;
                }
            } else if (string.equals("MSG")) {
                c11 = 2;
            }
            if (c11 == 0) {
                RKLPSNotification rKLPSNotificationM121119a = this.f140512h.m121119a(string2, jSONObject.getJSONObject("data"));
                if (rKLPSNotificationM121119a == null) {
                    this.f140511g.mo153259d("LPSConnect", "parseReceivedMsg--construct RKLPSNotification object is null, so return.");
                    return false;
                }
                if (jSONObject.has("roomID")) {
                    rKLPSNotificationM121119a.m121121c(jSONObject.getString("roomID"));
                }
                InterfaceC39158a interfaceC39158a = this.f140518n;
                if (interfaceC39158a != null) {
                    interfaceC39158a.mo159509k(rKLPSNotificationM121119a);
                }
            } else if (c11 == 1) {
                C38854b c38854bM158648b = C38854b.m158648b(str, string2, jSONObject);
                if (c38854bM158648b == null) {
                    this.f140511g.mo153259d("LPSConnect", "parseReceivedMsg--construct RKLPSMessage object is null, so return.");
                    return false;
                }
                InterfaceC39158a interfaceC39158a2 = this.f140518n;
                if (interfaceC39158a2 != null) {
                    interfaceC39158a2.mo159508g(c38854bM158648b);
                }
            } else if (c11 == 2) {
                C38855c c38855cM158654a = C38855c.m158654a(string2, jSONObject);
                if (c38855cM158654a == null) {
                    this.f140511g.mo153259d("LPSConnect", "parseReceivedMsg--construct RKLPSMessage object is null, so return.");
                    return false;
                }
                InterfaceC39158a interfaceC39158a3 = this.f140518n;
                if (interfaceC39158a3 != null) {
                    interfaceC39158a3.mo159507f(c38855cM158654a);
                }
            }
            return true;
        } catch (Exception e11) {
            this.f140511g.mo153258c("LPSConnect", "parseReceivedMsg--exception, info=" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: i */
    public void m156717i() {
        this.f140511g.mo153258c("LPSConnect", "disconnect--begin");
        synchronized (this.f140520p) {
            try {
                if (!this.f140519o.get()) {
                    this.f140511g.mo153258c("LPSConnect", "disconnect--donothing because working flag is false, so return.");
                    return;
                }
                this.f140511g.mo153258c("LPSConnect", "disconnect--execute disconnect functions.");
                m156724p();
                m156718j();
                this.f140519o.set(false);
                this.f140511g.mo153258c("LPSConnect", "disconnect--end");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public final void m156718j() {
        this.f140511g.mo153258c("LPSConnect", "disconnectLPS--begin");
        MqttClient mqttClient = this.f140508d;
        if (mqttClient != null) {
            try {
                this.f140517m = ConnectState.DISCONNECTING;
                mqttClient.setCallback(null);
                this.f140511g.mo153259d("LPSConnect", "disconnectLPS--1. execute disconnect.");
                this.f140508d.disconnect();
                this.f140511g.mo153259d("LPSConnect", "disconnectLPS--2. set connect state is disconnect.");
                this.f140517m = ConnectState.DISCONNECT;
            } catch (Exception e11) {
                this.f140511g.mo153258c("LPSConnect", "disconnectLPS--exception info=" + m156709a(e11));
            }
        }
        if (this.f140521q != null) {
            this.f140521q.getLooper().quit();
            this.f140521q = null;
        }
        this.f140511g.mo153258c("LPSConnect", "disconnectLPS--end");
    }

    /* renamed from: k */
    public ConnectState m156719k() {
        return this.f140517m;
    }

    /* renamed from: l */
    public final void m156720l() throws IllegalArgumentException {
        HandlerThread handlerThread = new HandlerThread("rkLPSWork");
        handlerThread.start();
        C37590a.m154509b().m154510a(handlerThread);
        this.f140521q = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: o00.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f140504a.m156715g(message);
            }
        });
        MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
        this.f140509e = mqttConnectOptions;
        mqttConnectOptions.setKeepAliveInterval(60);
        this.f140509e.setConnectionTimeout(8);
        this.f140509e.setCleanSession(true);
    }

    /* renamed from: m */
    public final void m156721m() {
        this.f140511g.mo153259d("LPSConnect", "lpsAuthFailed begin------------------");
        m156717i();
        m156714f(false);
        this.f140511g.mo153259d("LPSConnect", "lpsAuthFailed end------------------");
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void messageArrived(String str, MqttMessage mqttMessage) throws IllegalStateException, MqttException {
        String str2 = new String(mqttMessage.getPayload(), StandardCharsets.UTF_8);
        this.f140511g.mo153259d("LPSConnect", String.format("messageArrived--enter, msg=%s, isRetained=%s", str2, Boolean.valueOf(mqttMessage.isRetained())));
        if (!m156716h(str, str2)) {
            this.f140511g.mo153259d("LPSConnect", "messageArrived--parse received msg fail, so return.");
        } else if (mqttMessage.isRetained()) {
            MqttMessage mqttMessage2 = new MqttMessage(new byte[0]);
            mqttMessage2.setQos(0);
            mqttMessage2.setRetained(true);
            this.f140508d.publish(str, mqttMessage2);
        }
    }

    /* renamed from: n */
    public final void m156722n() {
        this.f140511g.mo153258c("LPSConnect", "reconnect--begin");
        if (TextUtils.isEmpty(this.f140513i) || TextUtils.isEmpty(this.f140514j) || this.f140509e == null || this.f140508d == null) {
            this.f140511g.mo153258c("LPSConnect", String.format("reconnect--some params null or empty, so return. host=%s, topic=%s", this.f140513i, this.f140514j));
            return;
        }
        this.f140511g.mo153259d("LPSConnect", "reconnect--reconnectCount=" + this.f140522r.intValue() + ", network state : " + AbstractC39372b.m160141a(this.f140510f));
        this.f140511g.mo153254a("LPSConnect", "reconnect--host = " + this.f140513i + ", username = " + this.f140514j + ", password = " + this.f140515k + ", topic = " + this.f140514j);
        try {
            if (this.f140508d.isConnected()) {
                this.f140522r.set(0);
                this.f140511g.mo153258c("LPSConnect", "reconnect--connect was connected.");
            } else {
                this.f140522r.incrementAndGet();
                ConnectState connectState = ConnectState.CONNECTING;
                this.f140517m = connectState;
                m156711c(connectState);
                this.f140511g.mo153258c("LPSConnect", "reconnect--1. connect");
                this.f140508d.connect(this.f140509e);
                this.f140511g.mo153258c("LPSConnect", "reconnect--2. subscribe");
                this.f140508d.subscribe(new String[]{this.f140516l, this.f140514j}, new int[]{2, 2});
                this.f140511g.mo153258c("LPSConnect", "reconnect--3. success, so getmessage, reset reconnectCount value, stop lps reconnect, and start lps ping.");
                ConnectState connectState2 = ConnectState.CONNECTED;
                this.f140517m = connectState2;
                m156711c(connectState2);
                m156724p();
            }
        } catch (MqttSecurityException e11) {
            ConnectState connectState3 = ConnectState.DISCONNECT;
            this.f140517m = connectState3;
            m156711c(connectState3);
            this.f140511g.mo153258c("LPSConnect", "reconnect--MqttSecurityException info=" + m156709a(e11));
            m156721m();
            return;
        } catch (Exception e12) {
            ConnectState connectState4 = ConnectState.DISCONNECT;
            this.f140517m = connectState4;
            m156711c(connectState4);
            this.f140511g.mo153258c("LPSConnect", "reconnect--exception info=" + m156709a(e12));
        }
        if (!this.f140508d.isConnected()) {
            if (this.f140522r.get() > 3) {
                this.f140511g.mo153258c("LPSConnect", "reconnect failed but reconnectCnt = " + this.f140522r.get() + ", so not start reconnect.");
                this.f140522r.set(0);
            } else {
                if (this.f140521q != null) {
                    this.f140521q.sendEmptyMessageDelayed(256, 5000L);
                }
                this.f140511g.mo153254a("LPSConnect", "reconnect failed reconnectCnt = " + this.f140522r.get() + " start reconnect.");
            }
        }
        this.f140511g.mo153258c("LPSConnect", "reconnect--end");
    }

    /* renamed from: o */
    public final void m156723o() {
        synchronized (this.f140520p) {
            try {
                if (this.f140519o.get()) {
                    this.f140511g.mo153259d("LPSConnect", "startLPSReconnect--begin");
                    m156722n();
                    if (this.f140521q != null) {
                        this.f140521q.sendEmptyMessageDelayed(256, 5000L);
                    }
                    this.f140511g.mo153259d("LPSConnect", "startLPSReconnect--end");
                } else {
                    this.f140522r.set(0);
                    this.f140511g.mo153259d("LPSConnect", "startLPSReconnect--do nothing, because working = " + this.f140519o.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public final void m156724p() {
        this.f140511g.mo153258c("LPSConnect", "stopLPSReconnect--begin");
        if (this.f140521q != null) {
            this.f140521q.removeMessages(256);
        }
        this.f140522r.set(0);
        this.f140511g.mo153258c("LPSConnect", "stopLPSReconnect--end");
    }

    public C38041c(Context context, InterfaceC37290b interfaceC37290b, InterfaceC39158a interfaceC39158a) throws IllegalArgumentException {
        this.f140510f = context;
        this.f140511g = interfaceC37290b;
        this.f140518n = interfaceC39158a;
        this.f140512h = new RKLPSNotification(interfaceC37290b);
        m156720l();
    }
}
