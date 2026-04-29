package z00;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.rkcloud.conferenceengine.translate.DataChannelState;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.C35487h2;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import l00.InterfaceC37290b;
import m00.C37590a;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z00.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C41823b {

    /* renamed from: a */
    public final InterfaceC37290b f151809a;

    /* renamed from: b */
    public final InterfaceC41824c f151810b;

    /* renamed from: c */
    public Handler f151811c;

    /* renamed from: d */
    public MqttClient f151812d;

    /* renamed from: e */
    public String f151813e;

    /* renamed from: f */
    public String f151814f;

    /* renamed from: g */
    public String f151815g;

    /* renamed from: h */
    public final Set f151816h;

    /* renamed from: i */
    public final AtomicInteger f151817i;

    /* renamed from: j */
    public final AtomicBoolean f151818j;

    /* renamed from: k */
    public final MqttCallbackExtended f151819k;

    /* renamed from: l */
    public final AtomicBoolean f151820l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z00.b$a */
    public static final class a implements MqttCallbackExtended {
        public a() {
        }

        @Override // org.eclipse.paho.client.mqttv3.MqttCallbackExtended
        public void connectComplete(boolean z11, String serverURI) {
            C35645f0.m144276p(serverURI, "serverURI");
            C41823b.this.f151809a.mo153254a("RKTranslate", "connectComplete-- reconnect:" + z11 + " serverURI:" + serverURI);
            C41823b.this.f151820l.set(false);
            C41823b.this.f151810b.mo165967a(DataChannelState.CONNECTED, "reconnect");
            Handler handler = C41823b.this.f151811c;
            if (handler != null) {
                handler.removeMessages(512);
            }
            C41823b.this.f151817i.set(0);
            if (C41823b.this.f151816h.isEmpty()) {
                return;
            }
            try {
                int[] iArr = new int[C41823b.this.f151816h.size()];
                C35407q.m142943T1(iArr, 2, 0, 0, 6, null);
                MqttClient mqttClient = C41823b.this.f151812d;
                if (mqttClient != null) {
                    mqttClient.subscribe((String[]) C41823b.this.f151816h.toArray(new String[0]), iArr);
                }
                C41823b.this.f151809a.mo153259d("RKTranslate", "connectComplete subscribe topics success");
            } catch (Exception e11) {
                C41823b.this.f151809a.mo153258c("RKTranslate", "connectComplete subscribe: fail, " + e11.getMessage());
            }
        }

        @Override // org.eclipse.paho.client.mqttv3.MqttCallback
        public void connectionLost(Throwable th2) {
            C41823b.this.f151809a.mo153258c("RKTranslate", "connectionLost--enter, cause: " + (th2 != null ? th2.getMessage() : null));
            if (!C41823b.this.f151818j.get()) {
                C41823b.this.f151809a.mo153258c("RKTranslate", "connectLost-- working is false ,so return .");
            } else {
                C41823b.this.f151810b.mo165967a(DataChannelState.DISCONNECTED, "connectionLost");
                C41823b.this.m169124j();
            }
        }

        @Override // org.eclipse.paho.client.mqttv3.MqttCallback
        public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
            C41823b.this.f151809a.mo153254a("RKTranslate", "deliveryComplete--enter");
            try {
                C41823b.this.f151809a.mo153254a("RKTranslate", "deliveryComplete message " + (iMqttDeliveryToken != null ? iMqttDeliveryToken.getMessage() : null));
            } catch (MqttException e11) {
                C41823b.this.f151809a.mo153258c("RKTranslate", "deliveryComplete-- e " + e11.getMessage());
            }
        }

        @Override // org.eclipse.paho.client.mqttv3.MqttCallback
        public void messageArrived(String str, MqttMessage mqttMessage) throws IllegalStateException, MqttException {
            if (mqttMessage != null) {
                C41823b c41823b = C41823b.this;
                byte[] payload = mqttMessage.getPayload();
                C35645f0.m144275o(payload, "getPayload(...)");
                Charset UTF_8 = StandardCharsets.UTF_8;
                C35645f0.m144275o(UTF_8, "UTF_8");
                String str2 = new String(payload, UTF_8);
                c41823b.f151809a.mo153259d("RKTranslate", "messageArrived--enter, msg:" + str2 + ", isRetained:" + mqttMessage.isRetained());
                c41823b.f151810b.mo165968a(str2);
                if (mqttMessage.isRetained()) {
                    MqttMessage mqttMessage2 = new MqttMessage(new byte[0]);
                    mqttMessage2.setQos(0);
                    mqttMessage2.setRetained(true);
                    MqttClient mqttClient = c41823b.f151812d;
                    if (mqttClient != null) {
                        mqttClient.publish(str, mqttMessage2);
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public final synchronized void m169124j() {
        this.f151809a.mo153258c("RKTranslate", "startReconnect");
        if (!this.f151820l.get()) {
            this.f151809a.mo153259d("RKTranslate", "startReconnect start");
            this.f151820l.set(true);
            Handler handler = this.f151811c;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(512, 5000L);
            }
        }
    }

    public C41823b(InterfaceC37290b sdkLog, InterfaceC41824c callBack) {
        C35645f0.m144276p(sdkLog, "sdkLog");
        C35645f0.m144276p(callBack, "callBack");
        this.f151809a = sdkLog;
        this.f151810b = callBack;
        this.f151813e = "";
        this.f151814f = "";
        this.f151815g = "";
        this.f151816h = new LinkedHashSet();
        this.f151817i = new AtomicInteger(0);
        this.f151818j = new AtomicBoolean(false);
        this.f151819k = new a();
        this.f151820l = new AtomicBoolean(false);
    }

    /* renamed from: e */
    public static final boolean m169110e(C41823b c41823b, Message message) {
        C35645f0.m144276p(message, "message");
        if (message.what != 512) {
            return false;
        }
        c41823b.m169123h();
        return false;
    }

    /* renamed from: a */
    public final int m169119a() {
        MqttClient mqttClient;
        this.f151809a.mo153258c("RKTranslate", "destroy: ");
        try {
            this.f151818j.set(false);
            if (!this.f151816h.isEmpty() && (mqttClient = this.f151812d) != null) {
                mqttClient.unsubscribe((String[]) this.f151816h.toArray(new String[0]));
            }
            MqttClient mqttClient2 = this.f151812d;
            if (mqttClient2 != null) {
                mqttClient2.disconnect();
            }
            MqttClient mqttClient3 = this.f151812d;
            if (mqttClient3 != null) {
                mqttClient3.setCallback(null);
            }
            this.f151810b.mo165967a(DataChannelState.DISCONNECTED, "destroy");
            this.f151811c = null;
            this.f151809a.mo153258c("RKTranslate", "destroy: end");
            return 0;
        } catch (Exception e11) {
            this.f151809a.mo153258c("RKTranslate", "destroy:  fail, " + e11.getMessage());
            return 2;
        }
    }

    /* renamed from: c */
    public final int m169121c(String clientId, String address, String password) throws IllegalArgumentException {
        C35645f0.m144276p(clientId, "clientId");
        C35645f0.m144276p(address, "address");
        C35645f0.m144276p(password, "password");
        this.f151809a.mo153259d("RKTranslate", "create: clientId: " + clientId + ", address: " + address);
        this.f151818j.set(true);
        if (this.f151811c != null) {
            this.f151809a.mo153258c("RKTranslate", "create ,channel is created");
            return 0;
        }
        HandlerThread handlerThread = new HandlerThread("TranLPS");
        handlerThread.start();
        C37590a.m154509b().m154510a(handlerThread);
        this.f151811c = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: z00.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return C41823b.m169110e(this.f151808a, message);
            }
        });
        this.f151815g = password;
        this.f151814f = clientId;
        String str = "tcp://" + address;
        this.f151813e = str;
        this.f151809a.mo153254a("RKTranslate", "create ,host = " + str);
        MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
        mqttConnectOptions.setKeepAliveInterval(60);
        mqttConnectOptions.setConnectionTimeout(8);
        mqttConnectOptions.setCleanSession(true);
        mqttConnectOptions.setUserName(clientId);
        char[] charArray = password.toCharArray();
        C35645f0.m144275o(charArray, "toCharArray(...)");
        mqttConnectOptions.setPassword(charArray);
        try {
            MqttClient mqttClient = new MqttClient(this.f151813e, clientId, null);
            this.f151812d = mqttClient;
            mqttClient.setCallback(this.f151819k);
            MqttClient mqttClient2 = this.f151812d;
            if (mqttClient2 != null) {
                mqttClient2.connect(mqttConnectOptions);
            }
            this.f151810b.mo165967a(DataChannelState.CONNECTED, "create");
            this.f151809a.mo153254a("RKTranslate", "create , success");
            return 0;
        } catch (Exception e11) {
            this.f151809a.mo153258c("RKTranslate", "create : catch Exception " + e11.getMessage() + " ");
            this.f151810b.mo165967a(DataChannelState.DISCONNECTED, "error:" + e11.getMessage());
            m169124j();
            return 1;
        }
    }

    /* renamed from: h */
    public final void m169123h() {
        this.f151809a.mo153259d("RKTranslate", "reconnectTask");
        if (!this.f151820l.get()) {
            this.f151809a.mo153258c("RKTranslate", "reconnectTask-- working is false ,so return .");
            return;
        }
        MqttClient mqttClient = this.f151812d;
        if (mqttClient == null || mqttClient.isConnected()) {
            this.f151809a.mo153259d("RKTranslate", "reconnectTask mqttClient is connected");
            return;
        }
        int andIncrement = this.f151817i.getAndIncrement();
        this.f151809a.mo153258c("RKTranslate", "reconnectTask count : " + andIncrement);
        try {
            Handler handler = this.f151811c;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(512, 5000L);
            }
            MqttClient mqttClient2 = this.f151812d;
            if (mqttClient2 != null) {
                mqttClient2.reconnect();
                C35487h2 c35487h2 = C35487h2.f133515a;
            }
        } catch (Exception e11) {
            this.f151809a.mo153258c("RKTranslate", "reconnectTask Exception : " + e11.getMessage());
            C35487h2 c35487h22 = C35487h2.f133515a;
        }
    }

    /* renamed from: b */
    public final int m169120b(String topic) {
        C35645f0.m144276p(topic, "topic");
        this.f151809a.mo153259d("RKTranslate", "subscribeData: topic: " + topic);
        MqttClient mqttClient = this.f151812d;
        if (mqttClient == null) {
            return 1;
        }
        try {
            mqttClient.subscribe(topic, 2);
            this.f151816h.add(topic);
            this.f151809a.mo153259d("RKTranslate", "subscribeData: topic: " + topic + "  success");
            return 0;
        } catch (Exception e11) {
            this.f151809a.mo153258c("RKTranslate", "subscribeData: topic: " + topic + "  fail, " + e11.getMessage());
            return 2;
        }
    }

    /* renamed from: f */
    public final int m169122f(String topic) {
        C35645f0.m144276p(topic, "topic");
        this.f151809a.mo153259d("RKTranslate", "unsubscribeData: topic: " + topic);
        MqttClient mqttClient = this.f151812d;
        if (mqttClient == null) {
            return 1;
        }
        try {
            mqttClient.unsubscribe(topic);
            this.f151816h.remove(topic);
            this.f151809a.mo153259d("RKTranslate", "unsubscribeData: topic: " + topic + "  success");
            return 0;
        } catch (Exception e11) {
            this.f151809a.mo153258c("RKTranslate", "unsubscribeData: topic: " + topic + "  fail, " + e11.getMessage());
            return 2;
        }
    }
}
