package com.hyphenate.chat;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMLogListener;
import com.hyphenate.EMMultiDeviceListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMCheckType;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.adapter.EMAChatClient;
import com.hyphenate.chat.adapter.EMAConnectionListener;
import com.hyphenate.chat.adapter.EMADeviceInfo;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMALogCallbackListener;
import com.hyphenate.chat.adapter.EMALogoutInfo;
import com.hyphenate.chat.adapter.EMAMultiDeviceListener;
import com.hyphenate.chat.adapter.EMANetCallback;
import com.hyphenate.chat.core.C28122a;
import com.hyphenate.chat.core.EMChatConfigPrivate;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.monitor.C28153a;
import com.hyphenate.notification.core.C28159b;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.DeviceUuidFactory;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import com.hyphenate.util.NetUtils;
import com.hyphenate.util.PathUtil;
import com.hyphenate.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import internal.com.getkeepsafe.relinker.C33999c;
import io.socket.client.Socket;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMClient {
    public static final String TAG = "EMClient";
    public static final String VERSION = "4.9.0.1";
    private static volatile EMClient instance;
    static boolean libraryLoaded;
    private AppStateListener appStateListener;
    private EMChatManager chatManager;
    private EMChatRoomManager chatroomManager;
    private ClientLogListener clientLogListener;
    private ConnectivityManager connManager;
    private MyConnectionListener connectionListener;
    private EMContactManager contactManager;
    private EMAChatClient emaObject;
    private EMGroupManager groupManager;
    private EMChatConfigPrivate mChatConfigPrivate;
    private Context mContext;
    private MyMultiDeviceListener multiDeviceListenerImpl;
    private volatile EMPresenceManager presenceManager;
    private EMPushManager pushManager;
    private EMStatisticsManager statisticsManager;
    private EMChatThreadManager threadManager;
    private EMTranslationManager translationManager;
    private EMUserInfoManager userInfoManager;
    private PowerManager.WakeLock wakeLock;
    private ExecutorService executor = null;
    private ExecutorService logQueue = Executors.newSingleThreadExecutor();
    private ExecutorService mainQueue = Executors.newSingleThreadExecutor();
    private ExecutorService sendQueue = Executors.newSingleThreadExecutor();
    private EMEncryptProvider encryptProvider = null;
    private boolean sdkInited = false;
    private List<EMConnectionListener> connectionListeners = Collections.synchronizedList(new ArrayList());
    private List<EMLogListener> logListeners = Collections.synchronizedList(new ArrayList());
    private EMSmartHeartBeat smartHeartbeat = null;
    private List<EMMultiDeviceListener> multiDeviceListeners = Collections.synchronizedList(new ArrayList());
    private EMAChatClient.EMANetwork currentNetworkType = EMAChatClient.EMANetwork.NETWORK_NONE;
    private boolean mIsLoginWithToken = false;
    private BroadcastReceiver connectivityBroadcastReceiver = new BroadcastReceiver() { // from class: com.hyphenate.chat.EMClient.9
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            EMAChatClient.EMANetwork eMANetwork;
            boolean z11;
            if (!intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                EMLog.m113210d(EMClient.TAG, "skip no connectivity action");
                return;
            }
            EMLog.m113210d(EMClient.TAG, "connectivity receiver onReceiver");
            int i11 = C2798112.$SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.getNetworkTypes(EMClient.this.getContext()).ordinal()];
            boolean z12 = true;
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        eMANetwork = EMAChatClient.EMANetwork.NETWORK_NONE;
                    } else {
                        eMANetwork = EMAChatClient.EMANetwork.NETWORK_CABLE;
                    }
                } else {
                    eMANetwork = EMAChatClient.EMANetwork.NETWORK_MOBILE;
                }
            } else {
                eMANetwork = EMAChatClient.EMANetwork.NETWORK_WIFI;
            }
            EMAChatClient.EMANetwork eMANetwork2 = EMClient.this.currentNetworkType;
            EMAChatClient.EMANetwork eMANetwork3 = EMAChatClient.EMANetwork.NETWORK_NONE;
            if (eMANetwork2 != eMANetwork3) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (eMANetwork == eMANetwork3) {
                z12 = false;
            }
            EMClient.this.currentNetworkType = eMANetwork;
            if (z11 == z12 && z12) {
                EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.9.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (EMClient.this.smartHeartbeat != null) {
                            EMLog.m113212i(EMClient.TAG, "Network availability no change, just return. " + EMClient.this.currentNetworkType + ", but check ping");
                            EMClient.this.smartHeartbeat.sendPingCheckConnection();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                return;
            }
            EMLog.m113212i(EMClient.TAG, "Network availability changed, notify... " + EMClient.this.currentNetworkType);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.9.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMClient.this.emaObject.onNetworkChanged(EMClient.this.currentNetworkType);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    };
    private List<Activity> resumeActivityList = new ArrayList();

    @Deprecated
    private boolean duringChecking = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AppStateListener {
        void onBackground();

        void onForeground();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public interface CheckResultListener {
        void onResult(@EMCheckType.CheckType int i11, int i12, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ClientLogListener extends EMALogCallbackListener {
        public ClientLogListener() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m112926a(ClientLogListener clientLogListener, String str) {
            synchronized (EMClient.this.logListeners) {
                Iterator it = EMClient.this.logListeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((EMLogListener) it.next()).onLog(str);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMALogCallbackListener, com.hyphenate.chat.adapter.EMALogCallbackListenerInterface
        public void onLogCallback(final String str) {
            EMClient.this.logQueue.submit(new Runnable() { // from class: com.hyphenate.chat.u
                @Override // java.lang.Runnable
                public final void run() {
                    EMClient.ClientLogListener.m112926a(this.f105621a, str);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MyConnectionListener extends EMAConnectionListener {
        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public boolean verifyServerCert(List<String> list, String str) throws CertificateException {
            if (list == null) {
                EMLog.m113210d(EMClient.TAG, "List<String> certschain : null ");
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                EMLog.m113210d(EMClient.TAG, "domain is empty or null ");
                return false;
            }
            EMLog.m113210d(EMClient.TAG, "domain = " + str);
            X509Certificate[] x509CertificateArrConvertToCerts = EasyUtils.convertToCerts(list);
            try {
                new X509TrustManagerExtensions(EasyUtils.getSystemDefaultTrustManager()).checkServerTrusted(x509CertificateArrConvertToCerts, x509CertificateArrConvertToCerts[0].getType(), str);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                EMLog.m113211e(EMClient.TAG, e11.getMessage());
                EMLog.m113210d(EMClient.TAG, "List<String> certschain :" + list.toString());
                return false;
            }
        }

        public MyConnectionListener() {
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onConnected() {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            try {
                                Iterator it = EMClient.this.connectionListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConnectionListener) it.next()).onConnected();
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onDatabaseOpened(int i11) {
            EMLog.m113211e(EMClient.TAG, "onDatabaseOpened: errCode: " + i11);
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onDisconnected(final int i11, EMALogoutInfo eMALogoutInfo) {
            EMLog.m113211e(EMClient.TAG, "onDisconnected errcode = " + i11 + ",getDeviceInfo = " + eMALogoutInfo.getDeviceInfo() + ",ext = " + eMALogoutInfo.getDeviceExt());
            final EMLoginExtensionInfo eMLoginExtensionInfo = new EMLoginExtensionInfo(eMALogoutInfo.getDeviceInfo(), eMALogoutInfo.getDeviceExt());
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:4:0x000c, B:21:0x0078, B:22:0x0084, B:24:0x008a, B:28:0x009a, B:46:0x00d3, B:38:0x00ae, B:39:0x00ba, B:41:0x00c0, B:42:0x00c6, B:45:0x00cf, B:27:0x0097, B:15:0x0033, B:18:0x004c, B:20:0x0064), top: B:54:0x000c, inners: #0, #2 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            int i12 = i11;
                            if (i12 != 8 && i12 != 220 && i12 != 305 && i12 != 206) {
                                if (i12 != 207) {
                                    if (i12 == 213 || i12 == 214 || i12 == 216 || i12 == 217) {
                                    }
                                } else {
                                    EMSessionManager.getInstance().clearLastLoginUser();
                                    EMSessionManager.getInstance().clearLastLoginToken();
                                    EMSessionManager.getInstance().clearLastLoginPwd();
                                }
                            } else {
                                EMSessionManager.getInstance().clearLastLoginToken();
                                EMSessionManager.getInstance().clearLastLoginPwd();
                                if (EMClient.this.isSdkInited()) {
                                    C28122a.m113031l().m113054h("");
                                    C28122a.m113031l().m113056i("");
                                }
                            }
                            try {
                                Iterator it = EMClient.this.connectionListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConnectionListener) it.next()).onDisconnected(i11);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            int i13 = i11;
                            if (i13 == 206 || i13 == 207 || i13 == 213 || i13 == 220 || i13 == 305 || i13 == 214 || i13 == 216 || i13 == 217 || i13 == 8) {
                                Iterator it2 = EMClient.this.connectionListeners.iterator();
                                while (it2.hasNext()) {
                                    try {
                                        ((EMConnectionListener) it2.next()).onLogout(i11, eMLoginExtensionInfo);
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onOfflineMessageSyncFinish() {
            EMLog.m113211e(EMClient.TAG, "MyConnectionListener onOfflineMessageSyncFinish()");
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            Iterator it = EMClient.this.connectionListeners.iterator();
                            while (it.hasNext()) {
                                try {
                                    ((EMConnectionListener) it.next()).onOfflineMessageSyncFinish();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    EMLog.m113211e(EMClient.TAG, "MyConnectionListener onOfflineMessageSyncFinish Exception: " + e11.getMessage());
                                }
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onOfflineMessageSyncStart() {
            EMLog.m113211e(EMClient.TAG, "MyConnectionListener onOfflineMessageSyncStart()");
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            Iterator it = EMClient.this.connectionListeners.iterator();
                            while (it.hasNext()) {
                                try {
                                    ((EMConnectionListener) it.next()).onOfflineMessageSyncStart();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    EMLog.m113211e(EMClient.TAG, "MyConnectionListener onOfflineMessageSyncStart Exception: " + e11.getMessage());
                                }
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onTokenNotification(final int i11) {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            try {
                                int i12 = i11;
                                if (i12 != 108 && i12 != 401) {
                                    for (EMConnectionListener eMConnectionListener : EMClient.this.connectionListeners) {
                                        EMLog.m113210d(EMClient.TAG, "MyConnectionListener onToken will expire, code: " + i11);
                                        eMConnectionListener.onTokenWillExpire();
                                    }
                                } else {
                                    EMClient.this.logout();
                                    for (EMConnectionListener eMConnectionListener2 : EMClient.this.connectionListeners) {
                                        EMLog.m113210d(EMClient.TAG, "MyConnectionListener onToken has expired, code: " + i11);
                                        eMConnectionListener2.onTokenExpired();
                                    }
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                EMLog.m113211e(EMClient.TAG, "MyConnectionListener onTokenNotification Exception: " + e11.getMessage());
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onReceiveToken(String str, long j11) {
            if (!TextUtils.isEmpty(str) && j11 > 0) {
                long jCurrentTimeMillis = j11 - System.currentTimeMillis();
                EMClient eMClient = EMClient.this;
                eMClient.initLoginWithToken(eMClient.mIsLoginWithToken, String.valueOf(j11), jCurrentTimeMillis);
                EMLog.m113210d(EMClient.TAG, "onReceiveToken: token: " + str + " expireTimestamp: " + j11 + " tokenAvailablePeriod: " + jCurrentTimeMillis);
                return;
            }
            EMLog.m113211e(EMClient.TAG, "onReceiveToken: params received is invalid token: " + str + " expireTimestamp: " + j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MyMultiDeviceListener extends EMAMultiDeviceListener {
        public MyMultiDeviceListener() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m112927a(MyMultiDeviceListener myMultiDeviceListener, int i11, String str, List list) {
            synchronized (EMClient.this.multiDeviceListeners) {
                Iterator it = EMClient.this.multiDeviceListeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((EMMultiDeviceListener) it.next()).onChatThreadEvent(i11, str, list);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        /* renamed from: b */
        public static /* synthetic */ void m112928b(MyMultiDeviceListener myMultiDeviceListener, int i11, String str, EMConversation.EMConversationType eMConversationType) {
            synchronized (EMClient.this.multiDeviceListeners) {
                Iterator it = EMClient.this.multiDeviceListeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((EMMultiDeviceListener) it.next()).onConversationEvent(i11, str, eMConversationType);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onContactEvent(final int i11, final String str, final String str2) {
            EMLog.m113210d(EMClient.TAG, "onContactEvent:" + i11 + " target:" + str + " ext:" + str2);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            try {
                                Iterator it = EMClient.this.multiDeviceListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMMultiDeviceListener) it.next()).onContactEvent(i11, str, str2);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onConversationEvent(final int i11, final String str, int i12) {
            EMLog.m113210d(EMClient.TAG, "onConversationEvent: " + i11 + " conversationId: " + str + " type: " + i12);
            final EMConversation.EMConversationType eMConversationType = EMConversation.EMConversationType.GroupChat;
            if (i12 != eMConversationType.ordinal()) {
                eMConversationType = EMConversation.EMConversationType.Chat;
            }
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.v
                @Override // java.lang.Runnable
                public final void run() {
                    EMClient.MyMultiDeviceListener.m112928b(this.f105623a, i11, str, eMConversationType);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onGroupEvent(final int i11, final String str, final List<String> list) {
            EMLog.m113210d(EMClient.TAG, "onGroupEvent:" + i11 + " target:" + str + " usernames:" + list);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            try {
                                Iterator it = EMClient.this.multiDeviceListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMMultiDeviceListener) it.next()).onGroupEvent(i11, str, list);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onRoamDeleteEvent(final String str, final List<String> list, final String str2, final long j11) {
            EMLog.m113210d(EMClient.TAG, "onRoamDeleteEvent:" + str + " " + str2);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            try {
                                List list2 = list;
                                if (list2 != null && list2.size() > 0) {
                                    EMClient.this.chatManager.clearCaches(str, list);
                                } else {
                                    EMClient.this.chatManager.clearCaches(str, j11);
                                }
                                Iterator it = EMClient.this.multiDeviceListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMMultiDeviceListener) it.next()).onMessageRemoved(str, str2);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onThreadEvent(final int i11, final String str, final List<String> list) {
            EMLog.m113210d(EMClient.TAG, "onThreadEvent:" + i11 + " target:" + str + " usernames:" + list);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.w
                @Override // java.lang.Runnable
                public final void run() {
                    EMClient.MyMultiDeviceListener.m112927a(this.f105627a, i11, str, list);
                }
            });
        }
    }

    private boolean _loadLibrary(String str, boolean z11) {
        try {
            C33999c.m137289b(this.mContext, str);
            EMLog.m113211e(TAG, "_loadLibrary: " + str + " success");
            return true;
        } catch (Throwable th2) {
            if (!z11) {
                return false;
            }
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void initLoginWithToken(boolean z11, String str, long j11) {
        try {
            this.mIsLoginWithToken = z11;
            if (z11) {
                EMSessionManager.getInstance().setLoginWithTokenData(z11, str, j11);
                EMSessionManager.getInstance().startCountDownTokenAvailableTime(this.connectionListener);
            } else {
                EMSessionManager.getInstance().clearLoginWithTokenData();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void releaseWakelock() {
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

    public synchronized String getCurrentUser() {
        if (EMSessionManager.getInstance().currentUser != null && EMSessionManager.getInstance().currentUser.username != null && !EMSessionManager.getInstance().currentUser.username.equals("")) {
            return EMSessionManager.getInstance().currentUser.username;
        }
        return EMSessionManager.getInstance().getLastLoginUser();
    }

    public synchronized void init(Context context, EMOptions eMOptions) throws Throwable {
        Throwable th2;
        try {
            try {
                if (this.sdkInited) {
                    return;
                }
                this.executor = Executors.newCachedThreadPool();
                final EMTimeTag eMTimeTag = new EMTimeTag();
                eMTimeTag.start();
                Context applicationContext = context.getApplicationContext();
                this.mContext = applicationContext;
                this.connManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
                registerActivityLifecycleCallbacks();
                loadLibrary(eMOptions);
                EMChatConfigPrivate eMChatConfigPrivate = new EMChatConfigPrivate();
                this.mChatConfigPrivate = eMChatConfigPrivate;
                eMChatConfigPrivate.m112968a(this.mContext, eMOptions);
                eMOptions.setConfig(this.mChatConfigPrivate);
                this.mChatConfigPrivate.m112980d(new DeviceUuidFactory(this.mContext).getDeviceUuid().toString());
                String str = Build.MANUFACTURER + Build.MODEL;
                EMLog.m113211e(TAG, "system device name :" + str);
                if (TextUtils.isEmpty(eMOptions.getCustomDeviceName())) {
                    try {
                        this.mChatConfigPrivate.m112976c(str);
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                this.mChatConfigPrivate.m112983e(getDidInfo());
                this.mChatConfigPrivate.m112999j(UUID.randomUUID().toString());
                EMPushConfig pushConfig = eMOptions.getPushConfig();
                if (pushConfig == null) {
                    pushConfig = new EMPushConfig.Builder(this.mContext).build();
                }
                EMPushHelper.getInstance().init(this.mContext, new EMPushConfig.Builder(this.mContext, pushConfig).build());
                this.emaObject = EMAChatClient.create(this.mChatConfigPrivate.f105530a);
                MyConnectionListener myConnectionListener = new MyConnectionListener();
                this.connectionListener = myConnectionListener;
                this.emaObject.addConnectionListener(myConnectionListener);
                MyMultiDeviceListener myMultiDeviceListener = new MyMultiDeviceListener();
                this.multiDeviceListenerImpl = myMultiDeviceListener;
                this.emaObject.addMultiDeviceListener(myMultiDeviceListener);
                initManagers();
                this.mIsLoginWithToken = EMSessionManager.getInstance().isLastLoginWithToken();
                final String lastLoginUser = EMSessionManager.getInstance().getLastLoginUser();
                EMLog.m113211e(TAG, "is autoLogin : " + eMOptions.getAutoLogin());
                EMLog.m113211e(TAG, "lastLoginUser : " + lastLoginUser);
                EMLog.m113211e(TAG, "hyphenate SDK is initialized with version : " + getChatConfigPrivate().m112942C());
                this.wakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(1, "emclient");
                C28159b.m113142a().m113155b(this.mContext);
                this.sdkInited = true;
                this.mContext.registerReceiver(this.connectivityBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                onNetworkChanged();
                if (eMOptions.getAutoLogin() && isLoggedInBefore()) {
                    String lastLoginToken = EMSessionManager.getInstance().getLastLoginToken();
                    String lastLoginPwd = EMSessionManager.getInstance().getLastLoginPwd();
                    EMSessionManager.getInstance().currentUser = new EMContact(lastLoginUser);
                    EMCallBack eMCallBack = new EMCallBack() { // from class: com.hyphenate.chat.EMClient.1
                        @Override // com.hyphenate.EMCallBack
                        public void onError(int i11, String str2) {
                            EMLog.m113210d(EMClient.TAG, "hyphenate login onError:" + i11 + " error:" + str2);
                            eMTimeTag.stop();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("[Collector][sdk init]login failed time is : ");
                            sb2.append(eMTimeTag.timeStr());
                            EMLog.m113210d(EMClient.TAG, sb2.toString());
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onSuccess() {
                            EMSessionManager.getInstance().currentUser = new EMContact(lastLoginUser);
                            EMLog.m113210d(EMClient.TAG, "hyphenate login onSuccess");
                            eMTimeTag.stop();
                            EMLog.m113210d(EMClient.TAG, "[Collector][sdk init]login time is : " + eMTimeTag.timeStr());
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onProgress(int i11, String str2) {
                        }
                    };
                    boolean z11 = this.mIsLoginWithToken;
                    _login(lastLoginUser, z11 ? lastLoginToken : lastLoginPwd, eMCallBack, true, z11 ? EMLoginType.LOGIN_TOKEN : EMLoginType.LOGIN_PASSWORD);
                } else {
                    eMTimeTag.stop();
                    EMLog.m113210d(TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    public int logout(boolean z11) {
        if (this.emaObject.isLogout()) {
            EMPushHelper.getInstance().unregister(false);
            EMLog.m113211e(TAG, "already logout, skip unbind token");
        } else {
            String strM113062p = C28122a.m113031l().m113062p();
            String strM113061o = C28122a.m113031l().m113061o();
            if (!TextUtils.isEmpty(strM113062p) && !TextUtils.isEmpty(strM113061o)) {
                try {
                    if (z11) {
                        pushManager().unBindDeviceToken();
                    } else {
                        EMLog.m113210d(TAG, "logout: don't unbind token");
                    }
                } catch (Exception unused) {
                    return 212;
                }
            } else if (!EMPushHelper.getInstance().unregister(z11)) {
                return 212;
            }
        }
        logout();
        return 0;
    }

    public void onNetworkChanged() {
        try {
            if (!NetUtils.isWifiConnected(this.mContext) && !NetUtils.isOthersConnected(this.mContext)) {
                if (NetUtils.isMobileConnected(this.mContext)) {
                    EMLog.m113210d(TAG, "has mobile connection");
                    EMAChatClient.EMANetwork eMANetwork = EMAChatClient.EMANetwork.NETWORK_MOBILE;
                    this.currentNetworkType = eMANetwork;
                    this.emaObject.onNetworkChanged(eMANetwork);
                    return;
                }
                if (NetUtils.isEthernetConnected(this.mContext)) {
                    EMLog.m113210d(TAG, "has ethernet connection");
                    EMAChatClient.EMANetwork eMANetwork2 = EMAChatClient.EMANetwork.NETWORK_CABLE;
                    this.currentNetworkType = eMANetwork2;
                    this.emaObject.onNetworkChanged(eMANetwork2);
                    return;
                }
                EMAChatClient.EMANetwork eMANetwork3 = EMAChatClient.EMANetwork.NETWORK_NONE;
                this.currentNetworkType = eMANetwork3;
                EMLog.m113210d(TAG, "no data connection");
                this.emaObject.onNetworkChanged(eMANetwork3);
                return;
            }
            EMLog.m113210d(TAG, "has wifi connection");
            EMAChatClient.EMANetwork eMANetwork4 = EMAChatClient.EMANetwork.NETWORK_WIFI;
            this.currentNetworkType = eMANetwork4;
            this.emaObject.onNetworkChanged(eMANetwork4);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Deprecated
    public void renewToken(String str) {
        renewToken(str, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMClient$12 */
    public static /* synthetic */ class C2798112 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$util$NetUtils$Types;

        static {
            int[] iArr = new int[NetUtils.Types.values().length];
            $SwitchMap$com$hyphenate$util$NetUtils$Types = iArr;
            try {
                iArr[NetUtils.Types.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.OTHERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.ETHERNET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private String getDidInfo() {
        return Build.MANUFACTURER + "/" + Build.MODEL + "/" + Build.HARDWARE + "/" + Build.VERSION.SDK_INT + "/" + Build.VERSION.RELEASE;
    }

    public static EMClient getInstance() {
        if (instance == null) {
            synchronized (EMClient.class) {
                try {
                    if (instance == null) {
                        instance = new EMClient();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadDataFromDb() {
        execute(new Runnable() { // from class: com.hyphenate.chat.s
            @Override // java.lang.Runnable
            public final void run() {
                EMClient.m112925b(this.f105617a);
            }
        });
    }

    private void loadLibrary(EMOptions eMOptions) {
        if (libraryLoaded) {
            return;
        }
        String nativeLibBasePath = eMOptions.getNativeLibBasePath();
        EMLog.m113211e(TAG, "nativeLibBasePath: " + nativeLibBasePath);
        if (TextUtils.isEmpty(nativeLibBasePath)) {
            _loadLibrary("cipherdb", false);
            _loadLibrary("hyphenate", true);
        } else {
            _loadCustomPathLibrary(nativeLibBasePath + "/libcipherdb.so");
            _loadCustomPathLibrary(nativeLibBasePath + "/libhyphenate.so");
        }
        libraryLoaded = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public void notifyCheckResult(CheckResultListener checkResultListener, @EMCheckType.CheckType int i11, int i12, String str) {
        if (checkResultListener == null) {
            return;
        }
        checkResultListener.onResult(i11, i12, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveToken() {
        if (this.emaObject == null) {
            return;
        }
        EMAError eMAError = new EMAError();
        String userToken = this.emaObject.getUserToken(false, eMAError);
        if (eMAError.errCode() == 0) {
            EMSessionManager.getInstance().setLastLoginToken(userToken);
            EMSessionManager.getInstance().setLastLoginWithToken(true);
            EMSessionManager.getInstance().clearLastLoginPwd();
        }
    }

    public void addConnectionListener(final EMConnectionListener eMConnectionListener) {
        if (eMConnectionListener == null) {
            return;
        }
        synchronized (this.connectionListeners) {
            try {
                if (!this.connectionListeners.contains(eMConnectionListener)) {
                    this.connectionListeners.add(eMConnectionListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (EMClient.this.isConnected()) {
                    eMConnectionListener.onConnected();
                } else if (EMClient.this.isLoggedIn()) {
                    eMConnectionListener.onDisconnected(2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void addLogListener(EMLogListener eMLogListener) {
        if (eMLogListener == null) {
            return;
        }
        synchronized (this.logListeners) {
            try {
                if (!this.logListeners.contains(eMLogListener)) {
                    this.logListeners.add(eMLogListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.clientLogListener == null) {
            ClientLogListener clientLogListener = new ClientLogListener();
            this.clientLogListener = clientLogListener;
            this.emaObject.addLogCallbackListener(clientLogListener);
        }
    }

    public void addMultiDeviceListener(EMMultiDeviceListener eMMultiDeviceListener) {
        this.multiDeviceListeners.add(eMMultiDeviceListener);
    }

    public void changeAppkey(String str) throws HyphenateException {
        EMAError eMAErrorChangeAppkey = this.emaObject.changeAppkey(str);
        if (eMAErrorChangeAppkey.errCode() == 0) {
            getOptions().updatePath(str);
        }
        handleError(eMAErrorChangeAppkey);
    }

    public EMChatManager chatManager() {
        if (this.chatManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.chatManager == null) {
                        this.chatManager = new EMChatManager(this, this.emaObject.getChatManager(), this.emaObject.getReactionManager());
                    }
                } finally {
                }
            }
        }
        return this.chatManager;
    }

    public EMChatThreadManager chatThreadManager() {
        if (this.threadManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.threadManager == null) {
                        this.threadManager = new EMChatThreadManager(this, this.emaObject.getThreadManager());
                    }
                } finally {
                }
            }
        }
        return this.threadManager;
    }

    public EMChatRoomManager chatroomManager() {
        if (this.chatroomManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.chatroomManager == null) {
                        this.chatroomManager = new EMChatRoomManager(this, this.emaObject.getChatRoomManager());
                    }
                } finally {
                }
            }
        }
        return this.chatroomManager;
    }

    @Deprecated
    public void check(final String str, final String str2, final CheckResultListener checkResultListener) {
        if (this.duringChecking) {
            EMLog.m113212i("EMServiceChecker", "During service checking, please hold on...");
            return;
        }
        this.duringChecking = true;
        if (isLoggedInBefore()) {
            str = getCurrentUser();
            str2 = EMSessionManager.getInstance().getLastLoginPwd();
        }
        new Thread(new Runnable() { // from class: com.hyphenate.chat.EMClient.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMClient.this.emaObject.check(str, str2, new EMAChatClient.CheckResultListener() { // from class: com.hyphenate.chat.EMClient.11.1
                    @Override // com.hyphenate.chat.adapter.EMAChatClient.CheckResultListener
                    public void onResult(int i11, int i12, String str3) {
                        EMLog.m113212i("EMServiceChecker", "type: " + i11 + ", result: " + i12 + ", desc: " + str3);
                        RunnableC2798011 runnableC2798011 = RunnableC2798011.this;
                        EMClient.this.notifyCheckResult(checkResultListener, i11, i12, str3);
                        if (i12 != 0) {
                            EMClient.this.duringChecking = false;
                        } else if (i11 == 3) {
                            RunnableC2798011 runnableC27980112 = RunnableC2798011.this;
                            EMClient.this.checkLogout(checkResultListener);
                        }
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    public void checkTokenAvailability() {
        if (this.mIsLoginWithToken) {
            EMSessionManager.getInstance().checkTokenAvailability(this.connectionListener);
        }
    }

    public String compressLogs() throws HyphenateException {
        EMAError eMAError = new EMAError();
        String strCompressLogs = this.emaObject.compressLogs(eMAError);
        handleError(eMAError);
        return strCompressLogs;
    }

    public EMContactManager contactManager() {
        if (this.contactManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.contactManager == null) {
                        this.contactManager = new EMContactManager(this, this.emaObject.getContactManager());
                    }
                } finally {
                }
            }
        }
        return this.contactManager;
    }

    public void disconnect() {
        EMLog.m113210d(TAG, Socket.EVENT_DISCONNECT);
        this.emaObject.disconnect();
    }

    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }

    public void executeOnMainQueue(Runnable runnable) {
        this.mainQueue.submit(runnable);
    }

    public void executeOnSendQueue(Runnable runnable) {
        this.sendQueue.submit(runnable);
    }

    public void forceReconnect() {
        EMLog.m113210d(TAG, "forceReconnect");
        disconnect();
        reconnect();
    }

    public EMChatConfigPrivate getChatConfigPrivate() {
        return this.mChatConfigPrivate;
    }

    public Context getContext() {
        return this.mContext;
    }

    public EMEncryptProvider getEncryptProvider() {
        if (this.encryptProvider == null) {
            EMLog.m113210d(TAG, "encrypt provider is not set, create default");
            this.encryptProvider = new EMEncryptProvider() { // from class: com.hyphenate.chat.EMClient.8
                @Override // com.hyphenate.chat.EMEncryptProvider
                public byte[] decrypt(byte[] bArr, String str) {
                    try {
                        return EMClient.this.emaObject.getSessionManager().decrypt(new String(bArr)).getBytes();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return bArr;
                    }
                }

                @Override // com.hyphenate.chat.EMEncryptProvider
                public byte[] encrypt(byte[] bArr, String str) {
                    try {
                        return EMClient.this.emaObject.getSessionManager().encrypt(new String(bArr)).getBytes();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return bArr;
                    }
                }
            };
        }
        return this.encryptProvider;
    }

    public List<EMDeviceInfo> getLoggedInDevicesFromServer(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMADeviceInfo> loggedInDevicesFromServer = this.emaObject.getLoggedInDevicesFromServer(str, str2, eMAError);
        handleError(eMAError);
        ArrayList arrayList = new ArrayList();
        Iterator<EMADeviceInfo> it = loggedInDevicesFromServer.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMDeviceInfo(it.next()));
        }
        return arrayList;
    }

    public List<EMDeviceInfo> getLoggedInDevicesFromServerWithToken(@NonNull String str, @NonNull String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMADeviceInfo> loggedInDevicesFromServerWithToken = this.emaObject.getLoggedInDevicesFromServerWithToken(str, str2, eMAError);
        handleError(eMAError);
        ArrayList arrayList = new ArrayList();
        Iterator<EMADeviceInfo> it = loggedInDevicesFromServerWithToken.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMDeviceInfo(it.next()));
        }
        return arrayList;
    }

    public EMOptions getOptions() {
        return this.mChatConfigPrivate.m113016r();
    }

    public void getUserTokenFromServer(final String str, final String str2, final EMValueCallBack<String> eMValueCallBack) {
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAError = new EMAError();
                String userTokenFromServer = EMClient.this.emaObject.getUserTokenFromServer(str, str2, eMAError);
                if (eMValueCallBack == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(userTokenFromServer);
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public EMGroupManager groupManager() {
        if (this.groupManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.groupManager == null) {
                        this.groupManager = new EMGroupManager(this, this.emaObject.getGroupManager());
                    }
                } finally {
                }
            }
        }
        return this.groupManager;
    }

    public boolean isConnected() {
        return this.emaObject.isConnected();
    }

    public boolean isLoggedIn() {
        return this.emaObject.isLoggedIn();
    }

    public boolean isSdkInited() {
        return this.sdkInited;
    }

    public void kickAllDevices(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickAllDevices(str, str2, eMAError);
        handleError(eMAError);
    }

    public void kickAllDevicesWithToken(@NonNull String str, @NonNull String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickAllDevicesWithToken(str, str2, eMAError);
        handleError(eMAError);
    }

    public void kickDevice(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickDevice(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    public void kickDeviceWithToken(@NonNull String str, @NonNull String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickDeviceWithToken(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    @Deprecated
    public void login(String str, String str2, @NonNull EMCallBack eMCallBack) {
        if (str == null || str2 == null || str.equals("") || str2.equals("")) {
            eMCallBack.onError(110, "username or password is null or empty!");
            return;
        }
        if (TextUtils.isEmpty(getChatConfigPrivate().m112970b())) {
            eMCallBack.onError(110, "please setup your App Key  either in AndroidManifest.xml or through the EMOptions");
        } else {
            if (!this.sdkInited) {
                eMCallBack.onError(1, "sdk not initialized");
                return;
            }
            String lowerCase = str.toLowerCase();
            initLoginWithToken(false, "", 0L);
            _login(lowerCase, str2, eMCallBack, false, EMLoginType.LOGIN_PASSWORD);
        }
    }

    public void notifyTokenExpired(String str) {
        if (this.connectionListener == null || !this.mIsLoginWithToken) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("error_description");
            EMLog.m113211e(TAG, "notifyTokenExpired--errorDescription:" + strOptString);
            if (!strOptString.contains("milliseconds ago") && !strOptString.contains("has expired") && !strOptString.contains("Unable to authenticate due to expired access Token")) {
                return;
            }
            this.connectionListener.onTokenNotification(401);
            EMLog.m113211e(TAG, "notifyTokenExpired--onTokenNotification(401) ");
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void onNewLogin() {
        EMLog.m113210d(TAG, "on new login created");
        PathUtil.getInstance().initDirs(getChatConfigPrivate().m112970b(), EMSessionManager.getInstance().getLastLoginUser(), this.mContext);
        if (this.smartHeartbeat == null) {
            this.smartHeartbeat = EMSmartHeartBeat.create(this.mContext);
        }
        if (getChatConfigPrivate().f105530a.hasHeartBeatCustomizedParams()) {
            this.smartHeartbeat.setCustomizedParams(getChatConfigPrivate().f105530a.getWifiHeartBeatCustomizedParams(), getChatConfigPrivate().f105530a.getMobileHeartBeatCustomizedParams());
        }
        this.smartHeartbeat.onInit();
        if (getOptions().getFixedInterval() != -1) {
            this.smartHeartbeat.setFixedInterval(getOptions().getFixedInterval());
        }
    }

    public EMPresenceManager presenceManager() {
        if (this.presenceManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.presenceManager == null) {
                        this.presenceManager = new EMPresenceManager(this.emaObject.getPresenceManager());
                    }
                } finally {
                }
            }
        }
        return this.presenceManager;
    }

    public EMPushManager pushManager() {
        if (this.pushManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.pushManager == null) {
                        this.pushManager = new EMPushManager(this, this.emaObject.getPushMnager());
                    }
                } finally {
                }
            }
        }
        return this.pushManager;
    }

    public void reconnect() {
        EMLog.m113210d(TAG, "reconnect");
        try {
            this.wakeLock.acquire();
        } catch (Exception e11) {
            EMLog.m113211e(TAG, e11.getMessage());
        }
        this.emaObject.reconnect();
        releaseWakelock();
    }

    public void removeConnectionListener(EMConnectionListener eMConnectionListener) {
        if (eMConnectionListener == null) {
            return;
        }
        synchronized (this.connectionListeners) {
            this.connectionListeners.remove(eMConnectionListener);
        }
    }

    public void removeLogListener(EMLogListener eMLogListener) {
        if (eMLogListener == null) {
            return;
        }
        synchronized (this.logListeners) {
            this.logListeners.remove(eMLogListener);
        }
    }

    public void removeMultiDeviceListener(EMMultiDeviceListener eMMultiDeviceListener) {
        this.multiDeviceListeners.remove(eMMultiDeviceListener);
    }

    public void renewToken(final String str, @NonNull final EMCallBack eMCallBack) {
        if (!this.sdkInited) {
            eMCallBack.onError(1, "SDK not initialized");
            return;
        }
        if (!this.emaObject.isLoggedIn()) {
            eMCallBack.onError(201, "User has not loggin.");
        } else if (TextUtils.isEmpty(str)) {
            eMCallBack.onError(104, "New token is invalid");
        } else {
            execute(new Runnable() { // from class: com.hyphenate.chat.t
                @Override // java.lang.Runnable
                public final void run() {
                    EMClient.m112924a(this.f105618a, str, eMCallBack);
                }
            });
        }
    }

    public void sendFCMTokenToServer(String str) {
        EMLog.m113210d(TAG, "sendFCMTokenToServer: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(getCurrentUser())) {
            EMLog.m113212i(TAG, "No user login currently, stop upload the token.");
            return;
        }
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        EMLog.m113212i(TAG, "pushType: " + pushType);
        if (pushType == EMPushType.FCM) {
            EMPushHelper.getInstance().onReceiveToken(pushType, str);
        }
    }

    public boolean sendPing(boolean z11, long j11) {
        return this.emaObject.sendPing(z11, j11);
    }

    public void setAppStateListener(AppStateListener appStateListener) {
        this.appStateListener = appStateListener;
    }

    public void setDebugMode(boolean z11) {
        EMLog.debugMode = z11;
        getChatConfigPrivate().m112997i(z11);
    }

    public void setEncryptProvider(EMEncryptProvider eMEncryptProvider) {
        this.encryptProvider = eMEncryptProvider;
    }

    public void setNatvieNetworkCallback() {
        this.mChatConfigPrivate.f105530a.setNetCallback(new EMANetCallback() { // from class: com.hyphenate.chat.EMClient.7
            @Override // com.hyphenate.chat.adapter.EMANetCallback
            public int getNetState() {
                return !NetUtils.hasDataConnection(EMClient.this.mContext) ? EMAChatClient.EMANetwork.NETWORK_NONE.ordinal() : (NetUtils.isWifiConnected(EMClient.this.mContext) || NetUtils.isOthersConnected(EMClient.this.mContext)) ? EMAChatClient.EMANetwork.NETWORK_WIFI.ordinal() : NetUtils.isMobileConnected(EMClient.this.mContext) ? EMAChatClient.EMANetwork.NETWORK_MOBILE.ordinal() : NetUtils.isEthernetConnected(EMClient.this.mContext) ? EMAChatClient.EMANetwork.NETWORK_CABLE.ordinal() : EMAChatClient.EMANetwork.NETWORK_NONE.ordinal();
            }
        });
    }

    public EMStatisticsManager statisticsManager() {
        if (this.statisticsManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.statisticsManager == null) {
                        this.statisticsManager = new EMStatisticsManager(this, this.emaObject.getStatisticsManager());
                    }
                } finally {
                }
            }
        }
        return this.statisticsManager;
    }

    public EMTranslationManager translationManager() {
        if (this.translationManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.translationManager == null) {
                        this.translationManager = new EMTranslationManager(this.emaObject.getTranslateManager());
                    }
                } finally {
                }
            }
        }
        return this.translationManager;
    }

    public EMUserInfoManager userInfoManager() {
        if (this.userInfoManager == null) {
            synchronized (EMClient.class) {
                try {
                    if (this.userInfoManager == null) {
                        this.userInfoManager = new EMUserInfoManager(this.emaObject.getUserInfoManager());
                    }
                } finally {
                }
            }
        }
        return this.userInfoManager;
    }

    private EMClient() {
    }

    private void _loadCustomPathLibrary(String str) {
        try {
            System.load(str);
            EMLog.m113211e(TAG, "_loadCustomPathLibrary: " + str + " success");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m112924a(EMClient eMClient, String str, EMCallBack eMCallBack) {
        eMClient.getClass();
        EMAError eMAError = new EMAError();
        long tokenExpiredTs = eMClient.emaObject.getTokenExpiredTs(str, eMAError);
        if (eMAError.errCode() == 0) {
            EMLog.m113210d(TAG, "getTokenExpiredTs success");
            eMClient.emaObject.renewToken(str);
            long jCurrentTimeMillis = tokenExpiredTs - System.currentTimeMillis();
            eMClient.initLoginWithToken(true, String.valueOf(tokenExpiredTs), jCurrentTimeMillis);
            eMClient.saveToken();
            eMCallBack.onSuccess();
            EMLog.m113210d(TAG, "renewToken(): expireTimestamp = " + tokenExpiredTs + " tokenAvailablePeriod = " + jCurrentTimeMillis);
            return;
        }
        eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
        EMLog.m113211e(TAG, "getChatTokenbyAgoraToken failed error:" + eMAError.errCode() + "  errorMessage:" + eMAError.errMsg());
    }

    /* renamed from: b */
    public static /* synthetic */ void m112925b(EMClient eMClient) {
        eMClient.groupManager().loadAllGroups();
        if (eMClient.getOptions().isAutoLoadAllConversations()) {
            eMClient.chatManager().loadAllConversationsFromDB();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public void checkLogout(CheckResultListener checkResultListener) {
        if (!isLoggedInBefore()) {
            logout();
            notifyCheckResult(checkResultListener, 5, 0, "");
        }
        this.duringChecking = false;
    }

    private void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() == 0) {
        } else {
            throw new HyphenateException(eMAError);
        }
    }

    private void initManagers() {
        EMHttpClient.getInstance().onInit(this.mChatConfigPrivate);
        chatManager();
        contactManager();
        groupManager();
        chatroomManager();
        presenceManager();
        chatThreadManager();
        setNatvieNetworkCallback();
        EMSessionManager.getInstance().init(this, this.emaObject.getSessionManager());
    }

    @TargetApi(14)
    private void registerActivityLifecycleCallbacks() {
        if (Utils.isSdk14()) {
            ((Application) this.mContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.hyphenate.chat.EMClient.10
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    if (EMClient.this.resumeActivityList.contains(activity)) {
                        return;
                    }
                    EMClient.this.resumeActivityList.add(activity);
                    if (EMClient.this.resumeActivityList.size() != 1 || EMClient.this.appStateListener == null) {
                        return;
                    }
                    EMClient.this.appStateListener.onForeground();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    EMClient.this.resumeActivityList.remove(activity);
                    if (!EMClient.this.resumeActivityList.isEmpty() || EMClient.this.appStateListener == null) {
                        return;
                    }
                    EMClient.this.appStateListener.onBackground();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }
            });
        }
    }

    public void _login(final String str, final String str2, final EMCallBack eMCallBack, final boolean z11, final EMLoginType eMLoginType) {
        if (getChatConfigPrivate() != null && this.sdkInited) {
            EMLog.m113211e(TAG, "emchat manager login in process:" + Process.myPid());
            execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.6
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113211e(EMClient.TAG, "emchat manager login in process:" + Process.myPid() + " threadName:" + Thread.currentThread().getName() + " ID:" + Thread.currentThread().getId());
                    if (str == null) {
                        eMCallBack.onError(101, "Invalid user name");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    EMAError eMAError = new EMAError();
                    EMClient.this.emaObject.login(str, str2, z11, eMLoginType.ordinal(), eMAError);
                    if (eMAError.errCode() == 0) {
                        EMSessionManager.getInstance().setLastLoginUser(str);
                        if (eMLoginType != EMLoginType.LOGIN_PASSWORD) {
                            EMClient.this.saveToken();
                        } else {
                            EMSessionManager.getInstance().setLastLoginPwd(str2);
                            EMSessionManager.getInstance().setLastLoginWithToken(false);
                            EMSessionManager.getInstance().clearLastLoginToken();
                        }
                        if (z11) {
                            EMClient.this.loadDataFromDb();
                        }
                        EMClient.this.onNewLogin();
                        EMPushHelper.getInstance().register();
                        eMCallBack.onSuccess();
                    } else {
                        eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                    }
                    if (eMAError.errCode() == 202) {
                        EMSessionManager.getInstance().clearLastLoginPwd();
                        EMSessionManager.getInstance().clearLastLoginToken();
                        EMSessionManager.getInstance().clearLoginWithTokenData();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        eMCallBack.onError(1, "");
    }

    public void createAccount(String str, String str2) throws HyphenateException {
        String lowerCase = str.toLowerCase();
        if (Pattern.compile("^[a-zA-Z0-9_.-]+$").matcher(lowerCase).find()) {
            handleError(this.emaObject.createAccount(lowerCase, str2));
            return;
        }
        throw new HyphenateException(205, "illegal user name");
    }

    public String getAccessToken() {
        return getChatConfigPrivate().m112957a();
    }

    public boolean isFCMAvailable() {
        if (EMPushHelper.getInstance().getPushType() == EMPushType.FCM) {
            return true;
        }
        return false;
    }

    public boolean isLoggedInBefore() {
        EMSessionManager eMSessionManager = EMSessionManager.getInstance();
        String lastLoginUser = eMSessionManager.getLastLoginUser();
        if (TextUtils.isEmpty(lastLoginUser)) {
            return false;
        }
        String lastLoginPwd = eMSessionManager.getLastLoginPwd();
        String lastLoginToken = eMSessionManager.getLastLoginToken();
        if (lastLoginUser != null && !lastLoginUser.isEmpty()) {
            if (lastLoginPwd == null || lastLoginPwd.isEmpty()) {
                if (lastLoginToken != null && !lastLoginToken.isEmpty()) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public void loginWithAgoraToken(String str, String str2, @NonNull EMCallBack eMCallBack) {
        loginWithToken(str, str2, eMCallBack);
    }

    public void loginWithToken(String str, String str2, @NonNull EMCallBack eMCallBack) {
        if (TextUtils.isEmpty(getChatConfigPrivate().m112970b())) {
            eMCallBack.onError(110, "please setup your App Key  either in AndroidManifest.xml or through the EMOptions");
            return;
        }
        if (str != null && str2 != null && !str.equals("") && !str2.equals("")) {
            if (!this.sdkInited) {
                eMCallBack.onError(1, "sdk not initialized");
                return;
            }
            String lowerCase = str.toLowerCase();
            initLoginWithToken(true, "", 0L);
            _login(lowerCase, str2, eMCallBack, false, EMLoginType.LOGIN_TOKEN);
            return;
        }
        eMCallBack.onError(110, "username or token is null or empty!");
    }

    public void sendHMSPushTokenToServer(String str) {
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        EMPushType eMPushType = EMPushType.HMSPUSH;
        if (pushType == eMPushType) {
            EMPushHelper.getInstance().onReceiveToken(eMPushType, str);
        }
    }

    public void sendHonorPushTokenToServer(String str) {
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        EMPushType eMPushType = EMPushType.HONORPUSH;
        if (pushType == eMPushType) {
            EMPushHelper.getInstance().onReceiveToken(eMPushType, str);
        }
    }

    public void uploadLog(EMCallBack eMCallBack) {
        chatManager().emaObject.uploadLog();
    }

    private boolean _loadLibrary(String str) {
        return _loadLibrary(str, true);
    }

    public void logout() {
        EMLog.m113210d(TAG, " SDK Logout");
        EMSessionManager.getInstance().clearLastLoginUser();
        EMSessionManager.getInstance().clearLastLoginToken();
        EMSessionManager.getInstance().clearLoginWithTokenData();
        EMSmartHeartBeat eMSmartHeartBeat = this.smartHeartbeat;
        if (eMSmartHeartBeat != null) {
            eMSmartHeartBeat.stop();
        }
        releaseWakelock();
        EMAChatClient eMAChatClient = this.emaObject;
        if (eMAChatClient != null) {
            eMAChatClient.logout();
        }
        EMChatManager eMChatManager = this.chatManager;
        if (eMChatManager != null) {
            eMChatManager.onLogout();
        }
        EMGroupManager eMGroupManager = this.groupManager;
        if (eMGroupManager != null) {
            eMGroupManager.onLogout();
        }
        EMContactManager eMContactManager = this.contactManager;
        if (eMContactManager != null) {
            eMContactManager.onLogout();
        }
        EMChatRoomManager eMChatRoomManager = this.chatroomManager;
        if (eMChatRoomManager != null) {
            eMChatRoomManager.onLogout();
        }
        if (EMChatConfigPrivate.m112937G()) {
            C28153a.m113116d();
        }
    }

    public void onNetworkChanged(EMAChatClient.EMANetwork eMANetwork) {
        this.emaObject.onNetworkChanged(eMANetwork);
    }

    public void logout(final boolean z11, final EMCallBack eMCallBack) {
        new Thread() { // from class: com.hyphenate.chat.EMClient.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                int iLogout = EMClient.this.logout(z11);
                if (iLogout != 0) {
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onError(iLogout, "faild to unbind device token");
                        return;
                    }
                    return;
                }
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onSuccess();
                }
            }
        }.start();
    }

    public void logout(final EMCallBack eMCallBack) {
        Thread thread = new Thread() { // from class: com.hyphenate.chat.EMClient.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onProgress(0, null);
                }
                EMClient.this.logout();
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onSuccess();
                }
            }
        };
        thread.setPriority(9);
        thread.start();
    }
}
