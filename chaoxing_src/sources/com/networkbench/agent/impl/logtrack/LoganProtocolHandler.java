package com.networkbench.agent.impl.logtrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface LoganProtocolHandler {
    void logan_debug(boolean z11);

    void logan_flush();

    void logan_init(String str, String str2, int i11, String str3, String str4);

    void logan_open(String str);

    void logan_write(String str, String str2, long j11, String str3, String str4, String str5, String str6, int i11, int i12);

    void setOnLoganProtocolStatus(OnLoganProtocolStatus onLoganProtocolStatus);
}
