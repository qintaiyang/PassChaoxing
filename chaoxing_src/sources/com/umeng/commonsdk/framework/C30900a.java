package com.umeng.commonsdk.framework;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bumptech.glide.manager.C5552f;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C30902b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C30928c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.framework.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30900a implements UMImprintChangeCallback {

    /* renamed from: a */
    private static HandlerThread f118994a = null;

    /* renamed from: b */
    private static Handler f118995b = null;

    /* renamed from: c */
    private static Handler f118996c = null;

    /* renamed from: d */
    private static final int f118997d = 200;

    /* renamed from: e */
    private static final int f118998e = 273;

    /* renamed from: f */
    private static final int f118999f = 274;

    /* renamed from: g */
    private static final int f119000g = 512;

    /* renamed from: h */
    private static final int f119001h = 769;

    /* renamed from: i */
    private static a f119002i = null;

    /* renamed from: j */
    private static ConnectivityManager f119003j = null;

    /* renamed from: k */
    private static IntentFilter f119004k = null;

    /* renamed from: l */
    private static volatile boolean f119005l = false;

    /* renamed from: m */
    private static ArrayList<UMSenderStateNotify> f119006m = null;

    /* renamed from: p */
    private static final String f119009p = "report_policy";

    /* renamed from: q */
    private static final String f119010q = "report_interval";

    /* renamed from: s */
    private static final int f119012s = 15;

    /* renamed from: t */
    private static final int f119013t = 3;

    /* renamed from: u */
    private static final int f119014u = 90;

    /* renamed from: x */
    private static BroadcastReceiver f119017x;

    /* renamed from: n */
    private static Object f119007n = new Object();

    /* renamed from: o */
    private static ReentrantLock f119008o = new ReentrantLock();

    /* renamed from: r */
    private static boolean f119011r = false;

    /* renamed from: v */
    private static int f119015v = 15;

    /* renamed from: w */
    private static Object f119016w = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.framework.a$a */
    public static class a extends FileObserver {
        @Override // android.os.FileObserver
        public void onEvent(int i11, String str) {
            if ((i11 & 8) != 8) {
                return;
            }
            ULog.m126166d("--->>> envelope file created >>> " + str);
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C30900a.m125974c(273);
        }

        public a(String str) {
            super(str);
        }
    }

    /* renamed from: b */
    public static int m125970b() {
        int i11;
        synchronized (f119016w) {
            i11 = f119015v;
        }
        return i11;
    }

    /* renamed from: c */
    public static void m125973c() {
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f119003j = (ConnectivityManager) appContext.getSystemService("connectivity");
        }
        f119017x = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    UMWorkDispatch.sendEvent(context, 32803, C30902b.m125986a(context).m125987a(), null);
                }
            }
        };
    }

    /* renamed from: a */
    public static void m125966a(Context context) {
        if (f119003j != null || context == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        f119003j = connectivityManager;
        if (connectivityManager != null) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> createCMIfNeeded:注册网络状态监听器。");
            m125972b(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m125974c(int i11) {
        Handler handler;
        if (!f119005l || (handler = f118995b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i11;
        f118995b.sendMessage(messageObtainMessage);
    }

    /* renamed from: d */
    public static void m125975d() {
        if (f119008o.tryLock()) {
            try {
                m125971b(273);
            } finally {
                f119008o.unlock();
            }
        }
    }

    /* renamed from: e */
    public static void m125976e() {
        m125964a(274, 3000);
    }

    /* renamed from: j */
    private void m125981j() {
        synchronized (f119016w) {
            try {
                if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f119009p, ""))) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f119011r = true;
                    f119015v = 15;
                    int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f119010q, "15")).intValue();
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > 90) {
                        f119015v = 15;
                    } else {
                        f119015v = iIntValue * 1000;
                    }
                } else {
                    f119011r = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    private static void m125982k() {
        if (f118994a != null) {
            f118994a = null;
        }
        if (f118995b != null) {
            f118995b = null;
        }
        if (f118996c != null) {
            f118996c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m125983l() {
        int size;
        synchronized (f119007n) {
            try {
                ArrayList<UMSenderStateNotify> arrayList = f119006m;
                if (arrayList != null && (size = arrayList.size()) > 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        f119006m.get(i11).onSenderIdle();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static void m125985n() {
        ULog.m126166d("--->>> handleProcessNext: Enter...");
        if (f119005l) {
            Context appContext = UMModuleRegister.getAppContext();
            try {
                if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                    ULog.m126166d("--->>> The envelope file exists.");
                    if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                        ULog.m126166d("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                    }
                    File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                    if (envelopeFile != null) {
                        String path = envelopeFile.getPath();
                        ULog.m126166d("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                        if (!new C30928c(appContext).m126135a(envelopeFile)) {
                            ULog.m126166d("--->>> Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.m126166d("--->>> Send envelope file success, delete it.");
                        if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                            ULog.m126166d("--->>> Failed to delete already processed file. We try again after delete failed.");
                            UMFrUtils.removeEnvelopeFile(envelopeFile);
                        }
                        m125974c(273);
                        return;
                    }
                }
                m125976e();
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(appContext, th2);
            }
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f119016w) {
            try {
                if (f119009p.equals(str)) {
                    if ("11".equals(str2)) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                        f119011r = true;
                    } else {
                        f119011r = false;
                    }
                }
                if (f119010q.equals(str)) {
                    int iIntValue = Integer.valueOf(str2).intValue();
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > 90) {
                        f119015v = 15000;
                    } else {
                        f119015v = iIntValue * 1000;
                    }
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f119015v);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C30900a(Context context, Handler handler) {
        if (f119003j == null) {
            Context appContext = UMGlobalContext.getAppContext();
            if (f119003j != null) {
                f119003j = (ConnectivityManager) appContext.getSystemService("connectivity");
            }
        }
        f118996c = handler;
        try {
            if (f118994a == null) {
                HandlerThread handlerThread = new HandlerThread("NetWorkSender");
                f118994a = handlerThread;
                handlerThread.start();
                if (f119002i == null) {
                    a aVar = new a(UMFrUtils.getEnvelopeDirPath(context));
                    f119002i = aVar;
                    aVar.startWatching();
                    ULog.m126166d("--->>> FileMonitor has already started!");
                }
                m125981j();
                if (f118995b == null) {
                    f118995b = new Handler(f118994a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            int i11 = message.what;
                            if (i11 != 273) {
                                if (i11 == 274) {
                                    C30900a.m125983l();
                                } else if (i11 == 512) {
                                    C30900a.m125984m();
                                }
                            } else {
                                ULog.m126166d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                try {
                                    C30900a.f119008o.tryLock(1L, TimeUnit.SECONDS);
                                    try {
                                        C30900a.m125985n();
                                    } catch (Throwable unused) {
                                    }
                                    C30900a.f119008o.unlock();
                                } catch (Throwable unused2) {
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                }
                ImprintHandler.getImprintService(context).registImprintCallback(f119009p, this);
                ImprintHandler.getImprintService(context).registImprintCallback(f119010q, this);
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
        }
    }

    @SuppressLint({"NewApi", "MissingPermission"})
    /* renamed from: b */
    public static void m125972b(Context context) {
        if (context == null) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> registerNetReceiver: context is null, registerNetReceiver failed.");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (DeviceConfig.checkPermission(context, C5552f.f16373b)) {
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
                if (f119003j != null) {
                    final Context applicationContext = context.getApplicationContext();
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerNetworkCallback");
                    f119003j.registerNetworkCallback(networkRequestBuild, new ConnectivityManager.NetworkCallback() { // from class: com.umeng.commonsdk.framework.a.1
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onAvailable(Network network) {
                            Context context2 = applicationContext;
                            UMWorkDispatch.sendEvent(context2, 32803, C30902b.m125986a(context2).m125987a(), null);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onLost(Network network) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onLost");
                            Context context2 = applicationContext;
                            UMWorkDispatch.sendEvent(context2, 32803, C30902b.m125986a(context2).m125987a(), null, C23470c.f86893b);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                            super.onCapabilitiesChanged(network, networkCapabilities);
                        }
                    });
                    return;
                }
                return;
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
            return;
        }
        if (DeviceConfig.checkPermission(context, C5552f.f16373b)) {
            if (f119003j == null || f119004k != null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            f119004k = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (f119017x != null) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerReceiver");
                context.registerReceiver(f119017x, f119004k);
                return;
            }
            return;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
    }

    /* renamed from: a */
    public static void m125967a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f119007n) {
            try {
                if (f119006m == null) {
                    f119006m = new ArrayList<>();
                }
                if (uMSenderStateNotify != null) {
                    for (int i11 = 0; i11 < f119006m.size(); i11++) {
                        if (uMSenderStateNotify == f119006m.get(i11)) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                            return;
                        }
                    }
                    f119006m.add(uMSenderStateNotify);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th2);
            }
        }
    }

    /* renamed from: a */
    public static boolean m125969a() {
        boolean z11;
        synchronized (f119016w) {
            z11 = f119011r;
        }
        return z11;
    }

    /* renamed from: a */
    public static void m125968a(boolean z11) {
        int size;
        f119005l = z11;
        if (z11) {
            synchronized (f119007n) {
                try {
                    ArrayList<UMSenderStateNotify> arrayList = f119006m;
                    if (arrayList != null && (size = arrayList.size()) > 0) {
                        for (int i11 = 0; i11 < size; i11++) {
                            f119006m.get(i11).onConnectionAvailable();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
            m125975d();
            return;
        }
        ULog.m126178i("--->>> network disconnected.");
        f119005l = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static void m125984m() {
    }

    /* renamed from: b */
    private static void m125971b(int i11) {
        Handler handler;
        if (!f119005l || (handler = f118995b) == null || handler.hasMessages(i11)) {
            return;
        }
        Message messageObtainMessage = f118995b.obtainMessage();
        messageObtainMessage.what = i11;
        f118995b.sendMessage(messageObtainMessage);
    }

    /* renamed from: a */
    private static void m125965a(int i11, long j11) {
        Handler handler;
        if (!f119005l || (handler = f118995b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i11;
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j11);
        f118995b.sendMessageDelayed(messageObtainMessage, j11);
    }

    /* renamed from: a */
    private static void m125964a(int i11, int i12) {
        Handler handler;
        if (!f119005l || (handler = f118995b) == null) {
            return;
        }
        handler.removeMessages(i11);
        Message messageObtainMessage = f118995b.obtainMessage();
        messageObtainMessage.what = i11;
        f118995b.sendMessageDelayed(messageObtainMessage, i12);
    }
}
