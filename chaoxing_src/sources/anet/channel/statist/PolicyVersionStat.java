package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Monitor(module = "networkPrefer", monitorPoint = "policyVersion")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PolicyVersionStat extends StatObject {

    @Dimension
    public String host;

    @Dimension
    public int reportType;

    @Dimension
    public int version;

    @Dimension
    public String netType = NetworkStatusHelper.getNetworkSubType();

    @Dimension
    public String mnc = NetworkStatusHelper.getSimOp();

    public PolicyVersionStat(String str, int i11) {
        this.host = str;
        this.version = i11;
    }
}
