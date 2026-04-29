package org.easydarwin.easyscreenlive.screen_live;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CapScreenService extends Service {
    private static final String TAG = "CapScreenService";
    public static ServiceCommondHandle serviceCommondHandle;
    private ConfigUrationChangeBroadcastReceive broadcastReceive;
    public Context mContext;
    OnLiveManager onLiveManager = null;
    ScreenLiveManager screenLiveManager = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ConfigUrationChangeBroadcastReceive extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context arg0, Intent arg1) {
            CapScreenService.sendCmd(7);
            C6335d.m22919d().mo22907e(CapScreenService.TAG, "屏幕旋转角度:");
        }

        public ConfigUrationChangeBroadcastReceive() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EASY_PUSH_SERVICE_CMD {
        public static final int CMD_SCREEN_ROTATE = 7;
        public static final int CMD_START_PUSH_AUDIO = 5;
        public static final int CMD_START_PUSH_CAMREA_BACK = 2;
        public static final int CMD_START_PUSH_CAMREA_FRONT = 3;
        public static final int CMD_START_PUSH_SCREEN = 1;
        public static final int CMD_STOP_PUSH = 0;
        public static final int CMD_STOP_PUSH_AUDIO = 6;
        public static final int CMD_UPDATA_ONLIVE_LIST = 4;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class ServiceCommondHandle extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public ServiceCommondHandle() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 7:
                    ScreenLiveManager screenLiveManager = CapScreenService.this.screenLiveManager;
                    if (screenLiveManager != null) {
                        screenLiveManager.onScreenLiveCmd(msg);
                        break;
                    }
                    break;
                case 4:
                    CapScreenService.this.onLiveManager.onTimerUpdateOnliveListView();
                    sendEmptyMessageDelayed(4, 1000L);
                    break;
            }
            CapScreenService.this.clearHandleMessage();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public static void sendMsg(Message msg) {
        ServiceCommondHandle serviceCommondHandle2 = serviceCommondHandle;
        if (serviceCommondHandle2 != null) {
            serviceCommondHandle2.sendMessage(msg);
        }
    }

    public void clearHandleMessage() {
        if (serviceCommondHandle != null) {
            for (int i11 = 0; i11 < 100; i11++) {
                serviceCommondHandle.removeMessages(i11);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    public static void sendCmd(int cmd) {
        C6335d.m22919d().mo22907e(TAG, "====send cmd");
        ServiceCommondHandle serviceCommondHandle2 = serviceCommondHandle;
        if (serviceCommondHandle2 != null) {
            serviceCommondHandle2.sendEmptyMessage(cmd);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            startForeground(1, new NotificationCompat.Builder(this, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setContentTitle("EasyScreenLive").setContentText("EasyScreenLive").build());
        }
        this.broadcastReceive = new ConfigUrationChangeBroadcastReceive();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        registerReceiver(this.broadcastReceive, intentFilter);
        serviceCommondHandle = new ServiceCommondHandle();
        this.mContext = this;
        if (this.onLiveManager == null) {
            OnLiveManager onLiveManager = new OnLiveManager(this);
            this.onLiveManager = onLiveManager;
            onLiveManager.create();
            serviceCommondHandle.sendEmptyMessageAtTime(4, 0L);
        }
        if (this.screenLiveManager == null) {
            this.screenLiveManager = new ScreenLiveManager(this);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        C6335d.m22919d().mo22907e(TAG, "onDestroy");
        C6518a.m23606k(this.mContext, "结束推流").m23623s();
        serviceCommondHandle = null;
        ScreenLiveManager screenLiveManager = this.screenLiveManager;
        if (screenLiveManager != null) {
            screenLiveManager.destory();
            this.screenLiveManager = null;
        }
        unregisterReceiver(this.broadcastReceive);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
