package com.rongke.jni;

import android.content.Context;
import com.rongke.jni.impl.RongKeJNIImpl;
import com.rongke.jni.interfaces.RKCallStatisticalCallBack;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RongKeJNI {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface StatusListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public interface EventStatus {
            public static final int EVENT_CONF = 4;
            public static final int EVENT_CONTROL = 6;
            public static final int EVENT_GATHER_SDP = 100;
            public static final int EVENT_ICE_CONNECTED = 101;
            public static final int EVENT_ICE_CONNECT_FAILED = 102;
            public static final int EVENT_LOG = 3;
            public static final int EVENT_MESSAGE = 2;
            public static final int EVENT_REGISTRATION = 0;
            public static final int EVENT_STATE = 1;
            public static final int EVENT_SYSTEM = 5;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum callStatus {
            CALL_FREE,
            CALL_OUTGOING,
            CALL_RINGIN,
            CALL_RINGBACK,
            CALL_ANSWERED
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum callType {
            OUTGOING_CALL,
            INCOMING_CALL,
            MISSED_CALL,
            REJECTED_CALL
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum registrationResult {
            REGISTRATION_ACCEPT,
            REGISTRATION_REJECT,
            REGISTRATION_TIMEOUT
        }

        void onEvent(int i11, String str);
    }

    public abstract int ConfigVideo(int i11, int i12, int i13, int i14);

    public abstract int PreviewVideo(boolean z11, int i11, int i12);

    public abstract int SendText(int i11, String str);

    public abstract int SetCamera(int i11, int i12, int i13);

    public abstract int SetRotation(int i11);

    public abstract int StartVideo(int i11, int i12);

    public abstract int StopVideo(int i11, int i12);

    public abstract void answer(int i11);

    public abstract boolean changeListener(StatusListener statusListener, Context context);

    public abstract void createAnswer(String str);

    public abstract void createAnswer(String str, boolean z11);

    public abstract void createOffer(boolean z11);

    public abstract int dail(String str, String str2, String str3, String str4, String str5, String str6);

    public abstract int directCall(String str, String str2, String str3, String str4, int i11, String str5, String str6);

    public abstract String getCallInfo(int i11);

    public abstract int getCurrentCallno();

    public abstract int getNetLevel(int i11);

    public abstract String getNetStat(int i11);

    public abstract void getStatisticalData(boolean z11, RKCallStatisticalCallBack rKCallStatisticalCallBack, long j11);

    public abstract void hangup(int i11);

    public abstract void hold(int i11, int i12);

    public abstract void initMediaServer(String str, String str2, String str3);

    public abstract boolean initialize(StatusListener statusListener, Context context);

    public abstract void mute(boolean z11, int i11);

    public abstract int register(String str, String str2, String str3, String str4);

    public abstract void rkcall_media_rtcp(boolean z11);

    public abstract void sendDtmf(int i11, String str, int i12);

    public abstract int setCodecFormat(int i11, int i12);

    public abstract void setIaxRegInterval(int i11);

    public abstract int setLayout(int i11);

    public abstract int setVideoDisplay(SurfaceViewRenderer surfaceViewRenderer, SurfaceViewRenderer surfaceViewRenderer2);

    public abstract void setcallerid(String str, String str2);

    public abstract void shutdown();

    public abstract void unregister(int i11);

    public abstract void updateNetStauts();

    public static RongKeJNI getInstance() {
        return RongKeJNIImpl.getInstance();
    }
}
