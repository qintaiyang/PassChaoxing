package com.landicorp.android.band.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDIncomingCallRemind {
    private String message;
    private IncomingCallState state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum IncomingCallState {
        STATE_INCOMING,
        STATE_ACCEPT,
        STATE_MISSED,
        SATAE_REJECT;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static IncomingCallState[] valuesCustom() {
            IncomingCallState[] incomingCallStateArrValuesCustom = values();
            int length = incomingCallStateArrValuesCustom.length;
            IncomingCallState[] incomingCallStateArr = new IncomingCallState[length];
            System.arraycopy(incomingCallStateArrValuesCustom, 0, incomingCallStateArr, 0, length);
            return incomingCallStateArr;
        }
    }
}
