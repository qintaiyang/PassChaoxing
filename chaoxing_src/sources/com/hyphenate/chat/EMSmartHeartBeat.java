package com.hyphenate.chat;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.chat.adapter.EMAChatClient;
import com.hyphenate.chat.adapter.EMAHeartBeatCustomizedParams;
import com.hyphenate.monitor.C28153a;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.NetUtils;
import com.hyphenate.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p638hy.C33718c;
import p638hy.C33720e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class EMSmartHeartBeat {
    static boolean Debug = false;
    private static final int GCM_DISCONNECT_CHECK_INTERVAL = 180000;
    private static final int PING_PONG_TIMEOUT = 8000;
    private static final String TAG = "smart ping";
    private AlarmManager alarmManager;
    private int currentInterval;
    private Context mContext;
    IParams params;
    private int succeededInterval;
    ExecutorService threadPool;
    private PowerManager.WakeLock wakeLock;
    private int fixedInterval = -1;
    boolean useCustomizedParams = false;
    EMAHeartBeatCustomizedParams mCustomizedWifiParams = null;
    EMAHeartBeatCustomizedParams mCustomizedMobileParams = null;
    private boolean dataReceivedDuringInterval = false;
    private EMHeartBeatReceiver alarmIntentReceiver = null;
    private PendingIntent alarmIntent = null;
    private EMConnectionListener cnnListener = null;
    private EMMessageListener messageListener = null;
    private Object stateLock = new Object();
    private boolean inited = false;
    private boolean prevWifi = false;
    private Timer disconnectTimer = null;
    private TimerTask disconnectTask = null;
    private boolean isInBackground = false;
    private EMSmartPingState pingState = EMSmartPingState.EMReady;
    private Runnable heartBeatRunnable = new Runnable() { // from class: com.hyphenate.chat.EMSmartHeartBeat.5
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMLog.m113210d(EMSmartHeartBeat.TAG, "has network connection:" + NetUtils.hasNetwork(EMSmartHeartBeat.this.mContext) + " has data conn:" + NetUtils.hasDataConnection(EMSmartHeartBeat.this.mContext) + " isConnected to hyphenate server : " + EMClient.getInstance().isConnected());
            if (EMSmartHeartBeat.this.hasDataConnection()) {
                try {
                    EMSmartHeartBeat.this.wakeLock.acquire();
                } catch (Exception e11) {
                    EMLog.m113211e(EMSmartHeartBeat.TAG, e11.getMessage());
                }
                EMLog.m113210d(EMSmartHeartBeat.TAG, "acquire wake lock");
                EMSmartHeartBeat.this.checkPingPong();
                EMSmartHeartBeat.this.releaseWakelock();
            } else {
                EMLog.m113210d(EMSmartHeartBeat.TAG, "....no connection to server");
                if (!NetUtils.hasDataConnection(EMSmartHeartBeat.this.mContext) && EMClient.getInstance().isConnected()) {
                    if (Utils.isSdk14()) {
                        EMLog.m113210d(EMSmartHeartBeat.TAG, "no data connection but im connection is connected, reconnect");
                        EMClient.getInstance().onNetworkChanged(EMAChatClient.EMANetwork.NETWORK_NONE);
                    } else {
                        EMClient.getInstance().forceReconnect();
                    }
                }
            }
            C28153a.m113113a();
            EMSmartHeartBeat.this.scheduleNextAlarm();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class EMParams extends IParams {
        static final int MAX_INTERVAL = 270000;
        static final int MAX_MIN_INTERVAL_COUNTER = 3;
        static final int MIN_INTERVAL = 30000;
        static final int MOBILE_DEFAULT_INTERVAL = 180000;
        static final int PING_PONG_CHECK_INTERVAL = 900000;
        static final int PING_PONG_TIMEOUT = 8000;
        static final int WIFI_DEFAULT_INTERVAL = 120000;

        public EMParams() {
            super();
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getDefaultInterval() {
            if (EMSmartHeartBeat.this.fixedInterval != -1) {
                return EMSmartHeartBeat.this.fixedInterval;
            }
            if (NetUtils.isWifiConnected(EMSmartHeartBeat.this.mContext)) {
                return WIFI_DEFAULT_INTERVAL;
            }
            return 180000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getMinInterval() {
            return 30000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getPingPongTimeout() {
            return 8000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getMaxInterval() {
            return MAX_INTERVAL;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getPingPongCheckInterval() {
            return 900000;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class EMParamsCustomized extends IParams {
        static final int PING_PONG_CHECK_INTERVAL = 900000;
        static final int PING_PONG_TIMEOUT = 8000;
        private final int defaultInterval;
        private final int maxInterval;
        private final int minInterval;

        public EMParamsCustomized(EMAHeartBeatCustomizedParams eMAHeartBeatCustomizedParams) {
            super();
            this.defaultInterval = eMAHeartBeatCustomizedParams.defaultInterval;
            this.minInterval = eMAHeartBeatCustomizedParams.minInterval;
            this.maxInterval = eMAHeartBeatCustomizedParams.maxInterval;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getDefaultInterval() {
            if (EMSmartHeartBeat.this.fixedInterval != -1) {
                return EMSmartHeartBeat.this.fixedInterval;
            }
            EMLog.m113210d(EMSmartHeartBeat.TAG, "get customized default: " + this.defaultInterval);
            return this.defaultInterval;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getMaxInterval() {
            return this.maxInterval;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getMinInterval() {
            return this.minInterval;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getPingPongTimeout() {
            return 8000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getPingPongCheckInterval() {
            return 900000;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class EMParamsQuickTest extends IParams {
        static final int MAX_INTERVAL = 30000;
        static final int MAX_MIN_INTERVAL_COUNTER = 3;
        static final int MIN_INTERVAL = 10000;
        static final int MOBILE_DEFAULT_INTERVAL = 20000;
        static final int PING_PONG_CHECK_INTERVAL = 900000;
        static final int PING_PONG_TIMEOUT = 8000;
        static final int WIFI_DEFAULT_INTERVAL = 20000;

        public EMParamsQuickTest() {
            super();
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getDefaultInterval() {
            NetUtils.isWifiConnected(EMSmartHeartBeat.this.mContext);
            return 20000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getMaxInterval() {
            return 30000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getMinInterval() {
            return 10000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getNextInterval(int i11, boolean z11) {
            int maxInterval = i11 + ((z11 ? 1 : -1) * 5000);
            if (maxInterval > getMaxInterval()) {
                maxInterval = getMaxInterval();
            }
            return maxInterval < getMinInterval() ? getMinInterval() : maxInterval;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getPingPongTimeout() {
            return 8000;
        }

        @Override // com.hyphenate.chat.EMSmartHeartBeat.IParams
        public int getPingPongCheckInterval() {
            return 900000;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMSmartPingState {
        EMReady,
        EMEvaluating,
        EMReevaluating,
        EMHitted,
        EMStopped
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public abstract class IParams {
        public abstract int getDefaultInterval();

        public abstract int getMaxInterval();

        public abstract int getMinInterval();

        public abstract int getPingPongCheckInterval();

        public abstract int getPingPongTimeout();

        public IParams() {
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int getNextInterval(int i11, boolean z11) {
            int i12;
            if (EMSmartHeartBeat.this.fixedInterval != -1) {
                EMLog.m113210d(EMSmartHeartBeat.TAG, "use fixed interval: " + EMSmartHeartBeat.this.fixedInterval);
                return EMSmartHeartBeat.this.fixedInterval;
            }
            int i13 = z11 ? 1 : -1;
            if (i13 < 0) {
                if (i11 > 60000) {
                    i12 = i11 <= 120000 ? i13 * 30000 : i13 * 45000;
                }
                i12 = i13 * 10000;
            } else {
                if (i11 >= 60000) {
                    if (i11 < 120000) {
                    }
                }
                i12 = i13 * 10000;
            }
            int maxInterval = i11 + i12;
            if (maxInterval > getMaxInterval()) {
                maxInterval = getMaxInterval();
            }
            return maxInterval < getMinInterval() ? getMinInterval() : maxInterval;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseWakelock() {
        synchronized (this) {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null && wakeLock.isHeld()) {
                try {
                    this.wakeLock.release();
                } catch (Exception e11) {
                    EMLog.m113211e(TAG, e11.getMessage());
                }
                EMLog.m113210d(TAG, "released the wake lock");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calcDisconnectedInterval() {
        IParams eMParamsCustomized;
        int i11;
        EMLog.m113210d(TAG, "reset interval...");
        boolean zIsWifiConnected = NetUtils.isWifiConnected(this.mContext);
        boolean zIsEthernetConnected = NetUtils.isEthernetConnected(this.mContext);
        if (Debug) {
            this.params = new EMParamsQuickTest();
        } else if (this.useCustomizedParams) {
            if (zIsEthernetConnected) {
                eMParamsCustomized = new EMParams();
            } else {
                eMParamsCustomized = new EMParamsCustomized(zIsWifiConnected ? this.mCustomizedWifiParams : this.mCustomizedMobileParams);
            }
            this.params = eMParamsCustomized;
        } else {
            this.params = new EMParams();
        }
        boolean zIsSameNet = isSameNet(zIsWifiConnected);
        this.prevWifi = zIsWifiConnected;
        if (!zIsSameNet || (i11 = this.currentInterval) == 0) {
            this.currentInterval = this.params.getDefaultInterval();
            this.succeededInterval = 0;
            changeState(EMSmartPingState.EMEvaluating);
        } else {
            this.currentInterval = this.params.getNextInterval(i11, false);
            if (this.pingState == EMSmartPingState.EMHitted) {
                changeState(EMSmartPingState.EMEvaluating);
            } else {
                changeState(EMSmartPingState.EMReevaluating);
            }
            this.succeededInterval = 0;
        }
        this.dataReceivedDuringInterval = false;
        EMLog.m113210d(TAG, "reset currentInterval:" + EMCollector.timeToString(this.currentInterval));
    }

    private void changeState(EMSmartPingState eMSmartPingState) {
        EMLog.m113210d(TAG, "change smart ping state from : " + this.pingState + " to : " + eMSmartPingState);
        synchronized (this.stateLock) {
            this.pingState = eMSmartPingState;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPingPong() throws InterruptedException {
        EMLog.m113210d(TAG, "check pingpong ...");
        int i11 = 0;
        boolean zSendPingPong = false;
        while (true) {
            if (i11 >= 3) {
                break;
            }
            try {
                Thread.sleep(1000L);
                try {
                    if (this.dataReceivedDuringInterval) {
                        return;
                    }
                    zSendPingPong = sendPingPong();
                    if (zSendPingPong) {
                        EMLog.m113210d(TAG, "success to send ping pong ... with current heartbeat interval : " + EMCollector.timeToString(this.currentInterval));
                        this.succeededInterval = this.currentInterval;
                        EMLog.m113210d(TAG, "send ping-pong successes");
                        EMSmartPingState eMSmartPingState = this.pingState;
                        EMSmartPingState eMSmartPingState2 = EMSmartPingState.EMHitted;
                        if (eMSmartPingState == eMSmartPingState2) {
                            EMLog.m113210d(TAG, "that's already in the EMHitted state, just return...");
                            return;
                        }
                        if (this.succeededInterval != this.params.getMaxInterval() && this.pingState != EMSmartPingState.EMReevaluating) {
                            this.currentInterval = this.params.getNextInterval(this.currentInterval, true);
                        }
                        if (this.succeededInterval == this.params.getMaxInterval()) {
                            EMLog.m113210d(TAG, "Find the best interval, interval is the max interval");
                        }
                        if (this.pingState == EMSmartPingState.EMReevaluating) {
                            EMLog.m113210d(TAG, "success to pingping and current state is EMSmartPingState.EMReevaluating, so use current interval as final interval");
                        }
                        EMLog.m113210d(TAG, "enter the ping state : " + this.pingState);
                        changeState(eMSmartPingState2);
                        return;
                    }
                    i11++;
                } catch (Exception unused) {
                    return;
                }
            } catch (InterruptedException unused2) {
                EMLog.m113211e(TAG, "heartbeat thread be interrupt");
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (zSendPingPong) {
            return;
        }
        EMLog.m113210d(TAG, "failed to send ping pong ... with current heartbeat interval : " + EMCollector.timeToString(this.currentInterval));
        if (hasDataConnection()) {
            EMLog.m113210d(TAG, "failed to send ping pong ... with current heartbeat interval : " + EMCollector.timeToString(this.currentInterval));
            EMSmartPingState eMSmartPingState3 = this.pingState;
            if (eMSmartPingState3 == EMSmartPingState.EMEvaluating || eMSmartPingState3 == EMSmartPingState.EMHitted) {
                EMLog.m113210d(TAG, "send ping-pong failed, but has success interval candidate with ping state : " + this.pingState + " enter EMSmartPingState.EMReevaluating");
                changeState(EMSmartPingState.EMReevaluating);
            }
            this.succeededInterval = 0;
            EMClient.getInstance().forceReconnect();
        }
    }

    public static EMSmartHeartBeat create(Context context) {
        return new EMSmartHeartBeat(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TimerTask getTask() {
        return new TimerTask() { // from class: com.hyphenate.chat.EMSmartHeartBeat.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                EMLog.m113210d(EMSmartHeartBeat.TAG, "enter the disconnect task");
                if (EMClient.getInstance().isConnected()) {
                    EMClient.getInstance().disconnect();
                }
                try {
                    EMSmartHeartBeat.this.alarmManager.cancel(EMSmartHeartBeat.this.alarmIntent);
                    EMSmartHeartBeat.this.mContext.unregisterReceiver(EMSmartHeartBeat.this.alarmIntentReceiver);
                    EMSmartHeartBeat.this.alarmIntentReceiver = null;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasDataConnection() {
        return NetUtils.hasDataConnection(this.mContext) && EMClient.getInstance().isConnected();
    }

    private boolean isSameNet(boolean z11) {
        EMLog.m113210d(TAG, "prevWifi:" + this.prevWifi + " isWifi:" + z11);
        return this.prevWifi == z11;
    }

    private void reset() {
        EMLog.m113210d(TAG, "reset interval...");
        this.currentInterval = 0;
        this.succeededInterval = 0;
        this.dataReceivedDuringInterval = false;
        changeState(EMSmartPingState.EMEvaluating);
    }

    private boolean sendPingPong() {
        EMLog.m113210d(TAG, "send ping-pong type heartbeat");
        if (!EMClient.getInstance().isConnected()) {
            return false;
        }
        EMClient.getInstance().checkTokenAvailability();
        return EMClient.getInstance().sendPing(true, 8000L);
    }

    public void scheduleNextAlarm() {
        long jCurrentTimeMillis;
        try {
            EMLog.m113210d(TAG, "schedule next alarm");
            EMLog.m113210d(TAG, "current heartbeat interval : " + EMCollector.timeToString(this.currentInterval) + " smart ping state : " + this.pingState);
            this.dataReceivedDuringInterval = false;
            if (this.alarmIntent == null) {
                Intent intent = new Intent("hyphenate.chat.heatbeat." + EMClient.getInstance().getChatConfigPrivate().m112970b());
                intent.setPackage(this.mContext.getPackageName());
                if (Build.VERSION.SDK_INT >= 23) {
                    this.alarmIntent = PendingIntent.getBroadcast(this.mContext, 0, intent, 67108864);
                } else {
                    this.alarmIntent = PendingIntent.getBroadcast(this.mContext, 0, intent, 0);
                }
            }
            if (this.alarmIntentReceiver == null) {
                this.alarmIntentReceiver = new EMHeartBeatReceiver(this);
                IntentFilter intentFilter = new IntentFilter("hyphenate.chat.heatbeat." + EMClient.getInstance().getChatConfigPrivate().m112970b());
                if (Build.VERSION.SDK_INT >= 33) {
                    this.mContext.registerReceiver(this.alarmIntentReceiver, intentFilter, 2);
                } else {
                    this.mContext.registerReceiver(this.alarmIntentReceiver, intentFilter);
                }
            }
            System.currentTimeMillis();
            if (hasDataConnection()) {
                if (this.currentInterval <= 0) {
                    IParams iParams = this.params;
                    if (iParams != null) {
                        this.currentInterval = iParams.getDefaultInterval();
                    }
                    EMLog.m113210d(TAG, "current heartbeat interval is not set, use default interval : " + EMCollector.timeToString(this.currentInterval));
                }
                jCurrentTimeMillis = System.currentTimeMillis() + this.currentInterval;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() + 180000;
                EMLog.m113210d(TAG, "is not connected to server, so use idle interval : 3 mins");
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                if (this.alarmManager.canScheduleExactAlarms()) {
                    this.alarmManager.setExactAndAllowWhileIdle(0, jCurrentTimeMillis, this.alarmIntent);
                    return;
                } else {
                    this.alarmManager.setAndAllowWhileIdle(0, jCurrentTimeMillis, this.alarmIntent);
                    return;
                }
            }
            if (i11 >= 23) {
                this.alarmManager.setExactAndAllowWhileIdle(0, jCurrentTimeMillis, this.alarmIntent);
            } else {
                this.alarmManager.setExact(0, jCurrentTimeMillis, this.alarmIntent);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            EMLog.m113211e(TAG, "schedule next alarm error : " + e11.getMessage());
        }
    }

    public void setCustomizedParams(EMAHeartBeatCustomizedParams eMAHeartBeatCustomizedParams, EMAHeartBeatCustomizedParams eMAHeartBeatCustomizedParams2) {
        if (eMAHeartBeatCustomizedParams == null || eMAHeartBeatCustomizedParams2 == null) {
            return;
        }
        this.useCustomizedParams = true;
        this.mCustomizedWifiParams = eMAHeartBeatCustomizedParams;
        this.mCustomizedMobileParams = eMAHeartBeatCustomizedParams2;
    }

    public void setFixedInterval(int i11) {
        this.fixedInterval = i11 * 1000;
    }

    public void start() {
        if (this.pingState == EMSmartPingState.EMStopped) {
            return;
        }
        if (!EMClient.getInstance().isConnected() && NetUtils.hasDataConnection(this.mContext)) {
            EMClient.getInstance().onNetworkChanged();
        }
        if (!EMClient.getInstance().isConnected() || !NetUtils.hasNetwork(this.mContext)) {
            if (this.dataReceivedDuringInterval) {
                this.dataReceivedDuringInterval = false;
            }
            scheduleNextAlarm();
        } else {
            if (this.dataReceivedDuringInterval) {
                this.dataReceivedDuringInterval = false;
                EMLog.m113210d(TAG, "receiving packet...");
                return;
            }
            EMLog.m113210d(TAG, "post heartbeat runnable");
            synchronized (this) {
                try {
                    ExecutorService executorService = this.threadPool;
                    if (executorService != null && !executorService.isShutdown()) {
                        this.threadPool.execute(this.heartBeatRunnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void stop() {
        EMLog.m113210d(TAG, "stop heart beat timer");
        if (!this.inited) {
            EMLog.m113214w(TAG, "smart heartbeat is not inited!");
            return;
        }
        changeState(EMSmartPingState.EMStopped);
        synchronized (this) {
            this.threadPool.shutdownNow();
        }
        reset();
        releaseWakelock();
        this.disconnectTimer.cancel();
        if (this.cnnListener != null) {
            EMClient.getInstance().removeConnectionListener(this.cnnListener);
        }
        if (this.messageListener != null) {
            EMClient.getInstance().chatManager().removeMessageListener(this.messageListener);
            this.messageListener = null;
        }
        try {
            this.alarmManager.cancel(this.alarmIntent);
            this.mContext.unregisterReceiver(this.alarmIntentReceiver);
            this.alarmIntentReceiver = null;
        } catch (Exception e11) {
            if (e11.getMessage().contains("Receiver not registered")) {
                return;
            }
            e11.printStackTrace();
        }
    }

    private EMSmartHeartBeat(Context context) {
        this.mContext = context;
    }

    public void onInit() {
        this.threadPool = Executors.newSingleThreadExecutor();
        changeState(EMSmartPingState.EMEvaluating);
        reset();
        this.disconnectTimer = new Timer();
        this.alarmManager = (AlarmManager) this.mContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (this.cnnListener == null) {
            this.cnnListener = new EMConnectionListener() { // from class: com.hyphenate.chat.EMSmartHeartBeat.1
                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onLogout(int i11) {
                    C33718c.m136562a(this, i11);
                }

                @Override // com.hyphenate.EMConnectionListener
                public void onConnected() {
                    EMLog.m113210d(EMSmartHeartBeat.TAG, " onConnectred ...");
                    if (EMPushHelper.getInstance().getPushType() == EMPushType.FCM && EMSmartHeartBeat.this.isInBackground) {
                        EMClient.getInstance().disconnect();
                    } else {
                        EMSmartHeartBeat.this.calcDisconnectedInterval();
                        EMSmartHeartBeat.this.scheduleNextAlarm();
                    }
                }

                @Override // com.hyphenate.EMConnectionListener
                public void onDisconnected(int i11) {
                    EMLog.m113210d(EMSmartHeartBeat.TAG, " onDisconnected ..." + i11);
                }

                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onLogout(int i11, EMLoginExtensionInfo eMLoginExtensionInfo) {
                    C33718c.m136563b(this, i11, eMLoginExtensionInfo);
                }

                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onLogout(int i11, String str) {
                    C33718c.m136564c(this, i11, str);
                }

                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onOfflineMessageSyncFinish() {
                    C33718c.m136565d(this);
                }

                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onOfflineMessageSyncStart() {
                    C33718c.m136566e(this);
                }

                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onTokenExpired() {
                    C33718c.m136567f(this);
                }

                @Override // com.hyphenate.EMConnectionListener
                public /* synthetic */ void onTokenWillExpire() {
                    C33718c.m136568g(this);
                }
            };
        }
        if (this.messageListener == null) {
            this.messageListener = new EMMessageListener() { // from class: com.hyphenate.chat.EMSmartHeartBeat.2
                @Override // com.hyphenate.EMMessageListener
                public void onCmdMessageReceived(List<EMMessage> list) {
                    EMSmartHeartBeat.this.dataReceivedDuringInterval = true;
                    EMSmartHeartBeat.this.scheduleNextAlarm();
                }

                @Override // com.hyphenate.EMMessageListener
                public void onMessageDelivered(List<EMMessage> list) {
                    EMSmartHeartBeat.this.dataReceivedDuringInterval = true;
                    EMSmartHeartBeat.this.scheduleNextAlarm();
                }

                @Override // com.hyphenate.EMMessageListener
                public void onMessageRead(List<EMMessage> list) {
                    EMSmartHeartBeat.this.dataReceivedDuringInterval = true;
                    EMSmartHeartBeat.this.scheduleNextAlarm();
                }

                @Override // com.hyphenate.EMMessageListener
                public void onMessageRecalled(List<EMMessage> list) {
                    EMSmartHeartBeat.this.dataReceivedDuringInterval = true;
                    EMSmartHeartBeat.this.scheduleNextAlarm();
                }

                @Override // com.hyphenate.EMMessageListener
                public void onMessageReceived(List<EMMessage> list) {
                    EMSmartHeartBeat.this.dataReceivedDuringInterval = true;
                    EMSmartHeartBeat.this.scheduleNextAlarm();
                }

                @Override // com.hyphenate.EMMessageListener
                public /* synthetic */ void onMessageContentChanged(EMMessage eMMessage, String str, long j11) {
                    C33720e.m136576d(this, eMMessage, str, j11);
                }

                @Override // com.hyphenate.EMMessageListener
                public /* synthetic */ void onMessagePinChanged(String str, String str2, EMMessagePinInfo.PinOperation pinOperation, EMMessagePinInfo eMMessagePinInfo) {
                    C33720e.m136578f(this, str, str2, pinOperation, eMMessagePinInfo);
                }

                @Override // com.hyphenate.EMMessageListener
                public /* synthetic */ void onMessageRecalledWithExt(List list) {
                    C33720e.m136581i(this, list);
                }

                @Override // com.hyphenate.EMMessageListener
                public /* synthetic */ void onReactionChanged(List list) {
                    C33720e.m136582j(this, list);
                }

                @Override // com.hyphenate.EMMessageListener
                public void onReadAckForGroupMessageUpdated() {
                }

                @Override // com.hyphenate.EMMessageListener
                public void onGroupMessageRead(List<EMGroupReadAck> list) {
                }

                @Override // com.hyphenate.EMMessageListener
                public void onMessageChanged(EMMessage eMMessage, Object obj) {
                }
            };
        }
        EMClient.getInstance().addConnectionListener(this.cnnListener);
        EMClient.getInstance().chatManager().addMessageListener(this.messageListener);
        PowerManager powerManager = (PowerManager) this.mContext.getSystemService("power");
        if (this.wakeLock == null) {
            this.wakeLock = powerManager.newWakeLock(1, "heartbeatlock");
        }
        if (Utils.isSdk14()) {
            EMClient.getInstance().setAppStateListener(new EMClient.AppStateListener() { // from class: com.hyphenate.chat.EMSmartHeartBeat.3
                @Override // com.hyphenate.chat.EMClient.AppStateListener
                public void onBackground() {
                    EMSmartHeartBeat.this.isInBackground = true;
                    EMLog.m113210d(EMSmartHeartBeat.TAG, "app onBackground");
                    new Thread(new Runnable() { // from class: com.hyphenate.chat.EMSmartHeartBeat.3.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (EMPushHelper.getInstance().getPushType() == EMPushType.FCM) {
                                EMSmartHeartBeat eMSmartHeartBeat = EMSmartHeartBeat.this;
                                eMSmartHeartBeat.disconnectTask = eMSmartHeartBeat.getTask();
                                try {
                                    EMSmartHeartBeat.this.disconnectTimer.schedule(EMSmartHeartBeat.this.disconnectTask, 180000L);
                                    EMLog.m113210d(EMSmartHeartBeat.TAG, "schedule disconnect task");
                                } catch (Exception unused) {
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }).start();
                }

                @Override // com.hyphenate.chat.EMClient.AppStateListener
                public void onForeground() {
                    EMLog.m113210d(EMSmartHeartBeat.TAG, "app onForeground");
                    EMSmartHeartBeat.this.isInBackground = false;
                    new Thread(new Runnable() { // from class: com.hyphenate.chat.EMSmartHeartBeat.3.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (EMPushHelper.getInstance().getPushType() == EMPushType.FCM && EMSmartHeartBeat.this.disconnectTask != null) {
                                EMSmartHeartBeat.this.disconnectTask.cancel();
                            }
                            if (NetUtils.hasDataConnection(EMSmartHeartBeat.this.mContext)) {
                                if (!EMClient.getInstance().isConnected()) {
                                    EMClient.getInstance().onNetworkChanged();
                                } else {
                                    EMSmartHeartBeat.this.sendPingCheckConnection();
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }).start();
                }
            });
        }
        this.inited = true;
    }

    public void sendPingCheckConnection() {
        String str;
        boolean zSendPing = EMClient.getInstance().sendPing(true, 3000L);
        EMClient.getInstance().checkTokenAvailability();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("send check Ping ");
        if (zSendPing) {
            str = "success";
        } else {
            str = "timeout";
        }
        sb2.append(str);
        EMLog.m113210d(TAG, sb2.toString());
        if (zSendPing) {
            this.dataReceivedDuringInterval = true;
            scheduleNextAlarm();
        } else {
            EMClient.getInstance().forceReconnect();
        }
    }
}
