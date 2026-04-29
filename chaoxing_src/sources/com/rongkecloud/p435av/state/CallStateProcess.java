package com.rongkecloud.p435av.state;

import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.impl.CallStateMachine;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class CallStateProcess {
    public static final String KEY_NCR_MSG = "key_ncr_msg";
    public static final String KEY_REGISTER_RESULT = "key_register_event";
    public static final String KEY_RJC_MSG = "key_rjc_msg";
    public static final String KEY_RMC_ASR = "key_rmc_asr";
    public static final String KEY_RMC_MSG = "key_rmc_msg";
    protected CallStateMachine callStateMachine;

    public abstract void processCallEvent(CallEvent callEvent);
}
