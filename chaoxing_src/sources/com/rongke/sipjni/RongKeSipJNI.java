package com.rongke.sipjni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RongKeSipJNI {
    private static RongKeSipJNI mRongKeJNI;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface StatusListener {
        public static final int RK_SIP_NET_LOST = 253;
        public static final int RK_SIP_NET_REFRESHED = 254;
        public static final int RK_SIP_NET_UNAVAILABLE = 255;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum callStatus {
            CALL_FREE,
            CALL_OUTGOING,
            CALL_RINGING,
            CALL_RINGBACK,
            CALL_ANSWERED,
            CALL_REJECT,
            CALL_BYE,
            CALL_TIMEOUT,
            CALL_REQ_FAILED
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum callType {
            OUTGOING_CALL,
            INCOMING_CALL,
            MISSED_CALL,
            REJECTED_CALL
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum eventStatus {
            EVENT_REGISTRATION,
            EVENT_STATE,
            EVENT_MESSAGE,
            EVENT_LOG,
            EVENT_CONTROL,
            EVENT_SYSTEM
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum registrationResult {
            REGISTRATION_ACCEPT,
            REGISTRATION_REJECT,
            REGISTRATION_TIMEOUT
        }

        void onEvent(int i11, String str);
    }

    public native int rk_answer(int i11, String str, int i12);

    public native int rk_dial(String str, String str2, String str3, int i11);

    public native int rk_dial_direct(String str, String str2, String str3, int i11, int i12, String str4, String str5, int i13);

    public native int rk_hangup(int i11);

    public native int rk_initialize(StatusListener statusListener);

    public native int rk_modify_call(int i11, String str);

    public native int rk_ping_call(int i11);

    public native int rk_register(String str, String str2, int i11, String str3, int i12, int i13, int i14);

    public native int rk_send_text(int i11, String str, String str2, String str3);

    public native int rk_set_callerid(String str, String str2);

    public native int rk_uninitialize();

    public native int rk_unregister(int i11);

    public static synchronized RongKeSipJNI getInstance() {
        try {
            if (mRongKeJNI == null) {
                mRongKeJNI = new RongKeSipJNI();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mRongKeJNI;
    }

    private RongKeSipJNI() {
        System.loadLibrary("rongkejni");
    }
}
