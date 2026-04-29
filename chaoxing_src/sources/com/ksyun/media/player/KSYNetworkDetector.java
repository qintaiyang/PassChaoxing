package com.ksyun.media.player;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ksyun.media.player.detector.KSYNetworkTrackerConfig;
import com.ksyun.media.player.detector.KSYTrackerRouterInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYNetworkDetector {
    public static final int KSY_NETWORK_DETECTION_EVENT_ERROR = 3;
    public static final int KSY_NETWORK_DETECTION_EVENT_FINISH = 2;
    public static final int KSY_NETWORK_DETECTION_EVENT_ONCE_DONE = 1;
    public static final int KSY_NETWORK_DETECTOR_TYPE_TRACKER = 1;
    public static final int KSY_NETWORK_TRACKER_TYPE_DESTINATION = 1;

    /* renamed from: a */
    private static final int f106365a = 0;

    /* renamed from: b */
    private static final int f106366b = 0;

    /* renamed from: d */
    private static KSYNetworkDetector f106367d;

    /* renamed from: c */
    private final String f106368c = "router_number";

    /* renamed from: e */
    private HandlerC28230a f106369e;

    /* renamed from: f */
    private KSYNetworkTrackerConfig f106370f;

    /* renamed from: g */
    private OnNetworkDetectionEventListener f106371g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYDetectorPacketType {
        KSY_DETECTOR_PACKET_TYPE_ICMP,
        KSY_DETECTOR_PACKET_TYPE_UDP,
        KSY_DETECTOR_PACKET_TYPE_TCP
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnNetworkDetectionEventListener {
        void onNetworkDetectInfo(int i11, int i12, double d11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.player.KSYNetworkDetector$a */
    public class HandlerC28230a extends Handler {

        /* renamed from: b */
        private WeakReference<KSYNetworkDetector> f106373b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC28230a(KSYNetworkDetector kSYNetworkDetector, Looper looper) {
            super(looper);
            this.f106373b = new WeakReference<>(kSYNetworkDetector);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws NumberFormatException {
            double d11;
            NBSRunnableInstrumentation.preRunMethod(this);
            Object obj = message.obj;
            if (obj != null) {
                d11 = Double.parseDouble(obj.toString());
            } else {
                d11 = 0.0d;
            }
            if (KSYNetworkDetector.this.f106371g != null) {
                KSYNetworkDetector.this.f106371g.onNetworkDetectInfo(message.what, message.arg1, d11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private native void _destroy();

    private native int _getStatus();

    private native Bundle _getTrackerConfig();

    private native Bundle _getTrackerDetectResult();

    private native int _open(int i11, Object obj);

    private native void _start(String str, int i11, Object obj);

    private native void _stop();

    public static KSYNetworkDetector getInstance() {
        if (f106367d == null) {
            synchronized (KSYNetworkDetector.class) {
                try {
                    if (f106367d == null) {
                        f106367d = new KSYNetworkDetector();
                    }
                } finally {
                }
            }
        }
        return f106367d;
    }

    private static void postEventFromNative(Object obj, int i11, int i12, double d11, Object obj2) {
        KSYNetworkDetector kSYNetworkDetector;
        if (obj == null || (kSYNetworkDetector = (KSYNetworkDetector) ((WeakReference) obj).get()) == null) {
            return;
        }
        Double dValueOf = Double.valueOf(d11);
        HandlerC28230a handlerC28230a = kSYNetworkDetector.f106369e;
        if (handlerC28230a != null) {
            handlerC28230a.obtainMessage(i11, i12, 0, dValueOf).sendToTarget();
        }
    }

    public KSYNetworkTrackerConfig getTrackerConfig() {
        KSYNetworkTrackerConfig kSYNetworkTrackerConfig = this.f106370f;
        if (kSYNetworkTrackerConfig != null) {
            return kSYNetworkTrackerConfig;
        }
        Bundle bundle_getTrackerConfig = _getTrackerConfig();
        if (bundle_getTrackerConfig == null) {
            return null;
        }
        KSYNetworkTrackerConfig kSYNetworkTrackerConfig2 = new KSYNetworkTrackerConfig();
        this.f106370f = kSYNetworkTrackerConfig2;
        kSYNetworkTrackerConfig2.parse(bundle_getTrackerConfig);
        return this.f106370f;
    }

    public int open(int i11) {
        int i12;
        if (i11 != 0) {
            i12 = 1;
            if (i11 != 1) {
                return -1;
            }
        } else {
            i12 = 0;
        }
        return _open(i12, new WeakReference(this));
    }

    public void setOnNetworkDetectionEventListener(OnNetworkDetectionEventListener onNetworkDetectionEventListener) {
        this.f106371g = onNetworkDetectionEventListener;
    }

    public int start(String str, KSYNetworkTrackerConfig kSYNetworkTrackerConfig) {
        Bundle bundle;
        if (kSYNetworkTrackerConfig != null) {
            bundle = kSYNetworkTrackerConfig.toBundle();
        } else {
            this.f106370f = getTrackerConfig();
            bundle = kSYNetworkTrackerConfig.toBundle();
        }
        _start(str, 0, bundle);
        return 0;
    }

    private KSYNetworkDetector() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.f106369e = new HandlerC28230a(this, looperMyLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.f106369e = new HandlerC28230a(this, mainLooper);
            } else {
                this.f106369e = null;
            }
        }
        m113511a();
    }

    /* renamed from: a */
    private void m113511a() {
        if (TextUtils.isEmpty(KSYLibraryManager.getLocalLibraryPath())) {
            if (!C28265e.m113640a("ksylive")) {
                C28265e.m113640a("ksyplayer");
            }
        } else if (!C28265e.m113641a(KSYLibraryManager.getLocalLibraryPath(), "ksylive")) {
            C28265e.m113641a(KSYLibraryManager.getLocalLibraryPath(), "ksyplayer");
        }
    }

    public void destroy() {
        _destroy();
    }

    public ArrayList<KSYTrackerRouterInfo> getTrackerDetectResult() {
        int i11;
        Bundle bundle_getTrackerDetectResult = _getTrackerDetectResult();
        if (bundle_getTrackerDetectResult == null || (i11 = bundle_getTrackerDetectResult.getInt("router_number")) <= 0) {
            return null;
        }
        ArrayList<KSYTrackerRouterInfo> arrayList = new ArrayList<>();
        for (int i12 = 0; i12 < i11; i12++) {
            String strValueOf = String.valueOf(i12);
            KSYTrackerRouterInfo kSYTrackerRouterInfo = new KSYTrackerRouterInfo();
            if (kSYTrackerRouterInfo.parse(bundle_getTrackerDetectResult.getBundle(strValueOf)) >= 0) {
                arrayList.add(i12, kSYTrackerRouterInfo);
            }
        }
        return arrayList;
    }

    public void stop() {
        _stop();
    }
}
