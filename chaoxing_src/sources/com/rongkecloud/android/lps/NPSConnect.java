package com.rongkecloud.android.lps;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import cn.fly.tools.utils.C3479DH;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.android.lps.ScheduleAlarmsManager;
import com.rongkecloud.android.lps.util.NetWorkUtil;
import com.rongkecloud.android.lps.util.RKCloudLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class NPSConnect implements MqttCallback {
    static final String ACTION_PING = "lps.ping";
    static final String ACTION_RECONNECT = "lps.reconnect";
    private static final int CONN_TIMEOUT = 8;
    private static final int KEEP_ALIVE = 600;
    private static final int LPS_MAX_RECONNECT_TIMES = 3;
    private static final int LPS_QOS = 2;
    private static final String TAG = "NPSConnect";
    private final Context mContext;
    private LPSHandler mLPSHandler;
    private Looper mLooper;
    private String password;
    private OnRemoveListener removeListener;
    private PowerManager.WakeLock sWakeLock;
    private ScheduleAlarmsManager scheduleAlarmsManager;
    private String topic;
    private final String type;
    private final int LPS_PING_LONG_INTERVAL = C3479DH.GPI_STRATEGY_VALIDITY_3_MINUTE;
    private final int LPS_PING_SHORT_INTERVAL = 60000;
    private final int LPS_RECONNECT_INTERVAL = 5000;
    public final int WHAT_MSG_CONNECT = 0;
    public final int WHAT_MSG_RECONNECT = 1;
    public final int WHAT_MSG_DISCONNECT = 3;
    private MqttClient mMqttClient = null;
    private MqttConnectOptions mConnOpts = null;
    private String mIp = null;
    private String mPort = null;
    private String mHost = null;
    private String mClientId = null;
    private AtomicInteger pingCnt = new AtomicInteger(0);
    private AtomicBoolean working = new AtomicBoolean(false);
    private AtomicInteger reconnectCnt = new AtomicInteger(0);
    private ConnectState connectState = ConnectState.DISCONNECT;
    private ScheduleAlarmsManager.TaskTime reconnect = new ScheduleAlarmsManager.TaskTime() { // from class: com.rongkecloud.android.lps.NPSConnect.1
        @Override // com.rongkecloud.android.lps.ScheduleAlarmsManager.TaskTime
        public long time(Intent intent) {
            int intExtra = intent.getIntExtra("id", 0);
            NPSConnect.this.writeLog(3, "reconnect tasktime working = " + NPSConnect.this.working.get() + ", reconnect cnt = " + NPSConnect.this.reconnectCnt.intValue() + ", id = " + intExtra);
            synchronized (NPSConnect.this.working) {
                try {
                    if (NPSConnect.this.working.get()) {
                        NPSConnect.this.sendMessage(1, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return -1L;
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class LPSHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public LPSHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NPSConnect.this.wakeUpAcquire();
            NPSConnect.this.writeLog(3, "LPSHandler--HandleMessage--begin--what=" + message.what);
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 3) {
                        NPSConnect.this.disconnectLPS();
                        NPSConnect.this.stopLPSReconnect();
                        removeMessages(0);
                        removeMessages(3);
                        Looper looper = getLooper();
                        if (looper != null) {
                            looper.quit();
                        }
                    }
                } else {
                    removeMessages(i11);
                    NPSConnect.this.reconnect();
                }
            } else {
                HashMap map = (HashMap) message.obj;
                NPSConnect.this.connectLPS((String) map.get(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP), (String) map.get("port"), (String) map.get("clientId"), (String) map.get("topic"));
            }
            NPSConnect.this.writeLog(3, "LPSHandler--HandleMessage--end");
            NPSConnect.this.wakeUpRelease(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnRemoveListener {
        void onRemove(NPSConnect nPSConnect);
    }

    private void lpsAuthFailed() {
        writeLog(3, "----------------lpsAuthFailed begin------------------");
        OnRemoveListener onRemoveListener = this.removeListener;
        if (onRemoveListener != null) {
            onRemoveListener.onRemove(this);
        }
        disconnect();
        notifyAuthResult(false);
        writeLog(3, "----------------lpsAuthFailed begin------------------");
    }

    private void notifyConnectionChange(ConnectState connectState) {
        writeLog(3, "----------------notifyConnectionChange begin------------------");
        Intent intentCreateServiceIntent = createServiceIntent("lps.connection.state.change");
        intentCreateServiceIntent.putExtra("key.connection.state.int", connectState.value());
        this.mContext.startService(intentCreateServiceIntent);
        writeLog(3, "----------------notifyConnectionChange begin------------------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wakeUpAcquire() {
        synchronized (this) {
            try {
                PowerManager.WakeLock wakeLock = this.sWakeLock;
                if (wakeLock != null) {
                    wakeLock.acquire();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wakeUpRelease(boolean z11) {
        synchronized (this) {
            try {
                PowerManager.WakeLock wakeLock = this.sWakeLock;
                if (wakeLock != null) {
                    if (wakeLock.isHeld()) {
                        this.sWakeLock.release();
                    }
                    if (z11) {
                        this.sWakeLock = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
        writeLog(4, "----------------deliveryComplete------------------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectLPS(String str, String str2, String str3, String str4) {
        writeLog(3, "connect--begin");
        writeLog(3, "connect--do disconnect before connect.");
        disconnectLPS();
        writeLog(3, String.format("connect--ip=%s, port=%s, clientId=%s", str, str2, str3));
        this.mIp = str;
        this.mPort = str2;
        this.mClientId = str3;
        this.topic = str4;
        String str5 = String.format("tcp://%s:%s", str, str2);
        this.mHost = str5;
        try {
            MqttClient mqttClient = new MqttClient(str5, this.mClientId, null);
            this.mMqttClient = mqttClient;
            mqttClient.setCallback(this);
            writeLog(4, "connect--set connect options. host = " + this.mHost + ", username = " + this.mClientId + ", password = " + this.password + ", topic = " + this.mClientId);
            this.mConnOpts.setUserName(this.mClientId);
            if (!TextUtils.isEmpty(this.password)) {
                this.mConnOpts.setPassword(this.password.toCharArray());
            }
            ConnectState connectState = ConnectState.CONNECTING;
            this.connectState = connectState;
            notifyConnectionChange(connectState);
            writeLog(5, "connect--1. connect");
            this.mMqttClient.connect(this.mConnOpts);
            writeLog(5, "connect--2. subscribe");
            this.mMqttClient.subscribe(str4, 2);
            writeLog(5, "connect--3. success, so stop lps reconnect, and start lps ping.");
            ConnectState connectState2 = ConnectState.CONNECTED;
            this.connectState = connectState2;
            notifyConnectionChange(connectState2);
            notifyAuthResult(true);
            stopLPSReconnect();
        } catch (MqttSecurityException e11) {
            ConnectState connectState3 = ConnectState.DISCONNECT;
            this.connectState = connectState3;
            notifyConnectionChange(connectState3);
            writeLog(5, "connect--MqttSecurityException info=" + getStackTraceString(e11));
            lpsAuthFailed();
            return;
        } catch (MqttException e12) {
            ConnectState connectState4 = ConnectState.DISCONNECT;
            this.connectState = connectState4;
            notifyConnectionChange(connectState4);
            writeLog(5, "connect--MqttException info=" + getStackTraceString(e12));
            writeLog(5, "connect--LPS connect failed, then start lps reconnect.");
            startLPSReconnect();
        }
        writeLog(3, "connect--end");
    }

    private Intent createIntent(String str) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        intent.setPackage(this.mContext.getPackageName());
        intent.setComponent(new ComponentName(this.mContext, (Class<?>) RKPushBroadcastReceiver.class));
        intent.setType(this.type);
        return intent;
    }

    private Intent createServiceIntent(String str) {
        Intent intent = new Intent(this.mContext, (Class<?>) RKPushNotifyService.class);
        intent.setAction(str);
        intent.addFlags(268435456);
        intent.setPackage(this.mContext.getPackageName());
        intent.setType(this.type);
        return intent;
    }

    private void directReconnect() {
        synchronized (this.working) {
            try {
                if (this.working.get()) {
                    writeLog(3, "directReconnect--begin");
                    this.mLPSHandler.sendEmptyMessage(1);
                    writeLog(3, "directReconnect--end");
                } else {
                    writeLog(3, "directReconnect--do nothing, because working = " + this.working.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectLPS() {
        writeLog(5, "disconnect--begin");
        MqttClient mqttClient = this.mMqttClient;
        if (mqttClient != null) {
            try {
                this.connectState = ConnectState.DISCONNECTING;
                mqttClient.setCallback(null);
                writeLog(3, "disconnect--do disconnect 1.");
                this.mMqttClient.disconnect();
                writeLog(3, "disconnect--do disconnect 2.");
                this.connectState = ConnectState.DISCONNECT;
            } catch (MqttException e11) {
                writeLog(5, "disconnect--exception info=" + getStackTraceString(e11));
                e11.getStackTrace();
            }
        }
        writeLog(5, "disconnect--end");
    }

    public static String getStackTraceString(Throwable th2) {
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

    private void init() throws IllegalArgumentException {
        this.sWakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(1, TAG);
        HandlerThread handlerThread = new HandlerThread(RKPushService.class.getSimpleName());
        handlerThread.start();
        this.mLooper = handlerThread.getLooper();
        this.mLPSHandler = new LPSHandler(this.mLooper);
        MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
        this.mConnOpts = mqttConnectOptions;
        mqttConnectOptions.setKeepAliveInterval(600);
        this.mConnOpts.setConnectionTimeout(8);
        this.mConnOpts.setCleanSession(true);
        this.scheduleAlarmsManager = new ScheduleAlarmsManager(this.mContext);
    }

    private void messageNotify(String str) {
        writeLog(4, "messageNotify--begin--msg=" + str);
        Intent intentCreateServiceIntent = createServiceIntent("lps.message.receive");
        intentCreateServiceIntent.putExtra("lps.message.key", str);
        intentCreateServiceIntent.putExtra("lps.message.type", this.type);
        this.mContext.startService(intentCreateServiceIntent);
        writeLog(4, "messageNotify--end");
    }

    private void notifyAuthResult(boolean z11) {
        Intent intentCreateServiceIntent = createServiceIntent("lps.auth.result.broadcast");
        intentCreateServiceIntent.putExtra("key.auth.result", z11);
        this.mContext.startService(intentCreateServiceIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reconnect() {
        writeLog(5, "reconnect--begin");
        if (TextUtils.isEmpty(this.mHost) || TextUtils.isEmpty(this.mClientId) || this.mConnOpts == null || this.mMqttClient == null) {
            writeLog(5, String.format("reconnect--some params null or empty, so return. host=%s, topic=%s", this.mHost, this.mClientId));
            return;
        }
        writeLog(3, "reconnect--reconnectCount=" + this.reconnectCnt.intValue() + ", network state : " + NetWorkUtil.isNetworkAvailable(this.mContext));
        writeLog(4, "reconnect--host = " + this.mHost + ", username = " + this.mClientId + ", password = " + this.password + ", topic = " + this.mClientId);
        try {
            if (this.mMqttClient.isConnected()) {
                this.reconnectCnt.set(0);
                writeLog(5, "connect was connected, so just ping oneces.");
            } else {
                this.reconnectCnt.incrementAndGet();
                ConnectState connectState = ConnectState.CONNECTING;
                this.connectState = connectState;
                notifyConnectionChange(connectState);
                writeLog(5, "reconnect--1. connect");
                this.mMqttClient.connect(this.mConnOpts);
                writeLog(5, "reconnect--2. subscribe");
                this.mMqttClient.subscribe(this.topic, 2);
                writeLog(5, "reconnect--3. success, so getmessage, reset reconnectCount value, stop lps reconnect, and start lps ping.");
                ConnectState connectState2 = ConnectState.CONNECTED;
                this.connectState = connectState2;
                notifyConnectionChange(connectState2);
                stopLPSReconnect();
            }
        } catch (MqttSecurityException e11) {
            ConnectState connectState3 = ConnectState.DISCONNECT;
            this.connectState = connectState3;
            notifyConnectionChange(connectState3);
            writeLog(5, "reconnect--MqttSecurityException info=" + getStackTraceString(e11));
            lpsAuthFailed();
            return;
        } catch (MqttException e12) {
            ConnectState connectState4 = ConnectState.DISCONNECT;
            this.connectState = connectState4;
            notifyConnectionChange(connectState4);
            writeLog(5, "reconnect--exception info=" + getStackTraceString(e12));
        }
        if (!this.mMqttClient.isConnected()) {
            if (this.reconnectCnt.get() > 3) {
                writeLog(5, "reconnect failed but reconnectCnt = " + this.reconnectCnt.get() + ", so not start reconnect.");
                this.reconnectCnt.set(0);
            } else {
                startLPSReconnect();
                writeLog(4, "reconnect failed reconnectCnt = " + this.reconnectCnt.get() + " start reconnect.");
            }
        }
        writeLog(5, "reconnect--end");
    }

    private void startLPSReconnect() {
        synchronized (this.working) {
            try {
                if (this.working.get()) {
                    writeLog(3, "startLPSReconnect--begin");
                    this.scheduleAlarmsManager.scheduleAlarms(ACTION_RECONNECT, this.type, this.reconnect, 5000L);
                    writeLog(3, "startLPSReconnect--end");
                } else {
                    writeLog(3, "startLPSReconnect--do nothing, because working = " + this.working.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeLog(int i11, String str) {
        RKCloudLog.log(i11, TAG, str);
    }

    public void connect(String str, String str2, String str3, String str4, String str5) {
        synchronized (this.working) {
            this.working.set(true);
            this.connectState = ConnectState.CONNECTING;
            this.password = str4;
            this.topic = str5;
            this.mClientId = str3;
            HashMap map = new HashMap();
            map.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, str);
            map.put("port", str2);
            map.put("clientId", str3);
            map.put("topic", str5);
            sendMessage(0, map);
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void connectionLost(Throwable th2) {
        writeLog(5, "----------------connectionLost begin------------------");
        writeLog(5, "connectionLost--info=" + getStackTraceString(th2));
        ConnectState connectState = ConnectState.DISCONNECT;
        this.connectState = connectState;
        notifyConnectionChange(connectState);
        directReconnect();
        writeLog(5, "----------------connectionLost end------------------");
    }

    public void disconnect() {
        synchronized (this.working) {
            try {
                if (!this.working.get()) {
                    writeLog(5, "----------------disconnect--donothing because working was false----------------");
                    return;
                }
                writeLog(5, "----------------disconnect--begin----------------");
                this.working.set(false);
                this.scheduleAlarmsManager.clearAll();
                this.mLPSHandler.removeMessages(1);
                this.mLPSHandler.removeMessages(0);
                this.mLPSHandler.removeMessages(3);
                sendMessage(3, null);
                writeLog(5, "----------------disconnect--end----------------");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ConnectState getConnectState() {
        return this.connectState;
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void messageArrived(String str, MqttMessage mqttMessage) throws Exception {
        writeLog(4, "----------------messageArrived begin------------------");
        String str2 = new String(mqttMessage.getPayload(), "UTF-8");
        writeLog(4, String.format("messageArrived--msg=%s, isRetained=%s", str2, Boolean.valueOf(mqttMessage.isRetained())));
        messageNotify(str2);
        if (mqttMessage.isRetained()) {
            MqttMessage mqttMessage2 = new MqttMessage(new byte[0]);
            mqttMessage2.setQos(0);
            mqttMessage2.setRetained(true);
            this.mMqttClient.publish(str, mqttMessage);
        }
        MqttClient mqttClient = this.mMqttClient;
        if (mqttClient != null && mqttClient.isConnected() && str2.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER) > -1) {
            MqttTopic topic = this.mMqttClient.getTopic("client_feedback");
            String str3 = String.format("%s %s %s", this.mClientId, str2.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1], "OK");
            RKCloudLog.m121487i(TAG, "feedback content = " + str3);
            topic.publish(new MqttMessage(str3.getBytes("UTF-8")));
        }
        writeLog(4, "----------------messageArrived end------------------");
    }

    public void setOnRemoveListener(OnRemoveListener onRemoveListener) {
        this.removeListener = onRemoveListener;
    }

    public String toString() {
        return this.mIp + Constants.COLON_SEPARATOR + this.mPort + "_" + this.mClientId + "_" + this.mHost;
    }

    public NPSConnect(Context context, String str) throws IllegalArgumentException {
        this.mContext = context;
        this.type = str;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(int i11, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.obj = obj;
        this.mLPSHandler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopLPSReconnect() {
        writeLog(5, "stopLPSReconnect--begin");
        this.scheduleAlarmsManager.cancelAlarms(ACTION_RECONNECT, this.type);
        this.mLPSHandler.removeMessages(1);
        this.reconnectCnt.set(0);
        writeLog(5, "stopLPSReconnect--end");
    }
}
