package com.networkbench.agent.impl.plugin.p418c;

import com.networkbench.agent.impl.logtrack.SendLogCallback;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29577e implements SendLogCallback {

    /* renamed from: a */
    private static final String f111652a = "NBSAgent.LogTrackSendLogCallback";

    @Override // com.networkbench.agent.impl.logtrack.SendLogCallback
    public void onLogSendCompleted(int i11, byte[] bArr) {
        Logger.debug(f111652a, "log send statusCode:" + i11 + ", result data is:" + (bArr != null ? new String(bArr) : ""));
    }
}
