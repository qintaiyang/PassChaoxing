package anet.channel;

import anet.channel.heartbeat.IHeartbeat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SessionInfo {
    public final IAuth auth;
    public final DataFrameCb dataFrameCb;
    public final IHeartbeat heartbeat;
    public final String host;
    public final boolean isAccs;
    public final boolean isKeepAlive;

    public static SessionInfo create(String str, boolean z11, boolean z12, IAuth iAuth, IHeartbeat iHeartbeat, DataFrameCb dataFrameCb) {
        return new SessionInfo(str, z11, z12, iAuth, iHeartbeat, dataFrameCb);
    }

    private SessionInfo(String str, boolean z11, boolean z12, IAuth iAuth, IHeartbeat iHeartbeat, DataFrameCb dataFrameCb) {
        this.host = str;
        this.isAccs = z12;
        this.auth = iAuth;
        this.isKeepAlive = z11;
        this.heartbeat = iHeartbeat;
        this.dataFrameCb = dataFrameCb;
    }
}
