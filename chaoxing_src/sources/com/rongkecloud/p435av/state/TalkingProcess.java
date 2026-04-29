package com.rongkecloud.p435av.state;

import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.impl.CallStateMachine;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TalkingProcess extends CallStateProcess {
    @Override // com.rongkecloud.p435av.state.CallStateProcess
    public void processCallEvent(CallEvent callEvent) {
        if (callEvent.action != 32) {
            return;
        }
        this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
    }

    public TalkingProcess(CallStateMachine callStateMachine) {
        this.callStateMachine = callStateMachine;
    }
}
